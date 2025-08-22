package com.tplink.apps.network.cloud.nbu.repo.subscription;

import ae.d;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.f0;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.network.cloud.nbu.repo.AbstractNbuCloudStoreRepository;
import com.tplink.iab.BillingException;
import com.tplink.iab.h;
import com.tplink.nbu.bean.billing.BillingResult;
import com.tplink.nbu.bean.billing.DeviceSubscriptionParams;
import com.tplink.nbu.bean.billing.DeviceSubscriptionResult;
import com.tplink.nbu.bean.billing.ProductBean;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.nbu.bean.billing.ProductListResult;
import com.tplink.nbu.bean.billing.ProductPlatform;
import com.tplink.nbu.bean.billing.PurchaseData;
import com.tplink.nbu.bean.billing.ReceiptParams;
import com.tplink.nbu.bean.billing.ServiceBean;
import com.tplink.nbu.bean.billing.ServiceInfoParams;
import com.tplink.nbu.bean.billing.ServiceInfoResult;
import com.tplink.nbu.bean.billing.SubscriptionGroup;
import com.tplink.nbu.bean.billing.SubscriptionParams;
import com.tplink.nbu.bean.billing.SubscriptionResult;
import com.tplink.nbu.bean.billing.SubscriptionTrackParams;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import gm.l;
import ha.c;
import io.reactivex.e0;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00012\u00020\u00012\u00020\u0002:\u0004\u0001\u0001B\u001d\u0012\b\u0010\u0001\u001a\u00030\u0001\u0012\b\u0010\u0001\u001a\u00030\u0001¢\u0006\u0006\b\u0001\u0010\u0001J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002JF\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010H\u0002J\"\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0002J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u0010H\u0002J\u001e\u0010 \u001a\u00020\u001f2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0002JD\u0010%\u001a\u00020\u001f2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001d0\u001c2&\u0010$\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"0!j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"`#H\u0002J@\u0010)\u001a\u00020\u001f2&\u0010$\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"0!j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"`#2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0010H\u0002J\u0010\u0010,\u001a\u00020\u001f2\u0006\u0010+\u001a\u00020*H\u0002J\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020/0-2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u000e0-H\u0002J$\u00102\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0012\u001a\u00020\u00102\b\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u00101\u001a\u00020\u0018H\u0002J \u00106\u001a\u00020\u001f2\u000e\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010-2\u0006\u00105\u001a\u00020\u0010H\u0002J\u001e\u00108\u001a\u0004\u0018\u00010&2\b\u00107\u001a\u0004\u0018\u00010\u001d2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0002J\b\u00109\u001a\u00020\u001fH\u0014J\u0014\u0010<\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020;0:0\u0005H\u0016J\u001e\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020/0-0\u00052\b\u0010>\u001a\u0004\u0018\u00010=H\u0016J\u001e\u0010@\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0-0\u00052\b\u0010>\u001a\u0004\u0018\u00010=H\u0016J\u001e\u0010B\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\t\u001a\u00020\b2\u0006\u0010A\u001a\u00020\nH\u0016J\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00020\f0\u00052\u0006\u0010\u0016\u001a\u00020\fH\u0016J \u0010D\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0016\u001a\u00020\fH\u0016J\u0018\u0010H\u001a\b\u0012\u0004\u0012\u00020G0\u00052\b\u0010F\u001a\u0004\u0018\u00010EH\u0016J\u001c\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020I0:0\u00052\u0006\u00105\u001a\u00020\u0010H\u0016J\"\u0010L\u001a\u00020\u001f2\b\u00105\u001a\u0004\u0018\u00010\u00102\u000e\u0010K\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100-H\u0016J\b\u0010N\u001a\u00020MH\u0016J#\u0010P\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020M2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bP\u0010QJ#\u0010R\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020M2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bR\u0010QJ#\u0010S\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020M2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bS\u0010QJ#\u0010T\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020M2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bT\u0010QJ#\u0010U\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020M2\b\u00105\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\bU\u0010QJ\u0014\u0010V\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001cH\u0016J \u0010Z\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001d0Y0X0WH\u0016J\u0010\u0010[\u001a\u00020\u001f2\u0006\u0010F\u001a\u00020\u0003H\u0016J\u0012\u0010]\u001a\u00020\u001f2\b\u0010\\\u001a\u0004\u0018\u00010\u0010H\u0016J\u000e\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\b\u0010_\u001a\u00020MH\u0016J&\u0010d\u001a\u00020c2\b\u0010`\u001a\u0004\u0018\u00010\u00102\b\u0010a\u001a\u0004\u0018\u00010\u00102\b\u0010b\u001a\u0004\u0018\u00010\u0010H\u0016J\n\u0010e\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010f\u001a\u00020M2\b\u0010(\u001a\u0004\u0018\u00010\u0010H\u0016R\u0014\u0010i\u001a\u00020g8\u0002X\u0004¢\u0006\u0006\n\u0004\bZ\u0010hR\u0014\u0010l\u001a\u00020j8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010kR4\u0010o\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010m0!j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010m`#8\u0002X\u0004¢\u0006\u0006\n\u0004\bL\u0010nR$\u0010t\u001a\u0012\u0012\u0004\u0012\u00020\u00100pj\b\u0012\u0004\u0012\u00020\u0010`q8\u0002X\u0004¢\u0006\u0006\n\u0004\br\u0010sR4\u0010v\u001a\"\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"0!j\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\"`#8\u0002X\u0004¢\u0006\u0006\n\u0004\bu\u0010nR&\u0010{\u001a\u0012\u0012\u0004\u0012\u00020\f0wj\b\u0012\u0004\u0012\u00020\f`x8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\by\u0010zR0\u0010}\u001a\u001e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100!j\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0010`#8\u0002X\u0004¢\u0006\u0006\n\u0004\b|\u0010nR.\u0010\u0001\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u001d0Y0X0~8\u0002X\u0004¢\u0006\u0007\n\u0005\b\u0010\u0001R\u0017\u0010\u0001\u001a\u00020\u00108\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001R\u0017\u0010\u0001\u001a\u00020\u00108\u0002X\u0004¢\u0006\b\n\u0006\b\u0001\u0010\u0001¨\u0006\u0001"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/AbstractNbuCloudStoreRepository;", "Lcom/tplink/apps/network/cloud/nbu/repo/subscription/n;", "Lcom/tplink/nbu/bean/billing/ReceiptParams;", "receiptParams", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;", "H3", "Landroid/app/Activity;", "activity", "Lha/b;", "productPurchaseInfo", "Lcom/android/billingclient/api/Purchase;", "w3", "Lcom/android/billingclient/api/ProductDetails;", "productDetails", "", "offerToken", "sku", "oldPurchase", "oldPurchaseProductId", "m3", "purchase", "purchaseProductId", "", "A3", "productId", "D3", "", "Lcom/tplink/nbu/bean/billing/ProductGroupInfoBean;", "serviceMap", "Lkotlin/d1;", "x3", "Ljava/util/HashMap;", "Lha/c;", "Lkotlin/collections/HashMap;", "subscriptionMap", "z3", "Lcom/tplink/nbu/bean/billing/ServiceBean$ServiceDeviceBean;", "bean", "subscriptionGroup", "y3", "Lcom/tplink/nbu/bean/billing/ProductListResult;", "productListResult", "G3", "", "skuDetails", "Lha/a;", "F3", "status", "C3", "Lcom/tplink/nbu/bean/billing/DeviceSubscriptionResult$DeviceSubscriptionBean;", "deviceSubscriptionList", "deviceId", "v3", "serviceBean", "u3", "onCleared", "Lcom/tplink/nbu/bean/billing/BillingResult;", "Lcom/tplink/nbu/bean/billing/ServiceInfoResult;", "f", "Landroid/content/Context;", "context", "d", "k1", "productPurchase", "r0", "x0", "S0", "Lcom/tplink/nbu/bean/billing/SubscriptionParams;", "params", "Lcom/tplink/nbu/bean/billing/SubscriptionResult;", "E0", "Lcom/tplink/nbu/bean/billing/DeviceSubscriptionResult;", "B1", "subscriptionGroups", "g", "", "C0", "isOwner", "M", "(ZLjava/lang/String;)Ljava/lang/Boolean;", "p0", "T", "f2", "a0", "q1", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "", "e", "W1", "purchaseToken", "Y0", "u1", "A1", "productID", "accountID", "deviceID", "Lio/reactivex/a;", "H0", "K0", "Z", "Lae/d;", "Lae/d;", "mBillingApi", "Lcom/tplink/iab/h;", "Lcom/tplink/iab/h;", "mBillingService", "Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository$b;", "Ljava/util/HashMap;", "mProductSkuPairMap", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "h", "Ljava/util/HashSet;", "mSkuList", "i", "mDeviceSubscriptionMap", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "mPurchaseList", "k", "mAviraServiceStatusMap", "Landroidx/lifecycle/f0;", "l", "Landroidx/lifecycle/f0;", "mAccountServiceData", "m", "Ljava/lang/String;", "mHomeCareNbuCloudUrl", "n", "mHomeCareNbuAuthCloudUrl", "Lmb/d;", "accountContext", "Lcom/tplink/apps/network/cloud/basic/repo/a;", "cloudStore", "<init>", "(Lmb/d;Lcom/tplink/apps/network/cloud/basic/repo/a;)V", "o", "a", "b", "cloud_release"}, k = 1, mv = {1, 7, 1})
public final class NbuBillingIntegratedRepository extends AbstractNbuCloudStoreRepository implements n {
    @NotNull

    /* renamed from: o  reason: collision with root package name */
    public static final a f44046o = new a((u) null);
    @NotNull

    /* renamed from: p  reason: collision with root package name */
    public static final String f44047p = "subscription_billing_tag";
    @NotNull

    /* renamed from: q  reason: collision with root package name */
    public static final String f44048q = "nbu_home_care_cloud_url";
    @NotNull

    /* renamed from: r  reason: collision with root package name */
    public static final String f44049r = "nbu_home_care_cloud_auth_url";
    @NotNull

    /* renamed from: s  reason: collision with root package name */
    public static final String f44050s = "aviraServiceStatus";
    @NotNull

    /* renamed from: t  reason: collision with root package name */
    public static final String f44051t = "aviraLibAuc";
    @NotNull

    /* renamed from: u  reason: collision with root package name */
    public static final String f44052u = "aviraSafethings";
    @NotNull

    /* renamed from: v  reason: collision with root package name */
    public static final String f44053v = "aviraAucSecure";

    /* renamed from: w  reason: collision with root package name */
    public static final int f44054w = -11920;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final d f44055e;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    public final h f44056f;
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private final HashMap<String, b> f44057g = new HashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    public final HashSet<String> f44058h = new HashSet<>();
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private final HashMap<String, c> f44059i = new HashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    public ArrayList<Purchase> f44060j = new ArrayList<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    public final HashMap<String, String> f44061k = new HashMap<>();
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    public final f0<k<Map<String, ProductGroupInfoBean>>> f44062l = new f0<>();
    @NotNull

    /* renamed from: m  reason: collision with root package name */
    private final String f44063m;
    @NotNull

    /* renamed from: n  reason: collision with root package name */
    private final String f44064n;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\t\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\r\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository$a;", "", "", "AVIRA_SERVICE_AUC_SECURE", "Ljava/lang/String;", "AVIRA_SERVICE_LIB_AUC", "AVIRA_SERVICE_SAFE_THINGS", "AVIRA_SERVICE_STATUS", "", "CLOUD_ERROR_REQUEST_LIMIT", "I", "NBU_HOME_CARE_CLOUD_AUTH_URL", "NBU_HOME_CARE_CLOUD_URL", "SUBSCRIPTION_BILLING_TAG", "<init>", "()V", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0016\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0003\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/subscription/NbuBillingIntegratedRepository$b;", "", "Lcom/tplink/nbu/bean/billing/ProductBean;", "a", "Lcom/tplink/nbu/bean/billing/ProductBean;", "b", "()Lcom/tplink/nbu/bean/billing/ProductBean;", "e", "(Lcom/tplink/nbu/bean/billing/ProductBean;)V", "product", "Lcom/android/billingclient/api/ProductDetails;", "Lcom/android/billingclient/api/ProductDetails;", "c", "()Lcom/android/billingclient/api/ProductDetails;", "f", "(Lcom/android/billingclient/api/ProductDetails;)V", "productDetails", "", "Ljava/lang/String;", "()Ljava/lang/String;", "d", "(Ljava/lang/String;)V", "offerToken", "<init>", "cloud_release"}, k = 1, mv = {1, 7, 1})
    public static final class b {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private ProductBean f44066a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private ProductDetails f44067b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private String f44068c;

        public b(@NotNull ProductBean productBean) {
            kotlin.jvm.internal.f0.p(productBean, "product");
            this.f44066a = productBean;
        }

        @Nullable
        public final String a() {
            return this.f44068c;
        }

        @NotNull
        public final ProductBean b() {
            return this.f44066a;
        }

        @Nullable
        public final ProductDetails c() {
            return this.f44067b;
        }

        public final void d(@Nullable String str) {
            this.f44068c = str;
        }

        public final void e(@NotNull ProductBean productBean) {
            kotlin.jvm.internal.f0.p(productBean, "<set-?>");
            this.f44066a = productBean;
        }

        public final void f(@Nullable ProductDetails productDetails) {
            this.f44067b = productDetails;
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public NbuBillingIntegratedRepository(@NotNull mb.d dVar, @NotNull com.tplink.apps.network.cloud.basic.repo.a aVar) {
        super(dVar, aVar);
        kotlin.jvm.internal.f0.p(dVar, "accountContext");
        kotlin.jvm.internal.f0.p(aVar, "cloudStore");
        Object m10 = this.f57358a.m(d.class);
        kotlin.jvm.internal.f0.o(m10, "mNbuCloudClient.create(BillingApi::class.java)");
        this.f44055e = (d) m10;
        h z12 = h.z1();
        kotlin.jvm.internal.f0.o(z12, "getInstance()");
        this.f44056f = z12;
        Object obj = this.mAccountContext.i().i().get("nbu_home_care_cloud_url");
        String str = "";
        this.f44063m = (String) (obj == null ? str : obj);
        Object obj2 = this.mAccountContext.i().i().get(f44049r);
        this.f44064n = obj2 != null ? obj2 : str;
    }

    private final z<Integer> A3(Purchase purchase, String str) {
        String str2;
        z<R> zVar;
        if (purchase == null || str == null) {
            zVar = z.just(-500);
            str2 = "{\n            Observable…CEIPT_CONSUMED)\n        }";
        } else {
            zVar = this.f44055e.e(this.f44063m, new ReceiptParams(this.mAccountContext.d().getAccountId(), new PurchaseData(purchase.e(), str, purchase.i()))).map(new f(NbuBillingIntegratedRepository$judgeReceipt$1.f44070a));
            str2 = "{\n            val purcha…-> obj.status }\n        }";
        }
        kotlin.jvm.internal.f0.o(zVar, str2);
        return zVar;
    }

    /* access modifiers changed from: private */
    public static final Integer B3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (Integer) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0011, code lost:
        r5 = r4.f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.android.billingclient.api.Purchase C3(java.lang.String r3, com.android.billingclient.api.Purchase r4, int r5) throws com.tplink.iab.BillingException {
        /*
            r2 = this;
            r0 = -500(0xfffffffffffffe0c, float:NaN)
            r1 = 0
            if (r5 == r0) goto L_0x0043
            r0 = -200(0xffffffffffffff38, float:NaN)
            if (r5 == r0) goto L_0x0043
            r0 = -100
            if (r5 == r0) goto L_0x003b
            if (r5 != 0) goto L_0x0034
            if (r4 == 0) goto L_0x001f
            java.util.List r5 = r4.f()
            if (r5 == 0) goto L_0x001f
            r0 = 0
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            goto L_0x0020
        L_0x001f:
            r5 = r1
        L_0x0020:
            boolean r3 = kotlin.jvm.internal.f0.g(r3, r5)
            if (r3 == 0) goto L_0x0044
            boolean r3 = r4.n()
            if (r3 != 0) goto L_0x002d
            goto L_0x0043
        L_0x002d:
            com.tplink.iab.BillingException r3 = new com.tplink.iab.BillingException
            r4 = 7
            r3.<init>(r4, r1)
            throw r3
        L_0x0034:
            com.tplink.iab.BillingException r3 = new com.tplink.iab.BillingException
            r4 = 6
            r3.<init>(r4, r1)
            throw r3
        L_0x003b:
            com.tplink.iab.BillingException r3 = new com.tplink.iab.BillingException
            r4 = 1002(0x3ea, float:1.404E-42)
            r3.<init>(r4, r1)
            throw r3
        L_0x0043:
            r4 = r1
        L_0x0044:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository.C3(java.lang.String, com.android.billingclient.api.Purchase, int):com.android.billingclient.api.Purchase");
    }

    private final String D3(String str) {
        if (str == null || this.f44057g.get(str) != null) {
            return str;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<b> it2 = this.f44057g.values().iterator();
        while (it2.hasNext()) {
            b next = it2.next();
            if ((next != null ? next.b() : null) != null && kotlin.jvm.internal.f0.g(str, next.b().getProductGroup())) {
                String sku = next.b().getSku();
                kotlin.jvm.internal.f0.o(sku, "pair.product.sku");
                arrayList.add(sku);
            }
        }
        return arrayList.size() == 1 ? (String) arrayList.get(0) : str;
    }

    /* access modifiers changed from: private */
    public static final BillingResult E3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (BillingResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public final List<ha.a> F3(List<ProductDetails> list) {
        ProductDetails.d dVar;
        HashMap hashMap = new HashMap();
        for (ProductDetails next : list) {
            b bVar = this.f44057g.get(next.d());
            if (bVar != null) {
                if (next.f() != null) {
                    Collection f10 = next.f();
                    if (!(f10 == null || f10.isEmpty())) {
                        List<ProductDetails.d> f11 = next.f();
                        bVar.d((f11 == null || (dVar = f11.get(0)) == null) ? null : dVar.d());
                    }
                }
                bVar.f(next);
                String sku = bVar.b().getSku();
                kotlin.jvm.internal.f0.o(sku, "pair.product.sku");
                hashMap.put(sku, new ha.a(bVar.b(), next));
            } else {
                List<ProductDetails.d> f12 = next.f();
                if (f12 == null) {
                    f12 = new ArrayList<>();
                }
                for (ProductDetails.d dVar2 : f12) {
                    b bVar2 = this.f44057g.get(dVar2.a());
                    if (bVar2 != null && (bVar2.a() == null || dVar2.b() != null)) {
                        bVar2.d(dVar2.d());
                        bVar2.f(next);
                        String sku2 = bVar2.b().getSku();
                        kotlin.jvm.internal.f0.o(sku2, "basePlanPair.product.sku");
                        ProductBean b10 = bVar2.b();
                        kotlin.jvm.internal.f0.o(dVar2, "offerDetails");
                        hashMap.put(sku2, new ha.a(b10, next, dVar2));
                    }
                }
            }
        }
        Collection values = hashMap.values();
        kotlin.jvm.internal.f0.o(values, "productDetailsMap.values");
        return CollectionsKt___CollectionsKt.T5(values);
    }

    /* access modifiers changed from: private */
    public final void G3(ProductListResult productListResult) {
        String str;
        HashSet<String> hashSet;
        this.f44058h.clear();
        this.f44057g.clear();
        for (ProductBean next : productListResult.getProductList()) {
            if (next.getProductType() == 3 || next.getProductType() == 4) {
                if (next.getSubscriptionGroup() != null) {
                    hashSet = this.f44058h;
                    str = next.getSubscriptionGroup();
                } else {
                    hashSet = this.f44058h;
                    str = next.getSku();
                }
                hashSet.add(str);
            }
            HashMap<String, b> hashMap = this.f44057g;
            String sku = next.getSku();
            kotlin.jvm.internal.f0.o(sku, "bean.sku");
            kotlin.jvm.internal.f0.o(next, "bean");
            hashMap.put(sku, new b(next));
        }
    }

    /* access modifiers changed from: private */
    public final z<VerifyReceiptResult> H3(ReceiptParams receiptParams) {
        z<VerifyReceiptResult> subscribeOn = this.f44055e.d(this.f44064n, receiptParams).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "mBillingApi.verifyReceip…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    /* access modifiers changed from: private */
    public static final SubscriptionResult j3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (SubscriptionResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 k3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void l3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final z<Purchase> m3(Activity activity, ProductDetails productDetails, String str, String str2, Purchase purchase, String str3) {
        String str4;
        z<R> zVar;
        if (productDetails == null) {
            zVar = z.error((Throwable) new BillingException(4, (String) null));
            str4 = "{\n            Observable…AILABLE, null))\n        }";
        } else {
            zVar = A3(purchase, str3).flatMap(new i(new NbuBillingIntegratedRepository$billProductDetails$1(this, activity, productDetails, str, str2, purchase)));
            str4 = "private fun billProductD…        }\n        }\n    }";
        }
        kotlin.jvm.internal.f0.o(zVar, str4);
        return zVar;
    }

    /* access modifiers changed from: private */
    public static final e0 n3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final BillingResult o3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (BillingResult) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 p3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final List q3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (List) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 r3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final e0 s3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        return (e0) lVar.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void t3(l lVar, Object obj) {
        kotlin.jvm.internal.f0.p(lVar, "$tmp0");
        lVar.invoke(obj);
    }

    private final ServiceBean.ServiceDeviceBean u3(ProductGroupInfoBean productGroupInfoBean, String str) {
        if (!(productGroupInfoBean == null || str == null)) {
            for (ServiceBean.ServiceDeviceBean next : productGroupInfoBean.getSupportedDevices()) {
                if (kotlin.jvm.internal.f0.g(str, next.getDeviceId())) {
                    return next;
                }
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public final void v3(List<? extends DeviceSubscriptionResult.DeviceSubscriptionBean> list, String str) {
        Collection collection = list;
        if (collection == null || collection.isEmpty()) {
            Iterator<Map.Entry<String, c>> it2 = this.f44059i.entrySet().iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next().getKey();
                if (str2 != null && kotlin.jvm.internal.f0.g(str2, str)) {
                    it2.remove();
                }
            }
            return;
        }
        c cVar = this.f44059i.get(str);
        if (cVar == null) {
            cVar = new c(false, (String) null, (Integer) null, (Integer) null, (Integer) null, (Integer) null, 63, (u) null);
        }
        cVar.p(list, str);
        this.f44059i.put(str, cVar);
    }

    /* access modifiers changed from: private */
    public final z<Purchase> w3(Activity activity, ha.b bVar) {
        String str;
        ProductDetails productDetails;
        Purchase purchase;
        String str2;
        b bVar2 = this.f44057g.get(bVar.j());
        if (bVar2 != null) {
            ProductDetails c10 = bVar2.c();
            str = bVar2.a();
            productDetails = c10;
        } else {
            productDetails = null;
            str = null;
        }
        Iterator<Purchase> it2 = this.f44060j.iterator();
        while (true) {
            if (!it2.hasNext()) {
                purchase = null;
                str2 = null;
                break;
            }
            Purchase next = it2.next();
            b bVar3 = this.f44057g.get(bVar.l() == null ? next.f().get(0) : bVar.l());
            if ((bVar3 != null ? bVar3.c() : null) != null && kotlin.jvm.internal.f0.g(bVar.i(), bVar3.b().getProductGroup())) {
                ProductDetails c11 = bVar3.c();
                if (kotlin.jvm.internal.f0.g(c11 != null ? c11.d() : null, next.f().get(0))) {
                    str2 = bVar.l() != null ? bVar.l() : next.f().get(0);
                    purchase = next;
                }
            }
        }
        String j10 = bVar.j();
        if (j10 != null) {
            return m3(activity, productDetails, str, j10, purchase, str2);
        }
        z<Purchase> empty = z.empty();
        kotlin.jvm.internal.f0.o(empty, "empty()");
        return empty;
    }

    /* access modifiers changed from: private */
    public final void x3(Map<String, ? extends ProductGroupInfoBean> map) {
        if (map == null) {
            Iterator<Map.Entry<String, c>> it2 = this.f44059i.entrySet().iterator();
            while (it2.hasNext()) {
                c cVar = (c) it2.next().getValue();
                if (cVar != null && cVar.n()) {
                    it2.remove();
                }
            }
            return;
        }
        HashMap hashMap = new HashMap();
        z3(map, hashMap);
        Iterator<Map.Entry<String, c>> it3 = this.f44059i.entrySet().iterator();
        while (it3.hasNext()) {
            c cVar2 = (c) it3.next().getValue();
            if (cVar2 != null && cVar2.n()) {
                it3.remove();
            }
        }
        this.f44059i.putAll(hashMap);
    }

    private final void y3(HashMap<String, c> hashMap, ServiceBean.ServiceDeviceBean serviceDeviceBean, String str) {
        c cVar = hashMap.get(serviceDeviceBean.getDeviceId());
        if (cVar == null) {
            cVar = new c(true, serviceDeviceBean.getDeviceId(), str, serviceDeviceBean.getState());
        } else {
            cVar.o(str, serviceDeviceBean.getState());
        }
        String deviceId = serviceDeviceBean.getDeviceId();
        kotlin.jvm.internal.f0.o(deviceId, "bean.deviceId");
        hashMap.put(deviceId, cVar);
    }

    private final void z3(Map<String, ? extends ProductGroupInfoBean> map, HashMap<String, c> hashMap) {
        ProductGroupInfoBean productGroupInfoBean = (ProductGroupInfoBean) map.get(SubscriptionGroup.HOMESHIELD_SECURITY);
        ProductGroupInfoBean productGroupInfoBean2 = (ProductGroupInfoBean) map.get(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL);
        ProductGroupInfoBean productGroupInfoBean3 = (ProductGroupInfoBean) map.get(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS);
        ProductGroupInfoBean productGroupInfoBean4 = (ProductGroupInfoBean) map.get("HOMECARE_PRO");
        if (productGroupInfoBean != null) {
            for (ServiceBean.ServiceDeviceBean next : productGroupInfoBean.getSupportedDevices()) {
                kotlin.jvm.internal.f0.o(next, "bean");
                y3(hashMap, next, SubscriptionGroup.HOMESHIELD_SECURITY);
            }
        }
        if (productGroupInfoBean2 != null) {
            for (ServiceBean.ServiceDeviceBean next2 : productGroupInfoBean2.getSupportedDevices()) {
                kotlin.jvm.internal.f0.o(next2, "bean");
                y3(hashMap, next2, SubscriptionGroup.HOMESHIELD_PARENTALCONTROL);
            }
        }
        if (productGroupInfoBean3 != null) {
            for (ServiceBean.ServiceDeviceBean next3 : productGroupInfoBean3.getSupportedDevices()) {
                kotlin.jvm.internal.f0.o(next3, "bean");
                y3(hashMap, next3, SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS);
            }
        }
        if (productGroupInfoBean4 != null) {
            for (ServiceBean.ServiceDeviceBean next4 : productGroupInfoBean4.getSupportedDevices()) {
                kotlin.jvm.internal.f0.o(next4, "bean");
                y3(hashMap, next4, "HOMECARE_PRO");
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = (com.tplink.nbu.bean.billing.ProductGroupInfoBean) (r0 = (java.util.Map) r0.c()).get(com.tplink.nbu.bean.billing.SubscriptionGroup.NORTON);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean A1() {
        /*
            r3 = this;
            androidx.lifecycle.f0<com.tplink.apps.extensions.resource.k<java.util.Map<java.lang.String, com.tplink.nbu.bean.billing.ProductGroupInfoBean>>> r0 = r3.f44062l
            java.lang.Object r0 = r0.f()
            com.tplink.apps.extensions.resource.k r0 = (com.tplink.apps.extensions.resource.k) r0
            r1 = 0
            if (r0 == 0) goto L_0x0026
            java.lang.Object r0 = r0.c()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L_0x0014
            goto L_0x0026
        L_0x0014:
            java.lang.String r2 = "NORTON_360"
            java.lang.Object r0 = r0.get(r2)
            com.tplink.nbu.bean.billing.ProductGroupInfoBean r0 = (com.tplink.nbu.bean.billing.ProductGroupInfoBean) r0
            if (r0 == 0) goto L_0x0026
            int r0 = r0.getState()
            r2 = 1
            if (r0 != r2) goto L_0x0026
            r1 = r2
        L_0x0026:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository.A1():boolean");
    }

    @NotNull
    public z<BillingResult<DeviceSubscriptionResult>> B1(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "deviceId");
        z<R> subscribeOn = this.f44055e.f(this.f44063m, new DeviceSubscriptionParams(str)).map(new a(new NbuBillingIntegratedRepository$retrieveDeviceSubscription$1(this, str))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun retrieveDev…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    public boolean C0() {
        Map map;
        k f10 = this.f44062l.f();
        if (f10 == null || (map = (Map) f10.c()) == null) {
            return false;
        }
        ProductGroupInfoBean productGroupInfoBean = (ProductGroupInfoBean) map.get("HOMECARE_PRO");
        ProductGroupInfoBean productGroupInfoBean2 = (ProductGroupInfoBean) map.get(SubscriptionGroup.HOMESHIELD_SECURITY);
        ProductGroupInfoBean productGroupInfoBean3 = (ProductGroupInfoBean) map.get(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL);
        ProductGroupInfoBean productGroupInfoBean4 = (ProductGroupInfoBean) map.get(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS);
        return (productGroupInfoBean != null && productGroupInfoBean.getState() == 1) || (productGroupInfoBean2 != null && productGroupInfoBean2.getState() == 1) || ((productGroupInfoBean3 != null && productGroupInfoBean3.getState() == 1) || (productGroupInfoBean4 != null && productGroupInfoBean4.getState() == 1));
    }

    @NotNull
    public z<SubscriptionResult> E0(@Nullable SubscriptionParams subscriptionParams) {
        z<R> subscribeOn = this.f44055e.g(this.f44063m, subscriptionParams).map(new k(NbuBillingIntegratedRepository$activateDevice$1.f44065a)).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "mBillingApi.updateSubscr…scribeOn(Schedulers.io())");
        return subscribeOn;
    }

    @NotNull
    public io.reactivex.a H0(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        io.reactivex.a w10;
        String str4;
        boolean z10 = false;
        if (!(str2 == null || str2.length() == 0)) {
            if (!(str == null || str.length() == 0)) {
                if (str3 == null || str3.length() == 0) {
                    z10 = true;
                }
                if (!z10) {
                    w10 = this.f44055e.c(this.f44063m, new SubscriptionTrackParams(str, str2, str3)).ignoreElements();
                    str4 = "mBillingApi.trackSubscri…        .ignoreElements()";
                    kotlin.jvm.internal.f0.o(w10, str4);
                    return w10;
                }
            }
        }
        w10 = io.reactivex.a.w();
        str4 = "complete()";
        kotlin.jvm.internal.f0.o(w10, str4);
        return w10;
    }

    @Nullable
    public ProductGroupInfoBean K0() {
        Map map;
        k f10 = this.f44062l.f();
        if (f10 == null || (map = (Map) f10.c()) == null) {
            return null;
        }
        return (ProductGroupInfoBean) map.get(SubscriptionGroup.NORTON);
    }

    @Nullable
    public Boolean M(boolean z10, @Nullable String str) {
        Integer j10;
        Integer m10;
        c cVar = this.f44059i.get(str);
        if (cVar == null || cVar.n() != z10) {
            return null;
        }
        boolean z11 = true;
        if ((cVar.m() == null || (m10 = cVar.m()) == null || m10.intValue() != 1) && (cVar.j() == null || (j10 = cVar.j()) == null || j10.intValue() != 1)) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    @NotNull
    public z<VerifyReceiptResult> S0(@Nullable String str, @NotNull Purchase purchase) {
        kotlin.jvm.internal.f0.p(purchase, "purchase");
        return H3(new ReceiptParams(this.mAccountContext.d().getAccountId(), new PurchaseData(purchase.e(), D3(str), purchase.i())));
    }

    @Nullable
    public Boolean T(boolean z10, @Nullable String str) {
        Map map;
        Integer m10;
        k f10 = this.f44062l.f();
        if (f10 == null || (map = (Map) f10.c()) == null) {
            return Boolean.FALSE;
        }
        if (kotlin.jvm.internal.f0.g(M(z10, str), Boolean.TRUE)) {
            return Boolean.FALSE;
        }
        boolean z11 = true;
        if (z10) {
            ProductGroupInfoBean productGroupInfoBean = (ProductGroupInfoBean) map.get(SubscriptionGroup.HOMESHIELD_SECURITY);
            if (productGroupInfoBean == null || productGroupInfoBean.getState() != 0) {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }
        c cVar = this.f44059i.get(str);
        if (cVar == null || cVar.n()) {
            return null;
        }
        if (cVar.m() == null || (m10 = cVar.m()) == null || m10.intValue() != 0) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    public void W1(@NotNull ReceiptParams receiptParams) {
        kotlin.jvm.internal.f0.p(receiptParams, "params");
        H2(this.mAccountContext.d().getAccountId(), f44047p, "", receiptParams);
    }

    public void Y0(@Nullable String str) {
        z2(this.mAccountContext.d().getAccountId(), f44047p, str);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0016, code lost:
        r3 = (com.tplink.nbu.bean.billing.ProductGroupInfoBean) (r1 = (java.util.Map) (r1 = r2.f44062l.f()).c()).get(r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean Z(@org.jetbrains.annotations.Nullable java.lang.String r3) {
        /*
            r2 = this;
            r0 = 0
            if (r3 == 0) goto L_0x0026
            androidx.lifecycle.f0<com.tplink.apps.extensions.resource.k<java.util.Map<java.lang.String, com.tplink.nbu.bean.billing.ProductGroupInfoBean>>> r1 = r2.f44062l
            java.lang.Object r1 = r1.f()
            com.tplink.apps.extensions.resource.k r1 = (com.tplink.apps.extensions.resource.k) r1
            if (r1 == 0) goto L_0x0026
            java.lang.Object r1 = r1.c()
            java.util.Map r1 = (java.util.Map) r1
            if (r1 != 0) goto L_0x0016
            goto L_0x0026
        L_0x0016:
            java.lang.Object r3 = r1.get(r3)
            com.tplink.nbu.bean.billing.ProductGroupInfoBean r3 = (com.tplink.nbu.bean.billing.ProductGroupInfoBean) r3
            if (r3 == 0) goto L_0x0026
            int r3 = r3.getState()
            r1 = 1
            if (r3 != r1) goto L_0x0026
            r0 = r1
        L_0x0026:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository.Z(java.lang.String):boolean");
    }

    @Nullable
    public Boolean a0(boolean z10, @Nullable String str) {
        Map map;
        Integer k10;
        Integer l10;
        k f10 = this.f44062l.f();
        if (f10 == null || (map = (Map) f10.c()) == null) {
            return Boolean.FALSE;
        }
        if (kotlin.jvm.internal.f0.g(f2(z10, str), Boolean.TRUE)) {
            return Boolean.FALSE;
        }
        boolean z11 = true;
        if (z10) {
            ServiceBean.ServiceDeviceBean u32 = u3((ProductGroupInfoBean) map.get(SubscriptionGroup.HOMESHIELD_PARENTALCONTROL), str);
            ServiceBean.ServiceDeviceBean u33 = u3((ProductGroupInfoBean) map.get(SubscriptionGroup.HOMECARE_ADVANCED_PARENTAL_CONTROLS), str);
            if ((u32 == null || u32.getState() != 2) && (u33 == null || u33.getState() != 2)) {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }
        c cVar = this.f44059i.get(str);
        if (cVar == null || cVar.n()) {
            return null;
        }
        if ((cVar.l() == null || (l10 = cVar.l()) == null || l10.intValue() != 2) && (cVar.k() == null || (k10 = cVar.k()) == null || k10.intValue() != 2)) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    @NotNull
    public z<List<ha.a>> d(@Nullable Context context) {
        z<R> subscribeOn = this.f44055e.a(this.f44063m, ProductPlatform.ANDROID).flatMap(new d(new NbuBillingIntegratedRepository$getProductDetails$1(this, context))).map(new e(new NbuBillingIntegratedRepository$getProductDetails$2(this))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun getProductD…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @NotNull
    public LiveData<k<Map<String, ProductGroupInfoBean>>> e() {
        return this.f44062l;
    }

    @NotNull
    public z<BillingResult<ServiceInfoResult>> f() {
        z<R> subscribeOn = this.f44055e.i(this.f44063m, new ServiceInfoParams("HOMECARE_PRO")).map(new l(new NbuBillingIntegratedRepository$getAccountServices$1(this))).subscribeOn(io.reactivex.schedulers.b.d());
        kotlin.jvm.internal.f0.o(subscribeOn, "override fun getAccountS…On(Schedulers.io())\n    }");
        return subscribeOn;
    }

    @Nullable
    public Boolean f2(boolean z10, @Nullable String str) {
        Integer k10;
        Integer j10;
        Integer l10;
        c cVar = this.f44059i.get(str);
        if (cVar == null || cVar.n() != z10) {
            return null;
        }
        boolean z11 = true;
        if ((cVar.l() == null || (l10 = cVar.l()) == null || l10.intValue() != 1) && ((cVar.j() == null || (j10 = cVar.j()) == null || j10.intValue() != 1) && (cVar.k() == null || (k10 = cVar.k()) == null || k10.intValue() != 1))) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    public void g(@Nullable String str, @NotNull List<String> list) {
        Map map;
        ArrayList arrayList;
        kotlin.jvm.internal.f0.p(list, "subscriptionGroups");
        k f10 = this.f44062l.f();
        if (f10 != null && (map = (Map) f10.c()) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = map.values().iterator();
            while (true) {
                boolean z10 = false;
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                ProductGroupInfoBean productGroupInfoBean = (ProductGroupInfoBean) next;
                if (productGroupInfoBean.getState() == 1) {
                    Collection supportedDevices = productGroupInfoBean.getSupportedDevices();
                    if (!(supportedDevices == null || supportedDevices.isEmpty()) && list.contains(productGroupInfoBean.getSubscriptionGroup())) {
                        z10 = true;
                    }
                }
                if (z10) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(v.Z(arrayList2, 10));
            int i10 = 0;
            for (Object next2 : arrayList2) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt__CollectionsKt.X();
                }
                ProductGroupInfoBean productGroupInfoBean2 = (ProductGroupInfoBean) next2;
                List<ServiceBean.ServiceDeviceBean> supportedDevices2 = productGroupInfoBean2.getSupportedDevices();
                if (supportedDevices2 != null) {
                    kotlin.jvm.internal.f0.o(supportedDevices2, "supportedDevices");
                    Iterable iterable = supportedDevices2;
                    arrayList = new ArrayList(v.Z(iterable, 10));
                    int i12 = 0;
                    for (Object next3 : iterable) {
                        int i13 = i12 + 1;
                        if (i12 < 0) {
                            CollectionsKt__CollectionsKt.X();
                        }
                        ServiceBean.ServiceDeviceBean serviceDeviceBean = (ServiceBean.ServiceDeviceBean) next3;
                        if (kotlin.jvm.internal.f0.g(serviceDeviceBean.getDeviceId(), str)) {
                            serviceDeviceBean.setState(1);
                            String subscriptionGroup = productGroupInfoBean2.getSubscriptionGroup();
                            if (subscriptionGroup != null) {
                                kotlin.jvm.internal.f0.o(subscriptionGroup, "subscriptionGroup");
                                map.put(subscriptionGroup, productGroupInfoBean2);
                            }
                        }
                        arrayList.add(d1.f92397a);
                        i12 = i13;
                    }
                } else {
                    arrayList = null;
                }
                arrayList3.add(arrayList);
                i10 = i11;
            }
            x3(map);
            this.f44062l.n(k.f29754e.g(map));
        }
    }

    @NotNull
    public z<List<Purchase>> k1(@Nullable Context context) {
        z<List<Purchase>> doOnNext = this.f44056f.N1(context, "subs").doOnNext(new j(new NbuBillingIntegratedRepository$getPurchases$1(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun getPurchase…ases)\n            }\n    }");
        return doOnNext;
    }

    /* access modifiers changed from: protected */
    public void onCleared() {
        super.onCleared();
        this.f44062l.n(k.f29754e.g(new HashMap(0)));
        this.f44061k.clear();
    }

    @Nullable
    public Boolean p0(boolean z10, @Nullable String str) {
        Map map;
        Integer m10;
        k f10 = this.f44062l.f();
        if (f10 == null || (map = (Map) f10.c()) == null) {
            return Boolean.FALSE;
        }
        if (kotlin.jvm.internal.f0.g(M(z10, str), Boolean.TRUE)) {
            return Boolean.FALSE;
        }
        boolean z11 = true;
        if (z10) {
            ServiceBean.ServiceDeviceBean u32 = u3((ProductGroupInfoBean) map.get(SubscriptionGroup.HOMESHIELD_SECURITY), str);
            if (u32 == null || u32.getState() != 2) {
                z11 = false;
            }
            return Boolean.valueOf(z11);
        }
        c cVar = this.f44059i.get(str);
        if (cVar == null || cVar.n()) {
            return null;
        }
        if (cVar.m() == null || (m10 = cVar.m()) == null || m10.intValue() != 2) {
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    @NotNull
    public Map<String, String> q1() {
        return this.f44061k;
    }

    @NotNull
    public z<Purchase> r0(@NotNull Activity activity, @NotNull ha.b bVar) {
        kotlin.jvm.internal.f0.p(activity, "activity");
        kotlin.jvm.internal.f0.p(bVar, "productPurchase");
        z<Purchase> doOnNext = z.just(bVar).flatMap(new g(new NbuBillingIntegratedRepository$billProduct$1(this, activity))).doOnNext(new h(new NbuBillingIntegratedRepository$billProduct$2(this)));
        kotlin.jvm.internal.f0.o(doOnNext, "override fun billProduct…it) }\n            }\n    }");
        return doOnNext;
    }

    @NotNull
    public z<VerifyReceiptResult> u1() {
        z<R> flatMap = C2(this.mAccountContext.d().getAccountId(), f44047p, "", ReceiptParams.class).f0(new b(NbuBillingIntegratedRepository$getPurchaseList$1.f44069a)).flatMap(new c(new NbuBillingIntegratedRepository$getPurchaseList$2(this)));
        kotlin.jvm.internal.f0.o(flatMap, "override fun getPurchase…en) }\n            }\n    }");
        return flatMap;
    }

    @NotNull
    public z<Purchase> x0(@NotNull Purchase purchase) {
        kotlin.jvm.internal.f0.p(purchase, "purchase");
        z<Purchase> o10 = this.f44056f.t1(purchase.i()).o(z.just(purchase));
        kotlin.jvm.internal.f0.o(o10, "mBillingService.acknowle…bservable.just(purchase))");
        return o10;
    }
}
