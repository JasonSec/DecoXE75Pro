package com.tplink.tpm5.component.more.macclone.bean;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.tpm5.component.network.client.repository.bo.ClientBean;

public class MacCloneClientBean extends ClientBean {
    private ClientSampleModel clientModel;
    private boolean isSelected = false;

    public MacCloneClientBean(ClientBean clientBean) {
        setIp(clientBean.getIp());
        setMac(clientBean.getMac());
        setName(clientBean.getName());
        setClientType(clientBean.getClientType());
        setOnline(Boolean.valueOf(clientBean.isOnline()));
        setOwnerId(clientBean.getOwnerId());
        setEnablePriority(clientBean.isEnablePriority());
        setRemainTime(clientBean.getRemainTime());
        setUserSetNameType(clientBean.isUserSetNameType());
    }

    public ClientSampleModel getClientModel() {
        return this.clientModel;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void setClientModel(ClientSampleModel clientSampleModel) {
        this.clientModel = clientSampleModel;
    }

    public void setSelected(boolean z10) {
        this.isSelected = z10;
    }
}
