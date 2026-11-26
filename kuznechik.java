package kolosova;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class kuznechik {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter writer = new PrintWriter(System.out);

        String firstLine = reader.readLine();
        if (firstLine == null) {
            return;
        }

        StringTokenizer st = new StringTokenizer(firstLine);
        int n = Integer.parseInt(st.nextToken());
        long bx = Long.parseLong(st.nextToken());
        long by = Long.parseLong(st.nextToken());
        long l = Long.parseLong(st.nextToken());

        long maxDistSq = l * l;
        int eatenAtPoint = -1;

        for (int i = 1; i <= n; i++) {
            String line = reader.readLine();
            while (line != null && line.trim().isEmpty()) {
                line = reader.readLine();
            }
            if (line == null) break;

            st = new StringTokenizer(line);
            long ax = Long.parseLong(st.nextToken());
            long ay = Long.parseLong(st.nextToken());

            long dx = ax - bx;
            long dy = ay - by;
            long distSq = dx * dx + dy * dy;

            if (distSq <= maxDistSq) {
                eatenAtPoint = i;
                break;
            }
        }

        if (eatenAtPoint == -1) {
            writer.println("Да!");
        } else {
            writer.println(eatenAtPoint);
        }

        writer.flush();
    }
}