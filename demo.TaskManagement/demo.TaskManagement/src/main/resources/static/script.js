const token = localStorage.getItem("token");

// If token doesn't exist, redirect to login
if (!token) {
    window.location.href = "login.html";
}

fetch("http://localhost:8080/dashboard", {
    method: "GET",
    headers: {
        "Authorization": "Bearer " + token,
        "Content-Type": "application/json"
    }
})
.then(response => {

    if (response.status === 401) {
        localStorage.removeItem("token");
        window.location.href = "login.html";
        return;
    }

    return response.json();
})
.then(data => {

    if (!data) return;

    document.getElementById("total").innerHTML = data.totalTasks;
    document.getElementById("pending").innerHTML = data.pendingTasks;
    document.getElementById("progress").innerHTML = data.inProgressTasks;
    document.getElementById("completed").innerHTML = data.completedTasks;

})
.catch(error => {
    console.log(error);
});

function logout() {

    localStorage.removeItem("token");

    window.location.href = "login.html";
}