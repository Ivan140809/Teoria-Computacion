import re

TOKEN_RE = re.compile(r'\d+\.\d+|\d+|[+\-*/()]|\s+')

def tokenize(expr):
    tokens = []
    pos = 0
    for m in TOKEN_RE.finditer(expr):
        if m.start() != pos:
            return None
        if not m.group().isspace():
            tokens.append(m.group())
        pos = m.end()
    if pos != len(expr) or not tokens:
        return None
    return tokens

def categoria(tok):
    if tok in '+-*/':
        return 'OP'
    if tok == '(':
        return 'LP'
    if tok == ')':
        return 'RP'
    return 'NUM'

PERMITIDO = {
    None: {'NUM', 'LP'},
    'NUM': {'OP', 'RP'},
    'OP': {'NUM', 'LP'},
    'LP': {'NUM', 'LP'},
    'RP': {'OP', 'RP'},
}
FINAL_VALIDO = {'NUM', 'RP'}

def es_expresion_valida(expr):
    tokens = tokenize(expr)
    if tokens is None:
        return False

    pila = []
    anterior = None
    for tok in tokens:
        cat = categoria(tok)
        if cat not in PERMITIDO[anterior]:
            return False
        if cat == 'LP':
            pila.append(tok)
        elif cat == 'RP':
            if not pila:
                return False
            pila.pop()
        anterior = cat

    return not pila and anterior in FINAL_VALIDO

expresion = input("Ingrese la expresion: ")

if es_expresion_valida(expresion):
    print("Verdadero")
else:
    print("Falso")