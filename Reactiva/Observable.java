package Reactiva;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Observable<T> {

    private final Consumer<Consumer<? super T>> fuente;

    private Observable(Consumer<Consumer<? super T>> fuente) {
        this.fuente = fuente;
    }

    @SafeVarargs
    public static <T> Observable<T> just(T... elementos) {
        return fromIterable(Arrays.asList(elementos));
    }

    public static <T> Observable<T> fromIterable(Iterable<? extends T> elementos) {
        return new Observable<>(observador -> elementos.forEach(observador));
    }

    public <R> Observable<R> map(Function<? super T, ? extends R> f) {
        return new Observable<>(observador -> fuente.accept(x -> observador.accept(f.apply(x))));
    }

    public Observable<T> filter(Predicate<? super T> condicion) {
        return new Observable<>(observador -> fuente.accept(x -> {
            if (condicion.test(x)) {
                observador.accept(x);
            }
        }));
    }

    public <R> Observable<R> flatMap(Function<? super T, Observable<R>> f) {
        return new Observable<>(observador -> fuente.accept(x -> f.apply(x).fuente.accept(observador)));
    }

    public <R> Observable<R> reduce(R inicial, BiFunction<R, ? super T, R> f) {
        return new Observable<>(observador -> {
            List<R> acumulado = new ArrayList<>();
            acumulado.add(inicial);
            fuente.accept(x -> acumulado.set(0, f.apply(acumulado.get(0), x)));
            observador.accept(acumulado.get(0));
        });
    }

    public void subscribe(Consumer<? super T> onNext) {
        fuente.accept(onNext);
    }

    public void subscribe(Consumer<? super T> onNext, Consumer<Throwable> onError, Runnable onComplete) {
        try {
            fuente.accept(onNext);
        } catch (RuntimeException e) {
            onError.accept(e);
            return;
        }
        onComplete.run();
    }

    record Profesor(String nombre, int edad) {}

    record Escuela(String nombre, List<Profesor> profesores) {}

    public static void main(String[] args) {
        Observable<Escuela> escuelas = Observable.just(
                new Escuela("Computación", List.of(new Profesor("Ana", 45), new Profesor("Luis", 38))),
                new Escuela("Ingeniería", List.of(new Profesor("Marta", 52))));

        Observable<Profesor> profesores = escuelas.flatMap(e -> Observable.fromIterable(e.profesores()));

        System.out.println("Profesores mayores de 40, en mayúsculas:");
        profesores
                .filter(p -> p.edad() > 40)
                .map(p -> p.nombre().toUpperCase())
                .subscribe(System.out::println);

        System.out.println("Suma de edades:");
        profesores
                .map(Profesor::edad)
                .reduce(0, Integer::sum)
                .subscribe(System.out::println);

        System.out.println("Flujo que falla a la mitad:");
        Observable.just(5, 0, 2)
                .map(n -> 10 / n)
                .subscribe(
                        System.out::println,
                        e -> System.out.println("Error: " + e.getMessage()),
                        () -> System.out.println("Completado"));
    }
}
