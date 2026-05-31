document
.getElementById("form")
.addEventListener(
"submit",
function(event)
{
    event.preventDefault();

    const name =
    this.elements.username.value;

    const email =
    this.elements.email.value;

    if(name === "" || email === "")
    {
        document
        .getElementById("error")
        .textContent =
        "All Fields Required";
        return;
    }

    console.log(name,email);
});