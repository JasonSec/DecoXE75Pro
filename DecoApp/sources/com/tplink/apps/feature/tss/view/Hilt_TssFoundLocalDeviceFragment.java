package com.tplink.apps.feature.tss.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

public abstract class Hilt_TssFoundLocalDeviceFragment extends TssBaseMvvmModalSheet {
    private boolean E3;
    private boolean M3 = false;

    /* renamed from: w3  reason: collision with root package name */
    private ContextWrapper f43488w3;

    private void u3() {
        if (this.f43488w3 == null) {
            this.f43488w3 = g.b(super.getContext(), this);
            this.E3 = FragmentGetContextFix.a(super.getContext());
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.E3) {
            return null;
        }
        u3();
        return this.f43488w3;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f43488w3;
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
        if (!this.M3) {
            this.M3 = true;
            ((w) ((c) dl.g.a(this)).Q()).d3((TssFoundLocalDeviceFragment) dl.g.a(this));
        }
    }
}
