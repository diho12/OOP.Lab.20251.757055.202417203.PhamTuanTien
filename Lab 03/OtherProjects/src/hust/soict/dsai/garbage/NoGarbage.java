package hust.soict.dsai.garbage;

import java.nio.file.Files;
import java.nio.file.Paths;

public class NoGarbage {
    public static void main(String[] args) throws Exception {
    	//String filename = "C:\\Users\\ADMIN\\eclipse-workspace\\OtherProjects\\test.txt";
    	String filename = "test.txt";

        byte[] inputBytes = Files.readAllBytes(Paths.get(filename));

        long startTime = System.currentTimeMillis();

        StringBuffer outputBuffer = new StringBuffer();
        for (byte b : inputBytes) {
            outputBuffer.append((char) b);  // efficient
        }

        long endTime = System.currentTimeMillis();
        System.out.println("Time: " + (endTime - startTime) + " ms");
    }
}
