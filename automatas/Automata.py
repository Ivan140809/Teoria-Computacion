import sys
from typing import Callable, Optional

class AFD:
    def __init__(self, Sigma: set, Q: set, q0: str, F: set, delta: Callable[[str, str], Optional[str]]):
        self.Sigma = Sigma
        self.Q = Q
        self.q0 = q0
        self.F = F

        if isinstance(delta, dict):
            self._delta_dict = dict(delta)
            self._delta_func = None
        elif callable(delta):
            self._delta_dict = None
            self._delta_func = delta
        else:
            raise TypeError("delta debe ser una funcion")

        self._validar()

    def _validar(self):
        if self.q0 not in self.Q:
            raise ValueError(f"El estado inicial {self.q0!r} no esta en Q")
        if not self.F.issubset(self.Q):
            faltan = self.F - self.Q
            raise ValueError(f"Estados de aceptación fuera de Q: {faltan}")

        if self._delta_dict is not None:
            for (q, a), q_next in self._delta_dict.items():
                if q not in self.Q:
                    raise ValueError(f"Estado {q!r} en delta no está en Q")
                if a not in self.Sigma:
                    raise ValueError(f"Simbolo {a!r} en delta no está en Sigma ")
                if q_next not in self.Q:
                    raise ValueError(f"Estado siguiente {q_next!r} en delta no está en Q ")

    def delta(self, estado, simbolo):
        if self._delta_dict is not None:
            return self._delta_dict.get((estado, simbolo))
        else:
            return self._delta_func(estado, simbolo)

    def delta_extension(self, palabra, estado_inicial=None):
        estado = self.q0 if estado_inicial is None else estado_inicial
        for simbolo in palabra:
            if simbolo not in self.Sigma:
                return None
            estado = self.delta(estado, simbolo)
            if estado is None:
                return None
        return estado

    def acepta(self, palabra):
        estado_final = self.delta_extension(palabra)
        return estado_final is not None and estado_final in self.F

    def traza(self, palabra):
        print(f"procesando la palabra {palabra!r} ")
        estado = self.q0
        print(f" inicio:{estado}")
        veredicto = estado in self.F
        for i, simbolo in enumerate(palabra, 1):
            if simbolo not in self.Sigma:
                return False
            nuevo = self.delta(estado, simbolo)
            if nuevo is None:
                return False
            print(f" paso {i}: delta({estado}, {simbolo!r}) = {nuevo}")
            estado = nuevo
            veredicto = estado in self.F
            print(f"  Estado final: {estado} {'acepta ' if veredicto else ' rechaza'}")
            print()
        return veredicto

    def procesar_archivo(self, ruta_archivo):
        resultados = []
        with open(ruta_archivo, "r", encoding="utf-8") as f:
            for numero_linea, linea in enumerate(f, 1):
                palabra = linea.strip()
                if not palabra:
                    continue
                aceptada = self.acepta(palabra)
                resultados.append((palabra, aceptada))
                estado_txt = "aceptada" if aceptada else "rechazada"
        return resultados


def clasificar(caracter: str) -> str:
    if caracter.isalpha():
        return "L"          
    if caracter.isdigit():
        return "D"          
    if caracter == "@":
        return "@"          
    if caracter == ".":
        return "."          
    if caracter == "_":
        return "_"          
    return caracter         

def clasificar_palabra(palabra: str) -> list:
    return [clasificar(c) for c in palabra]


if __name__ == "__main__":
    ruta_archivo = sys.argv[1]
    delta = {("q0", "L"): "q1", ("q1", "L"): "q1", ("q1", "D"): "q1", ("q1", "."): "q1", ("q1", "_"): "q1", ("q1", "@"): "q2", ("q2", "L"): "q3", ("q2", "D"): "q3",("q3", "L"): "q3", ("q3", "D"): "q3", ("q3", "."): "q4", ("q4", "L"): "q5", ("q4", "D"): "q5", ("q5", "L"): "q5", ("q5", "D"): "q5", ("q5", "."): "q4",}

    afd = AFD(Sigma={"L", "D", "@", ".", "_"}, Q={"q0", "q1", "q2", "q3", "q4", "q5"}, q0="q0", F={"q5"}, delta=delta,)

    try:
        with open(ruta_archivo, "r", encoding="utf-8") as f:
            palabras = [linea.strip() for linea in f if linea.strip()]
    except FileNotFoundError:
        print(f"No se encontró el archivo: {ruta_archivo}")
        sys.exit(1)

    for palabra in palabras:
        aceptada = afd.acepta(clasificar_palabra(palabra))
        print(f"{palabra!r}: {'aceptada' if aceptada else 'rechazada'}")
