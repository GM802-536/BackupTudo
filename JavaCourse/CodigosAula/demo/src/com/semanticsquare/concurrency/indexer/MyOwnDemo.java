package com.semanticsquare.concurrency.indexer;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class MyOwnDemo {

    public static class Downloader<T extends String> implements Callable<T>{
        private T url;
        private int timeout;

        public Downloader(T url, int timeout) {
            this.url = url;
            this.timeout = timeout;
        }

        @Override
        public T call() throws Exception {
            System.out.println("Downloading " + url + "...");
            TimeUnit.SECONDS.sleep(timeout);
            return (T)(url +" baixado com sucesso");
        }
    }

    public static void main(String[] args)  {
        ExecutorService executor = Executors.newFixedThreadPool(10);

        List<Downloader<String>> tasks = new ArrayList<>();
        tasks.add(new Downloader<String>("google", 2));
        tasks.add(new Downloader<String>("facebook", 4));
        tasks.add(new Downloader<String>("insta", 6));

        try {
            List<Future<String>> results = executor.invokeAll(tasks, 5, TimeUnit.SECONDS);


            for (Future<String> f : results) {
                try {
                    String result = f.get(2, TimeUnit.SECONDS);
                    System.out.println("Resultado: " + result);
                } catch (CancellationException e) {
                    System.out.println("⚠️ Timeout ao esperar resultado de uma das tarefas.");
                } catch (TimeoutException e) {
                    System.out.println("❌ Tarefa cancelada (não terminou no tempo limite).");
                } catch (ExecutionException e) {
                    throw new RuntimeException(e);
                }

            }
        } catch (InterruptedException e) {
            System.out.println("Execução interrompida: " + e.getMessage());
        } finally {
            executor.shutdown();
        }
    }

}
