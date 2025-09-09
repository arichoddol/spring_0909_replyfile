const replyBtn = document.querySelector('#replyBtn');
const boardId = document.querySelector('#boardId');
const replyContent = document.querySelector('#replyContent');
const replyWriter = document.querySelector('#replyWriter');
const tBody = document.querySelector('.t-body')

replyBtn.addEventListener('click', e => {
    e.preventDefault();
    const data = {
        'boardId' : boardId.value;
        'replyWriter' : replyWriter.value;
        'replyContent' : replyContent.value;
    };
    const url = "/api/reply/write";
    fetch(url, {
        method: "POST";
        body: JSON.stringify(data),
        headers: {
            "Content-type" : "application/jason"
        }
    })
    .then(res => res.json())
    .then(data => {
        replyListFn(boardId.value);
    })
    .catch(err => {
        console.log(err)
    });
});

const replyListFn = (id) => {
    const url = "api/reply/replyList/" + id;
    fetch(url)
        .then(res => res.json())
        .then(data => {
            let replyList = data.replyList;
            let replyListData = ``;

            replyList.forEach(reply => {
                let updateTime = reply.updateTime || ``;
                let createTime = reply.createTime || 'No date available';
                replyListData += `
                    <tr>
                        <td>${reply.id}</td>
                        <td>${reply.replyWriter}</td>
                        <td>${reply.replyContent}</td>
                        <td>${createTime}</td>
                        <td><a href="/api/reply/detail/${reply.id}">보기</a></td>
                    </tr>
                `;
            });
            tBody.innerHTML = replyListData;
        })
        .catch(err => {
            console.log(err);
        });
};