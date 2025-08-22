package com.tplink.apps.feature.parentalcontrols.onthego.view.filter;

import android.content.Context;
import androidx.lifecycle.w0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseActivity;
import dl.g;
import t1.c;

abstract class c<T extends t1.c> extends OnTheGoBaseActivity<T> implements dl.c {

    /* renamed from: b1  reason: collision with root package name */
    private volatile dagger.hilt.android.internal.managers.a f37764b1;

    /* renamed from: i1  reason: collision with root package name */
    private final Object f37765i1 = new Object();

    /* renamed from: v1  reason: collision with root package name */
    private boolean f37766v1 = false;

    class a implements androidx.activity.contextaware.c {
        a() {
        }

        public void a(Context context) {
            c.this.u2();
        }
    }

    c() {
        r2();
    }

    private void r2() {
        B(new a());
    }

    public final Object Q() {
        return j0().Q();
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return dagger.hilt.android.internal.lifecycle.a.a(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: s2 */
    public final dagger.hilt.android.internal.managers.a j0() {
        if (this.f37764b1 == null) {
            synchronized (this.f37765i1) {
                if (this.f37764b1 == null) {
                    this.f37764b1 = t2();
                }
            }
        }
        return this.f37764b1;
    }

    /* access modifiers changed from: protected */
    public dagger.hilt.android.internal.managers.a t2() {
        return new dagger.hilt.android.internal.managers.a(this);
    }

    /* access modifiers changed from: protected */
    public void u2() {
        if (!this.f37766v1) {
            this.f37766v1 = true;
            ((y) Q()).G0((OnTheGoWhiteListActivity) g.a(this));
        }
    }
}
