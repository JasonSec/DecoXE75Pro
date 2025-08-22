package com.tplink.apps.feature.smart.management.scaffold.view;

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
import dl.d;
import t1.c;

abstract class g<T extends c> extends SmartBaseFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f40587j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f40588k;

    /* renamed from: l  reason: collision with root package name */
    private volatile dagger.hilt.android.internal.managers.g f40589l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f40590m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f40591n = false;

    g() {
    }

    private void r1() {
        if (this.f40587j == null) {
            this.f40587j = dagger.hilt.android.internal.managers.g.b(super.getContext(), this);
            this.f40588k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f40588k) {
            return null;
        }
        r1();
        return this.f40587j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f40587j;
        d.d(contextWrapper == null || dagger.hilt.android.internal.managers.g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        r1();
        s1();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        r1();
        s1();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(dagger.hilt.android.internal.managers.g.c(onGetLayoutInflater, this));
    }

    /* renamed from: p1 */
    public final dagger.hilt.android.internal.managers.g j0() {
        if (this.f40589l == null) {
            synchronized (this.f40590m) {
                if (this.f40589l == null) {
                    this.f40589l = q1();
                }
            }
        }
        return this.f40589l;
    }

    /* access modifiers changed from: protected */
    public dagger.hilt.android.internal.managers.g q1() {
        return new dagger.hilt.android.internal.managers.g(this);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        if (!this.f40591n) {
            this.f40591n = true;
            ((i1) Q()).V2((SmartGuidePageFragment) dl.g.a(this));
        }
    }
}
