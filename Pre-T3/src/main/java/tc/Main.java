package tc;

import io.reactivex.rxjava3.core.Observable;
import tc.json.University;

public class Main {

    public static void main(String[] args) {
        // Todas las respuestas deben tener una estructura de este tipo:
        // Comenzar con `Datos.getObservable()`
        // Llamar a los métodos que requiera para resolver el problema
        // Terminar con `.subscribe(System.out::println);`
        // Como siempre, se prohibe modificar variables

        // Ejemplo:
        Datos.getObservable()
                .map(University::getUniversityName) // Observable que emite los nombres de todas las universidades
                .subscribe(System.out::println); // El `subscribe` es para imprimir por pantalla lo que emite el
                                                 // Observable
        // Recomendación: aprenda a usar el método `Observable.fromIterable()`

        // Ejercicio 1: Crear un observable que emita los nombres de todos los profesores mayores de 40
        Datos.getObservable()
                .flatMap(u -> Observable.fromIterable(u.getSchools()))
                .flatMap(s -> Observable.fromIterable(s.getProfessors()))
                .filter(p -> p.getAge() > 40)
                .map(p -> p.getName())
                .subscribe(System.out::println);

        // Ejercicio 2: Crear un observable que emita los nombres de todas las escuelas. No importa si se repiten.
        Datos.getObservable()
                .flatMap(u -> Observable.fromIterable(u.getSchools()))
                .map(s -> s.getSchoolName())
                .subscribe(System.out::println);

        // Ejercicio 3: Calcular la sumatoria de la edad de todos los profesores
        Datos.getObservable()
                .flatMap(u -> Observable.fromIterable(u.getSchools()))
                .flatMap(s -> Observable.fromIterable(s.getProfessors()))
                .map(p -> p.getAge())
                .reduce(0, Integer::sum)
                .subscribe(System.out::println);

        // Ejercicio 4: Crear un Observable que emita los nombres de todos los profesores en mayúsculas
        Datos.getObservable()
                .flatMap(u -> Observable.fromIterable(u.getSchools()))
                .flatMap(s -> Observable.fromIterable(s.getProfessors()))
                .map(p -> p.getName().toUpperCase())
                .subscribe(System.out::println);

    }
}
