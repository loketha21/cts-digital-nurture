const user =
{
    name: "Loketha",
    email: "loketha@gmail.com"
};

document.getElementById("registerBtn")
.addEventListener("click", function ()
{
    document.getElementById("message").textContent =
    "Sending registration...";

    setTimeout(function ()
    {
        fetch(
            "https://jsonplaceholder.typicode.com/posts",
            {
                method: "POST",

                headers:
                {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(user)
            }
        )
        .then(response => response.json())

        .then(data =>
        {
            console.log(data);

            document.getElementById("message").textContent =
            "Registration Successful";

            alert("Registration Successful");
        })

        .catch(error =>
        {
            console.log(error);

            document.getElementById("message").textContent =
            "Registration Failed";

            alert("Registration Failed");
        });

    }, 2000);
});