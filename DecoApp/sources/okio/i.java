package okio;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class i extends z {

    /* renamed from: e  reason: collision with root package name */
    private z f94292e;

    public i(z zVar) {
        if (zVar != null) {
            this.f94292e = zVar;
            return;
        }
        throw new IllegalArgumentException("delegate == null");
    }

    public z a() {
        return this.f94292e.a();
    }

    public z b() {
        return this.f94292e.b();
    }

    public long d() {
        return this.f94292e.d();
    }

    public z e(long j10) {
        return this.f94292e.e(j10);
    }

    public boolean f() {
        return this.f94292e.f();
    }

    public void h() throws IOException {
        this.f94292e.h();
    }

    public z i(long j10, TimeUnit timeUnit) {
        return this.f94292e.i(j10, timeUnit);
    }

    public long j() {
        return this.f94292e.j();
    }

    public final z l() {
        return this.f94292e;
    }

    public final i m(z zVar) {
        if (zVar != null) {
            this.f94292e = zVar;
            return this;
        }
        throw new IllegalArgumentException("delegate == null");
    }
}
