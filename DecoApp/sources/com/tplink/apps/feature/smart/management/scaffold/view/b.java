package com.tplink.apps.feature.smart.management.scaffold.view;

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

abstract class b<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f40558j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f40559k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f40560l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f40561m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f40562n = false;

    b() {
    }

    private void q1() {
        if (this.f40558j == null) {
            this.f40558j = g.b(super.getContext(), this);
            this.f40559k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f40559k) {
            return null;
        }
        q1();
        return this.f40558j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f40560l == null) {
            synchronized (this.f40561m) {
                if (this.f40560l == null) {
                    this.f40560l = p1();
                }
            }
        }
        return this.f40560l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f40558j;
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
        if (!this.f40562n) {
            this.f40562n = true;
            ((a0) Q()).z2((SmartClientListCardFragment) dl.g.a(this));
        }
    }
}
