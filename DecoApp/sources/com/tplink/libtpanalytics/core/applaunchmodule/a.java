package com.tplink.libtpanalytics.core.applaunchmodule;

import android.text.TextUtils;
import com.tplink.libtpanalytics.bean.AppUpdateParams;
import com.tplink.libtpanalytics.bean.OSUpdateParams;
import com.tplink.libtpanalytics.utils.l;
import qc.e;
import qc.f;
import rc.b;

public class a extends com.tplink.libtpanalytics.core.a {

    /* renamed from: b  reason: collision with root package name */
    private b f55135b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f55136c = false;

    public a(e eVar, b bVar) {
        super(eVar);
        this.f55135b = bVar;
    }

    private void b() {
        f.a().d();
        vc.b b10 = wc.a.b(new wc.b(com.tplink.libtpanalytics.core.f.f55183o, this.f55134a));
        if (b10 != null) {
            this.f55135b.c(b10);
        }
    }

    private void c() {
        String v10 = l.y(this.f55134a.c()).v();
        String e10 = this.f55134a.e().e();
        if (TextUtils.isEmpty(v10)) {
            l.y(this.f55134a.c()).D(e10);
        } else if (!v10.equals(e10)) {
            l.y(this.f55134a.c()).D(e10);
            wc.b bVar = new wc.b("app_update", this.f55134a);
            bVar.e(new AppUpdateParams(v10));
            vc.b b10 = wc.a.b(bVar);
            if (b10 != null) {
                this.f55135b.d(b10);
            }
        }
    }

    private void d() {
        String z10 = l.y(this.f55134a.c()).z();
        String k10 = this.f55134a.e().k();
        if (TextUtils.isEmpty(z10)) {
            l.y(this.f55134a.c()).G(k10);
        } else if (!z10.equals(k10)) {
            l.y(this.f55134a.c()).G(k10);
            wc.b bVar = new wc.b(com.tplink.libtpanalytics.core.f.f55182n, this.f55134a);
            bVar.e(new OSUpdateParams(z10));
            vc.b b10 = wc.a.b(bVar);
            if (b10 != null) {
                this.f55135b.h(b10);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void a(boolean z10) {
        super.a(z10);
        this.f55136c = z10;
    }

    public void e() {
        if (this.f55136c) {
            b();
            d();
            c();
        }
    }
}
