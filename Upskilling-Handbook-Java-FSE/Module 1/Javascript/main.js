console.log("Welcome to the Community Portal");

window.onload = () => alert("Page Fully Loaded");

// Exercise 2
const eventName = "Music Fest";
const eventDate = "10-06-2026";
let seats = 50;

console.log(`Event: ${eventName}, Date: ${eventDate}, Seats: ${seats}`);
seats--;

// Exercise 3
const events = [
    { name: "Music Night", category: "Music", seats: 20, upcoming: true },
    { name: "Baking Workshop", category: "Workshop", seats: 15, upcoming: true },
    { name: "Old Event", category: "Music", seats: 0, upcoming: false }
];

events.forEach(event => {
    if (event.upcoming && event.seats > 0)
        console.log(event.name);
});

function register(event) {
    try {
        if (event.seats <= 0)
            throw new Error("No seats available");
        event.seats--;
        console.log("Registered");
    } catch (err) {
        console.log(err.message);
    }
}

// Exercise 4
function addEvent(event) {
    events.push(event);
}

function registerUser(user, event) {
    console.log(`${user} registered for ${event}`);
}

function filterEventsByCategory(category, callback) {
    callback(events.filter(e => e.category === category));
}

function registrationCounter() {
    let count = 0;
    return () => ++count;
}

const counter = registrationCounter();

// Exercise 5
class Event {
    constructor(name, seats) {
        this.name = name;
        this.seats = seats;
    }
}

Event.prototype.checkAvailability = function () {
    return this.seats > 0;
};

const e1 = new Event("Sports Meet", 30);

Object.entries(e1).forEach(([k, v]) => {
    console.log(k, v);
});

// Exercise 6
events.push({ name: "Dance Show", category: "Music" });

const musicEvents = events.filter(
    e => e.category === "Music"
);

const cards = events.map(
    e => `Workshop on ${e.name}`
);

console.log(cards);

// Exercise 7
const container = document.querySelector("#events");

if (container) {
    events.forEach(event => {
        const card = document.createElement("div");
        card.textContent = event.name;
        container.appendChild(card);
    });
}

// Exercise 8
const btn = document.getElementById("registerBtn");
if (btn)
    btn.onclick = () => alert("Registered");

const category = document.getElementById("category");
if (category)
    category.onchange = () => console.log(category.value);

const search = document.getElementById("search");
if (search)
    search.addEventListener("keydown", e => console.log(e.key));

// Exercise 9
fetch("https://jsonplaceholder.typicode.com/posts")
    .then(res => res.json())
    .then(data => console.log(data))
    .catch(err => console.log(err));

async function getEvents() {
    try {
        console.log("Loading...");
        const res = await fetch(
            "https://jsonplaceholder.typicode.com/posts"
        );
        const data = await res.json();
        console.log(data);
    } catch (err) {
        console.log(err);
    }
}

getEvents();

// Exercise 10
function displayEvent(
    { name, category } = { name: "", category: "" }
) {
    console.log(name, category);
}

const clonedEvents = [...events];

// Exercise 11
const form = document.getElementById("regForm");

if (form) {
    form.addEventListener("submit", function (event) {
        event.preventDefault();

        const name = form.elements["name"].value;
        const email = form.elements["email"].value;
        const selectedEvent = form.elements["event"].value;

        if (!name || !email) {
            console.log("Validation Error");
            return;
        }

        console.log(name, email, selectedEvent);
    });
}

// Exercise 12
function submitRegistration(user) {
    setTimeout(() => {
        fetch("https://jsonplaceholder.typicode.com/posts", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(user)
        })
        .then(res => res.json())
        .then(() => console.log("Success"))
        .catch(() => console.log("Failed"));
    }, 2000);
}

// Exercise 13
console.log("Form Submission Started");

// Exercise 14 (jQuery)
/*
$('#registerBtn').click(function () {
    alert('Registered');
});

$('.card').fadeIn();
$('.card').fadeOut();

Benefit of React/Vue:
Reusable components and easier state management.
*/