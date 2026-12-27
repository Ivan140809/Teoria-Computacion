import re
import sys

es_valido = lambda c: bool(re.fullmatch(r'[A-Za-z]+@[A-Za-z]+(\.[A-Za-z]+)+', c))


def leer_entrada(ruta: str) -> list:
    entrada = []
    with open(ruta, "r", encoding="utf-8") as f:
        for linea in f:
            linea = linea.strip()
            if linea:
                entrada.append(linea)
    return entrada


def procesar_archivo(ruta: str) -> list:
    resultados = []
    for cadena in leer_entrada(ruta):
        resultados.append((cadena, es_valido(cadena)))
    return resultados


def main():
    if len(sys.argv) > 1:
        ruta = sys.argv[1]
    else:
        ruta = "correos.txt"

    try:
        resultados = procesar_archivo(ruta)
    except FileNotFoundError:
        sys.exit(1)

    for cadena, valido in resultados:
        estado = "valido" if valido else "no valido"
        print(f"Correo: {cadena} es {estado}")


if __name__ == "__main__":
    main()
