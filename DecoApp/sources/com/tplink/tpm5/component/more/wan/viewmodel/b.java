package com.tplink.tpm5.component.more.wan.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.apps.extensions.resource.k;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.wan.repository.bo.CellularWanBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.CellularWanResult;

public class b extends p0<CellularWanBean> {
    public b(@NonNull Application application, m0 m0Var, c cVar) {
        super(application, m0Var, cVar);
        this.f70836g.r(this.f70834e.B(), new a(this));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(k kVar) {
        if (kVar != null && kVar.c() != null) {
            this.f70836g.n((CellularWanBean) kVar.c());
        }
    }

    public void H() {
        this.f70834e.A().subscribe();
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.graphics.drawable.Drawable I(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            int r1 = r4.hashCode()
            r2 = -1
            switch(r1) {
                case -1609594047: goto L_0x002f;
                case -1548612125: goto L_0x0024;
                case 270940796: goto L_0x0019;
                case 1312626016: goto L_0x000e;
                default: goto L_0x000c;
            }
        L_0x000c:
            r4 = r2
            goto L_0x0039
        L_0x000e:
            java.lang.String r1 = "stand_by"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x0017
            goto L_0x000c
        L_0x0017:
            r4 = 3
            goto L_0x0039
        L_0x0019:
            java.lang.String r1 = "disabled"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x0022
            goto L_0x000c
        L_0x0022:
            r4 = 2
            goto L_0x0039
        L_0x0024:
            java.lang.String r1 = "offline"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x002d
            goto L_0x000c
        L_0x002d:
            r4 = 1
            goto L_0x0039
        L_0x002f:
            java.lang.String r1 = "enabled"
            boolean r4 = r4.equals(r1)
            if (r4 != 0) goto L_0x0038
            goto L_0x000c
        L_0x0038:
            r4 = 0
        L_0x0039:
            switch(r4) {
                case 0: goto L_0x004a;
                case 1: goto L_0x0046;
                case 2: goto L_0x0042;
                case 3: goto L_0x003e;
                default: goto L_0x003c;
            }
        L_0x003c:
            r4 = r2
            goto L_0x004d
        L_0x003e:
            r4 = 2131233071(0x7f08092f, float:1.808227E38)
            goto L_0x004d
        L_0x0042:
            r4 = 2131233066(0x7f08092a, float:1.808226E38)
            goto L_0x004d
        L_0x0046:
            r4 = 2131233070(0x7f08092e, float:1.8082267E38)
            goto L_0x004d
        L_0x004a:
            r4 = 2131233068(0x7f08092c, float:1.8082263E38)
        L_0x004d:
            if (r4 == r2) goto L_0x0058
            android.app.Application r0 = r3.getApplication()
            android.graphics.drawable.Drawable r4 = e.a.b(r0, r4)
            return r4
        L_0x0058:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.more.wan.viewmodel.b.I(java.lang.String):android.graphics.drawable.Drawable");
    }

    public String J(String str) {
        Application application;
        int i10;
        if (str == null) {
            return null;
        }
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1609594047:
                if (str.equals(CellularWanResult.CellularWanStatus.ENABLED)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1548612125:
                if (str.equals("offline")) {
                    c10 = 1;
                    break;
                }
                break;
            case 270940796:
                if (str.equals(CellularWanResult.CellularWanStatus.DISABLED)) {
                    c10 = 2;
                    break;
                }
                break;
            case 1312626016:
                if (str.equals(CellularWanResult.CellularWanStatus.STAND_BY)) {
                    c10 = 3;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                application = getApplication();
                i10 = R.string.cpe_cellular_wan_status_inuse;
                break;
            case 1:
                application = getApplication();
                i10 = R.string.common_offline;
                break;
            case 2:
                application = getApplication();
                i10 = R.string.common_off;
                break;
            case 3:
                application = getApplication();
                i10 = R.string.cpe_cellular_wan_status_standby;
                break;
            default:
                return null;
        }
        return application.getString(i10);
    }
}
