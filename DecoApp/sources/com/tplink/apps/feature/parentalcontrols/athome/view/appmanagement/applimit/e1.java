package com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit;

import android.content.Context;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.parentalcontrols.athome.view.base.AtHomeBaseActivity;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.u;
import dl.g;
import t1.c;

abstract class e1<T extends c, R extends u> extends AtHomeBaseActivity<T, R> implements dl.c {
    private volatile dagger.hilt.android.internal.managers.a W;
    private final Object X = new Object();
    private boolean Y = false;

    class a implements androidx.activity.contextaware.c {
        a() {
        }

        public void a(Context context) {
            e1.this.r2();
        }
    }

    e1() {
        o2();
    }

    private void o2() {
        B(new a());
    }

    public final Object Q() {
        return j0().Q();
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return dagger.hilt.android.internal.lifecycle.a.a(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: p2 */
    public final dagger.hilt.android.internal.managers.a j0() {
        if (this.W == null) {
            synchronized (this.X) {
                if (this.W == null) {
                    this.W = q2();
                }
            }
        }
        return this.W;
    }

    /* access modifiers changed from: protected */
    public dagger.hilt.android.internal.managers.a q2() {
        return new dagger.hilt.android.internal.managers.a(this);
    }

    /* access modifiers changed from: protected */
    public void r2() {
        if (!this.Y) {
            this.Y = true;
            ((w) Q()).u((DpiEditLimitsActivity) g.a(this));
        }
    }
}
