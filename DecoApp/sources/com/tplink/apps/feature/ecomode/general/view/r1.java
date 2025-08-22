package com.tplink.apps.feature.ecomode.general.view;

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

abstract class r1<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f31205j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f31206k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f31207l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f31208m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f31209n = false;

    r1() {
    }

    private void q1() {
        if (this.f31205j == null) {
            this.f31205j = g.b(super.getContext(), this);
            this.f31206k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f31206k) {
            return null;
        }
        q1();
        return this.f31205j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f31207l == null) {
            synchronized (this.f31208m) {
                if (this.f31207l == null) {
                    this.f31207l = p1();
                }
            }
        }
        return this.f31207l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f31205j;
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
        if (!this.f31209n) {
            this.f31209n = true;
            ((s0) Q()).p2((EcoModeGuideFragment) dl.g.a(this));
        }
    }
}
