package com.tplink.apps.feature.smart.management.client.view;

import android.content.Context;
import androidx.activity.contextaware.c;
import dl.g;

abstract class l extends SmartClientBaseActivity {

    /* renamed from: v1  reason: collision with root package name */
    private boolean f40307v1 = false;

    class a implements c {
        a() {
        }

        public void a(Context context) {
            l.this.j2();
        }
    }

    l() {
        g2();
    }

    private void g2() {
        B(new a());
    }

    /* access modifiers changed from: protected */
    public void j2() {
        if (!this.f40307v1) {
            this.f40307v1 = true;
            ((f3) ((dl.c) g.a(this)).Q()).i1((SmartLockActivity) g.a(this));
        }
    }
}
