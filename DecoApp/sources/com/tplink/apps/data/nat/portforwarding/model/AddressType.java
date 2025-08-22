package com.tplink.apps.data.nat.portforwarding.model;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/tplink/apps/data/nat/portforwarding/model/AddressType;", "", "addressType", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getAddressType", "()Ljava/lang/String;", "IP_ADDRESS", "MAC_ADDRESS", "nat_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum AddressType {
    IP_ADDRESS("ip_address"),
    MAC_ADDRESS("mac_address");
    
    @NotNull
    private final String addressType;

    private AddressType(String str) {
        this.addressType = str;
    }

    @NotNull
    public final String getAddressType() {
        return this.addressType;
    }
}
