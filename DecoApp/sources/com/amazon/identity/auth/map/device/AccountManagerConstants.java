package com.amazon.identity.auth.map.device;

import com.amazon.identity.auth.device.authorization.n;

public final class AccountManagerConstants {
    public static final int A = 100;
    public static final int B = 200;
    public static final String C = "di.dms.type";
    public static final String D = "di.dms.serial";
    public static final String E = "directedid";

    /* renamed from: a  reason: collision with root package name */
    public static final String f18031a = "com.amazon.identity.auth.device.accountManager.booleanResult";

    /* renamed from: b  reason: collision with root package name */
    public static final String f18032b = "com.amazon.identity.auth.device.accountManager.newaccount";

    /* renamed from: c  reason: collision with root package name */
    public static final String f18033c = "com.amazon.identity.auth.device.accountManager.callback";

    /* renamed from: d  reason: collision with root package name */
    public static final String f18034d = "com.amazon.identity";

    /* renamed from: e  reason: collision with root package name */
    public static final String f18035e = "com.amazon.identity.token";

    /* renamed from: f  reason: collision with root package name */
    public static final String f18036f = "com.amazon.identity.token.cookie";

    /* renamed from: g  reason: collision with root package name */
    public static final String f18037g = "com.amazon.identity.token.accessToken";

    /* renamed from: h  reason: collision with root package name */
    public static final String f18038h = "com.amazon.identity.token.refreshToken";

    /* renamed from: i  reason: collision with root package name */
    public static final String f18039i = "com.amazon.identity.token.deviceIdToken";

    /* renamed from: j  reason: collision with root package name */
    public static final String f18040j = "device:";

    /* renamed from: k  reason: collision with root package name */
    public static final String f18041k = "com.amazon.identity.token.cookie.xmain";

    /* renamed from: l  reason: collision with root package name */
    public static final String f18042l = "com.amazon.identity.token.cookie.atmain";

    /* renamed from: m  reason: collision with root package name */
    public static final String f18043m = "com.amazon.identity.ap";

    /* renamed from: n  reason: collision with root package name */
    public static final String f18044n = "com.amazon.identity.ap.ubid";

    /* renamed from: o  reason: collision with root package name */
    public static final String f18045o = "com.amazon.identity.ap.sessionid";

    /* renamed from: p  reason: collision with root package name */
    public static final String f18046p = "com.amazon.identity.ap.clientContext";

    /* renamed from: q  reason: collision with root package name */
    public static final String f18047q = "client_id";

    /* renamed from: r  reason: collision with root package name */
    public static final String f18048r = "return_to";

    /* renamed from: s  reason: collision with root package name */
    public static final String f18049s = "siteState";

    /* renamed from: t  reason: collision with root package name */
    public static final String f18050t = "url";

    /* renamed from: u  reason: collision with root package name */
    public static final String f18051u = "domain";

    /* renamed from: v  reason: collision with root package name */
    public static final String f18052v = "com.amazon.identity.ap.claimed_id";

    /* renamed from: w  reason: collision with root package name */
    public static final String f18053w = "com.amazon.identity.ap.identity";

    /* renamed from: x  reason: collision with root package name */
    public static final String f18054x = "com.amazon.identity.ap.pageid";

    /* renamed from: y  reason: collision with root package name */
    public static final String f18055y = "com.amazon.identity.ap.domain";

    /* renamed from: z  reason: collision with root package name */
    public static final String f18056z = "com.amazon.identity.ap.assoc_handle";

    public static final class GetCookiesParams extends b {

        /* renamed from: f  reason: collision with root package name */
        public static final String f18057f = "cookietype";

        /* renamed from: g  reason: collision with root package name */
        public static final String f18058g = "domain";

        /* renamed from: h  reason: collision with root package name */
        public static final String f18059h = "url";

        /* renamed from: i  reason: collision with root package name */
        public static final String f18060i = "cookies";

        /* renamed from: j  reason: collision with root package name */
        public static final String f18061j = "user_agent";

        public enum COOKIE_TYPE {
            COOKIE,
            DELEGATED_COOKIE
        }
    }

    public static final class GetTokenParams extends b {

        /* renamed from: f  reason: collision with root package name */
        public static final String f18062f = "tokentype";

        public enum TOKEN_TYPE {
            ACCESS_TOKEN,
            DELEGATED_ACCESS_TOKEN
        }
    }

    public static final class GetUIParams {

        /* renamed from: a  reason: collision with root package name */
        public static final String f18063a = "splashscreen_resource";

        /* renamed from: b  reason: collision with root package name */
        public static final String f18064b = "splashscreen_scale_type";

        /* renamed from: c  reason: collision with root package name */
        public static final String f18065c = "progressbar_state";

        /* renamed from: d  reason: collision with root package name */
        public static final String f18066d = "progressbar_invert_spinner";

        /* renamed from: e  reason: collision with root package name */
        public static final String f18067e = "progressbar_resource";

        /* renamed from: f  reason: collision with root package name */
        public static final String f18068f = "progressbar_background_resource";

        /* renamed from: g  reason: collision with root package name */
        public static final String f18069g = "progressbar_primary_color";

        /* renamed from: h  reason: collision with root package name */
        public static final String f18070h = "progressbar_secondary_color";

        /* renamed from: i  reason: collision with root package name */
        public static final String f18071i = "progressbar_fade";

        /* renamed from: j  reason: collision with root package name */
        public static final String f18072j = "progressbar_position";

        /* renamed from: k  reason: collision with root package name */
        public static final String f18073k = "progressbar_stretch";

        public enum PROGRESSBAR_STATE {
            OFF,
            PROGRESS_BAR,
            SPINNER_SMALL,
            SPINNER_MEDIUM,
            SPINNER_LARGE
        }

        public enum SCREEN_POSITION {
            TOP_LEFT,
            TOP_CENTER,
            TOP_RIGHT,
            CENTER_LEFT,
            CENTER_CENTER,
            CENTER_RIGHT,
            BOTTOM_LEFT,
            BOTTOM_CENTER,
            BOTTOM_RIGHT
        }
    }

    public enum LOCALE {
        US("us"),
        DE("de"),
        UK("uk"),
        JP("jp"),
        FR("fr"),
        CA("ca"),
        ES("es"),
        CN("cn");
        
        private static final String LOCALE_SEPERATOR = "-";
        private final String mLocale;

        private LOCALE(String str) {
            this.mLocale = str;
        }

        public String toUrlString() {
            if (equals(US)) {
                return "";
            }
            return this.mLocale + LOCALE_SEPERATOR;
        }
    }

    public enum OVERIDE_APP_STATE {
        FORCE_DEVO,
        FORCE_PROD,
        FORCE_PRE_PROD,
        NO_FORCE
    }

    public enum REGION_HINT {
        NA {
            public String toString() {
                return n.f17574b;
            }
        },
        EU {
            public String toString() {
                return n.f17575c;
            }
        },
        CN {
            public String toString() {
                return "CN";
            }
        },
        FE {
            public String toString() {
                return "JP";
            }
        }
    }

    public enum TOKEN_EXCHANGER_TYPE {
        REFRESH_FOR_ACCESS,
        DMS_FOR_ACCESS,
        REFRESH_FOR_COOKIES
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final String f18074a = "directedid";

        /* renamed from: b  reason: collision with root package name */
        public static final String f18075b = "force.refresh";

        /* renamed from: c  reason: collision with root package name */
        public static final String f18076c = "customSocketTimeout";

        /* renamed from: d  reason: collision with root package name */
        public static final int f18077d = -1;

        /* renamed from: e  reason: collision with root package name */
        public static final int f18078e = -1;
    }

    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public static final String f18079a = "com.amazon.identity.username";

        /* renamed from: b  reason: collision with root package name */
        public static final String f18080b = "com.amazon.identity.password";
    }
}
