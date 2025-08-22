package com.tplink.apps.feature.smart.management.client.view;

import android.content.Context;
import androidx.activity.contextaware.c;
import dl.g;

abstract class j extends SmartClientBaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    private boolean f40297v1 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            j.this.j2();
        }
    }

    j() {
        g2();
    }

    private void g2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (!this.f40297v1) {
            this.f40297v1 = true;
            ((x2) ((dl.c) g.a(this)).Q()).k1((SmartLightStripActivity) g.a(this));
        }
    }
}
