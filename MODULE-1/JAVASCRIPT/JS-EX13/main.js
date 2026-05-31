document.getElementById("form")
.addEventListener("submit", function(event)
{
    event.preventDefault();

    console.log("Form Submission Started");

    const name =
    document.getElementById("name").value;

    console.log("User Name:", name);

    fetch("https://jsonplaceholder.typicode.com/posts",
    {
        method: "POST",

        headers:
        {
            "Content-Type": "application/json"
        },

        body: JSON.stringify(
        {
            username: name
        })
    })
    .then(response => response.json())
    .then(data =>
    {
        console.log("Server Response:", data);
    })
    .catch(error =>
    {
        console.log("Error:", error);
    });
});