package androidx.biometric;

import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.core.os.d;

class t {

    /* renamed from: d  reason: collision with root package name */
    private static final String f2477d = "CancelSignalProvider";

    /* renamed from: a  reason: collision with root package name */
    private final c f2478a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private CancellationSignal f2479b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private d f2480c;

    class a implements c {
        a() {
        }

        @NonNull
        public d a() {
            return new d();
        }

        @RequiresApi(16)
        @NonNull
        public CancellationSignal b() {
            return b.b();
        }
    }

    @RequiresApi(16)
    private static class b {
        private b() {
        }

        static void a(CancellationSignal cancellationSignal) {
            cancellationSignal.cancel();
        }

        static CancellationSignal b() {
            return new CancellationSignal();
        }
    }

    @VisibleForTesting
    interface c {
        @NonNull
        d a();

        @RequiresApi(16)
        @NonNull
        CancellationSignal b();
    }

    t() {
        this.f2478a = new a();
    }

    @VisibleForTesting
    t(c cVar) {
        this.f2478a = cVar;
    }

    /* access modifiers changed from: package-private */
    public void a() {
        CancellationSignal cancellationSignal = this.f2479b;
        if (cancellationSignal != null) {
            try {
                b.a(cancellationSignal);
            } catch (NullPointerException e10) {
                Log.e(f2477d, "Got NPE while canceling biometric authentication.", e10);
            }
            this.f2479b = null;
        }
        d dVar = this.f2480c;
        if (dVar != null) {
            try {
                dVar.a();
            } catch (NullPointerException e11) {
                Log.e(f2477d, "Got NPE while canceling fingerprint authentication.", e11);
            }
            this.f2480c = null;
        }
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(16)
    @NonNull
    public CancellationSignal b() {
        if (this.f2479b == null) {
            this.f2479b = this.f2478a.b();
        }
        return this.f2479b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public d c() {
        if (this.f2480c == null) {
            this.f2480c = this.f2478a.a();
        }
        return this.f2480c;
    }
}
