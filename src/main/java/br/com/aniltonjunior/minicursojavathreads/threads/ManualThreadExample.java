package br.com.aniltonjunior.minicursojavathreads.threads;

import org.springframework.stereotype.Service;

@Service
public class ManualThreadExample {
  public static class ManualThread extends Thread {
    @Override
    public void run() {
      System.out.println("Iniciando thread manual em " + Thread.currentThread());
      try {
        Thread.sleep(1000);
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
      }
      System.out.println("Finalizando thread manual em " + Thread.currentThread());
    }
  }

  /**
   * Evite criar threads manualmente utilizando 'new Thread(...)'.
   *     Motivos:
   *     - Falta de gerenciamento centralizado
   *     - Crescimento descontrolado de threads
   *     - Dificuldade de monitoramento e observabilidade
   *     - Maior risco de consumo excessivo de CPU e memória
   *     - Ausência de controle de fila, backpressure e rejeição
   *     - Dificulta troubleshooting em produção

   *     Prefira:
   *     - ExecutorService
   *     - ThreadPoolExecutor
   *     - CompletableFuture
   *     - Virtual Threads (Java 21+)
   *     - TaskExecutor do Spring

   *     Threads devem ser tratadas como recursos gerenciados da infraestrutura,
   *     e não criadas livremente pela aplicação.
   */
  public void execute() {
    ManualThread thread = new ManualThread();
    thread.start();
  }
}
