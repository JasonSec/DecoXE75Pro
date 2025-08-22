package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartTriggerBaseSettingFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class f<T extends c> extends SmartTriggerBaseSettingFragment<T> implements dl.c {
    private volatile g E3;
    private boolean E4 = false;
    private final Object M3 = new Object();
    private ContextWrapper V2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f42870w3;

    f() {
    }

    private void E3() {
        if (this.V2 == null) {
            this.V2 = g.b(super.getContext(), this);
            this.f42870w3 = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* renamed from: C3 */
    public final g j0() {
        if (this.E3 == null) {
            synchronized (this.M3) {
                if (this.E3 == null) {
                    this.E3 = D3();
                }
            }
        }
        return this.E3;
    }

    /* access modifiers changed from: protected */
    public g D3() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void F3() {
        if (!this.E4) {
            this.E4 = true;
            ((y0) Q()).S0((SmartTriggerNetworkDeviceSettingFragment) dl.g.a(this));
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f42870w3) {
            return null;
        }
        E3();
        return this.V2;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.V2;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        E3();
        F3();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        E3();
        F3();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }
}
