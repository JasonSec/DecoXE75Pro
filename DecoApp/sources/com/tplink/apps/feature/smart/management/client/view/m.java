package com.tplink.apps.feature.smart.management.client.view;

import android.content.Context;
import androidx.activity.contextaware.c;
import dl.g;

abstract class m extends SmartClientBaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    private boolean f40314v1 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            m.this.j2();
        }
    }

    m() {
        g2();
    }

    private void g2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (!this.f40314v1) {
            this.f40314v1 = true;
            ((h3) ((dl.c) g.a(this)).Q()).S0((SmartOccupancyTagActivity) g.a(this));
        }
    }
}
