const BASE_URL = "http://localhost:8080/api";

function showCreateForm() {
    document.getElementById("panelContainer").innerHTML = `
        <h2>Create Post</h2>
        <form id="createForm">
            <input type="text" name="title" placeholder="Title" required>
            <textarea name="content" placeholder="Content" required></textarea>
            <input type="text" name="image" placeholder="Image URL">

            <input type="number" name="userId" placeholder="User ID" required>
            <input type="number" name="categoryId" placeholder="Category ID" required>

            <button type="submit">Create Post</button>
        </form>
    `;

    document.getElementById("createForm").addEventListener("submit", createPost);
}

async function createPost(e) {
    e.preventDefault();

    let body = {
        title: e.target.title.value,
        content: e.target.content.value,
        image: e.target.image.value
    };

    let userId = e.target.userId.value;
    let categoryId = e.target.categoryId.value;

    let res = await fetch(`${BASE_URL}/user/${userId}/category/${categoryId}/posts`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body)
    });

    alert("Post Created Successfully!");
    showCreateForm();
}


//for updating
function showUpdatePanel() {
    document.getElementById("panelContainer").innerHTML = `
        <h2>Update Posts</h2>
        <div id="updateList"></div>
    `;
    loadUpdatePosts();
}

async function loadUpdatePosts() {
    let res = await fetch(`${BASE_URL}/posts`);
    let data = await res.json();

    let html = "";

    data.content.forEach(post => {
        html += `
            <div class="post-box">
                <h3>Title - ${post.title}</h3>
                <h2>Id -  ${post.postId}</h2>
                <button onclick="editPost(${post.postId})">Edit</button>
            </div>
        `;
    });

    document.getElementById("updateList").innerHTML = html;
}

async function editPost(postId) {
    let res = await fetch(`${BASE_URL}/posts/${postId}`);
    let post = await res.json();

    document.getElementById("panelContainer").innerHTML = `
        <h2>Edit Post</h2>
        <form id="updateForm">
            <input name="title" value="${post.title}">
            <textarea name="content">${post.content}</textarea>
            <input name="image" value="${post.image}">

            <button type="submit">Update</button>
        </form>
    `;

    document.getElementById("updateForm").addEventListener("submit", async (e) => {
        e.preventDefault();

        let body = {
            title: e.target.title.value,
            content: e.target.content.value,
            image: e.target.image.value
        };

        await fetch(`${BASE_URL}/posts/${postId}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(body)
        });

        alert("Post Updated Successfully!");
        showUpdatePanel();
    });
}


//for deleting
function showDeletePanel() {
    document.getElementById("panelContainer").innerHTML = `
        <h2>Delete Posts</h2>
        <div id="deleteList"></div>
    `;
    loadDeletePosts();
}

async function loadDeletePosts() {
    let res = await fetch(`${BASE_URL}/posts`);
    let data = await res.json();

    let html = "";

    data.content.forEach(post => {
        html += `
            <div class="post-box">
                <h3>Title : ${post.title}</h3>
                <h2>Id : ${post.postId}</h2>
                <button onclick="deletePost(${post.postId})" style="background:red;color:white;">Delete</button>
            </div>
        `;
    });

    document.getElementById("deleteList").innerHTML = html;
}

async function deletePost(postId) {
    await fetch(`${BASE_URL}/posts/${postId}`, {
        method: "DELETE"
    });

    alert("Post Deleted Successfully!");
    showDeletePanel();
}
