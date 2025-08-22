package com.tplink.apps.network.kasa.base.client;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.apps.network.kasa.base.client.klap.l;
import com.tplink.apps.network.kasa.base.common.DeviceContext;
import com.tplink.apps.network.kasa.base.devices.DeviceFactory;
import com.tplink.apps.network.kasa.base.devices.dimmablesmartswitch.TPDimmableSmartSwitchCommand;
import com.tplink.apps.network.kasa.base.devices.light.TPSmartBulbCommand;
import com.tplink.apps.network.kasa.base.devices.smartplug.TPSmartPlugCommand;
import com.tplink.apps.network.kasa.base.protocol.IOTRequest;
import com.tplink.apps.network.kasa.bean.IOTContextImpl;
import com.tplink.apps.network.kasa.bean.UserContext;
import com.tplink.apps.network.kasa.util.d;
import com.tplink.apps.network.kasa.util.g;
import java.util.ArrayList;
import java.util.List;
import la.c;

public class e {
    private void j(IOTRequest iOTRequest, TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommand) {
        String g10 = g(iOTRequest);
        if (!TextUtils.isEmpty(g10)) {
            tPDimmableSmartSwitchCommand.setContext(g10);
        }
    }

    public c<TPDeviceResponse> a(IOTRequest iOTRequest, TPDeviceCommand tPDeviceCommand, boolean z10) {
        i(iOTRequest, tPDeviceCommand, z10);
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        return g.J(iotContext.getDeviceContext().isBleSupport(), false) ? new c(iOTRequest, tPDeviceCommand, iotContext.getDeviceContext().getBleAddress()) : g.J(iotContext.getDeviceContext().getKlap(), false) ? new l(iOTRequest, tPDeviceCommand) : new g(iOTRequest, tPDeviceCommand);
    }

    public c<TPDeviceResponse> b(IOTRequest iOTRequest, TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommand) {
        return c(iOTRequest, tPDimmableSmartSwitchCommand, true);
    }

    public c<TPDeviceResponse> c(IOTRequest iOTRequest, TPDimmableSmartSwitchCommand tPDimmableSmartSwitchCommand, boolean z10) {
        j(iOTRequest, tPDimmableSmartSwitchCommand);
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        return g.J(iotContext.getDeviceContext().isBleSupport(), false) ? new c(iOTRequest, tPDimmableSmartSwitchCommand, iotContext.getDeviceContext().getBleAddress()) : g.J(iotContext.getDeviceContext().getKlap(), false) ? new l(iOTRequest, tPDimmableSmartSwitchCommand) : new g(iOTRequest, tPDimmableSmartSwitchCommand);
    }

    public c<TPDeviceResponse> d(IOTRequest iOTRequest, TPSmartBulbCommand tPSmartBulbCommand) {
        return a(iOTRequest, tPSmartBulbCommand, true);
    }

    public c<TPDeviceResponse> e(IOTRequest iOTRequest, TPSmartPlugCommand tPSmartPlugCommand) {
        return f(iOTRequest, tPSmartPlugCommand, true);
    }

    public c<TPDeviceResponse> f(IOTRequest iOTRequest, TPSmartPlugCommand tPSmartPlugCommand, boolean z10) {
        k(iOTRequest, tPSmartPlugCommand, z10);
        IOTContextImpl iotContext = iOTRequest.getIotContext();
        return g.J(iotContext.getDeviceContext().isBleSupport(), false) ? new c(iOTRequest, tPSmartPlugCommand, iotContext.getDeviceContext().getBleAddress()) : g.J(iotContext.getDeviceContext().getKlap(), false) ? new l(iOTRequest, tPSmartPlugCommand) : new g(iOTRequest, tPSmartPlugCommand);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0007, code lost:
        r0 = r0.getApp();
     */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String g(com.tplink.apps.network.kasa.base.protocol.IOTRequest r4) {
        /*
            r3 = this;
            com.tplink.apps.network.kasa.bean.UserContext r0 = com.tplink.apps.network.kasa.util.d.o0(r4)
            r1 = 0
            if (r0 == 0) goto L_0x0012
            com.tplink.apps.network.kasa.bean.App r0 = r0.getApp()
            if (r0 == 0) goto L_0x0012
            java.lang.String r0 = r0.getAppClientId()
            goto L_0x0013
        L_0x0012:
            r0 = r1
        L_0x0013:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 == 0) goto L_0x002b
            if (r4 != 0) goto L_0x001c
            return r1
        L_0x001c:
            java.lang.String r0 = r4.getSource()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L_0x0027
            return r1
        L_0x0027:
            java.lang.String r0 = r4.getSource()
        L_0x002b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.kasa.base.client.e.g(com.tplink.apps.network.kasa.base.protocol.IOTRequest):java.lang.String");
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String h(IOTRequest iOTRequest) {
        UserContext o02 = d.o0(iOTRequest);
        if (o02 == null) {
            return null;
        }
        return o02.getTerminalId();
    }

    public void i(IOTRequest iOTRequest, TPDeviceCommand tPDeviceCommand, boolean z10) {
        DeviceContext B = d.B(iOTRequest);
        boolean z11 = z10 && DeviceFactory.deviceUsesTerminalID(B.getDeviceType(), B.getDeviceModel());
        String g10 = g(iOTRequest);
        String h10 = h(iOTRequest);
        if (z11 && !TextUtils.isEmpty(g10) && !TextUtils.isEmpty(h10)) {
            tPDeviceCommand.setContext(g10, h10);
        } else if (!TextUtils.isEmpty(g10)) {
            tPDeviceCommand.setContext(g10);
        }
    }

    public void k(IOTRequest iOTRequest, TPSmartPlugCommand tPSmartPlugCommand, boolean z10) {
        DeviceContext B = d.B(iOTRequest);
        boolean z11 = z10 && DeviceFactory.deviceUsesTerminalID(B.getDeviceType(), B.getDeviceModel());
        String g10 = g(iOTRequest);
        String h10 = h(iOTRequest);
        if (g.J(B.isBleSupport(), false)) {
            tPSmartPlugCommand.setContext("00008926-0000-1000-8000-00805f9b34fb");
        } else if (z11 && !TextUtils.isEmpty(g10) && !TextUtils.isEmpty(h10)) {
            tPSmartPlugCommand.setContext(g10, h10);
        } else if (!TextUtils.isEmpty(g10)) {
            tPSmartPlugCommand.setContext(g10);
        }
    }

    public void l(IOTRequest iOTRequest, TPSmartPlugCommand tPSmartPlugCommand) {
        String g10 = g(iOTRequest);
        ArrayList arrayList = new ArrayList();
        arrayList.add(iOTRequest.getIotContext().getDeviceContext().getDeviceId());
        tPSmartPlugCommand.setContext(g10, (List<String>) arrayList);
    }
}
