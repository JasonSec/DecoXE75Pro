package okio;

import javax.annotation.Nullable;

final class w {

    /* renamed from: a  reason: collision with root package name */
    static final long f94365a = 65536;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    static v f94366b;

    /* renamed from: c  reason: collision with root package name */
    static long f94367c;

    private w() {
    }

    static void a(v vVar) {
        if (vVar.f94363f != null || vVar.f94364g != null) {
            throw new IllegalArgumentException();
        } else if (!vVar.f94361d) {
            synchronized (w.class) {
                long j10 = f94367c;
                if (j10 + 8192 <= 65536) {
                    f94367c = j10 + 8192;
                    vVar.f94363f = f94366b;
                    vVar.f94360c = 0;
                    vVar.f94359b = 0;
                    f94366b = vVar;
                }
            }
        }
    }

    static v b() {
        synchronized (w.class) {
            v vVar = f94366b;
            if (vVar == null) {
                return new v();
            }
            f94366b = vVar.f94363f;
            vVar.f94363f = null;
            f94367c -= 8192;
            return vVar;
        }
    }
}
