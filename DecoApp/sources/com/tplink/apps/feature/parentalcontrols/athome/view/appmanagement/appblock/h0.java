package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.filter.AtHomeFilterContentFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class h0 extends AtHomeFilterContentFragment {

    /* renamed from: w  reason: collision with root package name */
    private ContextWrapper f36355w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f36356x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f36357y = false;

    h0() {
    }

    private void K1() {
        if (this.f36355w == null) {
            this.f36355w = g.b(super.getContext(), this);
            this.f36356x = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void L1() {
        if (!this.f36357y) {
            this.f36357y = true;
            ((f0) ((c) dl.g.a(this)).Q()).m1((DpiWebFilterFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f36356x) {
            return null;
        }
        K1();
        return this.f36355w;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f36355w;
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
