fetch("https://jsonplaceholder.typicode.com/users")
.then(response => response.json())
.then(data => {

    let output = "";

    data.forEach(user => {
        output += `<p>${user.name}</p>`;
    });

    document.getElementById("output").innerHTML = output;

})
.catch(error => {

    document.getElementById("output").innerHTML =
    "Failed to load data";

    console.log(error);

});