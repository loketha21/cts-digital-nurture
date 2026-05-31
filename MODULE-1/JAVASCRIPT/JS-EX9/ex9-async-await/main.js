async function loadUsers()
{
    try
    {
        const response =
        await fetch(
        "https://jsonplaceholder.typicode.com/users"
        );

        const data =
        await response.json();

        let output = "";

        data.forEach(user => {
            output += `<p>${user.name}</p>`;
        });

        document.getElementById("output").innerHTML = output;
    }
    catch(error)
    {
        document.getElementById("output").innerHTML =
        "Failed to load data";

        console.log(error);
    }
}

loadUsers();