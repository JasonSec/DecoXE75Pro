package com.tplink.libtpnetwork.cloud.basic.bean;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.SOURCE)
public @interface CloudNotificationMsgType {
    public static final String ABNORMAL_LOGIN = "abnormalLogin";
    public static final String ANNOUNCEMENT = "announcement";
    public static final String BRAND_PROMOTION = "brandPromotion";
    public static final String CAMERA_SECURITY = "camera_security_notify";
    public static final String EXTRA_TIME_EVENT = "MORE_INTERNET_TIME";
    public static final String HOME_CARE_MORE_INTERNET_TIME = "Deco.HomeCareMoreInternetTime";
    public static final String HOME_CARE_WEBSITE_ACCESS_REQUEST = "Deco.HomeCareWebSiteAccessRequest";
    public static final String KIDS_CERTIFICATE_EXPIRED = "KIDS_CERTIFICATE_EXPIRED";
    public static final String KIDS_ONLINE_STATUS = "KIDS_ONLINE_STATUS";
    public static final String MARKET_PROMOTION = "marketPromotion";
    public static final String MONTH_REPORT = "MONTH_REPORT";
    public static final String NEW_DEVICE_JOINED = "new_client_notify";
    public static final String OTHER = "other";
    public static final String RELIEVE_APP_LIMIT = "RELIEVE_APP_LIMIT";
    public static final String RENEWAL_FAIL = "Deco.RenewalFail";
    public static final String REQUEST_SCREEN_TIME = "REQUEST_SCREEN_TIME";
    public static final String SECURITY_EVENTS = "SECURITY_EVENTS";
    public static final String SKIP_TIME_CONTROL = "SKIP_TIME_CONTROL";
    public static final String SUBSCRIPTION_EXPIRED = "SUBSCRIPTION_EXPIRED";
    public static final String UNLOCK_TERMINAL = "UNLOCK_TERMINAL";
    public static final String USER_RESEARCH = "userResearch";
    public static final String WEBSITE_ACCESS_EVENT = "WEBSITE_ACCESS_REQUEST";
    public static final String WEEK_REPORT = "WEEK_REPORT";
}
