package com.tplink.apps.feature.parentalcontrols.athome.view.insights;

import android.content.Context;
import androidx.activity.contextaware.c;
import dl.g;

abstract class e4 extends AtHomeInsightsDetailTabActivity {

    /* renamed from: i2  reason: collision with root package name */
    private boolean f36818i2 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            e4.this.r2();
        }
    }

    e4() {
        o2();
    }

    private void o2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void r2() {
        if (!this.f36818i2) {
            this.f36818i2 = true;
            ((g3) ((dl.c) g.a(this)).Q()).M0((DpiDateModeSelectActivity) g.a(this));
        }
    }
}
