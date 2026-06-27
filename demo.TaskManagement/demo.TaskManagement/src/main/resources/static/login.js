function login(){

    const username=document.getElementById("username").value;
    const password=document.getElementById("password").value;

    fetch("http://localhost:8080/auth/login",{

        method:"POST",

        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({

            username:username,
            password:password

        })

    })

    .then(response=>{

        if(!response.ok){
            throw new Error("Invalid Username or Password");
        }

        return response.json();

    })

    .then(data=>{

        localStorage.setItem("token",data.token);

        window.location.href="task_dashboard.html";

    })

    .catch(error=>{

        document.getElementById("message").innerHTML=error.message;

    });

}