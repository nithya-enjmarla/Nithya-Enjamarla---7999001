console.log("Welcome to Community Portal");

window.onload = function () {
    loadPreference();
};

const events = [
{
name:"Music Night",
category:"Music",
image:"https://images.unsplash.com/photo-1493225457124-a3eb161ffa5f?auto=format&fit=crop&w=600&q=80"
},
{
name:"Sports Tournament",
category:"Sports",
image:"https://images.unsplash.com/photo-1517649763962-0c623066013b?auto=format&fit=crop&w=600&q=80"
},
{
name:"Workshop",
category:"Workshop",
image:"https://images.unsplash.com/photo-1516321318423-f06f85e504b3?auto=format&fit=crop&w=600&q=80"
}
];

function displayEvents(list = events){

const container = document.getElementById("events");
container.innerHTML = "";

list.forEach(event => {

const card = document.createElement("div");
card.className = "card";

card.innerHTML = `
<img src="${event.image}">
<h3>${event.name}</h3>
<p>${event.category}</p>
`;

container.appendChild(card);

});
}

displayEvents();

document.getElementById("category")
.addEventListener("change", function(){

let value = this.value;

if(value === "All"){
displayEvents();
}
else{
displayEvents(
events.filter(e => e.category === value)
);
}

});

function validatePhone(){

let phone = document.getElementById("phone").value;

if(phone.length !== 10){
alert("Enter valid 10 digit phone number");
}

}

function showFee(){

let event =
document.getElementById("eventType").value;

let fee = "";

if(event === "Music")
fee = "₹100";
else if(event === "Sports")
fee = "₹200";
else
fee = "₹150";

document.getElementById("fee").innerHTML =
"Event Fee : " + fee;
}

function countChars(){

let text =
document.getElementById("feedback").value;

document.getElementById("charCount").innerHTML =
"Characters : " + text.length;
}

function savePreference(){

let selected =
document.getElementById("eventType").value;

localStorage.setItem(
"preferredEvent",
selected
);

}

function loadPreference(){

let saved =
localStorage.getItem("preferredEvent");

if(saved){

document.getElementById("eventType").value =
saved;

showFee();

}

}

document.getElementById("regForm")
.addEventListener("submit", function(e){

e.preventDefault();

document.getElementById("outputMsg")
.innerHTML =
"Registration Successful!";

});

function findLocation(){

if(navigator.geolocation){

navigator.geolocation.getCurrentPosition(

function(position){

document.getElementById("location")
.innerHTML =
"Latitude : " +
position.coords.latitude +
"<br>Longitude : " +
position.coords.longitude;

},

function(){
alert("Location Permission Denied");
}

);

}

}