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
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class a<T extends c> extends SmartBaseFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f40552j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f40553k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f40554l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f40555m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f40556n = false;

    a() {
    }

    private void r1() {
        if (this.f40552j == null) {
            this.f40552j = g.b(super.getContext(), this);
            this.f40553k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f40553k) {
            return null;
        }
        r1();
        return this.f40552j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return dagger.hilt.android.internal.lifecycle.a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f40552j;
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
        if (this.f40554l == null) {
            synchronized (this.f40555m) {
                if (this.f40554l == null) {
                    this.f40554l = q1();
                }
            }
        }
        return this.f40554l;
    }

    /* access modifiers changed from: protected */
    public g q1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        if (!this.f40556n) {
            this.f40556n = true;
            ((u) Q()).s((SmartActionMainFragment) dl.g.a(this));
        }
    }
}
