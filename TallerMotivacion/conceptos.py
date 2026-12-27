# Abertura de archivos

with open("ejemplo.txt", "r", encoding= "utf-8") as d: # Lectura de archivos
    lectura = d.read() #string con todo contenido

    lineas = d.readlines() # lista

    for linea in d: # itera linea por linea
        print(linea.strip()) # .strip() quita el salto de linea y espacios

with open ("salida.txt", "r+", encoding = "utf-8") as d: # lectura y escritura
   contenido = d.read()
   d.write(" extra")

#Escritura en archivos
with open("salida.txt", "w", encoding="utf-8") as d:
    d.write ("hola \n")
    d.write ("Como estas \n")

# Escribir varias lineas
lineas = ["q0 a q1\n", "q1 b q2\n", "q2 a q0\n"]
with open("transiciones.txt", "w", encoding="utf-8") as f:
    f.writelines(lineas) 

#Operaciones de strings necesarias
cadena = "hola@gmail.com"

cadena.find("") # Posicion determinada de un alfanumerico 
cadena.count("") #Conteo de un alfanumerico especifico en una cadena

#Division de cadenas para verificacion 

partes = cadena.split("") #Partir la cadena a partir de un caracter determinado
#luego se trata como una lista ej:
nombre = partes[0]
dominio = partes[1]

#verificacion si inicia o termina con determinado caracter

cadena.endswith("")
cadena.startswith("")

#comprobar vacio 
len(nombre) > 0
len (dominio) >0

# comprobar el tipo de caracteres

"ivan123".isalnum() #letras y numeros verificacion
"ivan".isalpha() # verificacion de solo letras
"123".isdigit() # verificacion de solo digitos

# Descartar lineas vacias y agregadas a una lista
entrada = []
with open("entrada.txt","r", encoding = "utf-8" ) as o:
    for linea in o:
        linea = linea.strip()
        if linea:
            entrada.append(linea)





