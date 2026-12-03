package task42;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main4_2 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        PriorityQueueImpl pq = new PriorityQueueImpl();

        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            StringTokenizer st = new StringTokenizer(line);
            String cmd = st.nextToken();

            switch (cmd) {
                case "enqueue":
                    int k = Integer.parseInt(st.nextToken());
                    pq.enqueue(k);
                    break;
                case "dequeue-max":
                    Integer maxVal = pq.dequeueMax();
                    if (maxVal == null) {
                        out.append("*\n");
                    } else {
                        HeapNode extracted = pq.getLastExtracted();
                        out.append(extracted.operationId).append(' ').append(maxVal).append('\n');
                    }
                    break;
                case "inc":
                    long op = Long.parseLong(st.nextToken());
                    int v = Integer.parseInt(st.nextToken());
                    pq.increment(op, v);
                    break;
            }
        }
        System.out.print(out);
    }
}
