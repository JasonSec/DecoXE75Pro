package com.tplink.apps.feature.security.homeshield.view;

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

abstract class q4<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f39430j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f39431k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f39432l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f39433m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f39434n = false;

    q4() {
    }

    private void q1() {
        if (this.f39430j == null) {
            this.f39430j = g.b(super.getContext(), this);
            this.f39431k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f39431k) {
            return null;
        }
        q1();
        return this.f39430j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f39432l == null) {
            synchronized (this.f39433m) {
                if (this.f39432l == null) {
                    this.f39432l = p1();
                }
            }
        }
        return this.f39432l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f39430j;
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
        if (!this.f39434n) {
            this.f39434n = true;
            ((l1) Q()).O1((AntivirusScanScaffoldFragment) dl.g.a(this));
        }
    }
}
