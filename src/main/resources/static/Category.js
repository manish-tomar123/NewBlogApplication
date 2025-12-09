//for getting category id , title , description of category

const categorySelect = document.getElementById("selectCates");

async function loadCategories() {
  try {
    let response = await fetch("http://localhost:8080/api/categories/");
    response = await response.json();

    categorySelect.innerHTML = `<option>Categories</option>`;

    response.forEach(cat => {
      categorySelect.innerHTML += `
        <option value="${cat.categoryId}" 
                data-title="${cat.categoryTitle}" 
                data-desc="${cat.categoryDescription}">
          ${cat.categoryTitle}
        </option>`;
    });

  } catch (err) {
    console.error("Error fetching categories", err);
  }
}

// Handle category selection
categorySelect.addEventListener("change", function() {
  const selectedOption = categorySelect.options[categorySelect.selectedIndex];

  if (selectedOption.value === "" || selectedOption.value === "Categories") return;

  // Store info in localStorage
  localStorage.setItem("categoryId", selectedOption.value);
  localStorage.setItem("categoryTitle", selectedOption.getAttribute("data-title"));
  localStorage.setItem("categoryDescription", selectedOption.getAttribute("data-desc"));

  // Navigate to category page
  window.location.href = "./Category.html";
});

loadCategories();



//   //for getting posts of perticuler category

  window.addEventListener("DOMContentLoaded", () => {

  const id = localStorage.getItem("categoryId");
  const title = localStorage.getItem("categoryTitle");
  const desc = localStorage.getItem("categoryDescription");

    if (!id || !title || !desc) {
    console.warn("No category selected. Redirecting to home.");
    window.location.href = "./home.html"; // Or handle gracefully
    return;
  }

  document.getElementById("categoryId").innerText = `ID : ${id}`;
  document.getElementById("categoryTitle").innerText = `Title : ${title}`;
  document.getElementById("categoryDes").innerText = `Description : ${desc}`;

  loadCategoryPosts(id);
});

async function loadCategoryPosts(categoryId) {
  try {

    let token = localStorage.getItem("token");

    let res = await fetch(`http://localhost:8080/api/categories/${categoryId}`,{
       headers: {
        "Authorization": `Bearer ${token}`,
        "Content-Type": "application/json"
      }
    });

    if (!res.ok) {
      console.log("API Error:", res.status);
      return;
    }

    let data = await res.json();
    let posts = data.posts; 

    let container = document.getElementById("postContainer");
    container.innerHTML = "";

    if (!posts || posts.length === 0) {
      container.innerHTML = "<h3>No posts in this category</h3>";
      return;
    }

    posts.forEach(post => {
      container.innerHTML += `
        <div class="blogCard">
           <img src="${post.image}" alt="--" class="postImg"/>
           <h2>${post.title}</h2>
           <p>${post.content}</p>
           <h4>${post.addedDate}</h4>

           <button class="commentBtn" data-id="${post.postId}">
             View Comments
           </button>

           <div class="commentBox" id="commentBox-${post.postId}" style="display:none;">
           </div>
        </div>
      `;
    });


  } catch (err) {
    console.log("Error loading category posts", err);
  }

  attachCommentEvents();  
}

//add comments in blog or post
    function attachCommentEvents() {
    const buttons = document.querySelectorAll(".commentBtn");

    buttons.forEach(btn => {
        btn.addEventListener("click", async function() {

            let postId = this.getAttribute("data-id");
            let commentBox = document.getElementById(`commentBox-${postId}`);

            // already open hai toh close kar do
            if(commentBox.style.display === "block") {
                commentBox.style.display = "none";
                return;
            }

            // API call → comments fetch
            let token = localStorage.getItem("token");
            let res = await fetch(`http://localhost:8080/api/posts/${postId}`,{
               headers: {
                "Authorization": `Bearer ${token}`
              }
            });
            res = await res.json();

            let comments = res.comments;

            commentBox.innerHTML = "";  // clear previous

            if(comments.length === 0){
                commentBox.innerHTML = "<p>No comments available...</p>";
            } else {
                comments.forEach(c => {
                    commentBox.innerHTML += `
                        <div class="singleComment">
                           <p>${c.content}</p>
                        </div>
                    `;
                });
            }

            commentBox.style.display = "block";
        });
    });
}

