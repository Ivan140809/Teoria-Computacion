"use strict";
const form = document.getElementById("formulario");
const chkBebe = document.getElementById("chkBebe");
const chkFamilia = document.getElementById("chkFamilia");
const chkViajero = document.getElementById("chkViajero");
const chkSumaPuntos = document.getElementById("chkSumaPuntos");
const subBebe = document.getElementById("subBebe");
const subFamilia = document.getElementById("subFamilia");
const subViajero = document.getElementById("subViajero");
const subSumaPuntos = document.getElementById("subSumaPuntos");
const spanDescuento = document.getElementById("descuento");
const listaErrores = document.getElementById("errores");
function calcularDescuento() {
    const bebe = chkBebe.checked;
    const familia = chkFamilia.checked;
    const viajero = chkViajero.checked;
    if (bebe && familia)
        return { porcentaje: 18, puntos: 2 };
    if (bebe && viajero)
        return { porcentaje: 15, puntos: 1 };
    if (bebe)
        return { porcentaje: 10, puntos: 0 };
    if (viajero)
        return { porcentaje: 10, puntos: 1 };
    return { porcentaje: 0, puntos: 0 };
}
function actualizar() {
    subBebe.hidden = !chkBebe.checked;
    subFamilia.hidden = !chkFamilia.checked;
    subViajero.hidden = !chkViajero.checked;
    subSumaPuntos.hidden = !chkSumaPuntos.checked;
    const { porcentaje, puntos } = calcularDescuento();
    spanDescuento.textContent = `${porcentaje}% (puntos x${puntos})`;
}
function validar() {
    const errores = [];
    if (chkFamilia.checked && !chkViajero.checked) {
        errores.push("Si tiene tarjeta de familia frecuente, también debe tener tarjeta de viajero frecuente.");
    }
    const campos = form.querySelectorAll("fieldset input[type=text]");
    campos.forEach((campo) => {
        const visible = campo.closest("[hidden]") === null;
        if (visible && campo.value.trim() === "") {
            const nombre = campo.labels?.[0]?.textContent?.trim();
            errores.push(`El campo "${nombre}" es obligatorio.`);
        }
    });
    return errores;
}
function mostrarResultado(errores) {
    listaErrores.innerHTML = "";
    if (errores.length === 0) {
        const li = document.createElement("li");
        li.textContent = "Formulario enviado correctamente.";
        li.style.color = "green";
        listaErrores.appendChild(li);
        return;
    }
    errores.forEach((error) => {
        const li = document.createElement("li");
        li.textContent = error;
        li.style.color = "red";
        listaErrores.appendChild(li);
    });
}
form.addEventListener("change", actualizar);
form.addEventListener("submit", (e) => {
    e.preventDefault();
    mostrarResultado(validar());
});
actualizar();
