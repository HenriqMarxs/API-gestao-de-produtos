async function addUser() {
const data = {
name: document.getElementById("name").value,
email: document.getElementById("email").value,
password: document.getElementById("password").value
};


await apiPost("/user", data);


document.getElementById("msg").textContent = "Usuário cadastrado!";
}