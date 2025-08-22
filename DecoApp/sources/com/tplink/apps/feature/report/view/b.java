package com.tplink.apps.feature.report.view;

import android.content.Context;
import androidx.activity.contextaware.c;
import dl.g;

abstract class b extends HomeCareAviraReportActivity {

    /* renamed from: i1  reason: collision with root package name */
    private boolean f38887i1 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            b.this.j2();
        }
    }

    b() {
        g2();
    }

    private void g2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (!this.f38887i1) {
            this.f38887i1 = true;
            ((c0) ((dl.c) g.a(this)).Q()).f1((HomeCareDpiReportActivity) g.a(this));
        }
    }
}
