const event =
{
    name:"Music Festival",
    seats:50
};

const
{
    name,
    seats
}
=
event;

console.log(name);
console.log(seats);

function greet(user="Guest")
{
    console.log(user);
}

greet();

const events =
[
    "Music",
    "Sports"
];

const cloned =
[
    ...events
];

console.log(cloned);