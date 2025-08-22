package com.tplink.apps.feature.lan.ip.lanip.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmFragment;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

public abstract class Hilt_LanSettingsApLanTypeSelectFragment<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f32076j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f32077k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f32078l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f32079m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f32080n = false;

    private void q1() {
        if (this.f32076j == null) {
            this.f32076j = g.b(super.getContext(), this);
            this.f32077k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f32077k) {
            return null;
        }
        q1();
        return this.f32076j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f32078l == null) {
            synchronized (this.f32079m) {
                if (this.f32078l == null) {
                    this.f32078l = p1();
                }
            }
        }
        return this.f32078l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f32076j;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        q1();
        r1();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        q1();
        r1();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }

    /* access modifiers changed from: protected */
    public g p1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void r1() {
        if (!this.f32080n) {
            this.f32080n = true;
            ((a1) Q()).O0((LanSettingsApLanTypeSelectFragment) dl.g.a(this));
        }
    }
}
