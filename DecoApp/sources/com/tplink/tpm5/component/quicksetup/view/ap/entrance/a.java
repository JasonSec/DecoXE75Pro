package com.tplink.tpm5.component.quicksetup.view.ap.entrance;

import android.content.Context;
import androidx.lifecycle.w0;
import com.tplink.tpm5.base.BaseActivity;
import dl.g;
import t1.c;

abstract class a<T extends c> extends BaseActivity<T> implements dl.c {
    private volatile dagger.hilt.android.internal.managers.a Q;
    private final Object S = new Object();
    private boolean W = false;

    /* renamed from: com.tplink.tpm5.component.quicksetup.view.ap.entrance.a$a  reason: collision with other inner class name */
    class C0511a implements androidx.activity.contextaware.c {
        C0511a() {
        }

        public void a(Context context) {
            a.this.q2();
        }
    }

    a() {
        n2();
    }

    private void n2() {
        B(new C0511a());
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
            ((v) Q()).O0((MeshScanDeviceActivity) g.a(this));
        }
    }
}
