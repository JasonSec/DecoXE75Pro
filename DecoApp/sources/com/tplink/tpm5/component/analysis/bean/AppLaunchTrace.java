package com.tplink.tpm5.component.analysis.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface AppLaunchTrace {
    public static final String EVENT_DASHBOARD = "dashboard";
    public static final String EVENT_LAUNCH = "launch";
    public static final String EVENT_LOGIN = "manual_login";
    public static final String EVENT_NETWORK = "network";
    public static final String EVENT_NETWORK_LIST = "network_list";
    public static final String EVENT_NETWORK_SWITCH = "event_network_switch";
    public static final String EVENT_TMP = "tmp";
}
