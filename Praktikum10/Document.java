public class Document implements Printable {
    public String fileName;
    public String content;

    public void print () {
        System.out.println("Mencetak dokumen:   " + content);
    }
}
