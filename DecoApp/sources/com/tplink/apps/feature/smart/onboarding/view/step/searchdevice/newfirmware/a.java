package com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.newfirmware;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class a extends TPModalBottomSheet implements c {
    private ContextWrapper X;
    private boolean Y;
    private volatile g Z;

    /* renamed from: b1  reason: collision with root package name */
    private final Object f41535b1 = new Object();

    /* renamed from: i1  reason: collision with root package name */
    private boolean f41536i1 = false;

    a() {
    }

    private void I2() {
        if (this.X == null) {
            this.X = g.b(super.getContext(), this);
            this.Y = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* renamed from: G2 */
    public final g j0() {
        if (this.Z == null) {
            synchronized (this.f41535b1) {
                if (this.Z == null) {
                    this.Z = H2();
                }
            }
        }
        return this.Z;
    }

    /* access modifiers changed from: protected */
    public g H2() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void J2() {
        if (!this.f41536i1) {
            this.f41536i1 = true;
            ((q) Q()).R0((IoTTapoDeviceInheritFragment) dl.g.a(this));
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.Y) {
            return null;
        }
        I2();
        return this.X;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return dagger.hilt.android.internal.lifecycle.a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.X;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        I2();
        J2();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        I2();
        J2();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }
}
