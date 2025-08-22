package com.tplink.apps.feature.smart.smartaction.action.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartActionBaseSettingFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class h extends SmartActionBaseSettingFragment {
    private boolean G6;
    private ContextWrapper M5;
    private boolean P7 = false;

    h() {
    }

    private void u3() {
        if (this.M5 == null) {
            this.M5 = g.b(super.getContext(), this);
            this.G6 = FragmentGetContextFix.a(super.getContext());
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.G6) {
            return null;
        }
        u3();
        return this.M5;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.M5;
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
        if (!this.P7) {
            this.P7 = true;
            ((e1) ((c) dl.g.a(this)).Q()).z1((SmartActionNotificationSettingFragment) dl.g.a(this));
        }
    }
}
