package com.tplink.apps.feature.parentalcontrols.onthego.view.profile;

import android.content.Context;
import androidx.activity.contextaware.c;
import com.tplink.apps.feature.parentalcontrols.athome.view.profile.AtHomeProfileInfoActivity;
import dl.g;

abstract class d extends AtHomeProfileInfoActivity {

    /* renamed from: v1  reason: collision with root package name */
    private boolean f37977v1 = false;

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
        if (!this.f37977v1) {
            this.f37977v1 = true;
            ((l1) ((dl.c) g.a(this)).Q()).g((OnTheGoProfileInfoActivity) g.a(this));
        }
    }
}
