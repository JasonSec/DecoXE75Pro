package com.tplink.tpm5.component.parentalcontrol.tm.view.client;

import android.content.Context;
import androidx.lifecycle.w0;
import com.tplink.tpm5.component.parentalcontrol.tm.view.base.ParentControlTMBaseActivity;
import dl.c;
import dl.g;

abstract class a extends ParentControlTMBaseActivity implements c {
    private volatile dagger.hilt.android.internal.managers.a X;
    private final Object Y = new Object();
    private boolean Z = false;

    /* renamed from: com.tplink.tpm5.component.parentalcontrol.tm.view.client.a$a  reason: collision with other inner class name */
    class C0510a implements androidx.activity.contextaware.c {
        C0510a() {
        }

        public void a(Context context) {
            a.this.z2();
        }
    }

    a() {
        w2();
    }

    private void w2() {
        B(new C0510a());
    }

    public final Object Q() {
        return j0().Q();
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return dagger.hilt.android.internal.lifecycle.a.a(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: x2 */
    public final dagger.hilt.android.internal.managers.a j0() {
        if (this.X == null) {
            synchronized (this.Y) {
                if (this.X == null) {
                    this.X = y2();
                }
            }
        }
        return this.X;
    }

    /* access modifiers changed from: protected */
    public dagger.hilt.android.internal.managers.a y2() {
        return new dagger.hilt.android.internal.managers.a(this);
    }

    /* access modifiers changed from: protected */
    public void z2() {
        if (!this.Z) {
            this.Z = true;
            ((j) Q()).u1((ParentControlTMClientEditActivity) g.a(this));
        }
    }
}
