package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import android.content.Context;
import androidx.activity.contextaware.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiEditLimitsActivity;
import dl.g;

abstract class b extends DpiEditLimitsActivity {

    /* renamed from: i2  reason: collision with root package name */
    private boolean f37710i2 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            b.this.r2();
        }
    }

    b() {
        o2();
    }

    private void o2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void r2() {
        if (!this.f37710i2) {
            this.f37710i2 = true;
            ((k) ((dl.c) g.a(this)).Q()).s0((OnTheGoEditLimitsActivity) g.a(this));
        }
    }
}
