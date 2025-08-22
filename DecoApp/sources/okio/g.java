package okio;

import java.io.IOException;

public abstract class g implements x {

    /* renamed from: a  reason: collision with root package name */
    private final x f94290a;

    public g(x xVar) {
        if (xVar != null) {
            this.f94290a = xVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public void R0(c cVar, long j10) throws IOException {
        this.f94290a.R0(cVar, j10);
    }

    public final x a() {
        return this.f94290a;
    }

    public void close() throws IOException {
        this.f94290a.close();
    }

    public void flush() throws IOException {
        this.f94290a.flush();
    }

    public z timeout() {
        return this.f94290a.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f94290a.toString() + ")";
    }
}
