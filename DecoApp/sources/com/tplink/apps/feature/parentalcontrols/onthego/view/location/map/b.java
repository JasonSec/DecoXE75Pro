package com.tplink.apps.feature.parentalcontrols.onthego.view.location.map;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class b<T extends c> extends OnTheGoBaseFragment<T> implements dl.c {

    /* renamed from: p  reason: collision with root package name */
    private ContextWrapper f37897p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f37898q;

    /* renamed from: r  reason: collision with root package name */
    private volatile g f37899r;

    /* renamed from: s  reason: collision with root package name */
    private final Object f37900s = new Object();

    /* renamed from: t  reason: collision with root package name */
    private boolean f37901t = false;

    b() {
    }

    private void J1() {
        if (this.f37897p == null) {
            this.f37897p = g.b(super.getContext(), this);
            this.f37898q = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* renamed from: H1 */
    public final g j0() {
        if (this.f37899r == null) {
            synchronized (this.f37900s) {
                if (this.f37899r == null) {
                    this.f37899r = I1();
                }
            }
        }
        return this.f37899r;
    }

    /* access modifiers changed from: protected */
    public g I1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void K1() {
        if (!this.f37901t) {
            this.f37901t = true;
            ((x) Q()).J1((LocationMapFragment) dl.g.a(this));
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37898q) {
            return null;
        }
        J1();
        return this.f37897p;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37897p;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        J1();
        K1();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        J1();
        K1();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }
}
