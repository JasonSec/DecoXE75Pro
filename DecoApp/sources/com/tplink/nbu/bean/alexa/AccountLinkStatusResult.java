package com.tplink.nbu.bean.alexa;

public class AccountLinkStatusResult {
    private AppToAppLinking appToAppLinking;
    private String authorizationUrl;
    private boolean linkStatus;

    public static class Android {
        private String appToAppLinkingUrl;

        public String getAppToAppLinkingUrl() {
            return this.appToAppLinkingUrl;
        }

        public void setAppToAppLinkingUrl(String str) {
            this.appToAppLinkingUrl = str;
        }
    }

    public static class AppToAppLinking {

        /* renamed from: android  reason: collision with root package name */
        private Android f57365android;

        public Android getAndroid() {
            return this.f57365android;
        }

        public void setAndroid(Android android2) {
            this.f57365android = android2;
        }
    }

    public AppToAppLinking getAppToAppLinking() {
        return this.appToAppLinking;
    }

    public String getAppToAppLinkingUrl() {
        AppToAppLinking appToAppLinking2 = this.appToAppLinking;
        if (appToAppLinking2 == null || appToAppLinking2.getAndroid() == null) {
            return null;
        }
        return this.appToAppLinking.getAndroid().getAppToAppLinkingUrl();
    }

    public String getAuthorizationUrl() {
        return this.authorizationUrl;
    }

    public boolean isLinkStatus() {
        return this.linkStatus;
    }

    public void setAppToAppLinking(AppToAppLinking appToAppLinking2) {
        this.appToAppLinking = appToAppLinking2;
    }

    public void setAuthorizationUrl(String str) {
        this.authorizationUrl = str;
    }

    public void setLinkStatus(boolean z10) {
        this.linkStatus = z10;
    }
}
