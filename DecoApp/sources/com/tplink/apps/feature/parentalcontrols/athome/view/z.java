package com.tplink.apps.feature.parentalcontrols.athome.view;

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

abstract class z<T extends c, R extends u> extends AtHomeBaseFragment<T, R> implements dl.c {

    /* renamed from: o  reason: collision with root package name */
    private ContextWrapper f37273o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f37274p;

    /* renamed from: q  reason: collision with root package name */
    private volatile g f37275q;

    /* renamed from: r  reason: collision with root package name */
    private final Object f37276r = new Object();

    /* renamed from: s  reason: collision with root package name */
    private boolean f37277s = false;

    z() {
    }

    private void K1() {
        if (this.f37273o == null) {
            this.f37273o = g.b(super.getContext(), this);
            this.f37274p = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* renamed from: I1 */
    public final g j0() {
        if (this.f37275q == null) {
            synchronized (this.f37276r) {
                if (this.f37275q == null) {
                    this.f37275q = J1();
                }
            }
        }
        return this.f37275q;
    }

    /* access modifiers changed from: protected */
    public g J1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void L1() {
        if (!this.f37277s) {
            this.f37277s = true;
            ((y) Q()).v0((AtHomeProfileFragment) dl.g.a(this));
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37274p) {
            return null;
        }
        K1();
        return this.f37273o;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37273o;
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
