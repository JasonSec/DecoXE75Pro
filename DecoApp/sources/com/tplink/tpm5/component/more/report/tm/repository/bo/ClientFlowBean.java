package com.tplink.tpm5.component.more.report.tm.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import java.io.Serializable;

public class ClientFlowBean implements Serializable, Comparable<ClientFlowBean> {
    private long flow;
    private String mac;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;

    public int compareTo(ClientFlowBean clientFlowBean) {
        int i10 = (this.flow > clientFlowBean.getFlow() ? 1 : (this.flow == clientFlowBean.getFlow() ? 0 : -1));
        if (i10 == 0) {
            return 0;
        }
        return i10 > 0 ? -1 : 1;
    }

    public long getFlow() {
        return this.flow;
    }

    public String getMac() {
        return this.mac;
    }

    public String getName() {
        return this.name;
    }

    public void setFlow(long j10) {
        this.flow = j10;
    }

    public void setMac(String str) {
        this.mac = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
