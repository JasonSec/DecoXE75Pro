package androidx.webkit;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.webkit.internal.WebViewFeatureInternal;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public class WebViewFeature {
    public static final String A = "WEB_MESSAGE_PORT_CLOSE";
    public static final String B = "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK";
    public static final String C = "CREATE_WEB_MESSAGE_CHANNEL";
    public static final String D = "POST_WEB_MESSAGE";
    public static final String E = "WEB_MESSAGE_CALLBACK_ON_MESSAGE";
    public static final String F = "GET_WEB_VIEW_CLIENT";
    public static final String G = "GET_WEB_CHROME_CLIENT";
    public static final String H = "GET_WEB_VIEW_RENDERER";
    public static final String I = "WEB_VIEW_RENDERER_TERMINATE";
    public static final String J = "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE";
    public static final String K = "PROXY_OVERRIDE";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String L = "SUPPRESS_ERROR_PAGE";
    public static final String M = "MULTI_PROCESS";
    public static final String N = "FORCE_DARK";
    public static final String O = "FORCE_DARK_STRATEGY";
    public static final String P = "WEB_MESSAGE_LISTENER";
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public static final String Q = "DOCUMENT_START_SCRIPT";

    /* renamed from: a  reason: collision with root package name */
    public static final String f15169a = "VISUAL_STATE_CALLBACK";

    /* renamed from: b  reason: collision with root package name */
    public static final String f15170b = "OFF_SCREEN_PRERASTER";

    /* renamed from: c  reason: collision with root package name */
    public static final String f15171c = "SAFE_BROWSING_ENABLE";

    /* renamed from: d  reason: collision with root package name */
    public static final String f15172d = "DISABLED_ACTION_MODE_MENU_ITEMS";

    /* renamed from: e  reason: collision with root package name */
    public static final String f15173e = "START_SAFE_BROWSING";

    /* renamed from: f  reason: collision with root package name */
    public static final String f15174f = "SAFE_BROWSING_ALLOWLIST";
    @Deprecated

    /* renamed from: g  reason: collision with root package name */
    public static final String f15175g = "SAFE_BROWSING_WHITELIST";

    /* renamed from: h  reason: collision with root package name */
    public static final String f15176h = "SAFE_BROWSING_PRIVACY_POLICY_URL";

    /* renamed from: i  reason: collision with root package name */
    public static final String f15177i = "SERVICE_WORKER_BASIC_USAGE";

    /* renamed from: j  reason: collision with root package name */
    public static final String f15178j = "SERVICE_WORKER_CACHE_MODE";

    /* renamed from: k  reason: collision with root package name */
    public static final String f15179k = "SERVICE_WORKER_CONTENT_ACCESS";

    /* renamed from: l  reason: collision with root package name */
    public static final String f15180l = "SERVICE_WORKER_FILE_ACCESS";

    /* renamed from: m  reason: collision with root package name */
    public static final String f15181m = "SERVICE_WORKER_BLOCK_NETWORK_LOADS";

    /* renamed from: n  reason: collision with root package name */
    public static final String f15182n = "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST";

    /* renamed from: o  reason: collision with root package name */
    public static final String f15183o = "RECEIVE_WEB_RESOURCE_ERROR";

    /* renamed from: p  reason: collision with root package name */
    public static final String f15184p = "RECEIVE_HTTP_ERROR";

    /* renamed from: q  reason: collision with root package name */
    public static final String f15185q = "SHOULD_OVERRIDE_WITH_REDIRECTS";

    /* renamed from: r  reason: collision with root package name */
    public static final String f15186r = "SAFE_BROWSING_HIT";

    /* renamed from: s  reason: collision with root package name */
    public static final String f15187s = "TRACING_CONTROLLER_BASIC_USAGE";

    /* renamed from: t  reason: collision with root package name */
    public static final String f15188t = "WEB_RESOURCE_REQUEST_IS_REDIRECT";

    /* renamed from: u  reason: collision with root package name */
    public static final String f15189u = "WEB_RESOURCE_ERROR_GET_DESCRIPTION";

    /* renamed from: v  reason: collision with root package name */
    public static final String f15190v = "WEB_RESOURCE_ERROR_GET_CODE";

    /* renamed from: w  reason: collision with root package name */
    public static final String f15191w = "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY";

    /* renamed from: x  reason: collision with root package name */
    public static final String f15192x = "SAFE_BROWSING_RESPONSE_PROCEED";

    /* renamed from: y  reason: collision with root package name */
    public static final String f15193y = "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL";

    /* renamed from: z  reason: collision with root package name */
    public static final String f15194z = "WEB_MESSAGE_PORT_POST_MESSAGE";

    @Target({ElementType.PARAMETER, ElementType.METHOD})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface WebViewSupportFeature {
    }

    private WebViewFeature() {
    }

    public static boolean a(@NonNull String str) {
        return WebViewFeatureInternal.isSupported(str);
    }
}
