async function addProduct() {
const data = {
codebar: document.getElementById("codebar").value,
description: document.getElementById("description").value,
validate: document.getElementById("validate").value,
price: parseFloat(document.getElementById("price").value),
lote: document.getElementById("lote").value
};


const result = await apiPost("/products", data);


document.getElementById("msg").textContent = "Produto cadastrado!";
}

window.onload = () => {
    const stored = localStorage.getItem("externProduct");
    if (stored) {
        const p = JSON.parse(stored);

        document.getElementById("codebar").value = p.codebar || "";
        document.getElementById("description").value = p.description || "";
        document.getElementById("validate").value = p.validate || "";
        document.getElementById("lote").value = p.lote || "";
        // price fica vazio para o usuário preencher
    }
};