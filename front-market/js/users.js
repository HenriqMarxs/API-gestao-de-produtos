async function loadUsers() {
const tbody = document.querySelector("#userTable tbody");
const list = await apiGet("/user");


tbody.innerHTML = "";


list.forEach(u => {
tbody.innerHTML += `
<tr>
<td>${u.id}</td>
<td>${u.name}</td>
<td>${u.email}</td>
</tr>`;
});
}


loadUsers();