package com.tplink.apps.feature.smart.smartaction.shortcut.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class b<T extends c> extends SmartBaseFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f42751j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f42752k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f42753l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f42754m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f42755n = false;

    b() {
    }

    private void r1() {
        if (this.f42751j == null) {
            this.f42751j = g.b(super.getContext(), this);
            this.f42752k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f42752k) {
            return null;
        }
        r1();
        return this.f42751j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f42751j;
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
        if (this.f42753l == null) {
            synchronized (this.f42754m) {
                if (this.f42753l == null) {
                    this.f42753l = q1();
                }
            }
        }
        return this.f42753l;
    }

    /* access modifiers changed from: protected */
    public g q1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void s1() {
        if (!this.f42755n) {
            this.f42755n = true;
            ((r) Q()).L1((SmartShortcutMainFragment) dl.g.a(this));
        }
    }
}
