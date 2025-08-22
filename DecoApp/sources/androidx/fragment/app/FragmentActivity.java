package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.q;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.i;
import androidx.annotation.CallSuper;
import androidx.annotation.ContentView;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.b;
import androidx.core.app.i4;
import androidx.core.app.r3;
import androidx.core.app.t3;
import androidx.core.app.z4;
import androidx.core.content.k0;
import androidx.core.content.l0;
import androidx.core.util.d;
import androidx.core.view.e1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a1;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import androidx.lifecycle.z0;
import androidx.savedstate.c;
import androidx.savedstate.e;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class FragmentActivity extends ComponentActivity implements b.i, b.k {

    /* renamed from: z  reason: collision with root package name */
    static final String f11488z = "android:support:lifecycle";

    /* renamed from: u  reason: collision with root package name */
    final i f11489u = i.b(new a());

    /* renamed from: v  reason: collision with root package name */
    final z f11490v = new z(this);

    /* renamed from: w  reason: collision with root package name */
    boolean f11491w;

    /* renamed from: x  reason: collision with root package name */
    boolean f11492x;

    /* renamed from: y  reason: collision with root package name */
    boolean f11493y = true;

    class a extends k<FragmentActivity> implements k0, l0, r3, t3, a1, q, i, e, y, androidx.core.view.l0 {
        public a() {
            super(FragmentActivity.this);
        }

        public void A(@NonNull e1 e1Var, @NonNull x xVar, @NonNull Lifecycle.State state) {
            FragmentActivity.this.A(e1Var, xVar, state);
        }

        public void E(@NonNull d<androidx.core.app.x> dVar) {
            FragmentActivity.this.E(dVar);
        }

        public void H(@NonNull e1 e1Var, @NonNull x xVar) {
            FragmentActivity.this.H(e1Var, xVar);
        }

        public void J(@NonNull e1 e1Var) {
            FragmentActivity.this.J(e1Var);
        }

        @NonNull
        public OnBackPressedDispatcher P() {
            return FragmentActivity.this.P();
        }

        public void T(@NonNull d<androidx.core.app.x> dVar) {
            FragmentActivity.this.T(dVar);
        }

        public void a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            FragmentActivity.this.K0(fragment);
        }

        public void a0(@NonNull d<Configuration> dVar) {
            FragmentActivity.this.a0(dVar);
        }

        public void c(@NonNull d<Configuration> dVar) {
            FragmentActivity.this.c(dVar);
        }

        public void c0(@NonNull e1 e1Var) {
            FragmentActivity.this.c0(e1Var);
        }

        @Nullable
        public View d(int i10) {
            return FragmentActivity.this.findViewById(i10);
        }

        public boolean e() {
            Window window = FragmentActivity.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        public void e0() {
            FragmentActivity.this.invalidateOptionsMenu();
        }

        public void f(@NonNull d<i4> dVar) {
            FragmentActivity.this.f(dVar);
        }

        @NonNull
        public Lifecycle getLifecycle() {
            return FragmentActivity.this.f11490v;
        }

        @NonNull
        public c getSavedStateRegistry() {
            return FragmentActivity.this.getSavedStateRegistry();
        }

        @NonNull
        public z0 getViewModelStore() {
            return FragmentActivity.this.getViewModelStore();
        }

        public void h(@NonNull d<Integer> dVar) {
            FragmentActivity.this.h(dVar);
        }

        public void k(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
            FragmentActivity.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        public void m(@NonNull d<i4> dVar) {
            FragmentActivity.this.m(dVar);
        }

        @NonNull
        public ActivityResultRegistry n() {
            return FragmentActivity.this.n();
        }

        @NonNull
        public LayoutInflater o() {
            return FragmentActivity.this.getLayoutInflater().cloneInContext(FragmentActivity.this);
        }

        public int p() {
            Window window = FragmentActivity.this.getWindow();
            if (window == null) {
                return 0;
            }
            return window.getAttributes().windowAnimations;
        }

        public boolean q() {
            return FragmentActivity.this.getWindow() != null;
        }

        public boolean s(@NonNull Fragment fragment) {
            return !FragmentActivity.this.isFinishing();
        }

        public boolean t(@NonNull String str) {
            return b.r(FragmentActivity.this, str);
        }

        public void w(@NonNull d<Integer> dVar) {
            FragmentActivity.this.w(dVar);
        }

        public void y() {
            e0();
        }

        /* renamed from: z */
        public FragmentActivity l() {
            return FragmentActivity.this;
        }
    }

    public FragmentActivity() {
        D0();
    }

    @ContentView
    public FragmentActivity(@LayoutRes int i10) {
        super(i10);
        D0();
    }

    private void D0() {
        getSavedStateRegistry().j(f11488z, new c(this));
        c(new d(this));
        z(new e(this));
        B(new f(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Bundle E0() {
        I0();
        this.f11490v.j(Lifecycle.Event.ON_STOP);
        return new Bundle();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F0(Configuration configuration) {
        this.f11489u.F();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G0(Intent intent) {
        this.f11489u.F();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H0(Context context) {
        this.f11489u.a((Fragment) null);
    }

    private static boolean J0(FragmentManager fragmentManager, Lifecycle.State state) {
        boolean z10 = false;
        for (Fragment next : fragmentManager.I0()) {
            if (next != null) {
                if (next.getHost() != null) {
                    z10 |= J0(next.getChildFragmentManager(), state);
                }
                k0 k0Var = next.mViewLifecycleOwner;
                if (k0Var != null && k0Var.getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
                    next.mViewLifecycleOwner.f(state);
                    z10 = true;
                }
                if (next.mLifecycleRegistry.b().isAtLeast(Lifecycle.State.STARTED)) {
                    next.mLifecycleRegistry.q(state);
                    z10 = true;
                }
            }
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public final View A0(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        return this.f11489u.G(view, str, context, attributeSet);
    }

    @NonNull
    public FragmentManager B0() {
        return this.f11489u.D();
    }

    @NonNull
    @Deprecated
    public androidx.loader.app.a C0() {
        return androidx.loader.app.a.d(this);
    }

    @Deprecated
    public final void I(int i10) {
    }

    /* access modifiers changed from: package-private */
    public void I0() {
        do {
        } while (J0(B0(), Lifecycle.State.CREATED));
    }

    @MainThread
    @Deprecated
    public void K0(@NonNull Fragment fragment) {
    }

    /* access modifiers changed from: protected */
    public void L0() {
        this.f11490v.j(Lifecycle.Event.ON_RESUME);
        this.f11489u.r();
    }

    public void M0(@Nullable z4 z4Var) {
        b.n(this, z4Var);
    }

    public void N0(@Nullable z4 z4Var) {
        b.o(this, z4Var);
    }

    public void O0(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i10) {
        P0(fragment, intent, i10, (Bundle) null);
    }

    public void P0(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i10, @Nullable Bundle bundle) {
        if (i10 == -1) {
            b.s(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i10, bundle);
        }
    }

    @Deprecated
    public void Q0(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            b.t(this, intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    public void R0() {
        b.c(this);
    }

    @Deprecated
    public void S0() {
        invalidateOptionsMenu();
    }

    public void T0() {
        b.i(this);
    }

    public void U0() {
        b.u(this);
    }

    public void dump(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (k0(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.f11491w);
            printWriter.print(" mResumed=");
            printWriter.print(this.f11492x);
            printWriter.print(" mStopped=");
            printWriter.print(this.f11493y);
            if (getApplication() != null) {
                androidx.loader.app.a.d(this).b(str2, fileDescriptor, printWriter, strArr);
            }
            this.f11489u.D().e0(str, fileDescriptor, printWriter, strArr);
        }
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        this.f11489u.F();
        super.onActivityResult(i10, i11, intent);
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.f11490v.j(Lifecycle.Event.ON_CREATE);
        this.f11489u.f();
    }

    @Nullable
    public View onCreateView(@Nullable View view, @NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View A0 = A0(view, str, context, attributeSet);
        return A0 == null ? super.onCreateView(view, str, context, attributeSet) : A0;
    }

    @Nullable
    public View onCreateView(@NonNull String str, @NonNull Context context, @NonNull AttributeSet attributeSet) {
        View A0 = A0((View) null, str, context, attributeSet);
        return A0 == null ? super.onCreateView(str, context, attributeSet) : A0;
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        this.f11489u.h();
        this.f11490v.j(Lifecycle.Event.ON_DESTROY);
    }

    public boolean onMenuItemSelected(int i10, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.f11489u.e(menuItem);
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        this.f11492x = false;
        this.f11489u.n();
        this.f11490v.j(Lifecycle.Event.ON_PAUSE);
    }

    /* access modifiers changed from: protected */
    public void onPostResume() {
        super.onPostResume();
        L0();
    }

    @CallSuper
    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        this.f11489u.F();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        this.f11489u.F();
        super.onResume();
        this.f11492x = true;
        this.f11489u.z();
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        this.f11489u.F();
        super.onStart();
        this.f11493y = false;
        if (!this.f11491w) {
            this.f11491w = true;
            this.f11489u.c();
        }
        this.f11489u.z();
        this.f11490v.j(Lifecycle.Event.ON_START);
        this.f11489u.s();
    }

    public void onStateNotSaved() {
        this.f11489u.F();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.f11493y = true;
        I0();
        this.f11489u.t();
        this.f11490v.j(Lifecycle.Event.ON_STOP);
    }
}
