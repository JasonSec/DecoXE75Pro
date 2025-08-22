package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class g0<T extends c, R extends u> extends AtHomeBaseFragment<T, R> implements dl.c {

    /* renamed from: o  reason: collision with root package name */
    private ContextWrapper f36349o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f36350p;

    /* renamed from: q  reason: collision with root package name */
    private volatile g f36351q;

    /* renamed from: r  reason: collision with root package name */
    private final Object f36352r = new Object();

    /* renamed from: s  reason: collision with root package name */
    private boolean f36353s = false;

    g0() {
    }

    private void K1() {
        if (this.f36349o == null) {
            this.f36349o = g.b(super.getContext(), this);
            this.f36350p = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* renamed from: I1 */
    public final g j0() {
        if (this.f36351q == null) {
            synchronized (this.f36352r) {
                if (this.f36351q == null) {
                    this.f36351q = J1();
                }
            }
        }
        return this.f36351q;
    }

    /* access modifiers changed from: protected */
    public g J1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void L1() {
        if (!this.f36353s) {
            this.f36353s = true;
            ((k) Q()).J0((DpiFilterContentFragment) dl.g.a(this));
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f36350p) {
            return null;
        }
        K1();
        return this.f36349o;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f36349o;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        K1();
        L1();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        K1();
        L1();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }
}
