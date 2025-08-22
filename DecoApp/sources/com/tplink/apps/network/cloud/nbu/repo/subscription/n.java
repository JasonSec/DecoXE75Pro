package com.tplink.apps.network.cloud.nbu.repo.subscription;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LiveData;
import com.android.billingclient.api.Purchase;
import com.tplink.apps.extensions.resource.k;
import com.tplink.nbu.bean.billing.BillingResult;
import com.tplink.nbu.bean.billing.DeviceSubscriptionResult;
import com.tplink.nbu.bean.billing.ProductGroupInfoBean;
import com.tplink.nbu.bean.billing.ReceiptParams;
import com.tplink.nbu.bean.billing.ServiceInfoResult;
import com.tplink.nbu.bean.billing.SubscriptionParams;
import com.tplink.nbu.bean.billing.SubscriptionResult;
import com.tplink.nbu.bean.billing.VerifyReceiptResult;
import ha.b;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H&J\u001e\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u001e\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\b0\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00022\u0006\u0010\u0012\u001a\u00020\u000bH&J \u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u000bH&J\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H&J\u001c\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u00030\u00022\u0006\u0010\u001c\u001a\u00020\u0014H&J\"\u0010!\u001a\u00020 2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00142\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\bH&J\b\u0010#\u001a\u00020\"H&J#\u0010%\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b%\u0010&J#\u0010'\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b'\u0010&J#\u0010(\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b(\u0010&J#\u0010)\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b)\u0010&J#\u0010*\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020\"2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0014H&¢\u0006\u0004\b*\u0010&J\u0014\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140+H&J \u00101\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u0002000/0.0-H&J\u0010\u00103\u001a\u00020 2\u0006\u0010\u0019\u001a\u000202H&J\u0012\u00105\u001a\u00020 2\b\u00104\u001a\u0004\u0018\u00010\u0014H&J\u000e\u00106\u001a\b\u0012\u0004\u0012\u00020\u00160\u0002H&J\b\u00107\u001a\u00020\"H&J&\u0010<\u001a\u00020;2\b\u00108\u001a\u0004\u0018\u00010\u00142\b\u00109\u001a\u0004\u0018\u00010\u00142\b\u0010:\u001a\u0004\u0018\u00010\u0014H&J\n\u0010=\u001a\u0004\u0018\u000100H&J\u0012\u0010?\u001a\u00020\"2\b\u0010>\u001a\u0004\u0018\u00010\u0014H&¨\u0006@À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/subscription/n;", "", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/billing/BillingResult;", "Lcom/tplink/nbu/bean/billing/ServiceInfoResult;", "f", "Landroid/content/Context;", "context", "", "Lha/a;", "d", "Lcom/android/billingclient/api/Purchase;", "k1", "Landroid/app/Activity;", "activity", "Lha/b;", "productPurchase", "r0", "purchase", "x0", "", "sku", "Lcom/tplink/nbu/bean/billing/VerifyReceiptResult;", "S0", "Lcom/tplink/nbu/bean/billing/SubscriptionParams;", "params", "Lcom/tplink/nbu/bean/billing/SubscriptionResult;", "E0", "deviceId", "Lcom/tplink/nbu/bean/billing/DeviceSubscriptionResult;", "B1", "subscriptionGroups", "Lkotlin/d1;", "g", "", "C0", "isOwner", "M", "(ZLjava/lang/String;)Ljava/lang/Boolean;", "p0", "T", "f2", "a0", "", "q1", "Landroidx/lifecycle/LiveData;", "Lcom/tplink/apps/extensions/resource/k;", "", "Lcom/tplink/nbu/bean/billing/ProductGroupInfoBean;", "e", "Lcom/tplink/nbu/bean/billing/ReceiptParams;", "W1", "purchaseToken", "Y0", "u1", "A1", "productID", "accountID", "deviceID", "Lio/reactivex/a;", "H0", "K0", "subscriptionGroup", "Z", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface n {
    boolean A1();

    @NotNull
    z<BillingResult<DeviceSubscriptionResult>> B1(@NotNull String str);

    boolean C0();

    @NotNull
    z<SubscriptionResult> E0(@Nullable SubscriptionParams subscriptionParams);

    @NotNull
    a H0(@Nullable String str, @Nullable String str2, @Nullable String str3);

    @Nullable
    ProductGroupInfoBean K0();

    @Nullable
    Boolean M(boolean z10, @Nullable String str);

    @NotNull
    z<VerifyReceiptResult> S0(@Nullable String str, @NotNull Purchase purchase);

    @Nullable
    Boolean T(boolean z10, @Nullable String str);

    void W1(@NotNull ReceiptParams receiptParams);

    void Y0(@Nullable String str);

    boolean Z(@Nullable String str);

    @Nullable
    Boolean a0(boolean z10, @Nullable String str);

    @NotNull
    z<List<ha.a>> d(@Nullable Context context);

    @NotNull
    LiveData<k<Map<String, ProductGroupInfoBean>>> e();

    @NotNull
    z<BillingResult<ServiceInfoResult>> f();

    @Nullable
    Boolean f2(boolean z10, @Nullable String str);

    void g(@Nullable String str, @NotNull List<String> list);

    @NotNull
    z<List<Purchase>> k1(@Nullable Context context);

    @Nullable
    Boolean p0(boolean z10, @Nullable String str);

    @NotNull
    Map<String, String> q1();

    @NotNull
    z<Purchase> r0(@NotNull Activity activity, @NotNull b bVar);

    @NotNull
    z<VerifyReceiptResult> u1();

    @NotNull
    z<Purchase> x0(@NotNull Purchase purchase);
}
