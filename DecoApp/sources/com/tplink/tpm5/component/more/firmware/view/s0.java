package com.tplink.tpm5.component.more.firmware.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.tpm5.base.BaseFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class s0<T extends c> extends BaseFragment<T> implements dl.c {

    /* renamed from: l  reason: collision with root package name */
    private ContextWrapper f62964l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f62965m;

    /* renamed from: n  reason: collision with root package name */
    private volatile g f62966n;

    /* renamed from: o  reason: collision with root package name */
    private final Object f62967o = new Object();

    /* renamed from: p  reason: collision with root package name */
    private boolean f62968p = false;

    s0() {
    }

    private void q1() {
        if (this.f62964l == null) {
            this.f62964l = g.b(super.getContext(), this);
            this.f62965m = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f62965m) {
            return null;
        }
        q1();
        return this.f62964l;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f62966n == null) {
            synchronized (this.f62967o) {
                if (this.f62966n == null) {
                    this.f62966n = p1();
                }
            }
        }
        return this.f62966n;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f62964l;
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
        if (!this.f62968p) {
            this.f62968p = true;
            ((q0) Q()).l2((FirmwareFragment) dl.g.a(this));
        }
    }
}
