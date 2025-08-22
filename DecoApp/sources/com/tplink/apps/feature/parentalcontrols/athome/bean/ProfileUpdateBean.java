package com.tplink.apps.feature.parentalcontrols.athome.bean;

import com.tplink.apps.data.client.model.ClientSampleModel;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.g;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class ProfileUpdateBean implements Serializable {
    private static final long serialVersionUID = -5536730866445527384L;
    private g.a avatar;
    private ClientSampleModel client;
    private List<ClientSampleModel> clients;
    private int dataType;
    private a ownerBean;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DataType {
        public static final int DATA_ADD_ACTION = 2;
        public static final int DATA_CLIENT = 1;
        public static final int DATA_PROFILE_TITLE = 0;
    }

    public ProfileUpdateBean() {
    }

    public ProfileUpdateBean(int i10) {
        this.dataType = i10;
    }

    public g.a getAvatar() {
        return this.avatar;
    }

    public ClientSampleModel getClient() {
        return this.client;
    }

    public List<ClientSampleModel> getClients() {
        return this.clients;
    }

    public int getDataType() {
        return this.dataType;
    }

    public a getOwnerBean() {
        return this.ownerBean;
    }

    public String getOwnerId() {
        a aVar = this.ownerBean;
        if (aVar == null) {
            return null;
        }
        return aVar.g0();
    }

    public String getProfileName() {
        a aVar = this.ownerBean;
        if (aVar == null) {
            return null;
        }
        return aVar.getName();
    }

    public void setAvatar(g.a aVar) {
        this.avatar = aVar;
    }

    public void setClient(ClientSampleModel clientSampleModel) {
        this.client = clientSampleModel;
    }

    public void setClients(List<ClientSampleModel> list) {
        this.clients = list;
    }

    public void setDataType(int i10) {
        this.dataType = i10;
    }

    public void setOwnerBean(a aVar) {
        this.ownerBean = aVar;
    }
}
