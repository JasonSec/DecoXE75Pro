package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;

public class c0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.afc.repository.h f71717e = ((com.tplink.tpm5.component.more.afc.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.afc.repository.h.class));

    public c0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public LiveData<AfcSettingBean> c() {
        return this.f71717e.m();
    }

    public void d() {
        this.f71717e.l().subscribe();
    }

    public boolean e() {
        return this.f60585c.U0() && this.f71717e.r();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r0 = c().f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean f() {
        /*
            r3 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            boolean r0 = r0.k9()
            r1 = 0
            if (r0 == 0) goto L_0x002c
            com.tplink.tpm5.component.more.afc.repository.h r0 = r3.f71717e
            boolean r0 = r0.r()
            if (r0 == 0) goto L_0x002c
            androidx.lifecycle.LiveData r0 = r3.c()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean r0 = (com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean) r0
            if (r0 == 0) goto L_0x002c
            boolean r2 = r0.isEnable()
            if (r2 != 0) goto L_0x002c
            java.lang.String r2 = "gw"
            boolean r0 = r0.isWireless6gSyncAfc(r2)
            if (r0 == 0) goto L_0x002c
            r1 = 1
        L_0x002c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.c0.f():boolean");
    }
}
