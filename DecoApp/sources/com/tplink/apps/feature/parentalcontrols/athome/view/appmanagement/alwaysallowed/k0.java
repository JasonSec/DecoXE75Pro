package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseModalSheet;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class k0<T extends c, R extends u> extends AtHomeBaseModalSheet<T, R> implements dl.c {

    /* renamed from: i2  reason: collision with root package name */
    private ContextWrapper f36290i2;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f36291v2;

    /* renamed from: w2  reason: collision with root package name */
    private volatile g f36292w2;

    /* renamed from: x2  reason: collision with root package name */
    private final Object f36293x2 = new Object();

    /* renamed from: y2  reason: collision with root package name */
    private boolean f36294y2 = false;

    k0() {
    }

    private void C3() {
        if (this.f36290i2 == null) {
            this.f36290i2 = g.b(super.getContext(), this);
            this.f36291v2 = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* renamed from: A3 */
    public final g j0() {
        if (this.f36292w2 == null) {
            synchronized (this.f36293x2) {
                if (this.f36292w2 == null) {
                    this.f36292w2 = B3();
                }
            }
        }
        return this.f36292w2;
    }

    /* access modifiers changed from: protected */
    public g B3() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void D3() {
        if (!this.f36294y2) {
            this.f36294y2 = true;
            ((n) Q()).Y1((DpiAllowSelectAppFragment) dl.g.a(this));
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f36291v2) {
            return null;
        }
        C3();
        return this.f36290i2;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f36290i2;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        C3();
        D3();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        C3();
        D3();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }
}
