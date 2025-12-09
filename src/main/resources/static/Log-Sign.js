// Switch Between Login & Signup
function showLogin() {
    document.getElementById("signupBox").classList.add("hidden");
    document.getElementById("loginBox").classList.remove("hidden");
}

function showSignup() {
    document.getElementById("loginBox").classList.add("hidden");
    document.getElementById("signupBox").classList.remove("hidden");
}

// ====================== SIGNUP (POST /api/users/) =======================
async function signUp() {

    const user = {
        name: document.getElementById("name").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value,
        gender: document.getElementById("gender").value,
        age: parseInt(document.getElementById("age").value)
    };

    const res = await fetch("http://localhost:8080/api/users/", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(user)
    });

    if (res.status === 201) {
        alert("Signup successful! Now login.");
        showLogin();
    } else {
        alert("Signup failed. Check error in console.");
        console.log(await res.text());
    }
}

// ====================== LOGIN (Manual Check) =======================
async function login() {

    const email = document.getElementById("loginEmail").value;
    const password = document.getElementById("loginPassword").value;

    const res = await fetch("http://localhost:8080/api/users/");
    const users = await res.json();

    const found = users.find(u => u.email === email && u.password === password);

    if (found) {
        alert("Login successful!");
        console.log("User Logged In:", found);
        // you can redirect to home page here
        // window.location.href = "index.html";
    } else {
        alert("Invalid email or password");
    }
}
