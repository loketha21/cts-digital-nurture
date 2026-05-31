const events =
[
    {
        name: "Music Festival",
        seats: 10,
        upcoming: true
    },
    {
        name: "Past Workshop",
        seats: 20,
        upcoming: false
    },
    {
        name: "Dance Show",
        seats: 0,
        upcoming: true
    }
];

events.forEach(function(event)
{
    if(event.upcoming && event.seats > 0)
    {
        console.log(event.name);
    }
});

try
{
    let seats = 0;

    if(seats <= 0)
    {
        throw new Error("No Seats Available");
    }
}
catch(error)
{
    console.log(error.message);
}