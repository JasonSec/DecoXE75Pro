package com.tplink.apps.feature.smart.onboarding.view.step.searchdevice.oldfirmware;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.smart.onboarding.view.step.IoTBaseFragment;
import com.tplink.apps.feature.smart.onboarding.viewmodel.IoTOnboardingFlowBaseViewModel;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

abstract class a<T extends c, V extends IoTOnboardingFlowBaseViewModel> extends IoTBaseFragment<T, V> implements dl.c {

    /* renamed from: n  reason: collision with root package name */
    private ContextWrapper f41564n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f41565o;

    /* renamed from: p  reason: collision with root package name */
    private volatile g f41566p;

    /* renamed from: q  reason: collision with root package name */
    private final Object f41567q = new Object();

    /* renamed from: r  reason: collision with root package name */
    private boolean f41568r = false;

    a() {
    }

    private void y1() {
        if (this.f41564n == null) {
            this.f41564n = g.b(super.getContext(), this);
            this.f41565o = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f41565o) {
            return null;
        }
        y1();
        return this.f41564n;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return dagger.hilt.android.internal.lifecycle.a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.f41564n;
        d.d(contextWrapper == null || g.d(contextWrapper) == activity, "onAttach called multiple times with different Context! Hilt Fragments should not be retained.", new Object[0]);
        y1();
        z1();
    }

    @CallSuper
    public void onAttach(Context context) {
        super.onAttach(context);
        y1();
        z1();
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater onGetLayoutInflater = super.onGetLayoutInflater(bundle);
        return onGetLayoutInflater.cloneInContext(g.c(onGetLayoutInflater, this));
    }

    /* renamed from: w1 */
    public final g j0() {
        if (this.f41566p == null) {
            synchronized (this.f41567q) {
                if (this.f41566p == null) {
                    this.f41566p = x1();
                }
            }
        }
        return this.f41566p;
    }

    /* access modifiers changed from: protected */
    public g x1() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void z1() {
        if (!this.f41568r) {
            this.f41568r = true;
            ((m) Q()).k1((IoTDeviceSearchFragment) dl.g.a(this));
        }
    }
}
