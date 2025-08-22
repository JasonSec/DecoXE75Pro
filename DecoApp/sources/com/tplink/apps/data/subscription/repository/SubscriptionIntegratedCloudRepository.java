package com.tplink.apps.data.subscription.repository;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.android.billingclient.api.Purchase;
import com.tplink.apps.data.subscription.model.ActivateDeviceResult;
import com.tplink.apps.data.subscription.model.ActivateDeviceResultV2;
import com.tplink.apps.data.subscription.model.ComponentListResult;
import com.tplink.apps.data.subscription.model.ProductDetails;
import com.tplink.apps.data.subscription.model.ProductDetailsResult;
import com.tplink.apps.data.subscription.model.ProductPurchase;
import com.tplink.cloud.context.TCAccountBean;
import com.tplink.nbu.bean.billing.CombinedProduct;
import com.tplink.nbu.bean.billing.ProductGroup;
import com.tplink.nbu.bean.billing.ProductSubscriptionBean;
import com.tplink.nbu.bean.billing.ReceiptParams;
import com.tplink.nbu.bean.billing.SubscriptionGroup;
import com.tplink.nbu.bean.billing.SubscriptionParams;
import com.tplink.nbu.bean.billing.SubscriptionResult;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import gm.l;
import io.reactivex.e0;
import io.reactivex.g;
import io.reactivex.z;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import kotlin.jvm.internal.u;
import mb.c;
import mb.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rd.b;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 \u00012\u00020\u0001:\u0002\u0001B\u0011\u0012\u0006\u0010x\u001a\u00020v¢\u0006\u0006\b\u0001\u0010\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0002J\b\u0010\u000b\u001a\u00020\u0004H\u0002J\b\u0010\f\u001a\u00020\u0007H\u0002J\b\u0010\r\u001a\u00020\u0007H\u0002J\b\u0010\u000e\u001a\u00020\u0007H\u0002J\u0012\u0010\u0010\u001a\u00020\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0002J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0010\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\u0012\u0010\u001f\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0004H\u0002J\u0014\u0010$\u001a\u0004\u0018\u00010\u00072\b\u0010#\u001a\u0004\u0018\u00010\u0007H\u0002J\u000e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0014J\b\u0010&\u001a\u00020\u0002H\u0016J\b\u0010'\u001a\u00020\u0002H\u0016J\b\u0010(\u001a\u00020\u0002H\u0016J\b\u0010)\u001a\u00020\u0002H\u0016J\b\u0010*\u001a\u00020\u0002H\u0016J\u001a\u0010,\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0016J,\u0010-\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010.\u001a\u00020\u0007H\u0016J\n\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u00100\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u00101\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u00103\u001a\u0004\u0018\u000102H\u0016J\n\u00104\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u00105\u001a\u0004\u0018\u00010\u0007H\u0016J\n\u00106\u001a\u0004\u0018\u00010\u0007H\u0016J\u0010\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u000207H\u0016J\u0010\u0010;\u001a\u00020\u00042\u0006\u00108\u001a\u00020:H\u0016J\u0016\u0010?\u001a\b\u0012\u0004\u0012\u00020>0\u00142\u0006\u0010=\u001a\u00020<H\u0016J\u0010\u0010A\u001a\u00020@2\u0006\u0010=\u001a\u00020<H\u0016J\u001e\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u0007H\u0016J\u001e\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u0012H\u0016J\u001e\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u0012H\u0016J\u000e\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014H\u0016J\u0010\u0010K\u001a\u00020@2\u0006\u0010=\u001a\u00020<H\u0016J\b\u0010L\u001a\u00020\u0007H$J\b\u0010M\u001a\u00020\u0007H$J\b\u0010N\u001a\u00020\u0007H$J\b\u0010O\u001a\u00020\u0007H$J\b\u0010P\u001a\u00020\u0002H$J\b\u0010Q\u001a\u00020\u0002H$J\b\u0010R\u001a\u00020\u0002H$J\b\u0010S\u001a\u00020\u0002H$J\b\u0010T\u001a\u00020\u0002H$J\b\u0010U\u001a\u00020\u0002H$J\b\u0010V\u001a\u00020\u0002H$J\b\u0010W\u001a\u00020\u0002H$J\b\u0010X\u001a\u00020\u0002H\u0014J\b\u0010Y\u001a\u00020\u0002H\u0014J\b\u0010Z\u001a\u00020\u0002H\u0014J\b\u0010[\u001a\u00020\u0002H\u0014J\b\u0010\\\u001a\u00020\u0002H\u0014J\u001c\u0010^\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020]0\u00110\u00142\u0006\u0010=\u001a\u00020<H$J\u001c\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u00142\u0006\u0010=\u001a\u00020<H$J\u001e\u0010a\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u0010C\u001a\u00020B2\u0006\u0010`\u001a\u000202H$J\u0016\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00120\u00142\u0006\u0010G\u001a\u00020\u0012H$J\u001e\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010F\u001a\u00020\u00072\u0006\u0010G\u001a\u00020\u0012H$J\u0016\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00190\u00142\u0006\u0010d\u001a\u00020\u0017H$J\"\u0010h\u001a\u00020@2\u0006\u0010=\u001a\u00020<2\b\u0010f\u001a\u0004\u0018\u00010\u00072\u0006\u0010g\u001a\u00020\u0002H$J\u0010\u0010j\u001a\u00020!2\u0006\u0010d\u001a\u00020iH$J\u0010\u0010l\u001a\u00020!2\u0006\u0010k\u001a\u00020\u0007H$J\b\u0010m\u001a\u00020@H$J\u001e\u0010p\u001a\u00020!2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00112\u0006\u0010o\u001a\u00020\u0007H$J\b\u0010q\u001a\u00020\u0007H$J&\u0010u\u001a\u00020@2\b\u0010r\u001a\u0004\u0018\u00010\u00072\b\u0010s\u001a\u0004\u0018\u00010\u00072\b\u0010t\u001a\u0004\u0018\u00010\u0007H$R\u0014\u0010x\u001a\u00020v8\u0002X\u0004¢\u0006\u0006\n\u0004\b(\u0010wR0\u0010}\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002070yj\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u000207`z8\u0002X\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u0019\u0010\u0001\u001a\u0004\u0018\u0001028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b~\u0010R \u0010\u0001\u001a\n\u0012\u0004\u0012\u00020]\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b6\u0010\u0001R\u0018\u0010\u0001\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010-R\u0018\u0010\u0001\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0007\n\u0005\b\u0001\u0010-¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/data/subscription/repository/SubscriptionIntegratedCloudRepository;", "Lcom/tplink/apps/data/subscription/repository/p;", "", "m1", "", "V0", "mode", "", "Z0", "extraIdx", "S0", "R0", "b1", "X0", "g1", "appEntry", "T0", "", "Lcom/android/billingclient/api/Purchase;", "purchases", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;", "G1", "Lcom/tplink/nbu/bean/billing/SubscriptionParams;", "J0", "Lcom/tplink/nbu/bean/billing/SubscriptionResult;", "result", "i1", "status", "j1", "productGroup", "h1", "activateStatus", "Lkotlin/d1;", "K0", "username", "W0", "Q0", "Q", "W", "o", "S", "D", "pageId", "K", "Z", "U", "F", "y", "k", "Lcom/tplink/apps/data/subscription/model/ProductPurchase;", "T", "b0", "I", "r", "Lcom/tplink/apps/data/subscription/model/ActivateDeviceResult;", "activateDeviceResult", "z", "Lcom/tplink/apps/data/subscription/model/ActivateDeviceResultV2;", "n", "Landroid/content/Context;", "context", "Lcom/tplink/apps/data/subscription/model/ProductDetailsResult;", "H", "Lio/reactivex/a;", "a0", "Landroid/app/Activity;", "activity", "productPurchaseJson", "M", "sku", "purchase", "d0", "C", "w", "E", "Y0", "U0", "f1", "a1", "o1", "p1", "w1", "q1", "v1", "x1", "k1", "n1", "r1", "u1", "s1", "t1", "l1", "Lcom/tplink/apps/data/subscription/model/ProductDetails;", "d1", "e1", "productPurchase", "I0", "C0", "F1", "params", "D0", "activatedDeviceId", "reconnect", "y1", "Lcom/tplink/nbu/bean/billing/ReceiptParams;", "A1", "purchaseToken", "M0", "L0", "ppList", "deviceId", "B1", "c1", "purchaseProductId", "accountId", "deviceID", "C1", "Lmb/d;", "Lmb/d;", "accountContext", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "p", "Ljava/util/HashMap;", "mActivateDeviceMap", "q", "Lcom/tplink/apps/data/subscription/model/ProductPurchase;", "mProductPurchase", "Ljava/util/List;", "mProductList", "s", "mPurchasing", "t", "mColdStart", "<init>", "(Lmb/d;)V", "u", "a", "subscription_release"}, k = 1, mv = {1, 7, 1})
public abstract class SubscriptionIntegratedCloudRepository implements p {
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final a f29235u = new a((u) null);

    /* renamed from: v  reason: collision with root package name */
    private static final long f29236v = 55;

    /* renamed from: w  reason: collision with root package name */
    private static final long f29237w = 25;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public final d f29238o;
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    private final HashMap<String, ActivateDeviceResult> f29239p = new HashMap<>();
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    public ProductPurchase f29240q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public List<? extends ProductDetails> f29241r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f29242s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f29243t = true;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/tplink/apps/data/subscription/repository/SubscriptionIntegratedCloudRepository$a;", "", "", "HOME_CARE_APPLYING_TIME", "J", "NORMAL_APPLYING_TIME", "<init>", "()V", "subscription_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    public SubscriptionIntegratedCloudRepository(@NotNull d dVar) {
        f0.p(dVar, "accountContext");
        this.f29238o = dVar;
    }

    /* access modifiers changed from: private */
    public static final void A0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void B0(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository, Purchase purchase) {
        f0.p(subscriptionIntegratedCloudRepository, "this$0");
        f0.p(purchase, "$purchase");
        String i10 = purchase.i();
        f0.o(i10, "purchase.purchaseToken");
        subscriptionIntegratedCloudRepository.M0(i10);
    }

    /* access modifiers changed from: private */
    public static final void D1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final Integer E0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (Integer) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void E1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void F0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void G0(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository) {
        f0.p(subscriptionIntegratedCloudRepository, "this$0");
        subscriptionIntegratedCloudRepository.f29242s = false;
    }

    /* access modifiers changed from: private */
    public final z<VerifyReceiptResult> G1(List<? extends Purchase> list) {
        z<VerifyReceiptResult> flatMap = z.fromIterable(list).flatMap(new g(this)).filter(new h(SubscriptionIntegratedCloudRepository$verifyPurchases$2.f29244a)).flatMap(new i(new SubscriptionIntegratedCloudRepository$verifyPurchases$3(this)));
        f0.o(flatMap, "private fun verifyPurcha…io())\n            }\n    }");
        return flatMap;
    }

    /* access modifiers changed from: private */
    public static final void H0(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository) {
        f0.p(subscriptionIntegratedCloudRepository, "this$0");
        subscriptionIntegratedCloudRepository.f29242s = false;
    }

    /* access modifiers changed from: private */
    public static final e0 H1(SubscriptionIntegratedCloudRepository subscriptionIntegratedCloudRepository, Purchase purchase) {
        f0.p(subscriptionIntegratedCloudRepository, "this$0");
        f0.p(purchase, "purchase");
        return purchase.m() ? z.just(purchase) : subscriptionIntegratedCloudRepository.C0(purchase).onErrorReturnItem(purchase);
    }

    /* access modifiers changed from: private */
    public static final boolean I1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    private final SubscriptionParams J0() {
        ArrayList arrayList = new ArrayList();
        for (ActivateDeviceResult next : this.f29239p.values()) {
            SubscriptionParams.ProductGroupDevice productGroupDevice = new SubscriptionParams.ProductGroupDevice();
            productGroupDevice.setSubscriptionGroup(next.getSubscriptionGroup());
            productGroupDevice.setSubscriptionId(next.getSubscriptionId());
            productGroupDevice.setDeviceIdList(u.l(next.getDeviceId()));
            arrayList.add(productGroupDevice);
        }
        return new SubscriptionParams(arrayList);
    }

    /* access modifiers changed from: private */
    public static final e0 J1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final void K0(int i10) {
        if ((i10 == 100 || i10 == 200) && f0.g(a1(), k())) {
            L0().J0();
        }
    }

    /* access modifiers changed from: private */
    public static final ProductDetailsResult N0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (ProductDetailsResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final boolean O0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return ((Boolean) lVar.invoke(obj)).booleanValue();
    }

    /* access modifiers changed from: private */
    public static final e0 P0(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    private final int R0() {
        return V() ? 2 : 1;
    }

    private final String S0(int i10) {
        s0 s0Var = s0.f92571a;
        String format = String.format(Locale.US, "&idx=%1$d&supportSplit=%2$d", Arrays.copyOf(new Object[]{Integer.valueOf(i10), Integer.valueOf(R0())}, 2));
        f0.o(format, "format(locale, format, *args)");
        return format;
    }

    private final String T0(String str) {
        if (str == null) {
            return "";
        }
        s0 s0Var = s0.f92571a;
        String format = String.format("&appEntry=%1$s", Arrays.copyOf(new Object[]{str}, 1));
        f0.o(format, "format(format, *args)");
        return format;
    }

    private final int V0() {
        return l1() ^ true ? 1 : 0;
    }

    private final String W0(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    private final String X0() {
        String str;
        TCAccountBean d10 = d();
        String str2 = null;
        String countryCode = d10 != null ? d10.getCountryCode() : null;
        if (countryCode == null || countryCode.length() == 0) {
            str = "NULL";
        } else {
            TCAccountBean d11 = d();
            str = d11 != null ? d11.getCountryCode() : null;
        }
        s0 s0Var = s0.f92571a;
        Object[] objArr = new Object[4];
        objArr[0] = str;
        objArr[1] = c1();
        c i10 = this.f29238o.i();
        if (i10 != null) {
            str2 = i10.f();
        }
        if (str2 == null) {
            str2 = "";
        }
        objArr[2] = str2;
        objArr[3] = this.f29243t ? "YES" : "NO";
        String format = String.format("&countryCode=%1$s&region=%2$s&apv=%3$s&coldStart=%4$s", Arrays.copyOf(objArr, 4));
        f0.o(format, "format(format, *args)");
        td.a.c("okhttp getExtraParams = " + format);
        if (this.f29243t) {
            this.f29243t = false;
        }
        return format;
    }

    private final String Z0(int i10) {
        return i10 == 32 ? "dark" : "light";
    }

    private final String b1() {
        String c10 = c();
        if (TextUtils.isEmpty(c10)) {
            return "";
        }
        s0 s0Var = s0.f92571a;
        String format = String.format("&provider=%s", Arrays.copyOf(new Object[]{c10}, 1));
        f0.o(format, "format(format, *args)");
        return format;
    }

    private final String g1() {
        return u() ? "&supportVPN=1" : "";
    }

    private final String h1(String str) {
        return f0.g("homecarepro", str) ? "HOMECARE_PRO" : f0.g(ProductGroup.HOMESHIELD_SECURITY, str) ? SubscriptionGroup.HOMESHIELD_SECURITY : f0.g(ProductGroup.HOMESHIELD_PARENTAL_CONTROL, str) ? SubscriptionGroup.HOMESHIELD_PARENTALCONTROL : f0.g(ProductGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS, str) ? SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS : f0.g("norton360", str) ? SubscriptionGroup.NORTON : "HOMECARE_PRO";
    }

    /* access modifiers changed from: private */
    public final int i1(SubscriptionResult subscriptionResult) {
        if (subscriptionResult.getProductGroupList() == null) {
            return -100;
        }
        ArrayList<ProductSubscriptionBean.SubscriptionDeviceBean> arrayList = new ArrayList<>();
        for (ProductSubscriptionBean subscriptionList : subscriptionResult.getProductGroupList()) {
            for (ProductSubscriptionBean.SubscriptionBean boundDeviceList : subscriptionList.getSubscriptionList()) {
                List<ProductSubscriptionBean.SubscriptionDeviceBean> boundDeviceList2 = boundDeviceList.getBoundDeviceList();
                f0.o(boundDeviceList2, "subscription.boundDeviceList");
                arrayList.addAll(boundDeviceList2);
            }
        }
        Integer num = null;
        for (ProductSubscriptionBean.SubscriptionDeviceBean subscriptionDeviceBean : arrayList) {
            if (num == null || j1(subscriptionDeviceBean.getStatus())) {
                num = Integer.valueOf(subscriptionDeviceBean.getStatus());
            }
        }
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    private final boolean j1(int i10) {
        return i10 == 0 || i10 == 100 || i10 == 200;
    }

    private final boolean m1() {
        return p1() ? (o() && w1()) || (S() && q1()) : o1();
    }

    /* access modifiers changed from: private */
    public static final g z1(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* access modifiers changed from: protected */
    public abstract void A1(@NotNull ReceiptParams receiptParams);

    /* access modifiers changed from: protected */
    public abstract void B1(@NotNull List<String> list, @NotNull String str);

    @NotNull
    public z<Purchase> C(@NotNull String str, @NotNull Purchase purchase) {
        f0.p(str, "sku");
        f0.p(purchase, "purchase");
        z<Purchase> doFinally = C0(purchase).doOnSubscribe(new c(new SubscriptionIntegratedCloudRepository$acknowledgeAccountPurchase$1(this, purchase, str))).doFinally(new d(this, purchase));
        f0.o(doFinally, "override fun acknowledge…se.purchaseToken) }\n    }");
        return doFinally;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<Purchase> C0(@NotNull Purchase purchase);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract io.reactivex.a C1(@Nullable String str, @Nullable String str2, @Nullable String str3);

    public boolean D() {
        return f0.g(SubscriptionGroup.NORTON, F());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<SubscriptionResult> D0(@NotNull SubscriptionParams subscriptionParams);

    @NotNull
    public io.reactivex.a E(@NotNull Context context) {
        f0.p(context, "context");
        String a12 = a1();
        String r10 = r() != null ? r() : k();
        if (f0.g(a12, r10) && m1()) {
            return y1(context, r10, false);
        }
        io.reactivex.a flatMapCompletable = z.timer(f0.g(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS, F()) ? f29237w : 55, TimeUnit.SECONDS).flatMapCompletable(new a(new SubscriptionIntegratedCloudRepository$loadDeviceService$1(this, context, r10)));
        f0.o(flatMapCompletable, "override fun loadDeviceS…, true) }\n        }\n    }");
        return flatMapCompletable;
    }

    @Nullable
    public String F() {
        ProductPurchase productPurchase = this.f29240q;
        if (productPurchase != null) {
            f0.m(productPurchase);
            return h1(productPurchase.getProductGroup());
        }
        ArrayList arrayList = new ArrayList();
        ActivateDeviceResult activateDeviceResult = this.f29239p.get("homecarepro");
        ActivateDeviceResult activateDeviceResult2 = this.f29239p.get("HOMECARE_PRO");
        if ((activateDeviceResult != null && activateDeviceResult.isActivateSuccess()) || (activateDeviceResult2 != null && activateDeviceResult2.isActivateSuccess())) {
            return "HOMECARE_PRO";
        }
        ActivateDeviceResult activateDeviceResult3 = this.f29239p.get(SubscriptionGroup.HOMESHIELD_SECURITY);
        ActivateDeviceResult activateDeviceResult4 = this.f29239p.get(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL);
        ActivateDeviceResult activateDeviceResult5 = this.f29239p.get(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS);
        if (activateDeviceResult3 != null && activateDeviceResult3.isActivateSuccess()) {
            arrayList.add(SubscriptionGroup.HOMESHIELD_SECURITY);
        }
        if (activateDeviceResult4 != null && activateDeviceResult4.isActivateSuccess()) {
            arrayList.add(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL);
        }
        if (activateDeviceResult5 != null && activateDeviceResult5.isActivateSuccess()) {
            arrayList.add(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS);
        }
        if (!arrayList.contains(SubscriptionGroup.HOMESHIELD_SECURITY) || !arrayList.contains(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL)) {
            if (arrayList.contains(SubscriptionGroup.HOMESHIELD_SECURITY)) {
                return SubscriptionGroup.HOMESHIELD_SECURITY;
            }
            if (arrayList.contains(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL)) {
                return SubscriptionGroup.HOMESHIELD_PARENTALCONTROL;
            }
            if (arrayList.contains(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS)) {
                return SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS;
            }
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<VerifyReceiptResult> F1(@NotNull String str, @NotNull Purchase purchase);

    @NotNull
    public z<ProductDetailsResult> H(@NotNull Context context) {
        f0.p(context, "context");
        z<R> map = d1(context).map(new b(new SubscriptionIntegratedCloudRepository$getAccountProductDetails$1(this)));
        f0.o(map, "override fun getAccountP…esult\n            }\n    }");
        return map;
    }

    @Nullable
    public String I() {
        List<? extends ProductDetails> list = this.f29241r;
        if (!(list == null || this.f29240q == null)) {
            f0.m(list);
            for (ProductDetails productDetails : list) {
                ProductPurchase productPurchase = this.f29240q;
                f0.m(productPurchase);
                if (productPurchase.getProductID() != null) {
                    ProductPurchase productPurchase2 = this.f29240q;
                    f0.m(productPurchase2);
                    if (f0.g(productPurchase2.getProductID(), productDetails.getProductID())) {
                        return productDetails.getCombinedProduct();
                    }
                }
            }
        }
        return "";
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<Purchase> I0(@NotNull Activity activity, @NotNull ProductPurchase productPurchase);

    @NotNull
    public String K(@Nullable String str, int i10) {
        String cloudUserName;
        TCAccountBean d10 = d();
        String a10 = ob.c.a(Locale.getDefault());
        f0.o(a10, "matchCloudEmailLocale(Locale.getDefault())");
        String k22 = u.k2(a10, "_", "-", false, 4, (Object) null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Y0());
        s0 s0Var = s0.f92571a;
        Object[] objArr = new Object[9];
        objArr[0] = str;
        String str2 = null;
        objArr[1] = d10 != null ? d10.getToken() : null;
        if (!(d10 == null || (cloudUserName = d10.getCloudUserName()) == null)) {
            str2 = W0(cloudUserName);
        }
        objArr[2] = str2;
        objArr[3] = k22;
        objArr[4] = U0();
        objArr[5] = f1();
        objArr[6] = Z0(i10);
        objArr[7] = Integer.valueOf(V0());
        objArr[8] = Boolean.valueOf(B());
        String format = String.format("/index.html#/%1$s/?token=%2$s&username=%3$s&locale=%4$s&appType=%5$s&platform=Android&uvi=%6$s&supportManage=true&supportProductSplit=1&interfaceStyle=%7$s&disableDataAnalysisReport=%8$s&isHighContrastMode=%9$s", Arrays.copyOf(objArr, 9));
        f0.o(format, "format(format, *args)");
        sb2.append(format);
        sb2.append(b1());
        sb2.append(X0());
        sb2.append(g1());
        return sb2.toString();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract io.reactivex.a L0();

    @NotNull
    public z<Purchase> M(@NotNull Activity activity, @NotNull String str) {
        f0.p(activity, "activity");
        f0.p(str, "productPurchaseJson");
        ProductPurchase productPurchase = (ProductPurchase) b.a().n(str, ProductPurchase.class);
        this.f29240q = productPurchase;
        f0.m(productPurchase);
        z<Purchase> doFinally = I0(activity, productPurchase).doOnNext(new l(new SubscriptionIntegratedCloudRepository$billAccountProduct$1(this))).doOnDispose(new m(this)).doFinally(new n(this));
        f0.o(doFinally, "override fun billAccount…urchasing = false }\n    }");
        return doFinally;
    }

    /* access modifiers changed from: protected */
    public abstract void M0(@NotNull String str);

    public boolean Q() {
        List<? extends ProductDetails> list = this.f29241r;
        if (!(list == null || this.f29240q == null)) {
            f0.m(list);
            for (ProductDetails productDetails : list) {
                ProductPurchase productPurchase = this.f29240q;
                f0.m(productPurchase);
                if (productPurchase.getProductID() != null) {
                    ProductPurchase productPurchase2 = this.f29240q;
                    f0.m(productPurchase2);
                    if (f0.g(productPurchase2.getProductID(), productDetails.getProductID())) {
                        return f0.g(CombinedProduct.AVIRA_PRIME, productDetails.getCombinedProduct());
                    }
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public List<String> Q0() {
        ArrayList arrayList = new ArrayList();
        for (ActivateDeviceResult next : this.f29239p.values()) {
            if (next.isActivateSuccess()) {
                String subscriptionGroup = next.getSubscriptionGroup();
                f0.o(subscriptionGroup, "result.subscriptionGroup");
                arrayList.add(subscriptionGroup);
            }
        }
        return arrayList;
    }

    public boolean S() {
        return f0.g(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL, F()) || f0.g(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS, F());
    }

    @Nullable
    public ProductPurchase T() {
        return this.f29240q;
    }

    @NotNull
    public String U() {
        ComponentListResult componentListResult = new ComponentListResult();
        ArrayList arrayList = new ArrayList();
        if (V()) {
            arrayList.add(new ComponentListResult.ComponentBean(ComponentListResult.ComponentType.AVIRA_CLIENT_SCAN, ComponentListResult.ComponentLabel.PLUS));
        }
        ArrayList arrayList2 = new ArrayList();
        if (v1()) {
            arrayList2.add(new ComponentListResult.ComponentBean(ComponentListResult.ComponentType.SAFE_SEARCH, "advanced"));
        }
        if (x1()) {
            arrayList2.add(new ComponentListResult.ComponentBean(ComponentListResult.ComponentType.YOUTUBE_RESTRICTED, "advanced"));
        }
        if (k1()) {
            arrayList2.add(new ComponentListResult.ComponentBean(ComponentListResult.ComponentType.AVIRA_APP_BLOCK, "advanced"));
        }
        if (n1()) {
            arrayList2.add(new ComponentListResult.ComponentBean(ComponentListResult.ComponentType.DPI_APP_BLOCK, "advanced"));
        }
        if (s1()) {
            arrayList2.add(new ComponentListResult.ComponentBean(ComponentListResult.ComponentType.OFFTIME, ComponentListResult.ComponentLabel.BASIC));
        }
        if (r1()) {
            arrayList2.add(new ComponentListResult.ComponentBean(ComponentListResult.ComponentType.BEDTIME, ComponentListResult.ComponentLabel.BASIC));
        }
        if (u1()) {
            arrayList2.add(new ComponentListResult.ComponentBean(ComponentListResult.ComponentType.TIME_LIMITS, ComponentListResult.ComponentLabel.BASIC));
        }
        if (t1()) {
            arrayList2.add(new ComponentListResult.ComponentBean(ComponentListResult.ComponentType.REWARD, ComponentListResult.ComponentLabel.BASIC));
        }
        componentListResult.setSecurityList(arrayList);
        componentListResult.setParentalControlList(arrayList2);
        String z10 = b.a().z(componentListResult);
        f0.o(z10, "getUnifiedGson().toJson(result)");
        return z10;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String U0();

    public boolean W() {
        return f0.g("HOMECARE_PRO", F());
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String Y0();

    @NotNull
    public String Z(@Nullable String str, int i10, int i11, @Nullable String str2) {
        String cloudUserName;
        TCAccountBean d10 = d();
        String a10 = ob.c.a(Locale.getDefault());
        f0.o(a10, "matchCloudEmailLocale(Locale.getDefault())");
        String k22 = u.k2(a10, "_", "-", false, 4, (Object) null);
        String T0 = f0.g(str, "trial") ? T0(str2) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Y0());
        s0 s0Var = s0.f92571a;
        Object[] objArr = new Object[9];
        objArr[0] = str;
        String str3 = null;
        objArr[1] = d10 != null ? d10.getToken() : null;
        if (!(d10 == null || (cloudUserName = d10.getCloudUserName()) == null)) {
            str3 = W0(cloudUserName);
        }
        objArr[2] = str3;
        objArr[3] = k22;
        objArr[4] = U0();
        objArr[5] = f1();
        objArr[6] = Z0(i11);
        objArr[7] = Integer.valueOf(V0());
        objArr[8] = Boolean.valueOf(B());
        String format = String.format("/index.html#/%1$s/?token=%2$s&username=%3$s&locale=%4$s&appType=%5$s&platform=Android&uvi=%6$s&supportManage=true&supportProductSplit=1&interfaceStyle=%7$s&disableDataAnalysisReport=%8$s&isHighContrastMode=%9$s", Arrays.copyOf(objArr, 9));
        f0.o(format, "format(format, *args)");
        sb2.append(format);
        sb2.append(S0(i10));
        sb2.append(b1());
        sb2.append(X0());
        sb2.append(g1());
        sb2.append(T0);
        return sb2.toString();
    }

    @NotNull
    public io.reactivex.a a0(@NotNull Context context) {
        f0.p(context, "context");
        io.reactivex.a ignoreElements = e1(context).filter(new j(new SubscriptionIntegratedCloudRepository$getAccountPurchases$1(this))).flatMap(new k(new SubscriptionIntegratedCloudRepository$getAccountPurchases$2(this))).ignoreElements();
        f0.o(ignoreElements, "override fun getAccountP…  .ignoreElements()\n    }");
        return ignoreElements;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String a1();

    @Nullable
    public String b0() {
        ProductPurchase productPurchase = this.f29240q;
        if (productPurchase != null) {
            return productPurchase.getProductID();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String c1();

    @NotNull
    public z<VerifyReceiptResult> d0(@NotNull String str, @NotNull Purchase purchase) {
        f0.p(str, "sku");
        f0.p(purchase, "purchase");
        z<VerifyReceiptResult> doOnNext = F1(str, purchase).doOnSubscribe(new e(new SubscriptionIntegratedCloudRepository$verifyAccountReceipt$1(this, purchase, str))).doOnNext(new f(new SubscriptionIntegratedCloudRepository$verifyAccountReceipt$2(this, purchase)));
        f0.o(doOnNext, "override fun verifyAccou…oken)\n            }\n    }");
        return doOnNext;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<List<ProductDetails>> d1(@NotNull Context context);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract z<List<Purchase>> e1(@NotNull Context context);

    /* access modifiers changed from: protected */
    @NotNull
    public abstract String f1();

    @Nullable
    public String k() {
        String deviceId;
        ProductPurchase productPurchase = this.f29240q;
        boolean z10 = false;
        if (!(productPurchase == null || (deviceId = productPurchase.getDeviceId()) == null)) {
            if (deviceId.length() > 0) {
                z10 = true;
            }
        }
        if (z10) {
            ProductPurchase productPurchase2 = this.f29240q;
            f0.m(productPurchase2);
            return productPurchase2.getDeviceId();
        }
        String str = null;
        for (ActivateDeviceResult next : this.f29239p.values()) {
            if (str == null || !next.isActivateSuccess()) {
                str = next.getDeviceId();
            }
        }
        return str;
    }

    /* access modifiers changed from: protected */
    public abstract boolean k1();

    /* access modifiers changed from: protected */
    public boolean l1() {
        return false;
    }

    public int n(@NotNull ActivateDeviceResultV2 activateDeviceResultV2) {
        String k10;
        f0.p(activateDeviceResultV2, "activateDeviceResult");
        Integer num = null;
        for (ActivateDeviceResultV2.ActivateDeviceBean next : activateDeviceResultV2.getActiveResultList()) {
            if (num == null || !next.isActivateSuccess()) {
                num = Integer.valueOf(next.getActivateDeviceStatus());
            }
            HashMap<String, ActivateDeviceResult> hashMap = this.f29239p;
            String subscriptionGroup = next.getSubscriptionGroup();
            f0.o(subscriptionGroup, "activateDeviceBean.subscriptionGroup");
            hashMap.put(subscriptionGroup, new ActivateDeviceResult(next));
        }
        Collection acceptedProviderList = activateDeviceResultV2.getAcceptedProviderList();
        if (!(acceptedProviderList == null || acceptedProviderList.isEmpty()) && (k10 = k()) != null) {
            List<String> acceptedProviderList2 = activateDeviceResultV2.getAcceptedProviderList();
            f0.o(acceptedProviderList2, "activateDeviceResult.acceptedProviderList");
            B1(acceptedProviderList2, k10);
        }
        K0(num != null ? num.intValue() : -1);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* access modifiers changed from: protected */
    public abstract boolean n1();

    public boolean o() {
        return f0.g(SubscriptionGroup.HOMESHIELD_SECURITY, F());
    }

    /* access modifiers changed from: protected */
    public abstract boolean o1();

    /* access modifiers changed from: protected */
    public abstract boolean p1();

    /* access modifiers changed from: protected */
    public abstract boolean q1();

    @Nullable
    public String r() {
        ProductPurchase productPurchase = this.f29240q;
        if (productPurchase != null) {
            return productPurchase.getDeviceId();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public boolean r1() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean s1() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean t1() {
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean u1() {
        return false;
    }

    /* access modifiers changed from: protected */
    public abstract boolean v1();

    @NotNull
    public z<Integer> w() {
        z<R> map = D0(J0()).map(new o(new SubscriptionIntegratedCloudRepository$activateDeviceService$1(this)));
        f0.o(map, "override fun activateDev…tatus\n            }\n    }");
        return map;
    }

    /* access modifiers changed from: protected */
    public abstract boolean w1();

    /* access modifiers changed from: protected */
    public abstract boolean x1();

    @Nullable
    public String y() {
        ProductPurchase productPurchase = this.f29240q;
        if (productPurchase != null) {
            f0.m(productPurchase);
            return productPurchase.getProductID();
        }
        String str = null;
        for (ActivateDeviceResult next : this.f29239p.values()) {
            if (str == null || !next.isActivateSuccess()) {
                str = next.getProductID();
            }
        }
        return str;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public abstract io.reactivex.a y1(@NotNull Context context, @Nullable String str, boolean z10);

    public int z(@NotNull ActivateDeviceResult activateDeviceResult) {
        f0.p(activateDeviceResult, "activateDeviceResult");
        activateDeviceResult.setSubscriptionGroup(h1(activateDeviceResult.getProductGroup()));
        HashMap<String, ActivateDeviceResult> hashMap = this.f29239p;
        String subscriptionGroup = activateDeviceResult.getSubscriptionGroup();
        f0.o(subscriptionGroup, "activateDeviceResult.subscriptionGroup");
        hashMap.put(subscriptionGroup, activateDeviceResult);
        K0(activateDeviceResult.getStatus());
        return activateDeviceResult.getStatus();
    }
}
