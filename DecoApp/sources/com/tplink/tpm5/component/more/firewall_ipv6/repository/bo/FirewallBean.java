package com.tplink.tpm5.component.more.firewall_ipv6.repository.bo;

import com.google.gson.annotations.JsonAdapter;
import com.tplink.libtpnetwork.mesh.repository.bo.Base64TypeAdapter;
import com.tplink.tpm5.component.more.portforwarding.repository.bo.EnumTMPPortForwardingProtocol;
import java.io.Serializable;

public class FirewallBean implements Serializable {

    /* renamed from: id  reason: collision with root package name */
    private String f62798id;

    /* renamed from: ip  reason: collision with root package name */
    private String f62799ip;
    @JsonAdapter(Base64TypeAdapter.class)
    private String name;
    private Integer port;
    private EnumTMPPortForwardingProtocol protocol;

    public FirewallBean() {
    }

    public FirewallBean(String str) {
        this.f62798id = str;
    }

    public String getId() {
        return this.f62798id;
    }

    public String getIp() {
        return this.f62799ip;
    }

    public String getName() {
        return this.name;
    }

    public Integer getPort() {
        return this.port;
    }

    public int getPortValue() {
        Integer num = this.port;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public EnumTMPPortForwardingProtocol getProtocol() {
        return this.protocol;
    }

    public void setId(String str) {
        this.f62798id = str;
    }

    public void setIp(String str) {
        this.f62799ip = str;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPort(Integer num) {
        this.port = num;
    }

    public void setProtocol(EnumTMPPortForwardingProtocol enumTMPPortForwardingProtocol) {
        this.protocol = enumTMPPortForwardingProtocol;
    }
}
