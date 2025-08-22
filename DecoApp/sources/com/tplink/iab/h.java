package com.tplink.iab;

import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.g;
import com.android.billingclient.api.l;
import com.android.billingclient.api.n;
import com.android.billingclient.api.o;
import com.android.billingclient.api.p;
import com.android.billingclient.api.r;
import io.reactivex.g0;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.subjects.PublishSubject;
import io.reactivex.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import ol.f;

public final class h extends io.reactivex.a implements g, o, f {

    /* renamed from: f  reason: collision with root package name */
    private static final String f47028f = "BillingService";

    /* renamed from: g  reason: collision with root package name */
    private static final int f47029g = 64;

    /* renamed from: h  reason: collision with root package name */
    private static final h f47030h = new h();

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f47031a = new AtomicBoolean(false);
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public BillingClient f47032b;

    /* renamed from: c  reason: collision with root package name */
    private io.reactivex.d f47033c;

    /* renamed from: d  reason: collision with root package name */
    private io.reactivex.disposables.b f47034d;

    /* renamed from: e  reason: collision with root package name */
    private io.reactivex.subjects.c<List<Purchase>> f47035e = PublishSubject.l();

    static final class a extends z<List<ProductDetails>> implements f, l {

        /* renamed from: a  reason: collision with root package name */
        private final h f47036a;

        /* renamed from: b  reason: collision with root package name */
        private final p f47037b;

        /* renamed from: c  reason: collision with root package name */
        private final CancellableDisposable f47038c;

        /* renamed from: d  reason: collision with root package name */
        private g0<? super List<ProductDetails>> f47039d;

        a(h hVar, String str, List<String> list) {
            this.f47036a = hVar;
            ArrayList arrayList = new ArrayList();
            for (String b10 : list) {
                arrayList.add(p.b.a().b(b10).c(str).a());
            }
            this.f47037b = p.a().b(arrayList).a();
            this.f47038c = new CancellableDisposable(this);
        }

        public void c(@NonNull com.android.billingclient.api.h hVar, @NonNull List<ProductDetails> list) {
            if (this.f47039d != null && !this.f47038c.isDisposed()) {
                h.J1("onProductDetailsResponse", hVar);
                if (hVar.b() == 0) {
                    this.f47039d.onNext(list);
                    this.f47039d.onComplete();
                    return;
                }
                this.f47039d.onError(new BillingException(hVar.b(), hVar.a()));
            }
        }

        public void cancel() throws Exception {
        }

        /* access modifiers changed from: protected */
        public void subscribeActual(g0<? super List<ProductDetails>> g0Var) {
            this.f47039d = g0Var;
            g0Var.onSubscribe(this.f47038c);
            this.f47036a.f47032b.i(this.f47037b, this);
        }
    }

    static final class b extends io.reactivex.a implements f, com.android.billingclient.api.c {

        /* renamed from: a  reason: collision with root package name */
        private final BillingClient f47040a;

        /* renamed from: b  reason: collision with root package name */
        private final com.android.billingclient.api.b f47041b;

        /* renamed from: c  reason: collision with root package name */
        private final CancellableDisposable f47042c = new CancellableDisposable(this);

        /* renamed from: d  reason: collision with root package name */
        private io.reactivex.d f47043d;

        b(BillingClient billingClient, String str) {
            this.f47040a = billingClient;
            this.f47041b = com.android.billingclient.api.b.b().b(str).a();
        }

        /* access modifiers changed from: protected */
        public void M0(io.reactivex.d dVar) {
            this.f47043d = dVar;
            dVar.onSubscribe(this.f47042c);
            this.f47040a.a(this.f47041b, this);
        }

        public void cancel() throws Exception {
        }

        public void g(@NonNull com.android.billingclient.api.h hVar) {
            if (this.f47043d != null && !this.f47042c.isDisposed()) {
                h.J1("onAcknowledgePurchaseResponse", hVar);
                if (hVar.b() == 0) {
                    this.f47043d.onComplete();
                } else {
                    this.f47043d.onError(new BillingException(hVar.b(), hVar.a()));
                }
            }
        }
    }

    static final class c extends z<d> implements f, n {

        /* renamed from: a  reason: collision with root package name */
        private final h f47044a;

        /* renamed from: b  reason: collision with root package name */
        private final r f47045b;

        /* renamed from: c  reason: collision with root package name */
        private final CancellableDisposable f47046c = new CancellableDisposable(this);

        /* renamed from: d  reason: collision with root package name */
        private g0<? super d> f47047d;

        c(h hVar, String str) {
            this.f47044a = hVar;
            this.f47045b = r.a().b(str).a();
        }

        public void b(@NonNull com.android.billingclient.api.h hVar, @NonNull List<Purchase> list) {
            if (this.f47047d != null && !this.f47046c.isDisposed()) {
                h.J1("onProductDetailsResponse", hVar);
                if (hVar.b() == 0) {
                    this.f47047d.onNext(new d(hVar, list));
                    this.f47047d.onComplete();
                    return;
                }
                this.f47047d.onError(new BillingException(hVar.b(), hVar.a()));
            }
        }

        public void cancel() throws Exception {
        }

        /* access modifiers changed from: protected */
        public void subscribeActual(g0<? super d> g0Var) {
            this.f47047d = g0Var;
            g0Var.onSubscribe(this.f47046c);
            this.f47044a.f47032b.l(this.f47045b, this);
        }
    }

    static class d {

        /* renamed from: a  reason: collision with root package name */
        private com.android.billingclient.api.h f47048a;

        /* renamed from: b  reason: collision with root package name */
        private List<Purchase> f47049b;

        public d(com.android.billingclient.api.h hVar, List<Purchase> list) {
            this.f47048a = hVar;
            this.f47049b = list;
        }

        public com.android.billingclient.api.h a() {
            return this.f47048a;
        }

        public List<Purchase> b() {
            return this.f47049b;
        }

        public void c(com.android.billingclient.api.h hVar) {
            this.f47048a = hVar;
        }

        public void d(List<Purchase> list) {
            this.f47049b = list;
        }
    }

    private h() {
    }

    private String A1(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }
        String e10 = xd.a.e(str);
        return e10.length() <= 64 ? e10 : "";
    }

    @UiThread
    private boolean B1() {
        BillingClient billingClient = this.f47032b;
        return billingClient != null && billingClient.f();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void C1(Purchase purchase, Activity activity, String str, ProductDetails productDetails, String str2, int i10, io.reactivex.disposables.b bVar) throws Exception {
        if (purchase != null) {
            K1(BillingClient.FeatureType.SUBSCRIPTIONS_UPDATE);
        }
        I1(activity, str, productDetails, str2, purchase, i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D1(Context context, io.reactivex.disposables.b bVar) throws Exception {
        if (this.f47032b == null) {
            this.f47032b = BillingClient.h(context).c().d(this).a();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void E1(String str, io.reactivex.disposables.b bVar) throws Exception {
        if ("subs".equals(str)) {
            K1(BillingClient.FeatureType.SUBSCRIPTIONS);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void F1(String str, io.reactivex.disposables.b bVar) throws Exception {
        if ("subs".equals(str)) {
            K1(BillingClient.FeatureType.SUBSCRIPTIONS);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ List G1(d dVar) throws Exception {
        if (dVar.a().b() == 0) {
            return dVar.b();
        }
        throw new BillingException(dVar.a().b(), (String) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void H1(String str, io.reactivex.disposables.b bVar) throws Exception {
        if ("subs".equals(str)) {
            K1(BillingClient.FeatureType.SUBSCRIPTIONS);
        }
    }

    @UiThread
    private void I1(Activity activity, String str, ProductDetails productDetails, String str2, Purchase purchase, int i10) throws BillingException {
        BillingFlowParams.a c10 = BillingFlowParams.a().e(Collections.singletonList(BillingFlowParams.b.a().c(productDetails).b(str2).a())).c(A1(str));
        if (purchase != null) {
            c10.g(BillingFlowParams.SubscriptionUpdateParams.a().b(purchase.i()).g(i10).a());
        }
        com.android.billingclient.api.h g10 = this.f47032b.g(activity, c10.a());
        J1("launchBillingFlow", g10);
        if (g10.b() != 0) {
            throw new BillingException(g10.b(), g10.a());
        }
    }

    /* access modifiers changed from: private */
    public static void J1(String str, com.android.billingclient.api.h hVar) {
        td.a.l(f47028f, String.format("%1$s ResponseCode:%2$s, DebugMessage:%3$s", new Object[]{str, Integer.valueOf(hVar.b()), hVar.a()}));
    }

    private void K1(String str) throws BillingException {
        com.android.billingclient.api.h e10 = this.f47032b.e(str);
        J1("onAssemblyFeatureSupported", e10);
        if (e10.b() != 0) {
            throw new BillingException(e10.b(), e10.a());
        }
    }

    private z<List<ProductDetails>> M1(String str, List<String> list) {
        return new a(this, str, list).doOnSubscribe(new e(this, str)).subscribeOn(io.reactivex.android.schedulers.a.c());
    }

    private z<List<Purchase>> O1(String str) {
        return new c(this, str).doOnSubscribe(new a(this, str)).map(new b()).doOnSubscribe(new c(this, str)).subscribeOn(io.reactivex.android.schedulers.a.c());
    }

    private void P1() {
        if (this.f47031a.compareAndSet(false, true)) {
            this.f47032b.p(this);
        }
    }

    private z<Purchase> u1(Activity activity, String str, ProductDetails productDetails, String str2, Purchase purchase, int i10) {
        return this.f47035e.flatMap(new f()).doOnSubscribe(new g(this, purchase, activity, str, productDetails, str2, i10)).subscribeOn(io.reactivex.android.schedulers.a.c());
    }

    @UiThread
    private io.reactivex.a x1(Context context) {
        return B1() ? io.reactivex.a.w() : R(new d(this, context));
    }

    public static h z1() {
        return f47030h;
    }

    public z<List<ProductDetails>> L1(Context context, String str, List<String> list) {
        return x1(context).o(M1(str, list));
    }

    /* access modifiers changed from: protected */
    public void M0(io.reactivex.d dVar) {
        this.f47033c = dVar;
        CancellableDisposable cancellableDisposable = new CancellableDisposable(this);
        this.f47034d = cancellableDisposable;
        dVar.onSubscribe(cancellableDisposable);
        P1();
    }

    public z<List<Purchase>> N1(Context context, String str) {
        return x1(context).o(O1(str));
    }

    public void a(@NonNull com.android.billingclient.api.h hVar) {
        if (this.f47033c != null && !this.f47034d.isDisposed()) {
            J1("onBillingSetupFinished", hVar);
            if (hVar.b() == 0) {
                this.f47033c.onComplete();
            } else {
                this.f47033c.onError(new BillingException(hVar.b(), hVar.a()));
            }
            this.f47031a.compareAndSet(true, false);
        }
    }

    public void c() {
        td.a.B(f47028f, "onBillingServiceDisconnected");
        this.f47031a.compareAndSet(true, false);
    }

    public void cancel() throws Exception {
    }

    public void f(@NonNull com.android.billingclient.api.h hVar, @Nullable List<Purchase> list) {
        io.reactivex.subjects.c<List<Purchase>> cVar = this.f47035e;
        if (cVar != null && !cVar.g() && !this.f47035e.i()) {
            J1("onPurchasesUpdated", hVar);
            if (hVar.b() == 0) {
                io.reactivex.subjects.c<List<Purchase>> cVar2 = this.f47035e;
                if (list == null) {
                    list = new ArrayList<>();
                }
                cVar2.onNext(list);
                this.f47035e.onComplete();
            } else {
                this.f47035e.onError(new BillingException(hVar.b(), hVar.a()));
            }
            this.f47035e = PublishSubject.l();
        }
    }

    public io.reactivex.a t1(String str) {
        return new b(this.f47032b, str);
    }

    public z<Purchase> v1(Activity activity, String str, ProductDetails productDetails, String str2, Purchase purchase) {
        return w1(activity, str, productDetails, str2, purchase, 1);
    }

    public z<Purchase> w1(Activity activity, String str, ProductDetails productDetails, String str2, Purchase purchase, int i10) {
        return x1(activity).o(u1(activity, str, productDetails, str2, purchase, i10));
    }

    @UiThread
    public void y1() {
        BillingClient billingClient = this.f47032b;
        if (billingClient != null && billingClient.f()) {
            td.a.B(f47028f, "disconnectBillingService");
            this.f47032b.c();
            this.f47032b = null;
        }
    }
}
