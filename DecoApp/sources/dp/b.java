package dp;

import java.io.IOException;
import java.io.OutputStream;

public abstract class b extends OutputStream {
    public void close() {
    }

    public void flush() {
    }

    public void write(int i10) throws IOException {
        write(new byte[]{(byte) i10}, 0, 1);
    }
}
