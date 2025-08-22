package com.tplink.apps.feature.parentalcontrols.onthego.view.appmanage.applimit;

import android.content.Context;
import androidx.activity.contextaware.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.appmanagement.applimit.DpiSetLimitsActivity;
import dl.g;

abstract class d extends DpiSetLimitsActivity {
    private boolean V1 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            d.this.r2();
        }
    }

    d() {
        o2();
    }

    private void o2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void r2() {
        if (!this.V1) {
            this.V1 = true;
            ((o) ((dl.c) g.a(this)).Q()).J0((OnTheGoSetLimitsActivity) g.a(this));
        }
    }
}
