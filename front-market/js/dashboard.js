document.getElementById("logoutBtn").addEventListener("click", () => {
  if (confirm("Deseja realmente sair da sua sessão?")) {
    localStorage.removeItem("token");
    window.location.href = "index.html";
  }
});

document.getElementById("btnExternal").onclick = () => {
    window.location.href = "externa.html";
}