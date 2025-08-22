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

abstract class q1<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f31196j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f31197k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f31198l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f31199m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f31200n = false;

    q1() {
    }

    private void q1() {
        if (this.f31196j == null) {
            this.f31196j = g.b(super.getContext(), this);
            this.f31197k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f31197k) {
            return null;
        }
        q1();
        return this.f31196j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f31198l == null) {
            synchronized (this.f31199m) {
                if (this.f31198l == null) {
                    this.f31198l = p1();
                }
            }
        }
        return this.f31198l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f31196j;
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
        if (!this.f31200n) {
            this.f31200n = true;
            ((c0) Q()).K0((EcoModeGeneralCardFragment) dl.g.a(this));
        }
    }
}
