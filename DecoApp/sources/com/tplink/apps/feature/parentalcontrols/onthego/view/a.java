package com.tplink.apps.feature.parentalcontrols.onthego.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class a<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f37625j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f37626k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f37627l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f37628m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f37629n = false;

    a() {
    }

    private void q1() {
        if (this.f37625j == null) {
            this.f37625j = g.b(super.getContext(), this);
            this.f37626k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37626k) {
            return null;
        }
        q1();
        return this.f37625j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return dagger.hilt.android.internal.lifecycle.a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f37627l == null) {
            synchronized (this.f37628m) {
                if (this.f37627l == null) {
                    this.f37627l = p1();
                }
            }
        }
        return this.f37627l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37625j;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        q1();
        r1();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        q1();
        r1();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }

    /* access modifiers changed from: protected */
    public g p1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void r1() {
        if (!this.f37629n) {
            this.f37629n = true;
            ((d0) Q()).M1((OnTheGoProfileFragment) dl.g.a(this));
        }
    }
}
