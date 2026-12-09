import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Random;

public class Gen10 {
    public static void main(String[] args) throws IOException {
        Random rnd = new Random(305);
        StringBuilder sb = new StringBuilder();
        sb.append("8\n4\n");

        for (int i = 1; i <= 600; i++) {
            int base = (i / 100) * 5;
            int page;
            if (rnd.nextInt(100) < 80) {
                page = (base + rnd.nextInt(10)) % 50;
            } else {
                page = rnd.nextInt(50);
            }
            sb.append(page);
            if (rnd.nextInt(100) < 25) sb.append('w');
            sb.append(i % 20 == 0 ? '\n' : ' ');
        }

        PrintWriter pw = new PrintWriter("tests/10_big.txt");
        pw.print(sb);
        pw.close();
    }
}


