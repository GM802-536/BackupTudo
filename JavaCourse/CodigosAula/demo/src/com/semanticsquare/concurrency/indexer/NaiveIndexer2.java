package com.semanticsquare.concurrency.indexer;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/**
 * For N web links, this approach creates 2 * N threads.
 *
 * Note: htmlPage is declared volatile in Weblink
 *
 * Limitation:
 *    CPU cycles are wasted in Indexer as it is waiting for page to be downloaded
 *
 * @author Dheeru Mundluru
 *
 */

public class NaiveIndexer2 {
    private Deque<Weblink> queue = new ArrayDeque<>();
    private List<Thread> downloaderThreadList = new ArrayList<>();
    private List<Thread> indexerThreadList = new ArrayList<>();

    private static class Weblink {
        private Long id;
        private String title;
        private String url;
        private String host;
        private volatile boolean stop;


        private String htmlPage;

        public Long getId() {
            return id;
        }
        public void setId(Long id) {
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
        public boolean isStop() {
            return stop;
        }
        public void setStop(boolean stop) {
            this.stop = stop;
        }
    }

    private static class DownloadThread implements Runnable {
        private Weblink weblink;
        private Lock lock = new ReentrantLock();
        private Condition condition = lock.newCondition();

        public DownloadThread(Weblink weblink, Lock lock, Condition pageCondition) {
            this.weblink = weblink;
            this.lock = lock;
            this.condition = pageCondition;
        }
        @Override
        public void run() {
            lock.lock();
            try{
                //synchronized (weblink) {
                    InputStream inputStream = HttpConnect.getInputStream(weblink.getUrl());
                    Thread bg = new Thread(new Runnable() {
                        @Override
                        public void run() {
                            try{
                                while(!weblink.isStop()) {
                                    TimeUnit.SECONDS.sleep(1);
                                }
                                System.out.println("Time out, closing input stream for: " + weblink.getId());
                                inputStream.close();
                            } catch (InterruptedException e) {
                                System.out.println("bg Interrupted");
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    bg.start();
                    String htmlPage;
                    try {
                        htmlPage = HttpConnect.download(inputStream);
                        weblink.setHtmlPage(htmlPage);
                        System.out.println(weblink.getId() + " Downloaded.");

                        bg.interrupt();

                        //weblink.notifyAll();
                        condition.signal();
                    } catch (IOException e) {
                        System.out.println(weblink.getId() + " could not be downloaded. Terminating as stream closed!!!");;
                    }
                //}
            }catch (MalformedURLException e) {
                throw new RuntimeException(e);
            } catch (URISyntaxException e) {
                throw new RuntimeException(e);
            } finally {
                lock.unlock();
            }
        }
    }

    private static class IndexerThread implements Runnable {
        private Weblink weblink;
        private Lock lock = new ReentrantLock();
        private Condition pageCondition = lock.newCondition();

        public IndexerThread(Weblink weblink, Lock lock, Condition pageCondition) {
            this.weblink = weblink;
            this.lock = lock;
            this.pageCondition = pageCondition;
        }
        @Override
        public void run() {
            try {
                //synchronized (weblink) {
                    lock.lockInterruptibly();
                    String htmlPage = weblink.getHtmlPage();
                    while (htmlPage == null) {
                        try {
                            System.out.println(weblink.getId() + " not yet downloaded");
                            //weblink.wait();
                            pageCondition.await();

                            System.out.println(weblink.getId() + " resuming");
                            htmlPage = weblink.getHtmlPage();
                        } catch (InterruptedException e) {
                            throw e;
                        }
                    }
                    index(htmlPage);
               //}
            } catch (InterruptedException e) {
                System.out.println(weblink.getId() + " (indexer) interrupted!!");
                weblink.setStop(true);
                Thread.currentThread().interrupt();
            } finally {
                if(!Thread.currentThread().isInterrupted()) {
                    lock.unlock();
                }
            }
        }

        private void index(String weblink) {
            if(weblink != null) {
                System.out.println("indexed: " + this.weblink.getId() + "\n");
            }
        }
    }

    public void go (){

        while (!queue.isEmpty()) {
            Weblink weblink = queue.remove();

            Lock lock = new ReentrantLock();
            Condition pageCondition = lock.newCondition();

            Thread downloaderThread = new Thread(new DownloadThread(weblink, lock, pageCondition));
            Thread indexerThread = new Thread(new IndexerThread(weblink, lock, pageCondition));



            downloaderThread.setName("Downloader Thread with ID: " +  weblink.getId());
            indexerThread.setName("Indexer Thread with ID: " +  weblink.getId());

            downloaderThreadList.add(downloaderThread);
            indexerThreadList.add(indexerThread);

            downloaderThread.start();
            indexerThread.start();
        }

        try {
            TimeUnit.MILLISECONDS.sleep(500);
            System.out.println("Time's up");
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        for(int i = 0; i < downloaderThreadList.size(); i++) {
            Thread thread = downloaderThreadList.get(i);
            if(thread.isAlive()) {
                System.out.println(thread.getName() + " is still alive, stopping it");
                indexerThreadList.get(i).interrupt();
            }
        }
    }

    public void add (Weblink weblink) {
        queue.add(weblink);
    }
    public Weblink createWeblink(long id, String title, String url, String host){
        Weblink weblink = new Weblink();
        weblink.setId(id);
        weblink.setTitle(title);
        weblink.setUrl(url);
        weblink.setHost(host);
        return weblink;
    }

    public static void main(String[] args) {
        NaiveIndexer2 waitNotifyIndexer2 = new NaiveIndexer2();
        waitNotifyIndexer2.add(waitNotifyIndexer2.createWeblink(2000, "Nested Classes", "https://docs.oracle.com/javase/tutorial/java/javaOO/nested.html","httpz://docs.oracle.com"));
        waitNotifyIndexer2.add(waitNotifyIndexer2.createWeblink(2001,"Java SE Downloads", "https://www.oracle.com/technetwork/java/javase/downloads/index.html","http://www.oracle.com"));
        waitNotifyIndexer2.add(waitNotifyIndexer2.createWeblink(2002, "Interface vs Abstract Class", "https://mindprod.com/jgloss/interfacevsabstract.html", "http://mindprod.com"));
        waitNotifyIndexer2.add(waitNotifyIndexer2.createWeblink(2004, "Virtual Hosting and Tomcat", "https://tomcat.apache.org/tomcat-6.0-doc/virtual-hosting-howto.html", "http://tomcat.apache.org"));
        waitNotifyIndexer2.go();
    }
}

