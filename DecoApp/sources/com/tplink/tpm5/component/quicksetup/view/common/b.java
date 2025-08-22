package com.tplink.tpm5.component.quicksetup.view.common;

import android.view.View;
import sb.c;
import sb.d;

public abstract class b implements View.OnClickListener {

    /* renamed from: c  reason: collision with root package name */
    private static final int f77869c = 200;

    /* renamed from: a  reason: collision with root package name */
    private long f77870a;

    /* renamed from: b  reason: collision with root package name */
    private c f77871b;

    public abstract void a(View view);

    public void onClick(View view) {
        if (this.f77871b == null) {
            this.f77871b = new c();
        }
        if (!this.f77871b.b(d.b("com/tplink/tpm5/component/quicksetup/view/common/OnMultiClickListener", "onClick", new Object[]{view}))) {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f77870a >= 200) {
                this.f77870a = currentTimeMillis;
                a(view);
            }
        }
    }
}
