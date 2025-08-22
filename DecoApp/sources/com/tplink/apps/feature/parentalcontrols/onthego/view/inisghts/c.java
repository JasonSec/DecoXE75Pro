package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import android.content.Context;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsDetailTabActivity;
import dl.g;

abstract class c extends AtHomeInsightsDetailTabActivity {

    /* renamed from: i2  reason: collision with root package name */
    private boolean f37806i2 = false;

    class a implements androidx.activity.contextaware.c {
        a() {
        }

        public void a(Context context) {
            c.this.r2();
        }
    }

    c() {
        o2();
    }

    private void o2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void r2() {
        if (!this.f37806i2) {
            this.f37806i2 = true;
            ((c0) ((dl.c) g.a(this)).Q()).o1((OnTheGoInsightsWebsitesActivity) g.a(this));
        }
    }
}
