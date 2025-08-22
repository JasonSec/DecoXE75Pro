package com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseFragment;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class u2<T extends c, R extends u> extends AtHomeBaseFragment<T, R> implements dl.c {

    /* renamed from: o  reason: collision with root package name */
    private ContextWrapper f37213o;

    /* renamed from: p  reason: collision with root package name */
    private boolean f37214p;

    /* renamed from: q  reason: collision with root package name */
    private volatile g f37215q;

    /* renamed from: r  reason: collision with root package name */
    private final Object f37216r = new Object();

    /* renamed from: s  reason: collision with root package name */
    private boolean f37217s = false;

    u2() {
    }

    private void K1() {
        if (this.f37213o == null) {
            this.f37213o = g.b(super.getContext(), this);
            this.f37214p = FragmentGetContextFix.a(super.getContext());
        }
    }

    /* renamed from: I1 */
    public final g j0() {
        if (this.f37215q == null) {
            synchronized (this.f37216r) {
                if (this.f37215q == null) {
                    this.f37215q = J1();
                }
            }
        }
        return this.f37215q;
    }

    /* access modifiers changed from: protected */
    public g J1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void L1() {
        if (!this.f37217s) {
            this.f37217s = true;
            ((b0) Q()).O2((AtHomeBedtimeFragment) dl.g.a(this));
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f37214p) {
            return null;
        }
        K1();
        return this.f37213o;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f37213o;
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
