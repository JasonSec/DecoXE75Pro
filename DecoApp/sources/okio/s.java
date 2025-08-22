package okio;

import java.util.concurrent.TimeUnit;

final class s extends z {

    /* renamed from: e  reason: collision with root package name */
    private z f94344e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f94345f;

    /* renamed from: g  reason: collision with root package name */
    private long f94346g;

    /* renamed from: h  reason: collision with root package name */
    private long f94347h;

    s() {
    }

    /* access modifiers changed from: package-private */
    public void l() {
        this.f94344e.i(this.f94347h, TimeUnit.NANOSECONDS);
        if (this.f94345f) {
            this.f94344e.e(this.f94346g);
        } else {
            this.f94344e.a();
        }
    }

    /* access modifiers changed from: package-private */
    public void m(z zVar) {
        long j10;
        this.f94344e = zVar;
        boolean f10 = zVar.f();
        this.f94345f = f10;
        this.f94346g = f10 ? zVar.d() : -1;
        long j11 = zVar.j();
        this.f94347h = j11;
        zVar.i(z.g(j11, j()), TimeUnit.NANOSECONDS);
        if (this.f94345f && f()) {
            j10 = Math.min(d(), this.f94346g);
        } else if (f()) {
            j10 = d();
        } else {
            return;
        }
        zVar.e(j10);
    }
}
