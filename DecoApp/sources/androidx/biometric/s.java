package androidx.biometric;

import android.content.DialogInterface;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.a;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import androidx.lifecycle.u0;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class s extends u0 {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Executor f2449a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private BiometricPrompt.a f2450b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private BiometricPrompt.d f2451c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private BiometricPrompt.c f2452d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private a f2453e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private t f2454f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private DialogInterface.OnClickListener f2455g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private CharSequence f2456h;

    /* renamed from: i  reason: collision with root package name */
    private int f2457i = 0;

    /* renamed from: j  reason: collision with root package name */
    private boolean f2458j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f2459k;

    /* renamed from: l  reason: collision with root package name */
    private boolean f2460l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f2461m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f2462n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private f0<BiometricPrompt.b> f2463o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private f0<e> f2464p;
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    private f0<CharSequence> f2465q;
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    private f0<Boolean> f2466r;
    @Nullable

    /* renamed from: s  reason: collision with root package name */
    private f0<Boolean> f2467s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f2468t = true;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private f0<Boolean> f2469u;

    /* renamed from: v  reason: collision with root package name */
    private int f2470v = 0;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private f0<Integer> f2471w;
    @Nullable

    /* renamed from: x  reason: collision with root package name */
    private f0<CharSequence> f2472x;

    class a extends BiometricPrompt.a {
        a() {
        }
    }

    private static final class b extends a.d {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<s> f2474a;

        b(@Nullable s sVar) {
            this.f2474a = new WeakReference<>(sVar);
        }

        /* access modifiers changed from: package-private */
        public void a(int i10, @Nullable CharSequence charSequence) {
            if (this.f2474a.get() != null && !this.f2474a.get().x() && this.f2474a.get().v()) {
                this.f2474a.get().F(new e(i10, charSequence));
            }
        }

        /* access modifiers changed from: package-private */
        public void b() {
            if (this.f2474a.get() != null && this.f2474a.get().v()) {
                this.f2474a.get().G(true);
            }
        }

        /* access modifiers changed from: package-private */
        public void c(@Nullable CharSequence charSequence) {
            if (this.f2474a.get() != null) {
                this.f2474a.get().H(charSequence);
            }
        }

        /* access modifiers changed from: package-private */
        public void d(@NonNull BiometricPrompt.b bVar) {
            if (this.f2474a.get() != null && this.f2474a.get().v()) {
                if (bVar.a() == -1) {
                    bVar = new BiometricPrompt.b(bVar.b(), this.f2474a.get().p());
                }
                this.f2474a.get().I(bVar);
            }
        }
    }

    private static class c implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f2475a = new Handler(Looper.getMainLooper());

        c() {
        }

        public void execute(Runnable runnable) {
            this.f2475a.post(runnable);
        }
    }

    private static class d implements DialogInterface.OnClickListener {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<s> f2476a;

        d(@Nullable s sVar) {
            this.f2476a = new WeakReference<>(sVar);
        }

        public void onClick(DialogInterface dialogInterface, int i10) {
            if (this.f2476a.get() != null) {
                this.f2476a.get().W(true);
            }
        }
    }

    private static <T> void a0(f0<T> f0Var, T t10) {
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            f0Var.q(t10);
        } else {
            f0Var.n(t10);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean A() {
        return this.f2468t;
    }

    /* access modifiers changed from: package-private */
    public boolean B() {
        return this.f2462n;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Boolean> C() {
        if (this.f2467s == null) {
            this.f2467s = new f0<>();
        }
        return this.f2467s;
    }

    /* access modifiers changed from: package-private */
    public boolean D() {
        return this.f2458j;
    }

    /* access modifiers changed from: package-private */
    public void E() {
        this.f2450b = null;
    }

    /* access modifiers changed from: package-private */
    public void F(@Nullable e eVar) {
        if (this.f2464p == null) {
            this.f2464p = new f0<>();
        }
        a0(this.f2464p, eVar);
    }

    /* access modifiers changed from: package-private */
    public void G(boolean z10) {
        if (this.f2466r == null) {
            this.f2466r = new f0<>();
        }
        a0(this.f2466r, Boolean.valueOf(z10));
    }

    /* access modifiers changed from: package-private */
    public void H(@Nullable CharSequence charSequence) {
        if (this.f2465q == null) {
            this.f2465q = new f0<>();
        }
        a0(this.f2465q, charSequence);
    }

    /* access modifiers changed from: package-private */
    public void I(@Nullable BiometricPrompt.b bVar) {
        if (this.f2463o == null) {
            this.f2463o = new f0<>();
        }
        a0(this.f2463o, bVar);
    }

    /* access modifiers changed from: package-private */
    public void J(boolean z10) {
        this.f2459k = z10;
    }

    /* access modifiers changed from: package-private */
    public void K(int i10) {
        this.f2457i = i10;
    }

    /* access modifiers changed from: package-private */
    public void L(@NonNull BiometricPrompt.a aVar) {
        this.f2450b = aVar;
    }

    /* access modifiers changed from: package-private */
    public void M(@NonNull Executor executor) {
        this.f2449a = executor;
    }

    /* access modifiers changed from: package-private */
    public void N(boolean z10) {
        this.f2460l = z10;
    }

    /* access modifiers changed from: package-private */
    public void O(@Nullable BiometricPrompt.c cVar) {
        this.f2452d = cVar;
    }

    /* access modifiers changed from: package-private */
    public void P(boolean z10) {
        this.f2461m = z10;
    }

    /* access modifiers changed from: package-private */
    public void Q(boolean z10) {
        if (this.f2469u == null) {
            this.f2469u = new f0<>();
        }
        a0(this.f2469u, Boolean.valueOf(z10));
    }

    /* access modifiers changed from: package-private */
    public void R(boolean z10) {
        this.f2468t = z10;
    }

    /* access modifiers changed from: package-private */
    public void S(@NonNull CharSequence charSequence) {
        if (this.f2472x == null) {
            this.f2472x = new f0<>();
        }
        a0(this.f2472x, charSequence);
    }

    /* access modifiers changed from: package-private */
    public void T(int i10) {
        this.f2470v = i10;
    }

    /* access modifiers changed from: package-private */
    public void U(int i10) {
        if (this.f2471w == null) {
            this.f2471w = new f0<>();
        }
        a0(this.f2471w, Integer.valueOf(i10));
    }

    /* access modifiers changed from: package-private */
    public void V(boolean z10) {
        this.f2462n = z10;
    }

    /* access modifiers changed from: package-private */
    public void W(boolean z10) {
        if (this.f2467s == null) {
            this.f2467s = new f0<>();
        }
        a0(this.f2467s, Boolean.valueOf(z10));
    }

    /* access modifiers changed from: package-private */
    public void X(@Nullable CharSequence charSequence) {
        this.f2456h = charSequence;
    }

    /* access modifiers changed from: package-private */
    public void Y(@Nullable BiometricPrompt.d dVar) {
        this.f2451c = dVar;
    }

    /* access modifiers changed from: package-private */
    public void Z(boolean z10) {
        this.f2458j = z10;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        BiometricPrompt.d dVar = this.f2451c;
        if (dVar != null) {
            return d.b(dVar, this.f2452d);
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a c() {
        if (this.f2453e == null) {
            this.f2453e = new a(new b(this));
        }
        return this.f2453e;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public f0<e> d() {
        if (this.f2464p == null) {
            this.f2464p = new f0<>();
        }
        return this.f2464p;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<CharSequence> e() {
        if (this.f2465q == null) {
            this.f2465q = new f0<>();
        }
        return this.f2465q;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<BiometricPrompt.b> f() {
        if (this.f2463o == null) {
            this.f2463o = new f0<>();
        }
        return this.f2463o;
    }

    /* access modifiers changed from: package-private */
    public int g() {
        return this.f2457i;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public t h() {
        if (this.f2454f == null) {
            this.f2454f = new t();
        }
        return this.f2454f;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public BiometricPrompt.a i() {
        if (this.f2450b == null) {
            this.f2450b = new a();
        }
        return this.f2450b;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Executor j() {
        Executor executor = this.f2449a;
        return executor != null ? executor : new c();
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public BiometricPrompt.c k() {
        return this.f2452d;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence l() {
        BiometricPrompt.d dVar = this.f2451c;
        if (dVar != null) {
            return dVar.b();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<CharSequence> m() {
        if (this.f2472x == null) {
            this.f2472x = new f0<>();
        }
        return this.f2472x;
    }

    /* access modifiers changed from: package-private */
    public int n() {
        return this.f2470v;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Integer> o() {
        if (this.f2471w == null) {
            this.f2471w = new f0<>();
        }
        return this.f2471w;
    }

    /* access modifiers changed from: package-private */
    public int p() {
        int b10 = b();
        return (!d.d(b10) || d.c(b10)) ? -1 : 2;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public DialogInterface.OnClickListener q() {
        if (this.f2455g == null) {
            this.f2455g = new d(this);
        }
        return this.f2455g;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence r() {
        CharSequence charSequence = this.f2456h;
        if (charSequence != null) {
            return charSequence;
        }
        BiometricPrompt.d dVar = this.f2451c;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence s() {
        BiometricPrompt.d dVar = this.f2451c;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public CharSequence t() {
        BiometricPrompt.d dVar = this.f2451c;
        if (dVar != null) {
            return dVar.e();
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Boolean> u() {
        if (this.f2466r == null) {
            this.f2466r = new f0<>();
        }
        return this.f2466r;
    }

    /* access modifiers changed from: package-private */
    public boolean v() {
        return this.f2459k;
    }

    /* access modifiers changed from: package-private */
    public boolean w() {
        BiometricPrompt.d dVar = this.f2451c;
        return dVar == null || dVar.f();
    }

    /* access modifiers changed from: package-private */
    public boolean x() {
        return this.f2460l;
    }

    /* access modifiers changed from: package-private */
    public boolean y() {
        return this.f2461m;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LiveData<Boolean> z() {
        if (this.f2469u == null) {
            this.f2469u = new f0<>();
        }
        return this.f2469u;
    }
}
