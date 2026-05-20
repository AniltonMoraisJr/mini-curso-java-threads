package br.com.aniltonjunior.minicursojavathreads.controller;

import br.com.aniltonjunior.minicursojavathreads.model.BenchmarkResultDTO;
import br.com.aniltonjunior.minicursojavathreads.service.HandleReadFile;
import br.com.aniltonjunior.minicursojavathreads.threads.FixedThreadExample;
import br.com.aniltonjunior.minicursojavathreads.threads.ManualThreadExample;
import br.com.aniltonjunior.minicursojavathreads.threads.ScheduledThreadExample;
import br.com.aniltonjunior.minicursojavathreads.threads.VirtualThreadsExample;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController( "/threads")
public class ThreadController {

  private final ManualThreadExample manualThreadExample;
  private final FixedThreadExample fixedThreadExample;
  private final ScheduledThreadExample scheduledThreadExample;
  private final VirtualThreadsExample virtualThreadsExample;

  public ThreadController(ManualThreadExample manualThreadExample, FixedThreadExample fixedThreadExample,
      ScheduledThreadExample scheduledThreadExample, VirtualThreadsExample virtualThreadsExample) {
    this.manualThreadExample = manualThreadExample;
    this.fixedThreadExample = fixedThreadExample;
    this.scheduledThreadExample = scheduledThreadExample;
    this.virtualThreadsExample = virtualThreadsExample;
  }

  @PostMapping("/manual")
  public void executeManualThread() {
    this.manualThreadExample.execute();
  }

  @PostMapping("/fixed")
  public void executeFixedThread() {
    this.fixedThreadExample.execute();
  }

  @PostMapping("/schedule")
  public void executeScheduledThread() throws InterruptedException {
    this.scheduledThreadExample.execute();
  }

  @PostMapping("/virtual")
  public void executeVirtualThread() throws InterruptedException {
    this.virtualThreadsExample.execute();
  }
}
