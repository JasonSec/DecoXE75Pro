package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiAppLimitsFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class a extends DpiAppLimitsFragment {
    private boolean A = false;

    /* renamed from: y  reason: collision with root package name */
    private ContextWrapper f37708y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f37709z;

    a() {
    }

    private void K1() {
        if (this.f37708y == null) {
            this.f37708y = g.b(super.getContext(), this);
            this.f37709z = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void L1() {
        if (!this.A) {
            this.A = true;
            ((i) ((c) dl.g.a(this)).Q()).W1((OnTheGoAppLimitFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37709z) {
            return null;
        }
        K1();
        return this.f37708y;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37708y;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        K1();
        L1();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        K1();
        L1();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }
}
