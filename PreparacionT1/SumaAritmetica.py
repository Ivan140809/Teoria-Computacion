import re
import sys

Expresion = r"(\d+(\.\d+)?)"

patron = re.compile(r"\s*" + Expresion +  r"\s*([+-])\s*" + Expresion + r"\s*")

def evaluar_expresion(expresion):
    m = patron.fullmatch(expresion)
    if m is None:
        raise ValueError("Expresion no válida")
    a, op, b = float(m.group(1)), m.group(3), float(m.group(4))
    return a + b if op == "+" else a - b

def leerexpresiontexto ():
    with open("expresiones.txt", "r") as archivo:
        return [linea.strip() for linea in archivo]


def main():
    ruta = sys.argv[1] if len(sys.argv) > 1 else "expresiones.txt"
    expresiones = leerexpresiontexto()
    for expresion in expresiones:
        try:
            resultado = evaluar_expresion(expresion)
            print(f"{expresion} = {resultado}")
        except ValueError as e:
            print(f"Error al evaluar '{expresion}': {e}")

if __name__ == "__main__":
    main()

