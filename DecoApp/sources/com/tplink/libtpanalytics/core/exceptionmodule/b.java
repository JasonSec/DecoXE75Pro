package com.tplink.libtpanalytics.core.exceptionmodule;

import com.tplink.libtpanalytics.bean.ExceptionParams;
import com.tplink.libtpanalytics.core.exceptionmodule.a;
import com.tplink.libtpanalytics.core.f;
import java.lang.Thread;
import qc.e;

public class b extends com.tplink.libtpanalytics.core.a {

    /* renamed from: b  reason: collision with root package name */
    private a f55165b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public rc.b f55166c;

    /* renamed from: d  reason: collision with root package name */
    private a.C0438a f55167d;

    class a implements a.C0438a {
        a() {
        }

        public void a(String str) {
            wc.b bVar = new wc.b(f.f55176h, b.this.f55134a);
            bVar.e(new ExceptionParams(str, (System.currentTimeMillis() / 1000) + ""));
            vc.b b10 = wc.a.b(bVar);
            if (b10 != null) {
                b.this.f55166c.b(b10);
            }
        }
    }

    public b(e eVar, rc.b bVar) {
        super(eVar);
        a aVar = new a();
        this.f55167d = aVar;
        this.f55166c = bVar;
        this.f55165b = new a(aVar);
    }

    /* access modifiers changed from: protected */
    public void a(boolean z10) {
        if (!z10) {
            Thread.setDefaultUncaughtExceptionHandler((Thread.UncaughtExceptionHandler) null);
        }
    }
}
