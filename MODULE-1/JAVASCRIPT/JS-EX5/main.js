class Event
{
    constructor(name,seats)
    {
        this.name = name;
        this.seats = seats;
    }
}

Event.prototype.checkAvailability =
function()
{
    return this.seats > 0;
};

const event1 =
new Event("Music Festival",50);

console.log(event1.checkAvailability());

console.log(
Object.entries(event1)
);