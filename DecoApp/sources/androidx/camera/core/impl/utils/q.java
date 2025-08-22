package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.tplink.tpm5.component.more.wan.b;

@RequiresApi(21)
final class q {

    /* renamed from: a  reason: collision with root package name */
    private final long f4532a;

    /* renamed from: b  reason: collision with root package name */
    private final long f4533b;

    q(double d10) {
        this((long) (d10 * 10000.0d), 10000);
    }

    q(long j10, long j11) {
        this.f4532a = j10;
        this.f4533b = j11;
    }

    /* access modifiers changed from: package-private */
    public long a() {
        return this.f4533b;
    }

    /* access modifiers changed from: package-private */
    public long b() {
        return this.f4532a;
    }

    /* access modifiers changed from: package-private */
    public double c() {
        return ((double) this.f4532a) / ((double) this.f4533b);
    }

    @NonNull
    public String toString() {
        return this.f4532a + b.K + this.f4533b;
    }
}
