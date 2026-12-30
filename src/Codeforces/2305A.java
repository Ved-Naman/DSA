import java.io.IOException;
import java.io.InputStream;

public class Main {
    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0, len = 0;

        FastScanner(InputStream in) {
            this.in = in;
        }

        private int readByte() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        long nextLong() throws IOException {
            int c;
            do {
                c = readByte();
                if (c == -1) return Long.MIN_VALUE;
            } while (c <= ' ');

            int sign = 1;
            if (c == '-') {
                sign = -1;
                c = readByte();
            }

            long val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = readByte();
            }
            return val * sign;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        long tLong = fs.nextLong();
        if (tLong == Long.MIN_VALUE) return;
        int t = (int) tLong;

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            long a = fs.nextLong();
            long d = fs.nextLong();
            long l = fs.nextLong();
            long r = fs.nextLong();
            int k = (int) fs.nextLong();

            long current = a;
            for (int ring = 1; ring < k; ring++) {
                if (l <= current && current <= r) {
                    current = r + 1;
                }
                current += d;
            }
            if (l <= current && current <= r) {
                current = r + 1;
            }

            out.append(current).append('\n');
        }

        System.out.print(out.toString());
    }
}