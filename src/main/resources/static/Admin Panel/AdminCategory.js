function showCreateForm(){
    document.getElementById("categoryContainer").innerHTML = `
        <h2>Create Category</h2>
        <form id="createForm">
            <input type="text" name="categoryTitle" class="inputCates" placeholder="Title" required>
            <textarea name="categoryDescription" class="inputCates" placeholder="Description" required></textarea>
            <button type="submit">Create Category</button>
        </form>
    `;
    document.getElementById("createForm").addEventListener("submit", createCategory);
}

async function createCategory(e){
    e.preventDefault();

    let body = {
        categoryTitle : e.target.categoryTitle.value,
        categoryDescription : e.target.categoryDescription.value
    }

    let response = await fetch(`http://localhost:8080/api/categories/`,{
        method:"POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body)
    });
    
    alert("Category Created Successfully!");
    showCreateForm();
}

//for updating category

function showUpdatePanel() {
    document.getElementById("categoryContainer").innerHTML = `
        <h2>Update Categories</h2><br>
        <div id="updateList"></div>
    `;
    loadUpdatePosts();
}


async function loadUpdatePosts() {
    let res = await fetch(`http://localhost:8080/api/categories/`);
    let data = await res.json();

    let html = "";

    data.forEach(category => {
        html += `
            <div class="post-box">
                <h3>Title - ${category.categoryTitle}</h3>
                <h2>Id -  ${category.categoryId}</h2>
                <button onclick="editCategory(${category.categoryId})">Edit</button>
            </div>
        `;
    });
    document.getElementById("updateList").innerHTML = html;
}


async function editCategory(categoryId) {
    let res = await fetch(`http://localhost:8080/api/categories/${categoryId}`);
    let category = await res.json();

    document.getElementById("categoryContainer").innerHTML = `
        <h2>Edit Category</h2>
        <form id="updateForm">
            <input name="categoryTitle" value="${category.categoryTitle}">
            <textarea name="categoryDescription">${category.categoryDescription}</textarea>
            <button type="submit">Update</button>
        </form>
    `;

    document.getElementById("updateForm").addEventListener("submit", async (e) => {
        e.preventDefault();

        let body = {
            categoryTitle: e.target.categoryTitle.value,
            categoryDescription: e.target.categoryDescription.value,
        };

        await fetch(`http://localhost:8080/api/categories/${categoryId}`, {
            method: "PUT",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(body)
        });

        alert("Post Updated Successfully!");
        showUpdatePanel();
    });
}

//for deliting category


function showDeletePanel() {
    document.getElementById("categoryContainer").innerHTML = `
        <h2>Delete Category</h2>
        <div id="deleteList"></div>
    `;
    loadDeletePosts();
}

async function loadDeletePosts() {
    let res = await fetch(`http://localhost:8080/api/categories/`);
    let data = await res.json();

    let html = "";

    data.forEach(category => {
        html += `
            <div class="post-box">
                <h3>Title : ${category.categoryTitle}</h3>
                <h2>Id : ${category.categoryId}</h2>
                <button onclick="deletePost(${category.categoryId})" style="background:red;color:white;">Delete</button>
            </div>
        `;
    });

    document.getElementById("deleteList").innerHTML = html;
}

async function deletePost(categoryId) {
    await fetch(`http://localhost:8080/api/categories/${categoryId}`, {
        method: "DELETE"
    });

    alert("Post Deleted Successfully!");
    showDeletePanel();
}

