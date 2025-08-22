package com.tplink.tpm5.component.more.wireless.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.m0;
import com.tplink.apps.network.manager.model.GenericDevice;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.bo.device.WlanCertInfoBean;
import com.tplink.tpm5.component.core.h;
import com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean;
import com.tplink.tpm5.component.more.wireless.repository.e;
import java.util.Iterator;
import java.util.List;
import ld.b;

public class b0 extends h {

    /* renamed from: e  reason: collision with root package name */
    private final com.tplink.tpm5.component.more.afc.repository.h f71712e = ((com.tplink.tpm5.component.more.afc.repository.h) t.a(this.f60585c, com.tplink.tpm5.component.more.afc.repository.h.class));

    /* renamed from: f  reason: collision with root package name */
    private final e f71713f = ((e) t.a(this.f60585c, e.class));

    public b0(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
    }

    public LiveData<AfcSettingBean> c() {
        return this.f71712e.m();
    }

    public String d() {
        List<Integer> list;
        WlanCertInfoBean T;
        Iterator<GenericDevice> it2 = this.f60585c.i().iterator();
        while (true) {
            if (!it2.hasNext()) {
                list = null;
                break;
            }
            GenericDevice next = it2.next();
            if (b.q0(next) && (T = b.T(next)) != null && !T.getRecommendChannelList().isEmpty()) {
                list = T.getRecommendChannelList();
                break;
            }
        }
        if (list == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (i10 == list.size() - 1) {
                sb2.append(list.get(i10));
            } else {
                sb2.append(list.get(i10));
                sb2.append(", ");
            }
        }
        return sb2.toString();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r0 = c().f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean e() {
        /*
            r3 = this;
            com.tplink.libtpnetwork.mesh.context.c r0 = r3.f60585c
            boolean r0 = r0.k9()
            r1 = 0
            if (r0 == 0) goto L_0x0026
            com.tplink.tpm5.component.more.afc.repository.h r0 = r3.f71712e
            boolean r0 = r0.r()
            if (r0 == 0) goto L_0x0026
            androidx.lifecycle.LiveData r0 = r3.c()
            java.lang.Object r0 = r0.f()
            com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean r0 = (com.tplink.tpm5.component.more.afc.repository.bo.AfcSettingBean) r0
            if (r0 == 0) goto L_0x0026
            java.lang.String r2 = "re"
            boolean r0 = r0.isWireless6gSyncAfc(r2)
            if (r0 == 0) goto L_0x0026
            r1 = 1
        L_0x0026:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wireless.viewmodel.b0.e():boolean");
    }

    public boolean f() {
        AfcSettingBean f10;
        if (!this.f60585c.k9() || !this.f71712e.r() || (f10 = c().f()) == null) {
            return false;
        }
        return f10.isWireless6gSyncAfc("gw");
    }

    public boolean g(Integer num, Integer num2) {
        return this.f71713f.B(num, num2);
    }
}
