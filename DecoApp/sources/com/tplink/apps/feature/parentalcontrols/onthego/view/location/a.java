package com.tplink.apps.feature.parentalcontrols.onthego.view.location;

import android.content.Context;
import androidx.lifecycle.w0;
import com.tplink.apps.architecture.BaseMvvmActivity;
import dl.g;
import t1.c;

abstract class a<T extends c> extends BaseMvvmActivity<T> implements dl.c {
    private volatile dagger.hilt.android.internal.managers.a M;
    private final Object P = new Object();
    private boolean Q = false;

    /* renamed from: com.tplink.apps.feature.parentalcontrols.onthego.view.location.a$a  reason: collision with other inner class name */
    class C0334a implements androidx.activity.contextaware.c {
        C0334a() {
        }

        public void a(Context context) {
            a.this.j2();
        }
    }

    a() {
        g2();
    }

    private void g2() {
        B(new C0334a());
    }

    public final Object Q() {
        return j0().Q();
    }

    public w0.b getDefaultViewModelProviderFactory() {
        return dagger.hilt.android.internal.lifecycle.a.a(this, super.getDefaultViewModelProviderFactory());
    }

    /* renamed from: h2 */
    public final dagger.hilt.android.internal.managers.a j0() {
        if (this.M == null) {
            synchronized (this.P) {
                if (this.M == null) {
                    this.M = i2();
                }
            }
        }
        return this.M;
    }

    /* access modifiers changed from: protected */
    public dagger.hilt.android.internal.managers.a i2() {
        return new dagger.hilt.android.internal.managers.a(this);
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (!this.Q) {
            this.Q = true;
            ((g) Q()).b0((KidShieldLocationActivity) g.a(this));
        }
    }
}
