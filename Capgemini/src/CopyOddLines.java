import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyOddLines {
    public static void main(String[] args) throws IOException {

        FileInputStream fin = new FileInputStream("data.txt");
        FileOutputStream fout = new FileOutputStream("DataCopy.txt");

        int ch;
        int oddLine = 0;

        while ((ch = fin.read()) != -1) {
            if(oddLine % 2 != 0) {
                fout.write(ch);
            }
            if(ch == '\n') {
                oddLine++;
            }
        }

        fin.close();
        fout.close();
    }
}
