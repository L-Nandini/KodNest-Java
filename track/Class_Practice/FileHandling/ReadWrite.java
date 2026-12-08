package track.Class_Practice.FileHandling;

import java.io.*;

public class ReadWrite {
    public static void main(String[] args) throws IOException {
        String path1 = "track/Class_Practice/FileHandling/input.txt";
        String path2 = "track/Class_Practice/FileHandling/output.txt";
        String path3 = "track/Class_Practice/FileHandling/output2.txt";
        // only reads and writes one byte of data at a time
        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);
        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }
        System.out.println("Successfull............");
        fis.close();
        fos.close();

        // Transfering 1024 data
        FileReader fr = null;
        FileWriter fw = null;
        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path3);
            int data1;
            while ((data1 = fr.read()) != -1)
                fw.write(data1);

            System.out.println("Transferring 1024 at a time Successful........");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (fr != null)
                    fr.close();
                if (fw != null)
                    fw.close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        }
    }
}