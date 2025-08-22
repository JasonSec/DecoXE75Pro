package com.tplink.apps.feature.smart.management.client.view;

import android.content.Context;
import androidx.activity.contextaware.c;
import dl.g;

abstract class o extends SmartClientBaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    private boolean f40325v1 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            o.this.j2();
        }
    }

    o() {
        g2();
    }

    private void g2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (!this.f40325v1) {
            this.f40325v1 = true;
            ((e4) ((dl.c) g.a(this)).Q()).g1((SmartSwitchActivity) g.a(this));
        }
    }
}
