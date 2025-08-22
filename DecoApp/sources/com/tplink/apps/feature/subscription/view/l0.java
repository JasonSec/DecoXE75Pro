package com.tplink.apps.feature.subscription.view;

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
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class l0<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f43102j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f43103k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f43104l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f43105m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f43106n = false;

    l0() {
    }

    private void q1() {
        if (this.f43102j == null) {
            this.f43102j = g.b(super.getContext(), this);
            this.f43103k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f43103k) {
            return null;
        }
        q1();
        return this.f43102j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f43104l == null) {
            synchronized (this.f43105m) {
                if (this.f43104l == null) {
                    this.f43104l = p1();
                }
            }
        }
        return this.f43104l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f43102j;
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
        if (!this.f43106n) {
            this.f43106n = true;
            ((i0) Q()).k((BillingResultFragment) dl.g.a(this));
        }
    }
}
