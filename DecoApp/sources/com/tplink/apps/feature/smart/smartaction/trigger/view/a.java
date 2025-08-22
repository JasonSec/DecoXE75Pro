package com.tplink.apps.feature.smart.smartaction.trigger.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseCategoryFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class a extends SmartBaseCategoryFragment {
    private ContextWrapper E3;
    private boolean E4 = false;
    private boolean M3;

    a() {
    }

    private void u3() {
        if (this.E3 == null) {
            this.E3 = g.b(super.getContext(), this);
            this.M3 = FragmentGetContextFix.a(super.getContext());
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.M3) {
            return null;
        }
        u3();
        return this.E3;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.E3;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        u3();
        v3();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        u3();
        v3();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }

    /* access modifiers changed from: protected */
    public void v3() {
        if (!this.E4) {
            this.E4 = true;
            ((n) ((c) dl.g.a(this)).Q()).o((SmartTriggerCategoryFragment) dl.g.a(this));
        }
    }
}
