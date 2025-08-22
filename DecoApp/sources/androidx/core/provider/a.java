package androidx.core.provider;

import android.graphics.Typeface;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.core.provider.FontsContractCompat;
import androidx.core.provider.g;

class a {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final FontsContractCompat.FontRequestCallback f9226a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Handler f9227b;

    /* renamed from: androidx.core.provider.a$a  reason: collision with other inner class name */
    class C0068a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FontsContractCompat.FontRequestCallback f9228a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Typeface f9229b;

        C0068a(FontsContractCompat.FontRequestCallback fontRequestCallback, Typeface typeface) {
            this.f9228a = fontRequestCallback;
            this.f9229b = typeface;
        }

        public void run() {
            this.f9228a.b(this.f9229b);
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ FontsContractCompat.FontRequestCallback f9231a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f9232b;

        b(FontsContractCompat.FontRequestCallback fontRequestCallback, int i10) {
            this.f9231a = fontRequestCallback;
            this.f9232b = i10;
        }

        public void run() {
            this.f9231a.a(this.f9232b);
        }
    }

    a(@NonNull FontsContractCompat.FontRequestCallback fontRequestCallback) {
        this.f9226a = fontRequestCallback;
        this.f9227b = b.a();
    }

    a(@NonNull FontsContractCompat.FontRequestCallback fontRequestCallback, @NonNull Handler handler) {
        this.f9226a = fontRequestCallback;
        this.f9227b = handler;
    }

    private void a(int i10) {
        this.f9227b.post(new b(this.f9226a, i10));
    }

    private void c(@NonNull Typeface typeface) {
        this.f9227b.post(new C0068a(this.f9226a, typeface));
    }

    /* access modifiers changed from: package-private */
    public void b(@NonNull g.e eVar) {
        if (eVar.a()) {
            c(eVar.f9257a);
        } else {
            a(eVar.f9258b);
        }
    }
}
