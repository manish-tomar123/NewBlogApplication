const BASE_URL = "http://localhost:8080/api";

function showCreateForm() {
    document.getElementById("commentsContainer").innerHTML = `
        <h2>Create Comments</h2>
        <form id="createForm">
            <input type="number" name="postId" placeholder="post id" required>
            <textarea name="content" placeholder="Comment" required></textarea>
            <button type="submit">Create Post</button>
        </form>
    `;

    document.getElementById("createForm").addEventListener("submit", createComment);
}

async function createComment(e) {
    e.preventDefault();

    let postId = e.target.postId.value;
    
    let body = {
        content : e.target.content.value
    };

    let res = await fetch(`${BASE_URL}/post/${postId}/comments`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body)
    });

    alert("Post Created Successfully!");
    showCreateForm();
}

//delete comment


function showDeletePanel() {
    document.getElementById("commentsContainer").innerHTML = `
        <h2>Delete Comment</h2>
        <div id="deleteList"></div>
    `;
    loadDeleteComment();
}

async function loadDeleteComment() {
    let res = await fetch(`${BASE_URL}/comments/`);
    let data = await res.json();

    let html = "";

    data.forEach(comment => {
        html += `
            <div class="post-box">
                <h3>Id : ${comment.id}</h3>
                <h2>Content : ${comment.content}</h2>
                <button onclick="deletePost(${comment.id})" style="background:red;color:white;">Delete</button>
            </div>
        `;
    });

    document.getElementById("deleteList").innerHTML = html;
}

async function deletePost(id) {
    await fetch(`${BASE_URL}/comments/${id}`, {
        method: "DELETE"
    });

    alert("Comment Deleted Successfully!");
    showDeletePanel();
}
