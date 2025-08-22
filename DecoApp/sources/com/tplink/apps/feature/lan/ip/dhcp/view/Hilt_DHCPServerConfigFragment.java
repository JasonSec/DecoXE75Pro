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

public abstract class Hilt_DHCPServerConfigFragment<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f31975j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f31976k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f31977l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f31978m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f31979n = false;

    private void q1() {
        if (this.f31975j == null) {
            this.f31975j = g.b(super.getContext(), this);
            this.f31976k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f31976k) {
            return null;
        }
        q1();
        return this.f31975j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f31977l == null) {
            synchronized (this.f31978m) {
                if (this.f31977l == null) {
                    this.f31977l = p1();
                }
            }
        }
        return this.f31977l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f31975j;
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
        if (!this.f31979n) {
            this.f31979n = true;
            ((n) Q()).p((DHCPServerConfigFragment) dl.g.a(this));
        }
    }
}
