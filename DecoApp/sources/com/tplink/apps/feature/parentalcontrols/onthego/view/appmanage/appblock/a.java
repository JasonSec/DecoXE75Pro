package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.appblock;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.appblock.DpiFilterContentFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.c;
import dl.d;

abstract class a extends DpiFilterContentFragment {
    private boolean A;
    private boolean B = false;

    /* renamed from: z  reason: collision with root package name */
    private ContextWrapper f37697z;

    a() {
    }

    private void K1() {
        if (this.f37697z == null) {
            this.f37697z = g.b(super.getContext(), this);
            this.A = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* access modifiers changed from: protected */
    public void L1() {
        if (!this.B) {
            this.B = true;
            ((g) ((c) dl.g.a(this)).Q()).A2((OnTheGoAppBlockFragment) dl.g.a(this));
        }
    }

    public Context getContext() {
        if (super.getContext() == null && !this.A) {
            return null;
        }
        K1();
        return this.f37697z;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37697z;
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
