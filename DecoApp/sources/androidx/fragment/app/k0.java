package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.a1;
import androidx.lifecycle.o0;
import androidx.lifecycle.q;
import androidx.lifecycle.w0;
import androidx.lifecycle.z;
import androidx.lifecycle.z0;
import androidx.savedstate.c;
import androidx.savedstate.d;
import androidx.savedstate.e;
import y0.a;

class k0 implements q, e, a1 {

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f11780a;

    /* renamed from: b  reason: collision with root package name */
    private final z0 f11781b;

    /* renamed from: c  reason: collision with root package name */
    private w0.b f11782c;

    /* renamed from: d  reason: collision with root package name */
    private z f11783d = null;

    /* renamed from: e  reason: collision with root package name */
    private d f11784e = null;

    k0(@NonNull Fragment fragment, @NonNull z0 z0Var) {
        this.f11780a = fragment;
        this.f11781b = z0Var;
    }

    /* access modifiers changed from: package-private */
    public void a(@NonNull Lifecycle.Event event) {
        this.f11783d.j(event);
    }

    /* access modifiers changed from: package-private */
    public void b() {
        if (this.f11783d == null) {
            this.f11783d = new z(this);
            d a10 = d.a(this);
            this.f11784e = a10;
            a10.c();
            SavedStateHandleSupport.c(this);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean c() {
        return this.f11783d != null;
    }

    /* access modifiers changed from: package-private */
    public void d(@Nullable Bundle bundle) {
        this.f11784e.d(bundle);
    }

    /* access modifiers changed from: package-private */
    public void e(@NonNull Bundle bundle) {
        this.f11784e.e(bundle);
    }

    /* access modifiers changed from: package-private */
    public void f(@NonNull Lifecycle.State state) {
        this.f11783d.q(state);
    }

    @CallSuper
    @NonNull
    public a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.f11780a.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            } else if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            } else {
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
        }
        y0.e eVar = new y0.e();
        if (application != null) {
            eVar.c(w0.a.f12059i, application);
        }
        eVar.c(SavedStateHandleSupport.f11932c, this);
        eVar.c(SavedStateHandleSupport.f11933d, this);
        if (this.f11780a.getArguments() != null) {
            eVar.c(SavedStateHandleSupport.f11934e, this.f11780a.getArguments());
        }
        return eVar;
    }

    @NonNull
    public w0.b getDefaultViewModelProviderFactory() {
        Application application;
        w0.b defaultViewModelProviderFactory = this.f11780a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.f11780a.mDefaultFactory)) {
            this.f11782c = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f11782c == null) {
            Context applicationContext = this.f11780a.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                } else if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                } else {
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                }
            }
            this.f11782c = new o0(application, this, this.f11780a.getArguments());
        }
        return this.f11782c;
    }

    @NonNull
    public Lifecycle getLifecycle() {
        b();
        return this.f11783d;
    }

    @NonNull
    public c getSavedStateRegistry() {
        b();
        return this.f11784e.b();
    }

    @NonNull
    public z0 getViewModelStore() {
        b();
        return this.f11781b;
    }
}
