package com.tplink.tpm5.component.network.client.view;

import android.content.Context;
import androidx.lifecycle.w0;
import com.tplink.tpm5.base.BaseActivity;
import dl.g;
import t1.c;

abstract class t8<T extends c> extends BaseActivity<T> implements dl.c {
    private volatile dagger.hilt.android.internal.managers.a Q;
    private final Object S = new Object();
    private boolean W = false;

    class a implements androidx.activity.contextaware.c {
        a() {
        }

        public void a(Context context) {
            t8.this.q2();
        }
    }

    t8() {
        n2();
    }

    private void n2() {
        B(new a());
    }

    public final Object Q() {
        return j0().Q();
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return dagger.hilt.android.internal.lifecycle.a.a(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: o2 */
    public final dagger.hilt.android.internal.managers.a j0() {
        if (this.Q == null) {
            synchronized (this.S) {
                if (this.Q == null) {
                    this.Q = p2();
                }
            }
        }
        return this.Q;
    }

    /* access modifiers changed from: protected */
    public dagger.hilt.android.internal.managers.a p2() {
        return new dagger.hilt.android.internal.managers.a(this);
    }

    /* access modifiers changed from: protected */
    public void q2() {
        if (!this.W) {
            this.W = true;
            ((l6) Q()).W((ClientOwnerHomeCareActivity) g.a(this));
        }
    }
}
