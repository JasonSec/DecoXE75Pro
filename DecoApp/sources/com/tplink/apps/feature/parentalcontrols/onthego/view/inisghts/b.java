package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsModeFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class b extends AtHomeInsightsModeFragment {
    private ContextWrapper V1;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f37804b2;

    /* renamed from: i2  reason: collision with root package name */
    private boolean f37805i2 = false;

    b() {
    }

    private void K1() {
        if (this.V1 == null) {
            this.V1 = g.b(super.getContext(), this);
            this.f37804b2 = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void L1() {
        if (!this.f37805i2) {
            this.f37805i2 = true;
            ((b0) ((c) dl.g.a(this)).Q()).N0((OnTheGoInsightsModeFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37804b2) {
            return null;
        }
        K1();
        return this.V1;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.V1;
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
