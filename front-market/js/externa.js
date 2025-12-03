async function buscarExterno() {
    const codebar = document.getElementById("extCode").value;

    if (!codebar) {
        alert("Informe o código de barras");
        return;
    }

    try {
        const response = await fetch(`http://localhost:8080/products/external/${codebar}`);

        if (!response.ok) {
            alert("Produto não encontrado na API externa!");
            return;
        }

        const data = await response.json();

        document.getElementById("resultado").style.display = "block";
        document.getElementById("btnCadastrar").style.display = "inline-block";
        document.getElementById("resCode").innerText = data.codebar;
        document.getElementById("resDesc").innerText = data.description || "N/A";
        // salvar no localStorage para enviar para cadastro
        localStorage.setItem("externProduct", JSON.stringify(data));

    } catch (e) {
        alert("Erro ao consultar API externa");
    }
}

function irCadastrar() {
    window.location.href = "/product_add.html";
}
