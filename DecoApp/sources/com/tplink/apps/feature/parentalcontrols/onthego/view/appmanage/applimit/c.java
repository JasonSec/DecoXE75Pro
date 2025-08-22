package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiLimitsSelectCategoryFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.d;

abstract class c extends DpiLimitsSelectCategoryFragment {
    private boolean P9;
    private ContextWrapper S7;

    /* renamed from: sa  reason: collision with root package name */
    private boolean f37712sa = false;

    c() {
    }

    private void C3() {
        if (this.S7 == null) {
            this.S7 = g.b(super.getContext(), this);
            this.P9 = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void D3() {
        if (!this.f37712sa) {
            this.f37712sa = true;
            ((n) ((dl.c) dl.g.a(this)).Q()).D0((OnTheGoLimitsSelectCategoryFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.P9) {
            return null;
        }
        C3();
        return this.S7;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.S7;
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
