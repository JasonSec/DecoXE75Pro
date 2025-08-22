package com.amazon.identity.auth.device.utils;

public final class LWAConstants {

    /* renamed from: a  reason: collision with root package name */
    public static final String f17942a = "com.amazon.identity.auth.device.authorization";

    /* renamed from: b  reason: collision with root package name */
    public static final String f17943b = "InteractiveRequestType";

    /* renamed from: c  reason: collision with root package name */
    public static final String f17944c = "com.amazon.identity.auth.device.authorization.request.authorize";

    public enum AUTHORIZE_BUNDLE_KEY {
        REGION("com.amazon.identity.auth.device.authorization.region"),
        RETURN_ACCESS_TOKEN("com.amazon.identity.auth.device.authorization.returnAccessToken"),
        STAGE("com.amazon.identity.auth.device.authorization.stage"),
        SHOW_PROGRESS("com.amazon.identity.auth.device.authorizationshowProgress");
        
        public final String val;

        private AUTHORIZE_BUNDLE_KEY(String str) {
            this.val = str;
        }
    }

    public enum PROFILE_BUNDLE_KEY {
        FAIL_ON_INSUFFICIENT_SCOPE("com.amazon.identity.auth.device.authorization.failOnInsufficientScope");
        
        public final String val;

        private PROFILE_BUNDLE_KEY(String str) {
            this.val = str;
        }
    }
}
