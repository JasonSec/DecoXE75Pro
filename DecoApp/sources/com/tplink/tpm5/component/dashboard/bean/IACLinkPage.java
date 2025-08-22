package com.tplink.tpm5.component.dashboard.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface IACLinkPage {
    public static final String HOMESHIELD_CENTER = "deco_pageid_homeshield_center";
    public static final String HOMESHIELD_PARENTAL_CONTROLS = "deco_pageid_homeshield_parental_controls";
    public static final String HOMESHIELD_SECURITY = "deco_pageid_homeshield_security";
    public static final String THIRD_PARTY_VPN = "deco_pageid_third_party_vpn";
}
