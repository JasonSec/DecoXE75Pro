package com.tplink.tpm5.component.network.client.bean;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.iot.client.model.base.IotClientBean;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;
import java.io.Serializable;

public class SelectClientBean implements Serializable {
    private ClientBean clientBean;
    private ClientSampleModel clientModel;
    private IotClientBean iotDeviceBean;
    private boolean isDisabled;
    private boolean isIotClient = true;
    private boolean isSelected;

    public SelectClientBean(IotClientBean iotClientBean, ClientSampleModel clientSampleModel) {
        this.iotDeviceBean = iotClientBean;
        this.clientModel = clientSampleModel;
    }

    public SelectClientBean(ClientBean clientBean2, ClientSampleModel clientSampleModel) {
        this.clientBean = clientBean2;
        this.clientModel = clientSampleModel;
    }

    public SelectClientBean(ClientBean clientBean2, boolean z10, ClientSampleModel clientSampleModel) {
        this.clientBean = clientBean2;
        this.isDisabled = z10;
        this.clientModel = clientSampleModel;
    }

    public ClientBean getClientBean() {
        return this.clientBean;
    }

    public ClientSampleModel getClientModel() {
        return this.clientModel;
    }

    public IotClientBean getIotDeviceBean() {
        return this.iotDeviceBean;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.iotDeviceBean;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getMac() {
        /*
            r1 = this;
            boolean r0 = r1.isIotClient
            if (r0 == 0) goto L_0x000d
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r1.iotDeviceBean
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = com.tplink.tpm5.util.extensions.ExtensionsKt.o(r0)
            return r0
        L_0x000d:
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r0 = r1.clientBean
            java.lang.String r0 = r0.getMac()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.bean.SelectClientBean.getMac():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.iotDeviceBean;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String getName() {
        /*
            r1 = this;
            boolean r0 = r1.isIotClient
            if (r0 == 0) goto L_0x000d
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r1.iotDeviceBean
            if (r0 == 0) goto L_0x000d
            java.lang.String r0 = r0.getName()
            return r0
        L_0x000d:
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r0 = r1.clientBean
            java.lang.String r0 = r0.getName()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.bean.SelectClientBean.getName():java.lang.String");
    }

    public boolean isDisabled() {
        return this.isDisabled;
    }

    public boolean isIotClient() {
        return this.isIotClient;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.iotDeviceBean;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isOnline() {
        /*
            r1 = this;
            boolean r0 = r1.isIotClient
            if (r0 == 0) goto L_0x000d
            com.tplink.apps.data.iot.client.model.base.IotClientBean r0 = r1.iotDeviceBean
            if (r0 == 0) goto L_0x000d
            boolean r0 = r0.isOnline()
            return r0
        L_0x000d:
            com.tplink.tpm5.component.network.client.repository.bo.ClientBean r0 = r1.clientBean
            boolean r0 = r0.isOnline()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.client.bean.SelectClientBean.isOnline():boolean");
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setClientBean(ClientBean clientBean2) {
        this.clientBean = clientBean2;
    }

    public void setClientModel(ClientSampleModel clientSampleModel) {
        this.clientModel = clientSampleModel;
    }

    public void setDisabled(boolean z10) {
        this.isDisabled = z10;
    }

    public void setIotClient(boolean z10) {
        this.isIotClient = z10;
    }

    public void setIotDeviceBean(IotClientBean iotClientBean) {
        this.iotDeviceBean = iotClientBean;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }
}
