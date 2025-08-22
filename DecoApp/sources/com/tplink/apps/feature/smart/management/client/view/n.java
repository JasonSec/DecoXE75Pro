package com.tplink.apps.feature.smart.management.client.view;

import android.content.Context;
import androidx.activity.contextaware.c;
import dl.g;

abstract class n extends SmartClientBaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    private boolean f40319v1 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            n.this.j2();
        }
    }

    n() {
        g2();
    }

    private void g2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (!this.f40319v1) {
            this.f40319v1 = true;
            ((q3) ((dl.c) g.a(this)).Q()).A0((SmartSensorActivity) g.a(this));
        }
    }
}
