package com.tplink.libtpnetwork.mesh.repository.bo.negotiation.params;

import com.tplink.libtpnetwork.mesh.repository.bo.EnumUserRole;

public class NegotiationParams {
    private EnumUserRole role;
    private String username;

    public NegotiationParams() {
        this.role = EnumUserRole.ROLE_OWNER;
    }

    public NegotiationParams(EnumUserRole enumUserRole) {
        EnumUserRole enumUserRole2 = EnumUserRole.ROLE_OWNER;
        this.role = enumUserRole;
    }

    public NegotiationParams(EnumUserRole enumUserRole, String str) {
        EnumUserRole enumUserRole2 = EnumUserRole.ROLE_OWNER;
        this.role = enumUserRole;
        this.username = str;
    }

    public EnumUserRole getRole() {
        return this.role;
    }

    public String getUsername() {
        return this.username;
    }

    public void setRole(EnumUserRole enumUserRole) {
        this.role = enumUserRole;
    }

    public void setUsername(String str) {
        this.username = str;
    }
}
