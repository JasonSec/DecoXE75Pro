package com.tplink.apps.feature.parentalcontrols.onthego.view.location.guide;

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
    private ContextWrapper f37872p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f37873q;

    /* renamed from: r  reason: collision with root package name */
    private volatile g f37874r;

    /* renamed from: s  reason: collision with root package name */
    private final Object f37875s = new Object();

    /* renamed from: t  reason: collision with root package name */
    private boolean f37876t = false;

    b() {
    }

    private void J1() {
        if (this.f37872p == null) {
            this.f37872p = g.b(super.getContext(), this);
            this.f37873q = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* renamed from: H1 */
    public final g j0() {
        if (this.f37874r == null) {
            synchronized (this.f37875s) {
                if (this.f37874r == null) {
                    this.f37874r = I1();
                }
            }
        }
        return this.f37874r;
    }

    /* access modifiers changed from: protected */
    public g I1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void K1() {
        if (!this.f37876t) {
            this.f37876t = true;
            ((f) Q()).b1((KidShieldLocationGetFragment) dl.g.a(this));
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37873q) {
            return null;
        }
        J1();
        return this.f37872p;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37872p;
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
