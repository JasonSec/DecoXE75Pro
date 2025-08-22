package com.tplink.libtpinappmessaging.cloud.nbu.bean.iam;

import java.io.Serializable;
import java.util.Objects;

public class TokenInfo implements Serializable {
    private String token;
    private Long ttl;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.token, ((TokenInfo) obj).token);
    }

    public String getToken() {
        return this.token;
    }

    public Long getTtl() {
        return this.ttl;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.token});
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setTtl(Long l10) {
        this.ttl = l10;
    }
}
