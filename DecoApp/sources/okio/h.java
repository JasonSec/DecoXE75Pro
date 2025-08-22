package okio;

import java.io.IOException;

public abstract class h implements y {

    /* renamed from: a  reason: collision with root package name */
    private final y f94291a;

    public h(y yVar) {
        if (yVar != null) {
            this.f94291a = yVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public long J3(c cVar, long j10) throws IOException {
        return this.f94291a.J3(cVar, j10);
    }

    public final y a() {
        return this.f94291a;
    }

    public void close() throws IOException {
        this.f94291a.close();
    }

    public z timeout() {
        return this.f94291a.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + "(" + this.f94291a.toString() + ")";
    }
}
