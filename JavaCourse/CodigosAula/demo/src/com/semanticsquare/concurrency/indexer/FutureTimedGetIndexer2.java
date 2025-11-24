package com.semanticsquare.concurrency.indexer;

import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.*;

/**
 * Uses only 4 threads. Improvises FutureIndexer
 *
 * Note: htmlPage is NOT declared volatile in Weblink due to the below
 *         memory visibility guarantee
 *
 * Memory Visibility: Actions in a thread prior to the submission of a
 *         Runnable or Callable task to an ExecutorService happen-before any
 *         actions taken by that task, which in turn happen-before the result
 *         is retrieved via Future.get().
 *
 * Benefit:
 *    Executor framework is used. So, we get thread management benefit!
 *    Better coordination of control flow between threads. Cleaner than wait-notify
 *    Thread blocking is no longer an issue
 *
 * Difference from FutureIndexer:
 *    Uses Future's timed get method and an extra catch clause is added for canceling the task
 *
 * @author Dheeru Mundluru
 *
 */

public class FutureTimedGetIndexer2 {
    private Deque<Weblink> queue = new ArrayDeque<>();

    // Executors
    ExecutorService downloadExecutor = Executors.newFixedThreadPool(2);
    ExecutorService indexerExecutor = Executors.newFixedThreadPool(2);

    private static final long TIME_FRAME = 2000000000L;

    private static class Weblink {
        private long id;
        private String title;
        private String url;
        private String host;

        private String htmlPage;

        public long getId() {
            return id;
        }
        public void setId(long id) {
            this.id = id;
        }
        public String getTitle() {
            return title;
        }
        public void setTitle(String title) {
            this.title = title;
        }
        public String getUrl() {
            return url;
        }
        public void setUrl(String url) {
            this.url = url;
        }
        public String getHost() {
            return host;
        }
        public void setHost(String host) {
            this.host = host;
        }
        public String getHtmlPage() {
            return htmlPage;
        }
        public void setHtmlPage(String htmlPage) {
            this.htmlPage = htmlPage;
        }
    }

    private static class Downloader<T extends Weblink> implements Callable<T> {
        private T weblink;
        public Downloader(T weblink) {
            this.weblink = weblink;
        }
        public T call() {
            try {
                String htmlPage = HttpConnect.download(weblink.getUrl());
                weblink.setHtmlPage(htmlPage);
            } catch (MalformedURLException e) {
                e.printStackTrace();
            } catch (URISyntaxException e) {
                e.printStackTrace();
            }
            return weblink;
        }
    }

    private static class Indexer implements Runnable {
        private Weblink weblink;
        private Future<Weblink> future;
        private long endTime;

        private Indexer(long endTime, Future<Weblink> future) {
            this.endTime = endTime;
            this.future = future;
        }
        public void run() {
            long timeLeft = endTime - System.nanoTime();
            try {
                this.weblink = future.get(timeLeft, TimeUnit.NANOSECONDS);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            } catch (TimeoutException e) {
                throw new RuntimeException(e);
            }
        }
        private void index(String text) {
            if (text != null) {
                System.out.println("\nIndexed: " + weblink.getId() + "\n");
            }
        }
    }

    public void go() {
        long endTime = System.nanoTime() + TIME_FRAME;
        List<Future<Weblink>> futures = new ArrayList<>();

        while (queue.size() > 0) {
            Weblink weblink = queue.remove();
            futures.add(downloadExecutor.submit(new Downloader<Weblink>(weblink)));
        }

        for (Future<Weblink> future : futures) {
            indexerExecutor.execute(new Indexer(endTime, future));
        }

        downloadExecutor.shutdown();
        indexerExecutor.shutdown();

        //downloadExecutor.submit(new Downloader<Weblink>(new FutureIndexer().createWeblink(2000, "Taming Tiger, Part 2", "http://www.javaworld.com/article/2072759/core-java/taming-tiger--part-2.html", "http://www.javaworld.com")));
    }
    public void add(Weblink link) {
        queue.add(link);
    }
    public Weblink createWeblink(long id, String title, String url, String host) {
        Weblink weblink = new Weblink();
        weblink.setId(id);
        weblink.setTitle(title);
        weblink.setUrl(url);
        weblink.setHost(host);
        return weblink;
    }

    public static void main(String[] args) {
        FutureTimedGetIndexer2 futureIndexer = new FutureTimedGetIndexer2();

        futureIndexer.add(futureIndexer.createWeblink(2000, "Nested Classes", "https://docs.oracle.com/javase/tutorial/java/javaOO/nested.html","httpz://docs.oracle.com"));
        futureIndexer.add(futureIndexer.createWeblink(2001,"Java SE Downloads", "https://www.oracle.com/technetwork/java/javase/downloads/index.html","http://www.oracle.com"));
        futureIndexer.add(futureIndexer.createWeblink(2002, "Interface vs Abstract Class", "https://mindprod.com/jgloss/interfacevsabstract.html", "http://mindprod.com"));
        futureIndexer.add(futureIndexer.createWeblink(2004, "Virtual Hosting and Tomcat", "https://tomcat.apache.org/tomcat-6.0-doc/virtual-hosting-howto.html", "http://tomcat.apache.org"));

        futureIndexer.go();
    }
}
