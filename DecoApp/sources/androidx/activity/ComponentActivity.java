package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.g;
import androidx.activity.result.i;
import androidx.annotation.CallSuper;
import androidx.annotation.ContentView;
import androidx.annotation.DoNotInline;
import androidx.annotation.LayoutRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.core.app.i4;
import androidx.core.app.r3;
import androidx.core.app.s3;
import androidx.core.app.t3;
import androidx.core.content.k0;
import androidx.core.content.l0;
import androidx.core.os.BuildCompat;
import androidx.core.view.o0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.a1;
import androidx.lifecycle.c1;
import androidx.lifecycle.e1;
import androidx.lifecycle.q;
import androidx.lifecycle.u;
import androidx.lifecycle.w0;
import androidx.lifecycle.x;
import androidx.lifecycle.z;
import androidx.lifecycle.z0;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import b.a;
import b.b;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class ComponentActivity extends androidx.core.app.ComponentActivity implements androidx.activity.contextaware.a, x, a1, q, androidx.savedstate.e, q, i, androidx.activity.result.b, k0, l0, s3, r3, t3, androidx.core.view.l0 {

    /* renamed from: t  reason: collision with root package name */
    private static final String f39t = "android:support:activity-result";

    /* renamed from: c  reason: collision with root package name */
    final androidx.activity.contextaware.b f40c;

    /* renamed from: d  reason: collision with root package name */
    private final o0 f41d;

    /* renamed from: e  reason: collision with root package name */
    private final z f42e;

    /* renamed from: f  reason: collision with root package name */
    final androidx.savedstate.d f43f;

    /* renamed from: g  reason: collision with root package name */
    private z0 f44g;

    /* renamed from: h  reason: collision with root package name */
    private w0.b f45h;

    /* renamed from: i  reason: collision with root package name */
    private final OnBackPressedDispatcher f46i;
    @LayoutRes

    /* renamed from: j  reason: collision with root package name */
    private int f47j;

    /* renamed from: k  reason: collision with root package name */
    private final AtomicInteger f48k;

    /* renamed from: l  reason: collision with root package name */
    private final ActivityResultRegistry f49l;

    /* renamed from: m  reason: collision with root package name */
    private final CopyOnWriteArrayList<androidx.core.util.d<Configuration>> f50m;

    /* renamed from: n  reason: collision with root package name */
    private final CopyOnWriteArrayList<androidx.core.util.d<Integer>> f51n;

    /* renamed from: o  reason: collision with root package name */
    private final CopyOnWriteArrayList<androidx.core.util.d<Intent>> f52o;

    /* renamed from: p  reason: collision with root package name */
    private final CopyOnWriteArrayList<androidx.core.util.d<androidx.core.app.x>> f53p;

    /* renamed from: q  reason: collision with root package name */
    private final CopyOnWriteArrayList<androidx.core.util.d<i4>> f54q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f55r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f56s;

    class a implements Runnable {
        a() {
        }

        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e10) {
                if (!TextUtils.equals(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e10;
                }
            }
        }
    }

    class b extends ActivityResultRegistry {

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f62a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ a.C0148a f63b;

            a(int i10, a.C0148a aVar) {
                this.f62a = i10;
                this.f63b = aVar;
            }

            public void run() {
                b.this.c(this.f62a, this.f63b.a());
            }
        }

        /* renamed from: androidx.activity.ComponentActivity$b$b  reason: collision with other inner class name */
        class C0008b implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ int f65a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ IntentSender.SendIntentException f66b;

            C0008b(int i10, IntentSender.SendIntentException sendIntentException) {
                this.f65a = i10;
                this.f66b = sendIntentException;
            }

            public void run() {
                b.this.b(this.f65a, 0, new Intent().setAction(b.o.f15487b).putExtra(b.o.f15489d, this.f66b));
            }
        }

        b() {
        }

        public <I, O> void f(int i10, @NonNull b.a<I, O> aVar, I i11, @Nullable androidx.core.app.i iVar) {
            Bundle bundle;
            ComponentActivity componentActivity = ComponentActivity.this;
            a.C0148a<O> b10 = aVar.b(componentActivity, i11);
            if (b10 != null) {
                new Handler(Looper.getMainLooper()).post(new a(i10, b10));
                return;
            }
            Intent a10 = aVar.a(componentActivity, i11);
            if (a10.getExtras() != null && a10.getExtras().getClassLoader() == null) {
                a10.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (a10.hasExtra(b.n.f15485b)) {
                Bundle bundleExtra = a10.getBundleExtra(b.n.f15485b);
                a10.removeExtra(b.n.f15485b);
                bundle = bundleExtra;
            } else {
                bundle = iVar != null ? iVar.l() : null;
            }
            if (b.l.f15481b.equals(a10.getAction())) {
                String[] stringArrayExtra = a10.getStringArrayExtra(b.l.f15482c);
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                androidx.core.app.b.l(componentActivity, stringArrayExtra, i10);
            } else if (b.o.f15487b.equals(a10.getAction())) {
                IntentSenderRequest intentSenderRequest = (IntentSenderRequest) a10.getParcelableExtra(b.o.f15488c);
                try {
                    androidx.core.app.b.t(componentActivity, intentSenderRequest.f(), i10, intentSenderRequest.b(), intentSenderRequest.c(), intentSenderRequest.d(), 0, bundle);
                } catch (IntentSender.SendIntentException e10) {
                    new Handler(Looper.getMainLooper()).post(new C0008b(i10, e10));
                }
            } else {
                androidx.core.app.b.s(componentActivity, a10, i10, bundle);
            }
        }
    }

    @RequiresApi(19)
    static class c {
        private c() {
        }

        static void a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    @RequiresApi(33)
    static class d {
        private d() {
        }

        @DoNotInline
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    static final class e {

        /* renamed from: a  reason: collision with root package name */
        Object f68a;

        /* renamed from: b  reason: collision with root package name */
        z0 f69b;

        e() {
        }
    }

    public ComponentActivity() {
        this.f40c = new androidx.activity.contextaware.b();
        this.f41d = new o0(new g(this));
        this.f42e = new z(this);
        androidx.savedstate.d a10 = androidx.savedstate.d.a(this);
        this.f43f = a10;
        this.f46i = new OnBackPressedDispatcher(new a());
        this.f48k = new AtomicInteger();
        this.f49l = new b();
        this.f50m = new CopyOnWriteArrayList<>();
        this.f51n = new CopyOnWriteArrayList<>();
        this.f52o = new CopyOnWriteArrayList<>();
        this.f53p = new CopyOnWriteArrayList<>();
        this.f54q = new CopyOnWriteArrayList<>();
        this.f55r = false;
        this.f56s = false;
        if (getLifecycle() != null) {
            getLifecycle().a(new u() {
                public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_STOP) {
                        Window window = ComponentActivity.this.getWindow();
                        View peekDecorView = window != null ? window.peekDecorView() : null;
                        if (peekDecorView != null) {
                            c.a(peekDecorView);
                        }
                    }
                }
            });
            getLifecycle().a(new u() {
                public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        ComponentActivity.this.f40c.b();
                        if (!ComponentActivity.this.isChangingConfigurations()) {
                            ComponentActivity.this.getViewModelStore().a();
                        }
                    }
                }
            });
            getLifecycle().a(new u() {
                public void h(@NonNull x xVar, @NonNull Lifecycle.Event event) {
                    ComponentActivity.this.q0();
                    ComponentActivity.this.getLifecycle().c(this);
                }
            });
            a10.c();
            SavedStateHandleSupport.c(this);
            getSavedStateRegistry().j(f39t, new h(this));
            B(new i(this));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    @ContentView
    public ComponentActivity(@LayoutRes int i10) {
        this();
        this.f47j = i10;
    }

    private void s0() {
        c1.b(getWindow().getDecorView(), this);
        e1.b(getWindow().getDecorView(), this);
        ViewTreeSavedStateRegistryOwner.b(getWindow().getDecorView(), this);
        ViewTreeOnBackPressedDispatcherOwner.b(getWindow().getDecorView(), this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Bundle t0() {
        Bundle bundle = new Bundle();
        this.f49l.h(bundle);
        return bundle;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void u0(Context context) {
        Bundle b10 = getSavedStateRegistry().b(f39t);
        if (b10 != null) {
            this.f49l.g(b10);
        }
    }

    @SuppressLint({"LambdaLast"})
    public void A(@NonNull androidx.core.view.e1 e1Var, @NonNull x xVar, @NonNull Lifecycle.State state) {
        this.f41d.e(e1Var, xVar, state);
    }

    public final void B(@NonNull androidx.activity.contextaware.c cVar) {
        this.f40c.a(cVar);
    }

    public final void E(@NonNull androidx.core.util.d<androidx.core.app.x> dVar) {
        this.f53p.remove(dVar);
    }

    public void H(@NonNull androidx.core.view.e1 e1Var, @NonNull x xVar) {
        this.f41d.d(e1Var, xVar);
    }

    public void J(@NonNull androidx.core.view.e1 e1Var) {
        this.f41d.l(e1Var);
    }

    @NonNull
    public final OnBackPressedDispatcher P() {
        return this.f46i;
    }

    public final void R(@NonNull androidx.activity.contextaware.c cVar) {
        this.f40c.e(cVar);
    }

    public final void T(@NonNull androidx.core.util.d<androidx.core.app.x> dVar) {
        this.f53p.add(dVar);
    }

    public final void W(@NonNull androidx.core.util.d<Intent> dVar) {
        this.f52o.remove(dVar);
    }

    public final void a0(@NonNull androidx.core.util.d<Configuration> dVar) {
        this.f50m.remove(dVar);
    }

    public void addContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        s0();
        super.addContentView(view, layoutParams);
    }

    public final void c(@NonNull androidx.core.util.d<Configuration> dVar) {
        this.f50m.add(dVar);
    }

    public void c0(@NonNull androidx.core.view.e1 e1Var) {
        this.f41d.c(e1Var);
    }

    public void e0() {
        invalidateOptionsMenu();
    }

    public final void f(@NonNull androidx.core.util.d<i4> dVar) {
        this.f54q.remove(dVar);
    }

    @CallSuper
    @NonNull
    public y0.a getDefaultViewModelCreationExtras() {
        y0.e eVar = new y0.e();
        if (getApplication() != null) {
            eVar.c(w0.a.f12059i, getApplication());
        }
        eVar.c(SavedStateHandleSupport.f11932c, this);
        eVar.c(SavedStateHandleSupport.f11933d, this);
        if (!(getIntent() == null || getIntent().getExtras() == null)) {
            eVar.c(SavedStateHandleSupport.f11934e, getIntent().getExtras());
        }
        return eVar;
    }

    @NonNull
    public w0.b getDefaultViewModelProviderFactory() {
        if (this.f45h == null) {
            this.f45h = new androidx.lifecycle.o0(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.f45h;
    }

    @NonNull
    public Lifecycle getLifecycle() {
        return this.f42e;
    }

    @NonNull
    public final androidx.savedstate.c getSavedStateRegistry() {
        return this.f43f.b();
    }

    @NonNull
    public z0 getViewModelStore() {
        if (getApplication() != null) {
            q0();
            return this.f44g;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public final void h(@NonNull androidx.core.util.d<Integer> dVar) {
        this.f51n.remove(dVar);
    }

    @Nullable
    public Context k() {
        return this.f40c.d();
    }

    public final void m(@NonNull androidx.core.util.d<i4> dVar) {
        this.f54q.add(dVar);
    }

    @NonNull
    public final ActivityResultRegistry n() {
        return this.f49l;
    }

    /* access modifiers changed from: protected */
    @CallSuper
    @Deprecated
    public void onActivityResult(int i10, int i11, @Nullable Intent intent) {
        if (!this.f49l.b(i10, i11, intent)) {
            super.onActivityResult(i10, i11, intent);
        }
    }

    @MainThread
    public void onBackPressed() {
        this.f46i.g();
    }

    @CallSuper
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<androidx.core.util.d<Configuration>> it2 = this.f50m.iterator();
        while (it2.hasNext()) {
            it2.next().accept(configuration);
        }
    }

    /* access modifiers changed from: protected */
    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public void onCreate(@Nullable Bundle bundle) {
        this.f43f.d(bundle);
        this.f40c.c(this);
        super.onCreate(bundle);
        androidx.lifecycle.k0.g(this);
        if (BuildCompat.k()) {
            this.f46i.h(d.a(this));
        }
        int i10 = this.f47j;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    public boolean onCreatePanelMenu(int i10, @NonNull Menu menu) {
        if (i10 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i10, menu);
        this.f41d.h(menu, getMenuInflater());
        return true;
    }

    public boolean onMenuItemSelected(int i10, @NonNull MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 0) {
            return this.f41d.j(menuItem);
        }
        return false;
    }

    @CallSuper
    public void onMultiWindowModeChanged(boolean z10) {
        if (!this.f55r) {
            Iterator<androidx.core.util.d<androidx.core.app.x>> it2 = this.f53p.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new androidx.core.app.x(z10));
            }
        }
    }

    /* JADX INFO: finally extract failed */
    @RequiresApi(api = 26)
    @CallSuper
    public void onMultiWindowModeChanged(boolean z10, @NonNull Configuration configuration) {
        this.f55r = true;
        try {
            super.onMultiWindowModeChanged(z10, configuration);
            this.f55r = false;
            Iterator<androidx.core.util.d<androidx.core.app.x>> it2 = this.f53p.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new androidx.core.app.x(z10, configuration));
            }
        } catch (Throwable th2) {
            this.f55r = false;
            throw th2;
        }
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void onNewIntent(@SuppressLint({"UnknownNullness", "MissingNullability"}) Intent intent) {
        super.onNewIntent(intent);
        Iterator<androidx.core.util.d<Intent>> it2 = this.f52o.iterator();
        while (it2.hasNext()) {
            it2.next().accept(intent);
        }
    }

    public void onPanelClosed(int i10, @NonNull Menu menu) {
        this.f41d.i(menu);
        super.onPanelClosed(i10, menu);
    }

    @CallSuper
    public void onPictureInPictureModeChanged(boolean z10) {
        if (!this.f56s) {
            Iterator<androidx.core.util.d<i4>> it2 = this.f54q.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new i4(z10));
            }
        }
    }

    /* JADX INFO: finally extract failed */
    @RequiresApi(api = 26)
    @CallSuper
    public void onPictureInPictureModeChanged(boolean z10, @NonNull Configuration configuration) {
        this.f56s = true;
        try {
            super.onPictureInPictureModeChanged(z10, configuration);
            this.f56s = false;
            Iterator<androidx.core.util.d<i4>> it2 = this.f54q.iterator();
            while (it2.hasNext()) {
                it2.next().accept(new i4(z10, configuration));
            }
        } catch (Throwable th2) {
            this.f56s = false;
            throw th2;
        }
    }

    public boolean onPreparePanel(int i10, @Nullable View view, @NonNull Menu menu) {
        if (i10 != 0) {
            return true;
        }
        super.onPreparePanel(i10, view, menu);
        this.f41d.k(menu);
        return true;
    }

    @CallSuper
    @Deprecated
    public void onRequestPermissionsResult(int i10, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (!this.f49l.b(i10, -1, new Intent().putExtra(b.l.f15482c, strArr).putExtra(b.l.f15483d, iArr))) {
            super.onRequestPermissionsResult(i10, strArr, iArr);
        }
    }

    @Nullable
    public final Object onRetainNonConfigurationInstance() {
        e eVar;
        Object v02 = v0();
        z0 z0Var = this.f44g;
        if (z0Var == null && (eVar = (e) getLastNonConfigurationInstance()) != null) {
            z0Var = eVar.f69b;
        }
        if (z0Var == null && v02 == null) {
            return null;
        }
        e eVar2 = new e();
        eVar2.f68a = v02;
        eVar2.f69b = z0Var;
        return eVar2;
    }

    /* access modifiers changed from: protected */
    @CallSuper
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        Lifecycle lifecycle = getLifecycle();
        if (lifecycle instanceof z) {
            ((z) lifecycle).q(Lifecycle.State.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.f43f.e(bundle);
    }

    @CallSuper
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator<androidx.core.util.d<Integer>> it2 = this.f51n.iterator();
        while (it2.hasNext()) {
            it2.next().accept(Integer.valueOf(i10));
        }
    }

    /* access modifiers changed from: package-private */
    public void q0() {
        if (this.f44g == null) {
            e eVar = (e) getLastNonConfigurationInstance();
            if (eVar != null) {
                this.f44g = eVar.f69b;
            }
            if (this.f44g == null) {
                this.f44g = new z0();
            }
        }
    }

    @Deprecated
    @Nullable
    public Object r0() {
        e eVar = (e) getLastNonConfigurationInstance();
        if (eVar != null) {
            return eVar.f68a;
        }
        return null;
    }

    @NonNull
    public final <I, O> g<I> registerForActivityResult(@NonNull b.a<I, O> aVar, @NonNull ActivityResultRegistry activityResultRegistry, @NonNull androidx.activity.result.a<O> aVar2) {
        return activityResultRegistry.i("activity_rq#" + this.f48k.getAndIncrement(), this, aVar, aVar2);
    }

    @NonNull
    public final <I, O> g<I> registerForActivityResult(@NonNull b.a<I, O> aVar, @NonNull androidx.activity.result.a<O> aVar2) {
        return registerForActivityResult(aVar, this.f49l, aVar2);
    }

    public void reportFullyDrawn() {
        try {
            if (androidx.tracing.b.h()) {
                androidx.tracing.b.c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
        } finally {
            androidx.tracing.b.f();
        }
    }

    public void setContentView(@LayoutRes int i10) {
        s0();
        super.setContentView(i10);
    }

    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        s0();
        super.setContentView(view);
    }

    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view, @SuppressLint({"UnknownNullness", "MissingNullability"}) ViewGroup.LayoutParams layoutParams) {
        s0();
        super.setContentView(view, layoutParams);
    }

    @Deprecated
    public void startActivityForResult(@NonNull Intent intent, int i10) {
        super.startActivityForResult(intent, i10);
    }

    @Deprecated
    public void startActivityForResult(@NonNull Intent intent, int i10, @Nullable Bundle bundle) {
        super.startActivityForResult(intent, i10, bundle);
    }

    @Deprecated
    public void startIntentSenderForResult(@NonNull IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13);
    }

    @Deprecated
    public void startIntentSenderForResult(@NonNull IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }

    @Deprecated
    @Nullable
    public Object v0() {
        return null;
    }

    public final void w(@NonNull androidx.core.util.d<Integer> dVar) {
        this.f51n.add(dVar);
    }

    public final void z(@NonNull androidx.core.util.d<Intent> dVar) {
        this.f52o.add(dVar);
    }
}
