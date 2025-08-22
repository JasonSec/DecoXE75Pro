package okio;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

public interface x extends Closeable, Flushable {
    void R0(c cVar, long j10) throws IOException;

    void close() throws IOException;

    void flush() throws IOException;

    z timeout();
}
