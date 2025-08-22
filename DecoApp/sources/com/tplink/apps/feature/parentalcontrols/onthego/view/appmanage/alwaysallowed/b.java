package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed.DpiAllowSelectCategoryFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class b extends DpiAllowSelectCategoryFragment {
    private ContextWrapper G5;
    private boolean G6 = false;
    private boolean M5;

    b() {
    }

    private void C3() {
        if (this.G5 == null) {
            this.G5 = g.b(super.getContext(), this);
            this.M5 = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void D3() {
        if (!this.G6) {
            this.G6 = true;
            ((k) ((c) dl.g.a(this)).Q()).w2((OnTheGoAllowSelectCategoryFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.M5) {
            return null;
        }
        C3();
        return this.G5;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.G5;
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
