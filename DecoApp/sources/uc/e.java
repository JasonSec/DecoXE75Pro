package uc;

import io.reactivex.disposables.b;
import io.reactivex.z;
import java.util.concurrent.TimeUnit;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private b f68099a = null;

    /* renamed from: b  reason: collision with root package name */
    private final long f68100b;

    public e(long j10, long j11) {
        this.f68100b = j10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i(Long l10) throws Exception {
        k();
    }

    public void h() {
        b bVar = this.f68099a;
        if (bVar != null && !bVar.isDisposed()) {
            this.f68099a.dispose();
            this.f68099a = null;
        }
    }

    public void k() {
    }

    @Deprecated
    public void l(long j10) {
    }

    public void m() {
        b bVar = this.f68099a;
        if (bVar != null && !bVar.isDisposed()) {
            this.f68099a.dispose();
        }
        this.f68099a = z.timer(this.f68100b, TimeUnit.MILLISECONDS).doOnNext(new c(this)).repeat().doOnError(new d()).subscribe();
    }
}
