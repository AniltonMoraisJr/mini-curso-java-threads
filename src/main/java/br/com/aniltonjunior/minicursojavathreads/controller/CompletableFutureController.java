package br.com.aniltonjunior.minicursojavathreads.controller;

import br.com.aniltonjunior.minicursojavathreads.completableFuture.CompletableFutureExample1;
import br.com.aniltonjunior.minicursojavathreads.completableFuture.CompletableFutureExample2;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController( "/completable-future")
public class CompletableFutureController {

  private final CompletableFutureExample1 completableFutureExample1;
  private final CompletableFutureExample2 completableFutureExample2;


  public CompletableFutureController(CompletableFutureExample1 completableFutureExample1,
      CompletableFutureExample2 completableFutureExample2) {
    this.completableFutureExample1 = completableFutureExample1;
    this.completableFutureExample2 = completableFutureExample2;
  }

  @PostMapping("/example1")
  public void executeExample1() {
    completableFutureExample1.execute();
  }

  @PostMapping("/example2")
  public void executeExample2() {
    completableFutureExample2.execute();
  }
}
