package com.tplink.apps.feature.lan.ip.dhcp.view;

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

public abstract class Hilt_DHCPModeFragment<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f31969j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f31970k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f31971l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f31972m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f31973n = false;

    private void q1() {
        if (this.f31969j == null) {
            this.f31969j = g.b(super.getContext(), this);
            this.f31970k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f31970k) {
            return null;
        }
        q1();
        return this.f31969j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f31971l == null) {
            synchronized (this.f31972m) {
                if (this.f31971l == null) {
                    this.f31971l = p1();
                }
            }
        }
        return this.f31971l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f31969j;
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
        if (!this.f31973n) {
            this.f31973n = true;
            ((b) Q()).k3((DHCPModeFragment) dl.g.a(this));
        }
    }
}
