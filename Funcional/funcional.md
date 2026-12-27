# Scheme
(+ 2 4)
6

((lambda(x) (+ x 1)) 5)
(+ 5 1 )
6

#Calculo lambda

Una abstraccion de un lenguaje de programacion funcional puro

## componentes

- Variables (datos del programa)
  x,y,z

- Funciones
  λx, x    equivalente en Scheme --> (lambda (x) x)
  λx: Encabezado de la funcion
  x es el parametro
  Solo aceptan un parametro

  "Aplicacion o Invocacion" o ejecucion de una funcuon
    (λx,x) y equivalente en Scheme --> ((lambda (x) x) y)

## como ejecutar funciones 
Reemplazar el cuerpo de la funcion todas las ocurrencias del parametro formal (el que esta declarado en la funcion ) por el parametro real (el que se le pasa como parametro).

(λx,x) y
y 
(λx.x z ) y
y z 
(λx.a x c x y d e ) z
a z c z y d e 

##Variables confinadas vs libres

(λx.x y z)
    - x es confinada
    - y es libre
    - z es libre
  
(λx.λy.x y z )
    - x es confinada
    - y es confinada
    - z es libre
  
(λx.λy.x y z) w 
λy.w y z

(λx.λy.x y z) w a

((λx.λy.x y z) w) a
(λy.w y z) a
w a z 

(λx.λy.λz a x y b z) x z  ----> renombrar
(λx.λy.λz a x y b z) c d 

(λx.λy.λz a x y b z) c d 
----------------------          -------Redex (Expresion reducible) * No confundir con regex*
(λy.λz a c y b z) d
λz a c d b z


# Ejemplos

(λx.x) x
x

(λx.x) (λy.y)
(λy.y)

(λx.x) (λy.y)  (λy.y)
-------------
        -------------
(λz.z)

(λx.x x) y
y y 

(λx.x x) (λy.y y)
(λx.y y) (λy.y y)
(λx.y y) (λy.y y)
(λx.y y) (λy.y y)
(λx.y y) (λy.y y)
(λx.y y) (λy.y y)


(λx.x x) (λy.y y)
(λy.y y) (λy.y y) (λy.y y)
(λy.y y) (λy.y y) (λy.y y) (λy.y y)
(λy.y y) (λy.y y) (λy.y y)(λy.y y)

#Estrategias de reduccion
Indican el orden el cual se reducen los Redex cuando hay mas de uno

# Reduccion beta total
Hagalo como se le de la puta gana

# Reduccion de Orden normal
Comenzamos por el Redex mas de la izquierda y mas afuera

(λx.r x) ((λ.w) o) y λf.(λz.z) l
------------------
         ---------  
                     ------------
    
r ((λ.w) o) t λf.(λz.z) l
   -------
              -----------
r o t λf.(λz.z) l
      -----------
r o t λf.l



#Reduccion de llamado por nombre
Casi igual a orden Normal excepto no se permite reducir dentro de funciones

(λx.r x) ((λ.w) o) t λf.(λz.z) l
------------------
         ---------  
                     
    
r ((λ.w) o) t λf.(λz.z) l
   -------
              
r o t λf.(λz.z) l

# Reduccion de llamado por valor
Casi igual a llamado por nombre pero: 
   - debe haber un redex global
   - ese redex solo puede ser reducido despues de que todos sus argumentos hayan sido reducidos previamente 
  
  (λx.r x) ((λ.w) o) t λf.(λz.z) l
------------------
         ---------  
                     
    (λx.r x) O t λf.(λz.z) l
    r o t λf.(λz.z) l

# Argumentos multiples?
(λ(x,y).a y x b ) c d
a d c b
(λ(x,y).a y x b ) c d
λy.a y c b d
a d c b

# numerales de church
0= λs.λz.z
1 = λs.λz.s z
2 = λs.λz.s (s z)
plus = λm.n.λs.λz m s (n s z) (λs.λz.z) (λs.λz.z)