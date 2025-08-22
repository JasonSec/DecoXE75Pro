package com.tplink.tpm5.component.network.scan.repository.bo;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AviraScanType {
    public static final String CLIENT_SECURITY = "client_security";
    public static final String NETWORK_QUALITY = "network_quality";
    public static final String NETWORK_SECURITY = "network_security";
}
