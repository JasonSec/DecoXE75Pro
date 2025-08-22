package com.tplink.apps.data.subscription.repository;

import android.app.Activity;
import android.content.Context;
import com.android.billingclient.api.Purchase;
import com.tplink.apps.data.subscription.model.ActivateDeviceResult;
import com.tplink.apps.data.subscription.model.ActivateDeviceResultV2;
import com.tplink.apps.data.subscription.model.ProductDetailsResult;
import com.tplink.apps.data.subscription.model.ProductPurchase;
import com.tplink.apps.data.subscription.model.SubscriptionABTestBean;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.nbu.bean.billing.BillingResult;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.nbu.bean.billing.ServiceInfoResult;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import io.reactivex.z;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 F2\u00020\u0001:\u0001FJ\n\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\t\u001a\u00020\bH&J\b\u0010\n\u001a\u00020\bH&J\b\u0010\u000b\u001a\u00020\bH&J\b\u0010\f\u001a\u00020\bH&J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH&J\b\u0010\u0012\u001a\u00020\bH&J\b\u0010\u0013\u001a\u00020\bH&J\b\u0010\u0014\u001a\u00020\bH&J\b\u0010\u0015\u001a\u00020\bH&J\u001a\u0010\u0019\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u0017H&J,\u0010\u001c\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\u001d\u001a\u00020\u0004H&J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0004H&J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0004H&J\n\u0010 \u001a\u0004\u0018\u00010\u0004H&J\n\u0010\"\u001a\u0004\u0018\u00010!H&J\n\u0010#\u001a\u0004\u0018\u00010\u0004H&J\n\u0010$\u001a\u0004\u0018\u00010\u0004H\u0016J\n\u0010%\u001a\u0004\u0018\u00010\u0004H&J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010'\u001a\u00020&H&J\u0010\u0010*\u001a\u00020\u00172\u0006\u0010'\u001a\u00020)H&J\u0016\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020,\u0018\u00010+H&J\u0014\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0.H&J\u0016\u00105\u001a\b\u0012\u0004\u0012\u0002040.2\u0006\u00103\u001a\u000202H&J\u0010\u00107\u001a\u0002062\u0006\u00103\u001a\u000202H&J\u001e\u0010<\u001a\b\u0012\u0004\u0012\u00020;0.2\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020\u0004H&J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0.2\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00020;H&J\u001e\u0010A\u001a\b\u0012\u0004\u0012\u00020;0.2\u0006\u0010=\u001a\u00020\u00042\u0006\u0010>\u001a\u00020;H&J\u000e\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00170.H&J\u0010\u0010C\u001a\u0002062\u0006\u00103\u001a\u000202H&J\b\u0010D\u001a\u000206H&J\b\u0010E\u001a\u00020\u0004H\u0016J\b\u0010F\u001a\u00020\u0004H\u0016J\b\u0010G\u001a\u00020\bH\u0016J\b\u0010H\u001a\u00020\u0004H&J\n\u0010J\u001a\u0004\u0018\u00010IH\u0016J\b\u0010K\u001a\u00020\bH\u0016¨\u0006LÀ\u0006\u0003"}, d2 = {"Lcom/tplink/apps/data/subscription/repository/p;", "", "Lcom/tplink/cloud/context/TCAccountBean;", "d", "", "X", "j", "c", "", "c0", "b", "h", "O", "s", "V", "R", "A", "Q", "W", "o", "S", "D", "pageId", "", "mode", "K", "extraIdx", "appEntry", "Z", "U", "F", "y", "k", "Lcom/tplink/apps/data/subscription/model/ProductPurchase;", "T", "b0", "I", "r", "Lcom/tplink/apps/data/subscription/model/ActivateDeviceResult;", "activateDeviceResult", "z", "Lcom/tplink/apps/data/subscription/model/ActivateDeviceResultV2;", "n", "", "Lcom/tplink/nbu/bean/billing/ProductGroupInfoBean;", "e", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/billing/BillingResult;", "Lcom/tplink/nbu/bean/billing/ServiceInfoResult;", "f", "Landroid/content/Context;", "context", "Lcom/tplink/apps/data/subscription/model/ProductDetailsResult;", "H", "Lio/reactivex/a;", "a0", "Landroid/app/Activity;", "activity", "productPurchaseJson", "Lcom/android/billingclient/api/Purchase;", "M", "sku", "purchase", "Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;", "d0", "C", "w", "E", "L", "l", "a", "u", "G", "Lcom/tplink/apps/data/subscription/model/SubscriptionABTestBean;", "P", "B", "subscription_release"}, k = 1, mv = {1, 7, 1})
public interface p {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f29261a = a.f29275a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public static final String f29262b = "/index.html#/%1$s/?token=%2$s&username=%3$s&locale=%4$s&appType=%5$s&platform=Android&uvi=%6$s&supportManage=true&supportProductSplit=1&interfaceStyle=%7$s&disableDataAnalysisReport=%8$s&isHighContrastMode=%9$s";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final String f29263c = "&idx=%1$d&supportSplit=%2$d";
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    public static final String f29264d = "&provider=%s";
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final String f29265e = "light";
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public static final String f29266f = "dark";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    public static final String f29267g = "https://www.tp-link.com/us/support/faq/2856/";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f29268h = "https://www.tp-link.com/en/support/faq/3293/";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    public static final String f29269i = "&countryCode=%1$s&region=%2$s&apv=%3$s&coldStart=%4$s";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public static final String f29270j = "&supportVPN=1";
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public static final String f29271k = "index";
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public static final String f29272l = "trial";
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    public static final String f29273m = "&appEntry=%1$s";
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    public static final String f29274n = "https://";

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0014\u0010\u0004R\u0014\u0010\u0017\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0016\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001d\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u001c\u0010\u0004¨\u0006 "}, d2 = {"Lcom/tplink/apps/data/subscription/repository/p$a;", "", "", "b", "Ljava/lang/String;", "WEBSITE_SUFFIX", "c", "ANTIVIRUS_SUFFIX", "d", "PROVIDER_SUFFIX", "e", "INTERFACE_STYLE_LIGHT", "f", "INTERFACE_STYLE_DARK", "g", "BILLING_FAQ_URL", "h", "SUBSCRIPTION_FAQ_URL", "i", "SUBSCRIPTION_OPTIMIZE_SUFFIX", "j", "SUPPORT_VPN_SUFFIX", "k", "SUBSCRIPTION_AB_TEST_WEBSITE_PATH", "l", "SUBSCRIPTION_AB_TEST_FREE_TRIAL_PATH", "m", "SUBSCRIPTION_AB_TEST_SUFFIX", "n", "SERVICE_ID_REPLACE_HEADER", "<init>", "()V", "subscription_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ a f29275a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f29276b = "/index.html#/%1$s/?token=%2$s&username=%3$s&locale=%4$s&appType=%5$s&platform=Android&uvi=%6$s&supportManage=true&supportProductSplit=1&interfaceStyle=%7$s&disableDataAnalysisReport=%8$s&isHighContrastMode=%9$s";
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        public static final String f29277c = "&idx=%1$d&supportSplit=%2$d";
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final String f29278d = "&provider=%s";
        @NotNull

        /* renamed from: e  reason: collision with root package name */
        public static final String f29279e = "light";
        @NotNull

        /* renamed from: f  reason: collision with root package name */
        public static final String f29280f = "dark";
        @NotNull

        /* renamed from: g  reason: collision with root package name */
        public static final String f29281g = "https://www.tp-link.com/us/support/faq/2856/";
        @NotNull

        /* renamed from: h  reason: collision with root package name */
        public static final String f29282h = "https://www.tp-link.com/en/support/faq/3293/";
        @NotNull

        /* renamed from: i  reason: collision with root package name */
        public static final String f29283i = "&countryCode=%1$s&region=%2$s&apv=%3$s&coldStart=%4$s";
        @NotNull

        /* renamed from: j  reason: collision with root package name */
        public static final String f29284j = "&supportVPN=1";
        @NotNull

        /* renamed from: k  reason: collision with root package name */
        public static final String f29285k = "index";
        @NotNull

        /* renamed from: l  reason: collision with root package name */
        public static final String f29286l = "trial";
        @NotNull

        /* renamed from: m  reason: collision with root package name */
        public static final String f29287m = "&appEntry=%1$s";
        @NotNull

        /* renamed from: n  reason: collision with root package name */
        public static final String f29288n = "https://";

        private a() {
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class b {
        @Nullable
        @Deprecated
        public static SubscriptionABTestBean a(@NotNull p pVar) {
            return p.super.P();
        }

        @NotNull
        @Deprecated
        public static String b(@NotNull p pVar) {
            return p.super.l();
        }

        @Nullable
        @Deprecated
        public static String c(@NotNull p pVar) {
            return p.super.I();
        }

        @NotNull
        @Deprecated
        public static String d(@NotNull p pVar) {
            return p.super.a();
        }

        @Deprecated
        public static boolean e(@NotNull p pVar) {
            return p.super.V();
        }

        @Deprecated
        public static boolean f(@NotNull p pVar) {
            return p.super.R();
        }

        @Deprecated
        public static boolean g(@NotNull p pVar) {
            return p.super.B();
        }

        @Deprecated
        public static boolean h(@NotNull p pVar) {
            return p.super.A();
        }

        @Deprecated
        public static boolean i(@NotNull p pVar) {
            return p.super.s();
        }

        @Deprecated
        public static boolean j(@NotNull p pVar) {
            return p.super.u();
        }
    }

    boolean A() {
        return true;
    }

    boolean B() {
        return false;
    }

    @NotNull
    z<Purchase> C(@NotNull String str, @NotNull Purchase purchase);

    boolean D();

    @NotNull
    io.reactivex.a E(@NotNull Context context);

    @Nullable
    String F();

    @NotNull
    String G();

    @NotNull
    z<ProductDetailsResult> H(@NotNull Context context);

    @Nullable
    String I() {
        return "";
    }

    @NotNull
    String K(@Nullable String str, int i10);

    @NotNull
    io.reactivex.a L();

    @NotNull
    z<Purchase> M(@NotNull Activity activity, @NotNull String str);

    boolean O();

    @Nullable
    SubscriptionABTestBean P() {
        return null;
    }

    boolean Q();

    boolean R() {
        return true;
    }

    boolean S();

    @Nullable
    ProductPurchase T();

    @NotNull
    String U();

    boolean V() {
        return false;
    }

    boolean W();

    @Nullable
    String X();

    @NotNull
    String Z(@Nullable String str, int i10, int i11, @Nullable String str2);

    @NotNull
    String a() {
        return "https://www.tp-link.com/en/support/faq/3293/";
    }

    @NotNull
    io.reactivex.a a0(@NotNull Context context);

    boolean b();

    @Nullable
    String b0();

    @Nullable
    String c();

    boolean c0();

    @Nullable
    TCAccountBean d();

    @NotNull
    z<VerifyReceiptResult> d0(@NotNull String str, @NotNull Purchase purchase);

    @Nullable
    Map<String, ProductGroupInfoBean> e();

    @NotNull
    z<BillingResult<ServiceInfoResult>> f();

    boolean h();

    @Nullable
    String j();

    @Nullable
    String k();

    @NotNull
    String l() {
        return "https://www.tp-link.com/us/support/faq/2856/";
    }

    int n(@NotNull ActivateDeviceResultV2 activateDeviceResultV2);

    boolean o();

    @Nullable
    String r();

    boolean s() {
        return false;
    }

    boolean u() {
        return false;
    }

    @NotNull
    z<Integer> w();

    @Nullable
    String y();

    int z(@NotNull ActivateDeviceResult activateDeviceResult);
}
