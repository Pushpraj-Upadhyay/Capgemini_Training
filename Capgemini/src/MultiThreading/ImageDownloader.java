package MultiThreading;

class Downloader extends Thread {
    String image;

    public Downloader(String image) {
        this.image = image;
    }

    @Override
    public void run() {
        try {
            Thread.sleep(2000); // simulate download delay
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Downloading " + image);
    }
}

public class ImageDownloader {
    public static void main(String[] args) {
        String[] images = {"image1", "image2", "image3"};
        for (String img : images) {
            Downloader loader = new Downloader(img);
            loader.start(); // start thread directly
        }
    }
}
