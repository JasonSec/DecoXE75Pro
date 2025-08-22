package com.tplink.apps.feature.iptv.multiwan.view;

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

public abstract class Hilt_IPTVMultiWanFragment<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f31698j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f31699k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f31700l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f31701m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f31702n = false;

    private void q1() {
        if (this.f31698j == null) {
            this.f31698j = g.b(super.getContext(), this);
            this.f31699k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f31699k) {
            return null;
        }
        q1();
        return this.f31698j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f31700l == null) {
            synchronized (this.f31701m) {
                if (this.f31700l == null) {
                    this.f31700l = p1();
                }
            }
        }
        return this.f31700l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f31698j;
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
        if (!this.f31702n) {
            this.f31702n = true;
            ((j0) Q()).U1((IPTVMultiWanFragment) dl.g.a(this));
        }
    }
}
