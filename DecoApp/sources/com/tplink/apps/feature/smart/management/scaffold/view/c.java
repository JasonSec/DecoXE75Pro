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
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class c<T extends t1.c> extends SmartBaseFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f40565j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f40566k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f40567l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f40568m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f40569n = false;

    c() {
    }

    private void r1() {
        if (this.f40565j == null) {
            this.f40565j = g.b(super.getContext(), this);
            this.f40566k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f40566k) {
            return null;
        }
        r1();
        return this.f40565j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f40565j;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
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
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }

    /* renamed from: p1 */
    public final g j0() {
        if (this.f40567l == null) {
            synchronized (this.f40568m) {
                if (this.f40567l == null) {
                    this.f40567l = q1();
                }
            }
        }
        return this.f40567l;
    }

    /* access modifiers changed from: protected */
    public g q1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        if (!this.f40569n) {
            this.f40569n = true;
            ((f0) Q()).t2((SmartClientListFragment) dl.g.a(this));
        }
    }
}
