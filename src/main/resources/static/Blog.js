let content = document.getElementById("content");

async function getData() {
    try{
        let res = await fetch("http://localhost:8080/api/posts");
        res = await res.json();
        console.log(res);
        console.log("hii i am manish tomar ");
        displayData(res.content);  // <-- use content array
    } catch(err){
        console.log("Error", err);
    }
}

function displayData(data){
    content.innerHTML = "";
    for(let i of data){
        content.innerHTML += `
        <div class="blogCard">
           <img src="${i.image}" alt="empty">
           <h2>${i.title}</h2>
           <p>${i.content}</p>
           <h3>${i.addedDate}</h3>
           <button class="commentBtn" data-id="${i.postId}">
                View Comments
           </button>

           <div class="commentBox" id="commentBox-${i.postId}" style="display:none;">
               <!-- comments will load here -->
           </div>
        </div>
        `
    }

    attachCommentEvents(); // <-- important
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
            let res = await fetch(`http://localhost:8080/api/posts/${postId}`);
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


    getData();
