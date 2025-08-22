package androidx.biometric;

import android.annotation.SuppressLint;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.w;
import androidx.lifecycle.w0;
import java.lang.ref.WeakReference;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

public class BiometricPrompt {

    /* renamed from: b  reason: collision with root package name */
    private static final String f2365b = "BiometricPromptCompat";

    /* renamed from: c  reason: collision with root package name */
    static final int f2366c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final int f2367d = 1;

    /* renamed from: e  reason: collision with root package name */
    public static final int f2368e = 2;

    /* renamed from: f  reason: collision with root package name */
    public static final int f2369f = 3;

    /* renamed from: g  reason: collision with root package name */
    public static final int f2370g = 4;

    /* renamed from: h  reason: collision with root package name */
    public static final int f2371h = 5;

    /* renamed from: i  reason: collision with root package name */
    public static final int f2372i = 7;

    /* renamed from: j  reason: collision with root package name */
    public static final int f2373j = 8;

    /* renamed from: k  reason: collision with root package name */
    public static final int f2374k = 9;

    /* renamed from: l  reason: collision with root package name */
    public static final int f2375l = 10;

    /* renamed from: m  reason: collision with root package name */
    public static final int f2376m = 11;

    /* renamed from: n  reason: collision with root package name */
    public static final int f2377n = 12;

    /* renamed from: o  reason: collision with root package name */
    public static final int f2378o = 13;

    /* renamed from: p  reason: collision with root package name */
    public static final int f2379p = 14;

    /* renamed from: q  reason: collision with root package name */
    public static final int f2380q = 15;

    /* renamed from: r  reason: collision with root package name */
    public static final int f2381r = -1;

    /* renamed from: s  reason: collision with root package name */
    public static final int f2382s = 1;

    /* renamed from: t  reason: collision with root package name */
    public static final int f2383t = 2;

    /* renamed from: u  reason: collision with root package name */
    private static final String f2384u = "androidx.biometric.BiometricFragment";
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private FragmentManager f2385a;

    private static class ResetCallbackObserver implements w {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<s> f2386a;

        ResetCallbackObserver(@NonNull s sVar) {
            this.f2386a = new WeakReference<>(sVar);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void resetCallback() {
            if (this.f2386a.get() != null) {
                this.f2386a.get().E();
            }
        }
    }

    public static abstract class a {
        public void a(int i10, @NonNull CharSequence charSequence) {
        }

        public void b() {
        }

        public void c(@NonNull b bVar) {
        }
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final c f2387a;

        /* renamed from: b  reason: collision with root package name */
        private final int f2388b;

        b(c cVar, int i10) {
            this.f2387a = cVar;
            this.f2388b = i10;
        }

        public int a() {
            return this.f2388b;
        }

        @Nullable
        public c b() {
            return this.f2387a;
        }
    }

    public static class c {
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        private final Signature f2389a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Cipher f2390b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final Mac f2391c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final IdentityCredential f2392d;

        @RequiresApi(30)
        public c(@NonNull IdentityCredential identityCredential) {
            this.f2389a = null;
            this.f2390b = null;
            this.f2391c = null;
            this.f2392d = identityCredential;
        }

        public c(@NonNull Signature signature) {
            this.f2389a = signature;
            this.f2390b = null;
            this.f2391c = null;
            this.f2392d = null;
        }

        public c(@NonNull Cipher cipher) {
            this.f2389a = null;
            this.f2390b = cipher;
            this.f2391c = null;
            this.f2392d = null;
        }

        public c(@NonNull Mac mac) {
            this.f2389a = null;
            this.f2390b = null;
            this.f2391c = mac;
            this.f2392d = null;
        }

        @Nullable
        public Cipher a() {
            return this.f2390b;
        }

        @RequiresApi(30)
        @Nullable
        public IdentityCredential b() {
            return this.f2392d;
        }

        @Nullable
        public Mac c() {
            return this.f2391c;
        }

        @Nullable
        public Signature d() {
            return this.f2389a;
        }
    }

    public static class d {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final CharSequence f2393a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f2394b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final CharSequence f2395c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final CharSequence f2396d;

        /* renamed from: e  reason: collision with root package name */
        private final boolean f2397e;

        /* renamed from: f  reason: collision with root package name */
        private final boolean f2398f;

        /* renamed from: g  reason: collision with root package name */
        private final int f2399g;

        public static class a {
            @Nullable

            /* renamed from: a  reason: collision with root package name */
            private CharSequence f2400a = null;
            @Nullable

            /* renamed from: b  reason: collision with root package name */
            private CharSequence f2401b = null;
            @Nullable

            /* renamed from: c  reason: collision with root package name */
            private CharSequence f2402c = null;
            @Nullable

            /* renamed from: d  reason: collision with root package name */
            private CharSequence f2403d = null;

            /* renamed from: e  reason: collision with root package name */
            private boolean f2404e = true;

            /* renamed from: f  reason: collision with root package name */
            private boolean f2405f = false;

            /* renamed from: g  reason: collision with root package name */
            private int f2406g = 0;

            @NonNull
            public d a() {
                if (TextUtils.isEmpty(this.f2400a)) {
                    throw new IllegalArgumentException("Title must be set and non-empty.");
                } else if (d.e(this.f2406g)) {
                    int i10 = this.f2406g;
                    boolean c10 = i10 != 0 ? d.c(i10) : this.f2405f;
                    if (TextUtils.isEmpty(this.f2403d) && !c10) {
                        throw new IllegalArgumentException("Negative text must be set and non-empty.");
                    } else if (TextUtils.isEmpty(this.f2403d) || !c10) {
                        return new d(this.f2400a, this.f2401b, this.f2402c, this.f2403d, this.f2404e, this.f2405f, this.f2406g);
                    } else {
                        throw new IllegalArgumentException("Negative text must not be set if device credential authentication is allowed.");
                    }
                } else {
                    throw new IllegalArgumentException("Authenticator combination is unsupported on API " + Build.VERSION.SDK_INT + kl.a.f87086c + d.a(this.f2406g));
                }
            }

            @NonNull
            public a b(int i10) {
                this.f2406g = i10;
                return this;
            }

            @NonNull
            public a c(boolean z10) {
                this.f2404e = z10;
                return this;
            }

            @NonNull
            public a d(@Nullable CharSequence charSequence) {
                this.f2402c = charSequence;
                return this;
            }

            @NonNull
            @Deprecated
            public a e(boolean z10) {
                this.f2405f = z10;
                return this;
            }

            @NonNull
            public a f(@NonNull CharSequence charSequence) {
                this.f2403d = charSequence;
                return this;
            }

            @NonNull
            public a g(@Nullable CharSequence charSequence) {
                this.f2401b = charSequence;
                return this;
            }

            @NonNull
            public a h(@NonNull CharSequence charSequence) {
                this.f2400a = charSequence;
                return this;
            }
        }

        d(@NonNull CharSequence charSequence, @Nullable CharSequence charSequence2, @Nullable CharSequence charSequence3, @Nullable CharSequence charSequence4, boolean z10, boolean z11, int i10) {
            this.f2393a = charSequence;
            this.f2394b = charSequence2;
            this.f2395c = charSequence3;
            this.f2396d = charSequence4;
            this.f2397e = z10;
            this.f2398f = z11;
            this.f2399g = i10;
        }

        public int a() {
            return this.f2399g;
        }

        @Nullable
        public CharSequence b() {
            return this.f2395c;
        }

        @NonNull
        public CharSequence c() {
            CharSequence charSequence = this.f2396d;
            return charSequence != null ? charSequence : "";
        }

        @Nullable
        public CharSequence d() {
            return this.f2394b;
        }

        @NonNull
        public CharSequence e() {
            return this.f2393a;
        }

        public boolean f() {
            return this.f2397e;
        }

        @Deprecated
        public boolean g() {
            return this.f2398f;
        }
    }

    public BiometricPrompt(@NonNull Fragment fragment, @NonNull a aVar) {
        if (fragment == null) {
            throw new IllegalArgumentException("Fragment must not be null.");
        } else if (aVar != null) {
            FragmentActivity activity = fragment.getActivity();
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            s h10 = h(activity);
            a(fragment, h10);
            i(childFragmentManager, h10, (Executor) null, aVar);
        } else {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
    }

    @SuppressLint({"LambdaLast"})
    public BiometricPrompt(@NonNull Fragment fragment, @NonNull Executor executor, @NonNull a aVar) {
        if (fragment == null) {
            throw new IllegalArgumentException("Fragment must not be null.");
        } else if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        } else if (aVar != null) {
            FragmentActivity activity = fragment.getActivity();
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            s h10 = h(activity);
            a(fragment, h10);
            i(childFragmentManager, h10, executor, aVar);
        } else {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
    }

    public BiometricPrompt(@NonNull FragmentActivity fragmentActivity, @NonNull a aVar) {
        if (fragmentActivity == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        } else if (aVar != null) {
            i(fragmentActivity.B0(), h(fragmentActivity), (Executor) null, aVar);
        } else {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
    }

    @SuppressLint({"LambdaLast"})
    public BiometricPrompt(@NonNull FragmentActivity fragmentActivity, @NonNull Executor executor, @NonNull a aVar) {
        if (fragmentActivity == null) {
            throw new IllegalArgumentException("FragmentActivity must not be null.");
        } else if (executor == null) {
            throw new IllegalArgumentException("Executor must not be null.");
        } else if (aVar != null) {
            i(fragmentActivity.B0(), h(fragmentActivity), executor, aVar);
        } else {
            throw new IllegalArgumentException("AuthenticationCallback must not be null.");
        }
    }

    private static void a(@NonNull Fragment fragment, @Nullable s sVar) {
        if (sVar != null) {
            fragment.getLifecycle().a(new ResetCallbackObserver(sVar));
        }
    }

    private void d(@NonNull d dVar, @Nullable c cVar) {
        FragmentManager fragmentManager = this.f2385a;
        if (fragmentManager == null) {
            Log.e(f2365b, "Unable to start authentication. Client fragment manager was null.");
        } else if (fragmentManager.d1()) {
            Log.e(f2365b, "Unable to start authentication. Called after onSaveInstanceState().");
        } else {
            g(this.f2385a).o0(dVar, cVar);
        }
    }

    @Nullable
    private static BiometricFragment f(@NonNull FragmentManager fragmentManager) {
        return (BiometricFragment) fragmentManager.s0(f2384u);
    }

    @NonNull
    private static BiometricFragment g(@NonNull FragmentManager fragmentManager) {
        BiometricFragment f10 = f(fragmentManager);
        if (f10 != null) {
            return f10;
        }
        BiometricFragment D0 = BiometricFragment.D0();
        fragmentManager.u().k(D0, f2384u).r();
        fragmentManager.n0();
        return D0;
    }

    @Nullable
    private static s h(@Nullable FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (s) new w0(fragmentActivity).a(s.class);
        }
        return null;
    }

    private void i(@Nullable FragmentManager fragmentManager, @Nullable s sVar, @Nullable Executor executor, @NonNull a aVar) {
        this.f2385a = fragmentManager;
        if (sVar != null) {
            if (executor != null) {
                sVar.M(executor);
            }
            sVar.L(aVar);
        }
    }

    public void b(@NonNull d dVar) {
        if (dVar != null) {
            d(dVar, (c) null);
            return;
        }
        throw new IllegalArgumentException("PromptInfo cannot be null.");
    }

    public void c(@NonNull d dVar, @NonNull c cVar) {
        if (dVar == null) {
            throw new IllegalArgumentException("PromptInfo cannot be null.");
        } else if (cVar != null) {
            int b10 = d.b(dVar, cVar);
            if (d.f(b10)) {
                throw new IllegalArgumentException("Crypto-based authentication is not supported for Class 2 (Weak) biometrics.");
            } else if (Build.VERSION.SDK_INT >= 30 || !d.c(b10)) {
                d(dVar, cVar);
            } else {
                throw new IllegalArgumentException("Crypto-based authentication is not supported for device credential prior to API 30.");
            }
        } else {
            throw new IllegalArgumentException("CryptoObject cannot be null.");
        }
    }

    public void e() {
        FragmentManager fragmentManager = this.f2385a;
        if (fragmentManager == null) {
            Log.e(f2365b, "Unable to start authentication. Client fragment manager was null.");
            return;
        }
        BiometricFragment f10 = f(fragmentManager);
        if (f10 == null) {
            Log.e(f2365b, "Unable to cancel authentication. BiometricFragment not found.");
        } else {
            f10.r0(3);
        }
    }
}
