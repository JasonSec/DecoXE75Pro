package com.tplink.apps.feature.qos.dpi.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.annotation.CallSuper;
import androidx.annotation.MainThread;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import dagger.hilt.android.flags.FragmentGetContextFix;
import dagger.hilt.android.internal.lifecycle.a;
import dagger.hilt.android.internal.managers.g;
import dl.d;
import t1.c;

public abstract class Hilt_DpiQosInitContainerFragment<T extends c> extends BaseMvvmModalSheet<T> implements dl.c {
    private ContextWrapper V1;

    /* renamed from: b2  reason: collision with root package name */
    private boolean f38572b2;

    /* renamed from: i2  reason: collision with root package name */
    private volatile g f38573i2;

    /* renamed from: v2  reason: collision with root package name */
    private final Object f38574v2 = new Object();

    /* renamed from: w2  reason: collision with root package name */
    private boolean f38575w2 = false;

    private void u3() {
        if (this.V1 == null) {
            this.V1 = g.b(super.getContext(), this);
            this.f38572b2 = FragmentGetContextFix.a(super.getContext());
        }
    }

    public final Object Q() {
        return j0().Q();
    }

    public Context getContext() {
        if (super.getContext() == null && !this.f38572b2) {
            return null;
        }
        u3();
        return this.V1;
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return a.b(this, super.getDefaultViewModelProviderFactory());
    }

    @CallSuper
    @MainThread
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        ContextWrapper contextWrapper = this.V1;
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

    /* renamed from: s3 */
    public final g j0() {
        if (this.f38573i2 == null) {
            synchronized (this.f38574v2) {
                if (this.f38573i2 == null) {
                    this.f38573i2 = t3();
                }
            }
        }
        return this.f38573i2;
    }

    /* access modifiers changed from: protected */
    public g t3() {
        return new g(this);
    }

    /* access modifiers changed from: protected */
    public void v3() {
        if (!this.f38575w2) {
            this.f38575w2 = true;
            ((q0) Q()).c((DpiQosInitContainerFragment) dl.g.a(this));
        }
    }
}
