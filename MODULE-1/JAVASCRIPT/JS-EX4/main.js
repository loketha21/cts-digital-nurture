function addEvent(name)
{
    console.log(`${name} Added`);
}

function registerUser(name)
{
    console.log(`${name} Registered`);
}

function filterEventsByCategory(events, callback)
{
    return events.filter(callback);
}

function registrationTracker()
{
    let total = 0;

    return function()
    {
        total++;
        return total;
    };
}

const track = registrationTracker();

console.log(track());
console.log(track());

addEvent("Music Festival");
registerUser("Loketha");

const events =
[
    {category:"Music"},
    {category:"Sports"},
    {category:"Music"}
];

const musicEvents =
filterEventsByCategory(events,
event => event.category === "Music");

console.log(musicEvents);