package com.tplink.tpm5.component.account.iac.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface IAMPageId {
    public static final String PAGE_AP_ONBOARDING_DONE = "deco_ap_onboarding_done";
    public static final String PAGE_AVIRA_REPORT = "deco_report_avira";
    public static final String PAGE_DPI_REPORT = "deco_report_dpi";
    public static final String PAGE_HOME = "deco_pageid_home";
    public static final String PAGE_HOMECARE = "deco_pageid_homecare";
    public static final String PAGE_HOME_SHIELD = "deco_pageid_home_shield";
    public static final String PAGE_MORE = "deco_pageid_more";
    public static final String PAGE_RE_ONBOARDING_DONE = "deco_re_onboarding_done";
    public static final String PAGE_SD_REPORT = "deco_report_sd";
    public static final String PAGE_SECURITY = "deco_pageid_security";
    public static final String PAGE_SIDEBAR = "deco_pageid_sidebar";
    public static final String PAGE_SMART = "deco_pageid_smart_action";
    public static final String PAGE_TM_REPORT = "deco_report_tm";
}
