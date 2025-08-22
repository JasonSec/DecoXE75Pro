package com.tplink.apps.feature.qos.dpi.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

public abstract class Hilt_DpiQosSelectCategoryFragment<T extends c> extends DpiQosBaseFragment<T> implements dl.c {

    /* renamed from: o  reason: collision with root package name */
    private ContextWrapper f38576o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f38577p;

    /* renamed from: q  reason: collision with root package name */
    private volatile g f38578q;

    /* renamed from: r  reason: collision with root package name */
    private final Object f38579r = new Object();

    /* renamed from: s  reason: collision with root package name */
    private boolean f38580s = false;

    private void B1() {
        if (this.f38576o == null) {
            this.f38576o = g.b(super.getContext(), this);
            this.f38577p = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public g A1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void C1() {
        if (!this.f38580s) {
            this.f38580s = true;
            ((r2) Q()).H2((DpiQosSelectCategoryFragment) dl.g.a(this));
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f38577p) {
            return null;
        }
        B1();
        return this.f38576o;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f38576o;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        B1();
        C1();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        B1();
        C1();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }

    /* renamed from: z1 */
    public final g j0() {
        if (this.f38578q == null) {
            synchronized (this.f38579r) {
                if (this.f38578q == null) {
                    this.f38578q = A1();
                }
            }
        }
        return this.f38578q;
    }
}
