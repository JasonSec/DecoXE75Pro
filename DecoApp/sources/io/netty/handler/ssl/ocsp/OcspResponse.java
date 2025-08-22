package io.netty.handler.ssl.ocsp;

import io.netty.util.internal.ObjectUtil;
import java.util.Date;

public class OcspResponse {
    private final Date nextUpdate;
    private final Status status;
    private final Date thisUpdate;

    public enum Status {
        VALID,
        REVOKED,
        UNKNOWN
    }

    public OcspResponse(Status status2, Date date, Date date2) {
        this.status = (Status) ObjectUtil.checkNotNull(status2, "Status");
        this.thisUpdate = (Date) ObjectUtil.checkNotNull(date, "ThisUpdate");
        this.nextUpdate = (Date) ObjectUtil.checkNotNull(date2, "NextUpdate");
    }

    public Date nextUpdate() {
        return this.nextUpdate;
    }

    public Status status() {
        return this.status;
    }

    public Date thisUpdate() {
        return this.thisUpdate;
    }

    public String toString() {
        return "OcspResponse{status=" + this.status + ", thisUpdate=" + this.thisUpdate + ", nextUpdate=" + this.nextUpdate + '}';
    }
}
