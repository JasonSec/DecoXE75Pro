package com.android.billingclient.api;

import java.util.Collections;
import java.util.List;

final class zzaj implements c, g, j, m, n, o, t {

    /* renamed from: a  reason: collision with root package name */
    private final long f18371a;

    zzaj() {
        this.f18371a = 0;
    }

    zzaj(long j10) {
        this.f18371a = j10;
    }

    public static native void nativeOnAcknowledgePurchaseResponse(int i10, String str, long j10);

    public static native void nativeOnBillingServiceDisconnected();

    public static native void nativeOnBillingSetupFinished(int i10, String str, long j10);

    public static native void nativeOnConsumePurchaseResponse(int i10, String str, String str2, long j10);

    public static native void nativeOnPriceChangeConfirmationResult(int i10, String str, long j10);

    public static native void nativeOnPurchaseHistoryResponse(int i10, String str, PurchaseHistoryRecord[] purchaseHistoryRecordArr, long j10);

    public static native void nativeOnPurchasesUpdated(int i10, String str, Purchase[] purchaseArr);

    public static native void nativeOnQueryPurchasesResponse(int i10, String str, Purchase[] purchaseArr, long j10);

    public static native void nativeOnSkuDetailsResponse(int i10, String str, SkuDetails[] skuDetailsArr, long j10);

    public final void a(h hVar) {
        nativeOnBillingSetupFinished(hVar.b(), hVar.a(), this.f18371a);
    }

    public final void b(h hVar, List<Purchase> list) {
        nativeOnQueryPurchasesResponse(hVar.b(), hVar.a(), (Purchase[]) list.toArray(new Purchase[list.size()]), this.f18371a);
    }

    public final void c() {
        nativeOnBillingServiceDisconnected();
    }

    public final void d(h hVar, List<SkuDetails> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        nativeOnSkuDetailsResponse(hVar.b(), hVar.a(), (SkuDetails[]) list.toArray(new SkuDetails[list.size()]), this.f18371a);
    }

    public final void e(h hVar, List<PurchaseHistoryRecord> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        nativeOnPurchaseHistoryResponse(hVar.b(), hVar.a(), (PurchaseHistoryRecord[]) list.toArray(new PurchaseHistoryRecord[list.size()]), this.f18371a);
    }

    public final void f(h hVar, List<Purchase> list) {
        if (list == null) {
            list = Collections.emptyList();
        }
        nativeOnPurchasesUpdated(hVar.b(), hVar.a(), (Purchase[]) list.toArray(new Purchase[list.size()]));
    }

    public final void g(h hVar) {
        nativeOnAcknowledgePurchaseResponse(hVar.b(), hVar.a(), this.f18371a);
    }

    public final void h(h hVar, String str) {
        nativeOnConsumePurchaseResponse(hVar.b(), hVar.a(), str, this.f18371a);
    }
}
