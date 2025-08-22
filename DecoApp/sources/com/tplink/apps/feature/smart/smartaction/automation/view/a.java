package com.tplink.apps.feature.smart.smartaction.automation.view;

import android.content.Context;
import androidx.activity.contextaware.c;
import com.tplink.apps.feature.smart.smartaction.base.view.base.SmartBaseHistoryActivity;
import dl.g;

abstract class a extends SmartBaseHistoryActivity {

    /* renamed from: b1  reason: collision with root package name */
    private boolean f42388b1 = false;

    /* renamed from: com.tplink.apps.feature.smart.smartaction.automation.view.a$a  reason: collision with other inner class name */
    class C0356a implements c {
        C0356a() {
        }

        public void a(Context context) {
            a.this.j2();
        }
    }

    a() {
        g2();
    }

    private void g2() {
        B(new C0356a());
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (!this.f42388b1) {
            this.f42388b1 = true;
            ((i) ((dl.c) g.a(this)).Q()).d((SmartAutomationHistoryActivity) g.a(this));
        }
    }
}
