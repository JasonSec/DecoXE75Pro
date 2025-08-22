package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed.DpiAlwaysAllowedFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.d;

abstract class c extends DpiAlwaysAllowedFragment {

    /* renamed from: x  reason: collision with root package name */
    private ContextWrapper f37684x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f37685y;

    /* renamed from: z  reason: collision with root package name */
    private boolean f37686z = false;

    c() {
    }

    private void K1() {
        if (this.f37684x == null) {
            this.f37684x = g.b(super.getContext(), this);
            this.f37685y = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void L1() {
        if (!this.f37686z) {
            this.f37686z = true;
            ((o) ((dl.c) dl.g.a(this)).Q()).P2((OnTheGoAlwaysAllowedFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37685y) {
            return null;
        }
        K1();
        return this.f37684x;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37684x;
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
