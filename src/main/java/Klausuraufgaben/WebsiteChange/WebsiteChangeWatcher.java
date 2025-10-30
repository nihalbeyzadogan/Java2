package Klausuraufgaben.WebsiteChange;

import java.util.function.Consumer;

public class WebsiteChangeWatcher {
    private String target;
    private String path;
    private volatile boolean gestoppt = false;
    private Consumer<String> consumer;

    public WebsiteChangeWatcher(String target, String path, Consumer<String> consumer) {
        this.target = target;
        this.path = path;
        this.consumer = consumer;
    }


    public void hasChanged() {
        Thread t = new Thread(() -> {
            try {
                String previous = retrieveWebsiteContent();

                while (!gestoppt) {
                    Thread.sleep(30000); // 30 Sekunden warten
                    String current = retrieveWebsiteContent();

                    if (!previous.equals(current)) {
                        consumer.accept(current);
                        previous = current;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        t.start();
    }

    public void cancel() {
        gestoppt = true;
    }


    private String retrieveWebsiteContent() {
        return "HTML-DUMMY-" + Math.random(); //for test
    }

    public static void main(String[] args) {
        Consumer<String> cons = s -> System.out.println("Neue Version: " + s);
        WebsiteChangeWatcher watcher = new WebsiteChangeWatcher("https://www.zeit.de", "campus", cons);

        watcher.hasChanged();

        try {
            Thread.sleep(120000); // 2 Minuten
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        watcher.cancel();
    }

}

