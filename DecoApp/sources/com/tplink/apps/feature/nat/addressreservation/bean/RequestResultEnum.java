package com.tplink.apps.feature.nat.addressreservation.bean;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/tplink/apps/feature/nat/addressreservation/bean/RequestResultEnum;", "", "errorCode", "", "(Ljava/lang/String;II)V", "getErrorCode", "()I", "CONFLICT_LAN_IP", "DISMISS_ORIGIN_MAC", "DISMISS_ORIGIN_IP", "UNKNOWN_ERROR", "SUCCESS", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum RequestResultEnum {
    CONFLICT_LAN_IP(-1),
    DISMISS_ORIGIN_MAC(-2),
    DISMISS_ORIGIN_IP(-3),
    UNKNOWN_ERROR(-4),
    SUCCESS(0);
    
    private final int errorCode;

    private RequestResultEnum(int i10) {
        this.errorCode = i10;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }
}
