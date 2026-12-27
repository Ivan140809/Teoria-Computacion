# Programa 1 Verificador de correo tradicional

def verificarCorreo(cadenaactual):
        if(cadenaactual.count("@") != 1 ):
            print("Correo numero " + cadenaactual + " no valido")
            return False
        partes = cadenaactual.split("@")

        nombre = partes[0]
        dominio = partes[1]
        
        if not nombre.isalpha():
            print("Correo numero " + cadenaactual + " no valido")
            return False

        if not "." in dominio:
            print("Correo numero " + cadenaactual + " no valido")
            return False

        for c in dominio:
            if not (c.isalpha() or c == "."):
                    print("Correo numero " + cadenaactual + " no valido")
                    return False
            
        if dominio.endswith(".") or dominio.startswith("."):
            print("Correo numero " + cadenaactual + " no valido")
            return False

        for j in range (len(dominio) - 1):
            if dominio[j] == "." and dominio[j+1] == ".":
                print("Correo numero " + cadenaactual + " no valido")
                return False

        return True

#Segunda parte
def VerificarCorreoRestricciones(cadenaactual):
        if(cadenaactual.count("@") != 1):
            print("Correo numero " + cadenaactual + " no valido")
            return False

        partes = cadenaactual.split("@")   
        nombre = partes[0]
        dominio = partes[1]
        if len(nombre) == 0:
            return False
        
        if not (nombre[0].isalpha()):
                return False

        for o in nombre:
            if not (o == "_" or o== "." or o.isalnum()):
                return False

        if not "." in dominio:
                return False

        for c in dominio:
                if not (c.isalnum() or c == "."):
                    return False

        if(dominio.endswith(".") or dominio.startswith(".")):
                return False

        for j in range(len(dominio) - 1 ):
                if (dominio[j] == "." and dominio[j+1] == "."):
                    return False

        return True


     

def leer_entrada(ruta):
    entrada = []
    with open(ruta, "r", encoding="utf-8")as o:
            for linea in o:
                linea = linea.strip()
                if(linea):
                    entrada.append(linea)
    return entrada

def main():
    entrada = leer_entrada("entrada.txt")

    for cadenaactual in entrada:
         valido = VerificarCorreoRestricciones(cadenaactual)
         if valido:
              print("Correo: " + cadenaactual + " es valido")
         else:
              print("Correo: " + cadenaactual + " no es valido")

if __name__ == "__main__":
    main()

            

