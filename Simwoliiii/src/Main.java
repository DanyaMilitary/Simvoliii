import java.io.*;

public class Main {
    public static void main(String[] args) {
        String s = "";

        try (BufferedReader br = new BufferedReader(new FileReader("C:/zadanie24_2.txt"))) {
            StringBuilder sb = new StringBuilder();
            String line;

            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            s = sb.toString();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        int k = 1;
        int m = 0;

        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) != s.charAt(i + 1)) {
                k++;
                m = Math.max(m, k);
            } else {
                k = 1;
            }
        }

        System.out.println(m);
    }
}