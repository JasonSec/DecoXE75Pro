package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.biometric.BiometricPrompt;
import androidx.biometric.d0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.g0;
import androidx.lifecycle.w0;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

@RestrictTo({RestrictTo.Scope.LIBRARY})
public class BiometricFragment extends Fragment {

    /* renamed from: c  reason: collision with root package name */
    private static final String f2333c = "BiometricFragment";

    /* renamed from: d  reason: collision with root package name */
    static final int f2334d = 0;

    /* renamed from: e  reason: collision with root package name */
    static final int f2335e = 1;

    /* renamed from: f  reason: collision with root package name */
    static final int f2336f = 2;

    /* renamed from: g  reason: collision with root package name */
    static final int f2337g = 3;

    /* renamed from: h  reason: collision with root package name */
    private static final String f2338h = "androidx.biometric.FingerprintDialogFragment";

    /* renamed from: i  reason: collision with root package name */
    private static final int f2339i = 500;

    /* renamed from: j  reason: collision with root package name */
    private static final int f2340j = 2000;

    /* renamed from: k  reason: collision with root package name */
    private static final int f2341k = 600;

    /* renamed from: l  reason: collision with root package name */
    private static final int f2342l = 1;
    @VisibleForTesting

    /* renamed from: a  reason: collision with root package name */
    Handler f2343a = new Handler(Looper.getMainLooper());
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    s f2344b;

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f2345a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CharSequence f2346b;

        a(int i10, CharSequence charSequence) {
            this.f2345a = i10;
            this.f2346b = charSequence;
        }

        public void run() {
            BiometricFragment.this.f2344b.i().a(this.f2345a, this.f2346b);
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            BiometricFragment.this.f2344b.i().b();
        }
    }

    class c implements g0<BiometricPrompt.b> {
        c() {
        }

        /* renamed from: b */
        public void a(BiometricPrompt.b bVar) {
            if (bVar != null) {
                BiometricFragment.this.H0(bVar);
                BiometricFragment.this.f2344b.I((BiometricPrompt.b) null);
            }
        }
    }

    class d implements g0<e> {
        d() {
        }

        /* renamed from: b */
        public void a(e eVar) {
            if (eVar != null) {
                BiometricFragment.this.E0(eVar.b(), eVar.c());
                BiometricFragment.this.f2344b.F((e) null);
            }
        }
    }

    class e implements g0<CharSequence> {
        e() {
        }

        /* renamed from: b */
        public void a(CharSequence charSequence) {
            if (charSequence != null) {
                BiometricFragment.this.G0(charSequence);
                BiometricFragment.this.f2344b.F((e) null);
            }
        }
    }

    class f implements g0<Boolean> {
        f() {
        }

        /* renamed from: b */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                BiometricFragment.this.F0();
                BiometricFragment.this.f2344b.G(false);
            }
        }
    }

    class g implements g0<Boolean> {
        g() {
        }

        /* renamed from: b */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                if (BiometricFragment.this.A0()) {
                    BiometricFragment.this.J0();
                } else {
                    BiometricFragment.this.I0();
                }
                BiometricFragment.this.f2344b.W(false);
            }
        }
    }

    class h implements g0<Boolean> {
        h() {
        }

        /* renamed from: b */
        public void a(Boolean bool) {
            if (bool.booleanValue()) {
                BiometricFragment.this.r0(1);
                BiometricFragment.this.dismiss();
                BiometricFragment.this.f2344b.Q(false);
            }
        }
    }

    class i implements Runnable {
        i() {
        }

        public void run() {
            BiometricFragment.this.f2344b.R(false);
        }
    }

    class j implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f2356a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ CharSequence f2357b;

        j(int i10, CharSequence charSequence) {
            this.f2356a = i10;
            this.f2357b = charSequence;
        }

        public void run() {
            BiometricFragment.this.K0(this.f2356a, this.f2357b);
        }
    }

    class k implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BiometricPrompt.b f2359a;

        k(BiometricPrompt.b bVar) {
            this.f2359a = bVar;
        }

        public void run() {
            BiometricFragment.this.f2344b.i().c(this.f2359a);
        }
    }

    @RequiresApi(21)
    private static class l {
        private l() {
        }

        @Nullable
        static Intent a(@NonNull KeyguardManager keyguardManager, @Nullable CharSequence charSequence, @Nullable CharSequence charSequence2) {
            return keyguardManager.createConfirmDeviceCredentialIntent(charSequence, charSequence2);
        }
    }

    @RequiresApi(28)
    private static class m {
        private m() {
        }

        static void a(@NonNull android.hardware.biometrics.BiometricPrompt biometricPrompt, @NonNull BiometricPrompt.CryptoObject cryptoObject, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cryptoObject, cancellationSignal, executor, authenticationCallback);
        }

        static void b(@NonNull android.hardware.biometrics.BiometricPrompt biometricPrompt, @NonNull CancellationSignal cancellationSignal, @NonNull Executor executor, @NonNull BiometricPrompt.AuthenticationCallback authenticationCallback) {
            biometricPrompt.authenticate(cancellationSignal, executor, authenticationCallback);
        }

        @NonNull
        static android.hardware.biometrics.BiometricPrompt c(@NonNull BiometricPrompt.Builder builder) {
            return builder.build();
        }

        @NonNull
        static BiometricPrompt.Builder d(@NonNull Context context) {
            return new BiometricPrompt.Builder(context);
        }

        static void e(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            BiometricPrompt.Builder unused = builder.setDescription(charSequence);
        }

        static void f(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence, @NonNull Executor executor, @NonNull DialogInterface.OnClickListener onClickListener) {
            BiometricPrompt.Builder unused = builder.setNegativeButton(charSequence, executor, onClickListener);
        }

        static void g(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            BiometricPrompt.Builder unused = builder.setSubtitle(charSequence);
        }

        static void h(@NonNull BiometricPrompt.Builder builder, @NonNull CharSequence charSequence) {
            BiometricPrompt.Builder unused = builder.setTitle(charSequence);
        }
    }

    @RequiresApi(29)
    private static class n {
        private n() {
        }

        static void a(@NonNull BiometricPrompt.Builder builder, boolean z10) {
            BiometricPrompt.Builder unused = builder.setConfirmationRequired(z10);
        }

        static void b(@NonNull BiometricPrompt.Builder builder, boolean z10) {
            BiometricPrompt.Builder unused = builder.setDeviceCredentialAllowed(z10);
        }
    }

    @RequiresApi(30)
    private static class o {
        private o() {
        }

        static void a(@NonNull BiometricPrompt.Builder builder, int i10) {
            BiometricPrompt.Builder unused = builder.setAllowedAuthenticators(i10);
        }
    }

    private static class p implements Executor {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f2361a = new Handler(Looper.getMainLooper());

        p() {
        }

        public void execute(@NonNull Runnable runnable) {
            this.f2361a.post(runnable);
        }
    }

    private static class q implements Runnable {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<BiometricFragment> f2362a;

        q(@Nullable BiometricFragment biometricFragment) {
            this.f2362a = new WeakReference<>(biometricFragment);
        }

        public void run() {
            if (this.f2362a.get() != null) {
                this.f2362a.get().S0();
            }
        }
    }

    private static class r implements Runnable {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<s> f2363a;

        r(@Nullable s sVar) {
            this.f2363a = new WeakReference<>(sVar);
        }

        public void run() {
            if (this.f2363a.get() != null) {
                this.f2363a.get().P(false);
            }
        }
    }

    private static class s implements Runnable {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final WeakReference<s> f2364a;

        s(@Nullable s sVar) {
            this.f2364a = new WeakReference<>(sVar);
        }

        public void run() {
            if (this.f2364a.get() != null) {
                this.f2364a.get().V(false);
            }
        }
    }

    private boolean B0() {
        return Build.VERSION.SDK_INT < 28 || y0() || z0();
    }

    @RequiresApi(21)
    private void C0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            Log.e(f2333c, "Failed to check device credential. Client FragmentActivity not found.");
            return;
        }
        KeyguardManager a10 = b0.a(activity);
        if (a10 == null) {
            K0(12, getString(d0.l.generic_error_no_keyguard));
            return;
        }
        CharSequence t10 = this.f2344b.t();
        CharSequence s10 = this.f2344b.s();
        CharSequence l10 = this.f2344b.l();
        if (s10 == null) {
            s10 = l10;
        }
        Intent a11 = l.a(a10, t10, s10);
        if (a11 == null) {
            K0(14, getString(d0.l.generic_error_no_device_credential));
            return;
        }
        this.f2344b.N(true);
        if (B0()) {
            u0();
        }
        a11.setFlags(134742016);
        startActivityForResult(a11, 1);
    }

    static BiometricFragment D0() {
        return new BiometricFragment();
    }

    private void L0(int i10, @NonNull CharSequence charSequence) {
        if (this.f2344b.x()) {
            Log.v(f2333c, "Error not sent to client. User is confirming their device credential.");
        } else if (!this.f2344b.v()) {
            Log.w(f2333c, "Error not sent to client. Client is not awaiting a result.");
        } else {
            this.f2344b.J(false);
            this.f2344b.j().execute(new a(i10, charSequence));
        }
    }

    private void M0() {
        if (!this.f2344b.v()) {
            Log.w(f2333c, "Failure not sent to client. Client is not awaiting a result.");
        } else {
            this.f2344b.j().execute(new b());
        }
    }

    private void N0(@NonNull BiometricPrompt.b bVar) {
        O0(bVar);
        dismiss();
    }

    private void O0(@NonNull BiometricPrompt.b bVar) {
        if (!this.f2344b.v()) {
            Log.w(f2333c, "Success not sent to client. Client is not awaiting a result.");
            return;
        }
        this.f2344b.J(false);
        this.f2344b.j().execute(new k(bVar));
    }

    @RequiresApi(28)
    private void P0() {
        BiometricPrompt.Builder d10 = m.d(requireContext().getApplicationContext());
        CharSequence t10 = this.f2344b.t();
        CharSequence s10 = this.f2344b.s();
        CharSequence l10 = this.f2344b.l();
        if (t10 != null) {
            m.h(d10, t10);
        }
        if (s10 != null) {
            m.g(d10, s10);
        }
        if (l10 != null) {
            m.e(d10, l10);
        }
        CharSequence r10 = this.f2344b.r();
        if (!TextUtils.isEmpty(r10)) {
            m.f(d10, r10, this.f2344b.j(), this.f2344b.q());
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            n.a(d10, this.f2344b.w());
        }
        int b10 = this.f2344b.b();
        if (i10 >= 30) {
            o.a(d10, b10);
        } else if (i10 >= 29) {
            n.b(d10, d.c(b10));
        }
        p0(m.c(d10), getContext());
    }

    private void Q0() {
        Context applicationContext = requireContext().getApplicationContext();
        androidx.core.hardware.fingerprint.a b10 = androidx.core.hardware.fingerprint.a.b(applicationContext);
        int s02 = s0(b10);
        if (s02 != 0) {
            K0(s02, a0.a(applicationContext, s02));
        } else if (isAdded()) {
            this.f2344b.R(true);
            if (!z.f(applicationContext, Build.MODEL)) {
                this.f2343a.postDelayed(new i(), 500);
                FingerprintDialogFragment.r0().show(getParentFragmentManager(), f2338h);
            }
            this.f2344b.K(0);
            q0(b10, applicationContext);
        }
    }

    private void R0(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = getString(d0.l.default_error_msg);
        }
        this.f2344b.U(2);
        this.f2344b.S(charSequence);
    }

    private static int s0(androidx.core.hardware.fingerprint.a aVar) {
        if (!aVar.e()) {
            return 12;
        }
        return !aVar.d() ? 11 : 0;
    }

    private void t0() {
        if (getActivity() != null) {
            s sVar = (s) new w0(getActivity()).a(s.class);
            this.f2344b = sVar;
            sVar.f().j(this, new c());
            this.f2344b.d().j(this, new d());
            this.f2344b.e().j(this, new e());
            this.f2344b.u().j(this, new f());
            this.f2344b.C().j(this, new g());
            this.f2344b.z().j(this, new h());
        }
    }

    private void u0() {
        this.f2344b.Z(false);
        if (isAdded()) {
            FragmentManager parentFragmentManager = getParentFragmentManager();
            FingerprintDialogFragment fingerprintDialogFragment = (FingerprintDialogFragment) parentFragmentManager.s0(f2338h);
            if (fingerprintDialogFragment == null) {
                return;
            }
            if (fingerprintDialogFragment.isAdded()) {
                fingerprintDialogFragment.dismissAllowingStateLoss();
            } else {
                parentFragmentManager.u().B(fingerprintDialogFragment).r();
            }
        }
    }

    private int v0() {
        Context context = getContext();
        return (context == null || !z.f(context, Build.MODEL)) ? 2000 : 0;
    }

    private void w0(int i10) {
        if (i10 == -1) {
            N0(new BiometricPrompt.b((BiometricPrompt.c) null, 1));
        } else {
            K0(10, getString(d0.l.generic_error_user_canceled));
        }
    }

    private boolean x0() {
        FragmentActivity activity = getActivity();
        return activity != null && activity.isChangingConfigurations();
    }

    private boolean y0() {
        FragmentActivity activity = getActivity();
        return (activity == null || this.f2344b.k() == null || !z.g(activity, Build.MANUFACTURER, Build.MODEL)) ? false : true;
    }

    private boolean z0() {
        return Build.VERSION.SDK_INT == 28 && !c0.a(getContext());
    }

    /* access modifiers changed from: package-private */
    public boolean A0() {
        return Build.VERSION.SDK_INT <= 28 && d.c(this.f2344b.b());
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void E0(int i10, @Nullable CharSequence charSequence) {
        if (!a0.b(i10)) {
            i10 = 8;
        }
        Context context = getContext();
        if (Build.VERSION.SDK_INT < 29 && a0.c(i10) && context != null && b0.b(context) && d.c(this.f2344b.b())) {
            C0();
        } else if (B0()) {
            if (charSequence == null) {
                charSequence = a0.a(getContext(), i10);
            }
            if (i10 == 5) {
                int g10 = this.f2344b.g();
                if (g10 == 0 || g10 == 3) {
                    L0(i10, charSequence);
                }
                dismiss();
                return;
            }
            if (this.f2344b.A()) {
                K0(i10, charSequence);
            } else {
                R0(charSequence);
                this.f2343a.postDelayed(new j(i10, charSequence), (long) v0());
            }
            this.f2344b.R(true);
        } else {
            if (charSequence == null) {
                charSequence = getString(d0.l.default_error_msg) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + i10;
            }
            K0(i10, charSequence);
        }
    }

    /* access modifiers changed from: package-private */
    public void F0() {
        if (B0()) {
            R0(getString(d0.l.fingerprint_not_recognized));
        }
        M0();
    }

    /* access modifiers changed from: package-private */
    public void G0(@NonNull CharSequence charSequence) {
        if (B0()) {
            R0(charSequence);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void H0(@NonNull BiometricPrompt.b bVar) {
        N0(bVar);
    }

    /* access modifiers changed from: package-private */
    public void I0() {
        CharSequence r10 = this.f2344b.r();
        if (r10 == null) {
            r10 = getString(d0.l.default_error_msg);
        }
        K0(13, r10);
        r0(2);
    }

    /* access modifiers changed from: package-private */
    public void J0() {
        C0();
    }

    /* access modifiers changed from: package-private */
    public void K0(int i10, @NonNull CharSequence charSequence) {
        L0(i10, charSequence);
        dismiss();
    }

    /* access modifiers changed from: package-private */
    public void S0() {
        if (this.f2344b.D()) {
            return;
        }
        if (getContext() == null) {
            Log.w(f2333c, "Not showing biometric prompt. Context is null.");
            return;
        }
        this.f2344b.Z(true);
        this.f2344b.J(true);
        if (B0()) {
            Q0();
        } else {
            P0();
        }
    }

    /* access modifiers changed from: package-private */
    public void dismiss() {
        this.f2344b.Z(false);
        u0();
        if (!this.f2344b.x() && isAdded()) {
            getParentFragmentManager().u().B(this).r();
        }
        Context context = getContext();
        if (context != null && z.e(context, Build.MODEL)) {
            this.f2344b.P(true);
            this.f2343a.postDelayed(new r(this.f2344b), 600);
        }
    }

    /* access modifiers changed from: package-private */
    public void o0(@NonNull BiometricPrompt.d dVar, @Nullable BiometricPrompt.c cVar) {
        s sVar;
        String str;
        s sVar2;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            Log.e(f2333c, "Not launching prompt. Client activity was null.");
            return;
        }
        this.f2344b.Y(dVar);
        int b10 = d.b(dVar, cVar);
        if (Build.VERSION.SDK_INT < 30 && b10 == 15 && cVar == null) {
            sVar = this.f2344b;
            cVar = u.a();
        } else {
            sVar = this.f2344b;
        }
        sVar.O(cVar);
        if (A0()) {
            sVar2 = this.f2344b;
            str = getString(d0.l.confirm_device_credential_password);
        } else {
            sVar2 = this.f2344b;
            str = null;
        }
        sVar2.X(str);
        if (A0() && q.h(activity).b(255) != 0) {
            this.f2344b.J(true);
            C0();
        } else if (this.f2344b.y()) {
            this.f2343a.postDelayed(new q(this), 600);
        } else {
            S0();
        }
    }

    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            this.f2344b.N(false);
            w0(i11);
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        t0();
    }

    public void onStart() {
        super.onStart();
        if (Build.VERSION.SDK_INT == 29 && d.c(this.f2344b.b())) {
            this.f2344b.V(true);
            this.f2343a.postDelayed(new s(this.f2344b), 250);
        }
    }

    public void onStop() {
        super.onStop();
        if (Build.VERSION.SDK_INT < 29 && !this.f2344b.x() && !x0()) {
            r0(0);
        }
    }

    /* access modifiers changed from: package-private */
    @RequiresApi(28)
    @VisibleForTesting
    public void p0(@NonNull android.hardware.biometrics.BiometricPrompt biometricPrompt, @Nullable Context context) {
        BiometricPrompt.CryptoObject d10 = u.d(this.f2344b.k());
        CancellationSignal b10 = this.f2344b.h().b();
        p pVar = new p();
        BiometricPrompt.AuthenticationCallback a10 = this.f2344b.c().a();
        if (d10 == null) {
            try {
                m.b(biometricPrompt, b10, pVar, a10);
            } catch (NullPointerException e10) {
                Log.e(f2333c, "Got NPE while authenticating with biometric prompt.", e10);
                K0(1, context != null ? context.getString(d0.l.default_error_msg) : "");
            }
        } else {
            m.a(biometricPrompt, d10, b10, pVar, a10);
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void q0(@NonNull androidx.core.hardware.fingerprint.a aVar, @NonNull Context context) {
        try {
            aVar.a(u.e(this.f2344b.k()), 0, this.f2344b.h().c(), this.f2344b.c().b(), (Handler) null);
        } catch (NullPointerException e10) {
            Log.e(f2333c, "Got NPE while authenticating with fingerprint.", e10);
            K0(1, a0.a(context, 1));
        }
    }

    /* access modifiers changed from: package-private */
    public void r0(int i10) {
        if (i10 == 3 || !this.f2344b.B()) {
            if (B0()) {
                this.f2344b.K(i10);
                if (i10 == 1) {
                    L0(10, a0.a(getContext(), 10));
                }
            }
            this.f2344b.h().a();
        }
    }
}
