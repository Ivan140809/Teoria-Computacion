# Teoría de la Computación

![Python](https://img.shields.io/badge/Python-3-3776AB?style=for-the-badge&logo=python&logoColor=white)
![Java](https://img.shields.io/badge/Java-16%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![JavaScript](https://img.shields.io/badge/JavaScript-Funcional-F7DF1E?style=for-the-badge&logo=javascript&logoColor=black)
![TypeScript](https://img.shields.io/badge/TypeScript-Eventos-3178C6?style=for-the-badge&logo=typescript&logoColor=white)
![RxJava](https://img.shields.io/badge/RxJava-3.1.9-B7178C?style=for-the-badge&logo=reactivex&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Pre--T3-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)
![Pure Data](https://img.shields.io/badge/Pure%20Data-Visual-5C2D91?style=for-the-badge)
![Teoría](https://img.shields.io/badge/Teor%C3%ADa-AFD%20%2B%20Pila%20%2B%20Regex%20%2B%20Lambda-244C5A?style=for-the-badge)
![Estado](https://img.shields.io/badge/Estado-Finalizado-brightgreen?style=for-the-badge)

Ejercicios del curso, desde autómatas y expresiones regulares hasta programación funcional, reactiva y orientada a eventos.

| # | Tema | Carpeta | Lenguaje |
|---|------|---------|----------|
| 1 | [Validación de cadenas a mano](#1-validación-de-cadenas-a-mano) | `TallerMotivacion/` | Python |
| 2 | [Expresiones regulares](#2-expresiones-regulares) | `Regex/`, `PreparacionT1/` | Python |
| 3 | [Autómata finito determinista y no determinista](#3-autómata-finito-determinista-afd) | `automatas/` | Python |
| 4 | [Autómata de pila](#4-autómata-de-pila) | `automatas/APD.py` | Python |
| 5 | [Cálculo lambda](#5-cálculo-lambda) | `Funcional/` | Apuntes |
| 6 | [Programación funcional](#6-programación-funcional) | `PrograFuncional/`, `Pre-T2/js/` | JavaScript |
| 7 | [Programación orientada a eventos](#7-programación-orientada-a-eventos) | `Eventos/` | TypeScript |
| 8 | [Programación reactiva](#8-programación-reactiva) | `Reactiva/`, `Pre-T3/` | Java |
| 9 | [Programación visual](#9-programación-visual) | `pd/`, `Pre-T2/pd/` | Pure Data |

## Requisitos

- Python 3
- Un navegador, para los ejercicios de JavaScript y TypeScript
- Node.js y npm, solo para recompilar `Eventos/`
- Java 16 o superior para `Reactiva/`
- Maven para `Pre-T3/`
- Pure Data para `pd/` y `Pre-T2/pd/`

Todos los comandos parten de la raíz del repositorio.

## 1. Validación de cadenas a mano

**Problema:** decidir si un correo es válido usando solo operaciones de cadenas, sin expresiones regulares.

`verificador.py` tiene dos versiones: una estricta, que solo admite letras, y otra que también acepta dígitos, y puntos y guiones bajos en el nombre. El programa usa la segunda.

```bash
cd TallerMotivacion
python3 verificador.py
```

`conceptos.py` son apuntes sobre archivos y cadenas en Python; no está pensado para ejecutarse.

## 2. Expresiones regulares

### Correos

**Problema:** reconocer correos formados solo por letras, con al menos un punto en el dominio.

```text
[A-Za-z]+@[A-Za-z]+(\.[A-Za-z]+)+
```

```bash
cd Regex
python3 regex.py correos.txt
```

| Cadena | Resultado |
|--------|-----------|
| `maria@dominio.com` | válido |
| `a1b@dom.com` | no válido |
| `maria@dom..com` | no válido |

### Sumas y restas

**Problema:** leer expresiones de un archivo, extraer los operandos con una expresión regular y calcular el resultado.

```bash
cd PreparacionT1
python3 SumaAritmetica.py
```

```text
1.6 + 44.32 = 45.92
27 - 0.2 = 26.8
5 - 12 = -7.0
Error al evaluar '3.5 * 2': Expresion no válida
```

## 3. Autómata finito determinista (AFD)

**Problema:** reconocer correos con un AFD, definido como la 5-tupla M = (Q, Σ, δ, q0, F).

Cada carácter se clasifica primero en un símbolo del alfabeto Σ = {L, D, @, ., _}, donde L es letra y D es dígito.

```mermaid
stateDiagram-v2
    direction LR
    [*] --> q0
    q0 --> q1: L
    q1 --> q1: L, D, punto, _
    q1 --> q2: @
    q2 --> q3: L, D
    q3 --> q3: L, D
    q3 --> q4: punto
    q4 --> q5: L, D
    q5 --> q5: L, D
    q5 --> q4: punto
    q5 --> [*]
```

El único estado de aceptación es q5. Si una transición no está definida, la palabra se rechaza.

```bash
cd automatas
python3 Automata.py palabras.txt
```

```text
'jdfkla@fadfa': rechazada
'juan.perez@algo.com': aceptada
'@dominio.com': rechazada
```

La clase `AFD` es genérica: sirve para otros autómatas si se cambia la 5-tupla.

## 4. Autómata de pila

**Problema:** decidir si una expresión aritmética está bien formada, incluidos los paréntesis.

Un AFD no puede comprobar paréntesis balanceados con anidamiento arbitrario, porque su memoria es finita. Aquí una pila guarda cada `(` y lo retira al encontrar su `)`. Una tabla controla además qué puede ir después de cada token.

```bash
cd automatas
python3 APD.py
```

| Expresión | Resultado |
|-----------|-----------|
| `3+4*(2-1)` | Verdadero |
| `(3+4` | Falso |
| `3+*4` | Falso |

## 5. Cálculo lambda

[`Funcional/funcional.md`](Funcional/funcional.md) reúne apuntes sobre variables, funciones, aplicación y renombrado de variables, con ejemplos de reducción:

```text
(λx.λy.x y z) w a
(λy.w y z) a
w a z
```

## 6. Programación funcional

Consultas sobre colecciones con `map`, `filter`, `flatMap`, `reduce` y `some`, sin modificar variables.

**`PrograFuncional/código/`**, con datos de usuarios y publicaciones:

- Títulos de todas las publicaciones y de las del usuario 1.
- Promedio de las latitudes de los usuarios.
- Si hay algún usuario a una distancia menor que 30 de un punto dado.

**`Pre-T2/js/`**, con datos de universidades:

- Profesores de una universidad mayores de cierta edad.
- Promedio de edad de los profesores de una facultad.
- Si una facultad tiene algún profesor con un cargo dado.

Para ver los resultados, abre el `index.html` de cada carpeta y mira la consola del navegador.

## 7. Programación orientada a eventos

**Problema:** un formulario de viaje que reacciona a lo que marca el usuario.

- Muestra u oculta secciones según las casillas marcadas.
- Recalcula el descuento con cada cambio.
- Al enviar, valida los campos visibles de esas secciones y exige la tarjeta de viajero si se marcó la de familia.

| Selección | Descuento | Puntos |
|-----------|-----------|--------|
| Bebé y tarjeta familia | 18 % | x2 |
| Bebé y tarjeta viajero | 15 % | x1 |
| Solo bebé | 10 % | x0 |
| Tarjeta viajero, sin bebé | 10 % | x1 |

Si se cumplen varias filas, se aplica la primera.

Abre `Eventos/index.html` en el navegador. Para recompilar después de cambiar `src/main.ts`:

```bash
cd Eventos
npm install
npx tsc
```

## 8. Programación reactiva

### Un Observable desde cero

**Problema:** implementar un `Observable` síncrono, sin librerías, con `just`, `fromIterable`, `map`, `filter`, `flatMap`, `reduce` y `subscribe`.

```java
profesores
        .filter(p -> p.edad() > 40)
        .map(p -> p.nombre().toUpperCase())
        .subscribe(System.out::println);
```

```bash
java Reactiva/Observable.java
```

### Consultas con RxJava

**Problema:** resolver consultas sobre un flujo de universidades leído de un JSON, sin modificar variables.

1. Nombres de los profesores mayores de 40.
2. Nombres de todas las escuelas.
3. Suma de las edades de todos los profesores.
4. Nombres de todos los profesores en mayúsculas.

```bash
cd Pre-T3
mvn compile exec:java -Dexec.mainClass=tc.Main
```

## 9. Programación visual

**Problema:** al pulsar `inicio`, encender tres luces en secuencia cíclica: A → B → C → A…

El mismo patch está en `pd/` y en `Pre-T2/pd/`:

- `metro 500` emite un pulso cada 500 ms.
- `f` y `+ 1` forman un contador.
- `mod 3` reduce la cuenta a 0, 1 o 2.
- `select 0 1 2` activa la luz que corresponde.

```bash
pd pd/programa.pd
```
