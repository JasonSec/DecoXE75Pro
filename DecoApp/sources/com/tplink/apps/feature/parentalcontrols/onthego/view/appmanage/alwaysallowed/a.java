package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.alwaysallowed;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.alwaysallowed.DpiAllowSelectAppFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class a extends DpiAllowSelectAppFragment {

    /* renamed from: cc  reason: collision with root package name */
    private boolean f37681cc;

    /* renamed from: dc  reason: collision with root package name */
    private boolean f37682dc = false;

    /* renamed from: sa  reason: collision with root package name */
    private ContextWrapper f37683sa;

    a() {
    }

    private void C3() {
        if (this.f37683sa == null) {
            this.f37683sa = g.b(super.getContext(), this);
            this.f37681cc = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void D3() {
        if (!this.f37682dc) {
            this.f37682dc = true;
            ((d) ((c) dl.g.a(this)).Q()).r2((OnTheGoAllowSelectAppFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37681cc) {
            return null;
        }
        C3();
        return this.f37683sa;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37683sa;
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
