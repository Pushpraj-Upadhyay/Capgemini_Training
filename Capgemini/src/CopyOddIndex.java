import java.io.*;

public class CopyOddIndex {
    public static void main(String[] args) throws IOException {

        FileInputStream fin = new FileInputStream("data.txt");
        FileOutputStream fout = new FileOutputStream("DataCopy.txt");

        int ch;
        int index = 0;

        while ((ch = fin.read()) != -1) {

            if (index % 2 != 0) {
                fout.write(ch);
            }

            index++;
        }

        fin.close();
        fout.close();
    }
}