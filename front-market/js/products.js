async function loadProducts() {
const tbody = document.querySelector("#prodTable tbody");
const list = await apiGet("/products");


tbody.innerHTML = "";


list.forEach(p => {
tbody.innerHTML += `
<tr>
<td>${p.codebar}</td>
<td>${p.description}</td>
<td>${p.validate}</td>
<td>${p.price}</td>
<td>${p.lote}</td>
</tr>`;
});
}


loadProducts();