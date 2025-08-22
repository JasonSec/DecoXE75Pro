package com.tplink.apps.feature.smart.management.client.view;

import android.content.Context;
import androidx.activity.contextaware.c;
import dl.g;

abstract class i extends SmartClientBaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    private boolean f40292v1 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            i.this.j2();
        }
    }

    i() {
        g2();
    }

    private void g2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (!this.f40292v1) {
            this.f40292v1 = true;
            ((g2) ((dl.c) g.a(this)).Q()).i0((SmartLightActivity) g.a(this));
        }
    }
}
