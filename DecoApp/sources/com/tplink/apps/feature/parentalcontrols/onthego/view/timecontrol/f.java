package com.tplink.apps.feature.parentalcontrols.onthego.view.timecontrol;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol.AtHomeWorkdayEditFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class f extends AtHomeWorkdayEditFragment {
    private ContextWrapper E4;
    private boolean M4;
    private boolean S4 = false;

    f() {
    }

    private void C3() {
        if (this.E4 == null) {
            this.E4 = g.b(super.getContext(), this);
            this.M4 = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void D3() {
        if (!this.S4) {
            this.S4 = true;
            ((o) ((c) dl.g.a(this)).Q()).c3((OnTheGoWorkdayEditFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.M4) {
            return null;
        }
        C3();
        return this.E4;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.E4;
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
