package com.tplink.apps.feature.nat.addressreservation.view;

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

public abstract class Hilt_DeviceDetailFragment<T extends c> extends BaseMvvmFragment<T> implements dl.c {

    /* renamed from: j  reason: collision with root package name */
    private ContextWrapper f32399j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f32400k;

    /* renamed from: l  reason: collision with root package name */
    private volatile g f32401l;

    /* renamed from: m  reason: collision with root package name */
    private final Object f32402m = new Object();

    /* renamed from: n  reason: collision with root package name */
    private boolean f32403n = false;

    private void q1() {
        if (this.f32399j == null) {
            this.f32399j = g.b(super.getContext(), this);
            this.f32400k = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f32400k) {
            return null;
        }
        q1();
        return this.f32399j;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o1 */
    public final g j0() {
        if (this.f32401l == null) {
            synchronized (this.f32402m) {
                if (this.f32401l == null) {
                    this.f32401l = p1();
                }
            }
        }
        return this.f32401l;
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f32399j;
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
        if (!this.f32403n) {
            this.f32403n = true;
            ((w) Q()).y0((DeviceDetailFragment) dl.g.a(this));
        }
    }
}
