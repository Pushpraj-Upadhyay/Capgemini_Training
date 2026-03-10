import java.io.*;

public class CopyFile {
    static void main() throws IOException {
        FileInputStream fin = new FileInputStream("data.txt");
        FileOutputStream fout = new FileOutputStream("DataCopy.txt");

        int ch = 0;

        while(ch != -1) {
            ch = fin.read();
            fout.write(ch);
        }

        fin.close();
        fout.close();
    }
}
