package com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts;

import android.content.Context;
import androidx.activity.contextaware.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.insights.AtHomeInsightsActivity;
import dl.g;

abstract class a extends AtHomeInsightsActivity {

    /* renamed from: i2  reason: collision with root package name */
    private boolean f37802i2 = false;

    /* renamed from: com.tplink.apps.feature.parentalcontrols.onthego.view.inisghts.a$a  reason: collision with other inner class name */
    class C0333a implements c {
        C0333a() {
        }

        public void a(Context context) {
            a.this.r2();
        }
    }

    a() {
        o2();
    }

    private void o2() {
        B(new C0333a());
    }

    /* access modifiers changed from: protected */
    public void r2() {
        if (!this.f37802i2) {
            this.f37802i2 = true;
            ((z) ((dl.c) g.a(this)).Q()).s((OnTheGoInsightsActivity) g.a(this));
        }
    }
}
