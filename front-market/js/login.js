async function login() {
const email = document.getElementById("email").value;
const password = document.getElementById("password").value;


try {
const user = await apiPost("/user/login", { email, password });


if (user && user.email) {
localStorage.setItem("user", JSON.stringify(user));
location.href = "dashboard.html";
} else {
document.getElementById("errorMsg").textContent = "Credenciais inválidas";
}
} catch (e) {
document.getElementById("errorMsg").textContent = "Erro ao conectar";
}
}