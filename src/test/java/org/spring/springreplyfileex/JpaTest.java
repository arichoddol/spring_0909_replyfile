package org.spring.springreplyfileex;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.spring.springreplyfileex.dto.UserDto;
import org.spring.springreplyfileex.entity.Team;
import org.spring.springreplyfileex.entity.User;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest
@Transactional
@Rollback(false)
public class JpaTest {
    @PersistenceContext
    EntityManager em;

    @Test
    void jpaTest() {
        em.getTransaction().begin();

        User user = new User();
        em.persist(user);

        user.setName("A이름");

        em.detach(user);
        user.setName("B이름");

        em.remove(user);

        em.getTransaction().commit();
    }

    @Test
    void saveAndFindTest() {

        Team team = new Team();

        team.setName("A팀");
        em.persist(team); // save

        User user = new User();
        user.setName("A이름");
        user.setTeam(team);
        em.persist(user);

        User user1 = em.find(User.class, user.getId());
        assertThat(user1.getName()).isEqualTo("A이름");
        assertThat(user1.getTeam().getName()).isEqualTo("A팀");
    }

    @Test
    void jpaCRUDTest() {
        try {
            em.getTransaction().begin();

            User user = new User();
            user.setName("A");
            em.persist(user);

            User findUser = em.find(User.class, user.getId());

            findUser.setName("B");

            em.remove(findUser);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            em.close();
        }
    }

    @Test
    void createQuery() {
        List<User> users = em.createQuery(
                "select u from User u join fetch u.team", User.class)
                .getResultList();

        for (User user : users) {
            System.out.println(user.getTeam().getName() + " <<<");
        }
    }

    @Test
    void createQuery2() {
        List<UserDto> users = em.createQuery(
                        "select new org.spring.springreplyflileex.dto.UserDto(u.name, t.name) " +
                                "from User u join u.team t ", UserDto.class)
                .getResultList();

        users.forEach(dto -> System.out.println(dto.getUserName() + " : " + dto.getTeamName()));

    }
}
