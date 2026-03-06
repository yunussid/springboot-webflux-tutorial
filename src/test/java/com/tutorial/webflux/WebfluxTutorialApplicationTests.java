package com.tutorial.webflux;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@SpringBootTest
class WebfluxTutorialApplicationTests {

    @Test
    void contextLoads() {
    }

    // ============ MONO TESTS ============

    @Test
    void testMonoJust() {
        // Mono.just() - Creates a Mono that emits a single value
        Mono<String> mono = Mono.just("Hello WebFlux!");

        StepVerifier.create(mono)
                .expectNext("Hello WebFlux!")
                .verifyComplete();
    }

    @Test
    void testMonoEmpty() {
        // Mono.empty() - Creates an empty Mono
        Mono<String> mono = Mono.empty();

        StepVerifier.create(mono)
                .verifyComplete();
    }

    @Test
    void testMonoError() {
        // Mono.error() - Creates a Mono that emits an error
        Mono<String> mono = Mono.error(new RuntimeException("Error occurred"));

        StepVerifier.create(mono)
                .expectError(RuntimeException.class)
                .verify();
    }

    @Test
    void testMonoMap() {
        // map() - Transform the emitted value
        Mono<String> mono = Mono.just("hello")
                .map(String::toUpperCase);

        StepVerifier.create(mono)
                .expectNext("HELLO")
                .verifyComplete();
    }

    @Test
    void testMonoFlatMap() {
        // flatMap() - Transform and flatten (async operation)
        Mono<String> mono = Mono.just("hello")
                .flatMap(s -> Mono.just(s.toUpperCase()));

        StepVerifier.create(mono)
                .expectNext("HELLO")
                .verifyComplete();
    }

    // ============ FLUX TESTS ============

    @Test
    void testFluxJust() {
        // Flux.just() - Creates a Flux that emits multiple values
        Flux<String> flux = Flux.just("Spring", "WebFlux", "Reactive");

        StepVerifier.create(flux)
                .expectNext("Spring")
                .expectNext("WebFlux")
                .expectNext("Reactive")
                .verifyComplete();
    }

    @Test
    void testFluxFromIterable() {
        // Flux.fromIterable() - Creates a Flux from a collection
        Flux<Integer> flux = Flux.fromIterable(java.util.List.of(1, 2, 3, 4, 5));

        StepVerifier.create(flux)
                .expectNextCount(5)
                .verifyComplete();
    }

    @Test
    void testFluxRange() {
        // Flux.range() - Creates a Flux that emits a sequence of integers
        Flux<Integer> flux = Flux.range(1, 5);

        StepVerifier.create(flux)
                .expectNext(1, 2, 3, 4, 5)
                .verifyComplete();
    }

    @Test
    void testFluxFilter() {
        // filter() - Filter elements based on a predicate
        Flux<Integer> flux = Flux.range(1, 10)
                .filter(n -> n % 2 == 0);

        StepVerifier.create(flux)
                .expectNext(2, 4, 6, 8, 10)
                .verifyComplete();
    }

    @Test
    void testFluxMap() {
        // map() - Transform each element
        Flux<Integer> flux = Flux.just(1, 2, 3)
                .map(n -> n * 2);

        StepVerifier.create(flux)
                .expectNext(2, 4, 6)
                .verifyComplete();
    }

    @Test
    void testFluxFlatMap() {
        // flatMap() - Transform and flatten (for async operations)
        Flux<String> flux = Flux.just("hello", "world")
                .flatMap(s -> Flux.just(s.toUpperCase()));

        StepVerifier.create(flux)
                .expectNext("HELLO", "WORLD")
                .verifyComplete();
    }

    @Test
    void testFluxMerge() {
        // Flux.merge() - Merge multiple Flux streams
        Flux<String> flux1 = Flux.just("A", "B");
        Flux<String> flux2 = Flux.just("C", "D");

        Flux<String> merged = Flux.merge(flux1, flux2);

        StepVerifier.create(merged)
                .expectNextCount(4)
                .verifyComplete();
    }

    @Test
    void testFluxConcat() {
        // Flux.concat() - Concatenate Flux streams (preserves order)
        Flux<String> flux1 = Flux.just("A", "B");
        Flux<String> flux2 = Flux.just("C", "D");

        Flux<String> concatenated = Flux.concat(flux1, flux2);

        StepVerifier.create(concatenated)
                .expectNext("A", "B", "C", "D")
                .verifyComplete();
    }

    @Test
    void testFluxZip() {
        // Flux.zip() - Combine elements from multiple Flux
        Flux<String> names = Flux.just("John", "Jane");
        Flux<Integer> ages = Flux.just(25, 30);

        Flux<String> zipped = Flux.zip(names, ages, (name, age) -> name + " is " + age);

        StepVerifier.create(zipped)
                .expectNext("John is 25")
                .expectNext("Jane is 30")
                .verifyComplete();
    }

    @Test
    void testFluxTake() {
        // take() - Take first n elements
        Flux<Integer> flux = Flux.range(1, 10)
                .take(3);

        StepVerifier.create(flux)
                .expectNext(1, 2, 3)
                .verifyComplete();
    }

    @Test
    void testFluxSkip() {
        // skip() - Skip first n elements
        Flux<Integer> flux = Flux.range(1, 5)
                .skip(2);

        StepVerifier.create(flux)
                .expectNext(3, 4, 5)
                .verifyComplete();
    }

    // ============ ERROR HANDLING ============

    @Test
    void testOnErrorReturn() {
        // onErrorReturn() - Return a fallback value on error
        Flux<Integer> flux = Flux.just(1, 2, 3)
                .map(n -> {
                    if (n == 2) throw new RuntimeException("Error");
                    return n;
                })
                .onErrorReturn(-1);

        StepVerifier.create(flux)
                .expectNext(1)
                .expectNext(-1)
                .verifyComplete();
    }

    @Test
    void testOnErrorResume() {
        // onErrorResume() - Switch to another publisher on error
        Flux<Integer> flux = Flux.just(1, 2, 3)
                .map(n -> {
                    if (n == 2) throw new RuntimeException("Error");
                    return n;
                })
                .onErrorResume(e -> Flux.just(10, 20, 30));

        StepVerifier.create(flux)
                .expectNext(1)
                .expectNext(10, 20, 30)
                .verifyComplete();
    }
}
