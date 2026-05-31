let events =
[
    {
        name:"Music Festival",
        category:"Music"
    },
    {
        name:"Football Match",
        category:"Sports"
    }
];

events.push(
{
    name:"Dance Show",
    category:"Music"
});

const musicEvents =
events.filter(
event => event.category === "Music"
);

console.log(musicEvents);

const displayCards =
events.map(
event => `Workshop on ${event.name}`
);

console.log(displayCards);