package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileSettingFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class e extends AtHomeProfileSettingFragment {

    /* renamed from: cc  reason: collision with root package name */
    private boolean f37983cc;

    /* renamed from: dc  reason: collision with root package name */
    private boolean f37984dc = false;

    /* renamed from: sa  reason: collision with root package name */
    private ContextWrapper f37985sa;

    e() {
    }

    private void C3() {
        if (this.f37985sa == null) {
            this.f37985sa = g.b(super.getContext(), this);
            this.f37983cc = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void D3() {
        if (!this.f37984dc) {
            this.f37984dc = true;
            ((f2) ((c) dl.g.a(this)).Q()).F((OnTheGoProfileSettingFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37983cc) {
            return null;
        }
        C3();
        return this.f37985sa;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37985sa;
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
