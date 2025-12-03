const API_URL = "http://localhost:8080";


async function apiGet(path) {
const res = await fetch(API_URL + path);
return res.json();
}


async function apiPost(path, data) {
const res = await fetch(API_URL + path, {
method: "POST",
headers: { "Content-Type": "application/json" },
body: JSON.stringify(data)
});
return res.json();
}