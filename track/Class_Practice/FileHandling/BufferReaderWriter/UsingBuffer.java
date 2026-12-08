package track.Class_Practice.FileHandling.BufferReaderWriter;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class UsingBuffer {
    public static void main(String[] args) {
        String path1 = "track/Class_Practice/FileHandling/BufferReaderWriter/input.txt";
        String path2 = "track/Class_Practice/FileHandling/BufferReaderWriter/output.txt";
        FileReader fr = null;
        FileWriter fw = null;
        // Buffer reader and writers will increase the spead of file tranfering
        BufferedReader br = null;
        BufferedWriter bw = null;
        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);
            br = new BufferedReader(fr);
            bw = new BufferedWriter(fw);
            String data;
            System.out.println("Buffer Raeder and Writer successful....");
            while ((data = br.readLine()) != null) {
                bw.write(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (br != null)
                    br.close();

                if (bw != null)
                    bw.close();

                if (fr != null)
                    fr.close();

                if (fw != null)
                    fw.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
