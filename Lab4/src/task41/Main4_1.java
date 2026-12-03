package task41;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main4_1 {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        MinStack<Integer> stack = new MinStackImpl();

        String line;
        while ((line = reader.readLine()) != null) {
            line = line.trim();
            if (line.isEmpty()) {
                continue;
            }
            StringTokenizer st = new StringTokenizer(line);
            String cmd = st.nextToken();

            switch (cmd) {
                case "push":
                    int k = Integer.parseInt(st.nextToken());
                    stack.push(k);
                    break;
                case "pop":
                    stack.pop();
                    break;
                case "top":
                    out.append(stack.top()).append('\n');
                    break;
                case "min":
                    out.append(stack.min()).append('\n');
                    break;
            }
        }
        System.out.print(out);
    }
}
