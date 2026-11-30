// Pede confirmacao antes de excluir (usado nos formularios de exclusao).
function confirmar(mensagem) {
    return window.confirm(mensagem);
}

// Some com as mensagens de sucesso depois de alguns segundos.
document.addEventListener("DOMContentLoaded", function () {
    document.querySelectorAll(".alerta.sucesso").forEach(function (el) {
        setTimeout(function () { el.style.display = "none"; }, 4000);
    });
});
