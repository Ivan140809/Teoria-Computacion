const form = document.getElementById("formulario") as HTMLFormElement;
const chkBebe = document.getElementById("chkBebe") as HTMLInputElement;
const chkFamilia = document.getElementById("chkFamilia") as HTMLInputElement;
const chkViajero = document.getElementById("chkViajero") as HTMLInputElement;
const chkSumaPuntos = document.getElementById("chkSumaPuntos") as HTMLInputElement;
const subBebe = document.getElementById("subBebe") as HTMLFieldSetElement;
const subFamilia = document.getElementById("subFamilia") as HTMLFieldSetElement;
const subViajero = document.getElementById("subViajero") as HTMLFieldSetElement;
const subSumaPuntos = document.getElementById("subSumaPuntos") as HTMLFieldSetElement;
const spanDescuento = document.getElementById("descuento") as HTMLSpanElement;
const listaErrores = document.getElementById("errores") as HTMLUListElement;

interface Descuento {
  porcentaje: number;
  puntos: number;
}

function calcularDescuento(): Descuento {
  const bebe = chkBebe.checked;
  const familia = chkFamilia.checked;
  const viajero = chkViajero.checked;
  if (bebe && familia) return { porcentaje:18,puntos:2 };
  if (bebe && viajero) return { porcentaje: 15, puntos: 1 };
  if (bebe) return { porcentaje: 10, puntos: 0 };
  if (viajero) return { porcentaje: 10, puntos: 1 };
  return { porcentaje: 0, puntos: 0 };
}

function actualizar(): void {
subBebe.hidden = !chkBebe.checked;
subFamilia.hidden = !chkFamilia.checked;
subViajero.hidden = !chkViajero.checked;
subSumaPuntos.hidden = !chkSumaPuntos.checked;
const { porcentaje, puntos } = calcularDescuento();
spanDescuento.textContent = `${porcentaje}% (puntos x${puntos})`;
}

function validar(): string[] {
  const errores: string[] = [];

  if (chkFamilia.checked && !chkViajero.checked) {
    errores.push("Si tiene tarjeta de familia frecuente, también debe tener tarjeta de viajero frecuente.");
  }
  const campos = form.querySelectorAll<HTMLInputElement>("fieldset input[type=text]");
  campos.forEach((campo) => {
    const visible = campo.closest("[hidden]") === null;
    if (visible && campo.value.trim() === "") {
      const nombre = campo.labels?.[0]?.textContent?.trim();
      errores.push(`El campo "${nombre}" es obligatorio.`);
    }
  });
  return errores;
}

function mostrarResultado(errores: string[]): void {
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