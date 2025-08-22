package com.android.billingclient.api;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.AnyThread;
import androidx.annotation.Nullable;
import androidx.core.app.p;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.android.billingclient.api.h;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zze;
import com.google.android.gms.internal.play_billing.zzfa;
import com.google.android.gms.internal.play_billing.zzfb;
import com.google.android.gms.internal.play_billing.zzfe;
import com.google.android.gms.internal.play_billing.zzff;
import com.google.android.gms.internal.play_billing.zzfh;
import com.google.android.gms.internal.play_billing.zzfj;
import com.google.android.gms.internal.play_billing.zzfl;
import com.google.android.gms.internal.play_billing.zzfm;
import com.google.android.gms.internal.play_billing.zzfu;
import com.google.android.gms.internal.play_billing.zzfw;
import com.google.android.gms.internal.play_billing.zzu;
import f2.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.json.JSONException;
import pe.h;

class f extends BillingClient {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public volatile int f18242a;

    /* renamed from: b  reason: collision with root package name */
    private final String f18243b;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f18244c;

    /* renamed from: d  reason: collision with root package name */
    private volatile t1 f18245d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public Context f18246e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public k0 f18247f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public volatile zze f18248g;

    /* renamed from: h  reason: collision with root package name */
    private volatile z f18249h;
    /* access modifiers changed from: private */

    /* renamed from: i  reason: collision with root package name */
    public boolean f18250i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f18251j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f18252k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public boolean f18253l;
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f18254m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public boolean f18255n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public boolean f18256o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public boolean f18257p;
    /* access modifiers changed from: private */

    /* renamed from: q  reason: collision with root package name */
    public boolean f18258q;
    /* access modifiers changed from: private */

    /* renamed from: r  reason: collision with root package name */
    public boolean f18259r;
    /* access modifiers changed from: private */

    /* renamed from: s  reason: collision with root package name */
    public boolean f18260s;
    /* access modifiers changed from: private */

    /* renamed from: t  reason: collision with root package name */
    public boolean f18261t;
    /* access modifiers changed from: private */

    /* renamed from: u  reason: collision with root package name */
    public boolean f18262u;
    /* access modifiers changed from: private */

    /* renamed from: v  reason: collision with root package name */
    public boolean f18263v;
    /* access modifiers changed from: private */

    /* renamed from: w  reason: collision with root package name */
    public boolean f18264w;

    /* renamed from: x  reason: collision with root package name */
    private y0 f18265x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f18266y;

    /* renamed from: z  reason: collision with root package name */
    private ExecutorService f18267z;

    private f(Activity activity, y0 y0Var, String str) {
        this(activity.getApplicationContext(), y0Var, new zzaj(), str, (String) null, (d) null, (k0) null);
    }

    @AnyThread
    private f(Context context, y0 y0Var, o oVar, String str, String str2, @Nullable d dVar, @Nullable k0 k0Var) {
        this.f18242a = 0;
        this.f18244c = new Handler(Looper.getMainLooper());
        this.f18252k = 0;
        this.f18243b = str;
        q(context, oVar, y0Var, dVar, str, (k0) null);
    }

    private f(String str) {
        this.f18242a = 0;
        this.f18244c = new Handler(Looper.getMainLooper());
        this.f18252k = 0;
        this.f18243b = str;
    }

    @AnyThread
    f(@Nullable String str, y0 y0Var, Context context, o oVar, @Nullable d dVar, @Nullable k0 k0Var) {
        this(context, y0Var, oVar, K(), (String) null, dVar, (k0) null);
    }

    @AnyThread
    f(@Nullable String str, y0 y0Var, Context context, s0 s0Var, @Nullable k0 k0Var) {
        this.f18242a = 0;
        this.f18244c = new Handler(Looper.getMainLooper());
        this.f18252k = 0;
        this.f18243b = K();
        this.f18246e = context.getApplicationContext();
        zzfl zzv = zzfm.zzv();
        zzv.zzj(K());
        zzv.zzi(this.f18246e.getPackageName());
        this.f18247f = new p0(this.f18246e, (zzfm) zzv.zzc());
        zzb.zzj("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f18245d = new t1(this.f18246e, (s0) null, this.f18247f);
        this.f18265x = y0Var;
    }

    static /* synthetic */ d1 G(f fVar, String str, int i10) {
        Bundle bundle;
        f fVar2 = fVar;
        zzb.zzi("BillingClient", "Querying owned items, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        boolean z10 = true;
        int i11 = 0;
        Bundle zzc = zzb.zzc(fVar2.f18255n, fVar2.f18263v, true, false, fVar2.f18243b);
        List list = null;
        String str2 = null;
        while (true) {
            try {
                if (fVar2.f18255n) {
                    bundle = fVar2.f18248g.zzj(z10 != fVar2.f18263v ? 9 : 19, fVar2.f18246e.getPackageName(), str, str2, zzc);
                    String str3 = str;
                } else {
                    bundle = fVar2.f18248g.zzi(3, fVar2.f18246e.getPackageName(), str, str2);
                }
                e1 a10 = f1.a(bundle, "BillingClient", "getPurchase()");
                h a11 = a10.a();
                if (a11 != m0.f18304l) {
                    fVar2.f18247f.b(j0.a(a10.b(), 9, a11));
                    return new d1(a11, list);
                }
                ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = bundle.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                int i12 = i11;
                int i13 = i12;
                while (i12 < stringArrayList2.size()) {
                    String str4 = stringArrayList2.get(i12);
                    String str5 = stringArrayList3.get(i12);
                    zzb.zzi("BillingClient", "Sku is owned: ".concat(String.valueOf(stringArrayList.get(i12))));
                    try {
                        Purchase purchase = new Purchase(str4, str5);
                        if (TextUtils.isEmpty(purchase.i())) {
                            zzb.zzj("BillingClient", "BUG: empty/null token!");
                            i13 = 1;
                        }
                        arrayList.add(purchase);
                        i12++;
                    } catch (JSONException e10) {
                        zzb.zzk("BillingClient", "Got an exception trying to decode the purchase!", e10);
                        k0 k0Var = fVar2.f18247f;
                        h hVar = m0.f18302j;
                        k0Var.b(j0.a(51, 9, hVar));
                        return new d1(hVar, (List) null);
                    }
                }
                if (i13 != 0) {
                    fVar2.f18247f.b(j0.a(26, 9, m0.f18302j));
                }
                str2 = bundle.getString("INAPP_CONTINUATION_TOKEN");
                zzb.zzi("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                if (TextUtils.isEmpty(str2)) {
                    return new d1(m0.f18304l, arrayList);
                }
                list = null;
                z10 = true;
                i11 = 0;
            } catch (Exception e11) {
                k0 k0Var2 = fVar2.f18247f;
                h hVar2 = m0.f18305m;
                k0Var2.b(j0.a(52, 9, hVar2));
                zzb.zzk("BillingClient", "Got exception trying to get purchasesm try to reconnect", e11);
                return new d1(hVar2, (List) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public final Handler H() {
        return Looper.myLooper() == null ? this.f18244c : new Handler(Looper.myLooper());
    }

    private final h I(h hVar) {
        if (Thread.interrupted()) {
            return hVar;
        }
        this.f18244c.post(new j2(this, hVar));
        return hVar;
    }

    /* access modifiers changed from: private */
    public final h J() {
        return (this.f18242a == 0 || this.f18242a == 3) ? m0.f18305m : m0.f18302j;
    }

    @SuppressLint({"PrivateApi"})
    private static String K() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get((Object) null);
        } catch (Exception unused) {
            return a.f21673b;
        }
    }

    /* access modifiers changed from: private */
    @Nullable
    public final Future L(Callable callable, long j10, @Nullable Runnable runnable, Handler handler) {
        if (this.f18267z == null) {
            this.f18267z = Executors.newFixedThreadPool(zzb.zza, new v(this));
        }
        try {
            Future submit = this.f18267z.submit(callable);
            handler.postDelayed(new i2(submit, runnable), (long) (((double) j10) * 0.95d));
            return submit;
        } catch (Exception e10) {
            zzb.zzk("BillingClient", "Async task throws exception!", e10);
            return null;
        }
    }

    private final void M(String str, m mVar) {
        if (!f()) {
            k0 k0Var = this.f18247f;
            h hVar = m0.f18305m;
            k0Var.b(j0.a(2, 11, hVar));
            mVar.e(hVar, (List<PurchaseHistoryRecord>) null);
            return;
        }
        if (L(new l2(this, str, mVar), h.V, new a2(this, mVar), H()) == null) {
            h J = J();
            this.f18247f.b(j0.a(25, 11, J));
            mVar.e(J, (List<PurchaseHistoryRecord>) null);
        }
    }

    private final void N(String str, n nVar) {
        if (!f()) {
            k0 k0Var = this.f18247f;
            h hVar = m0.f18305m;
            k0Var.b(j0.a(2, 9, hVar));
            nVar.b(hVar, zzu.zzk());
        } else if (TextUtils.isEmpty(str)) {
            zzb.zzj("BillingClient", "Please provide a valid product type.");
            k0 k0Var2 = this.f18247f;
            h hVar2 = m0.f18299g;
            k0Var2.b(j0.a(50, 9, hVar2));
            nVar.b(hVar2, zzu.zzk());
        } else {
            if (L(new k2(this, str, nVar), h.V, new g2(this, nVar), H()) == null) {
                h J = J();
                this.f18247f.b(j0.a(25, 9, J));
                nVar.b(J, zzu.zzk());
            }
        }
    }

    private final void O(h hVar, int i10, int i11) {
        if (hVar.b() != 0) {
            k0 k0Var = this.f18247f;
            zzfa zzv = zzfb.zzv();
            zzfh zzv2 = zzfj.zzv();
            zzv2.zzj(hVar.b());
            zzv2.zzi(hVar.a());
            zzv2.zzk(i10);
            zzv.zzi(zzv2);
            zzv.zzk(5);
            zzfu zzv3 = zzfw.zzv();
            zzv3.zzi(i11);
            zzv.zzj((zzfw) zzv3.zzc());
            k0Var.b((zzfb) zzv.zzc());
            return;
        }
        k0 k0Var2 = this.f18247f;
        zzfe zzv4 = zzff.zzv();
        zzv4.zzj(5);
        zzfu zzv5 = zzfw.zzv();
        zzv5.zzi(i11);
        zzv4.zzi((zzfw) zzv5.zzc());
        k0Var2.c((zzff) zzv4.zzc());
    }

    static /* synthetic */ c0 U(f fVar, String str) {
        f fVar2 = fVar;
        zzb.zzi("BillingClient", "Querying purchase history, item type: ".concat(String.valueOf(str)));
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        Bundle zzc = zzb.zzc(fVar2.f18255n, fVar2.f18263v, true, false, fVar2.f18243b);
        String str2 = null;
        while (fVar2.f18253l) {
            try {
                Bundle zzh = fVar2.f18248g.zzh(6, fVar2.f18246e.getPackageName(), str, str2, zzc);
                e1 a10 = f1.a(zzh, "BillingClient", "getPurchaseHistory()");
                h a11 = a10.a();
                if (a11 != m0.f18304l) {
                    fVar2.f18247f.b(j0.a(a10.b(), 11, a11));
                    return new c0(a11, (List) null);
                }
                ArrayList<String> stringArrayList = zzh.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                ArrayList<String> stringArrayList2 = zzh.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                ArrayList<String> stringArrayList3 = zzh.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
                int i11 = i10;
                int i12 = i11;
                while (i11 < stringArrayList2.size()) {
                    String str3 = stringArrayList2.get(i11);
                    String str4 = stringArrayList3.get(i11);
                    zzb.zzi("BillingClient", "Purchase record found for sku : ".concat(String.valueOf(stringArrayList.get(i11))));
                    try {
                        PurchaseHistoryRecord purchaseHistoryRecord = new PurchaseHistoryRecord(str3, str4);
                        if (TextUtils.isEmpty(purchaseHistoryRecord.e())) {
                            zzb.zzj("BillingClient", "BUG: empty/null token!");
                            i12 = 1;
                        }
                        arrayList.add(purchaseHistoryRecord);
                        i11++;
                    } catch (JSONException e10) {
                        zzb.zzk("BillingClient", "Got an exception trying to decode the purchase!", e10);
                        k0 k0Var = fVar2.f18247f;
                        h hVar = m0.f18302j;
                        k0Var.b(j0.a(51, 11, hVar));
                        return new c0(hVar, (List) null);
                    }
                }
                if (i12 != 0) {
                    fVar2.f18247f.b(j0.a(26, 11, m0.f18302j));
                }
                str2 = zzh.getString("INAPP_CONTINUATION_TOKEN");
                zzb.zzi("BillingClient", "Continuation token: ".concat(String.valueOf(str2)));
                if (TextUtils.isEmpty(str2)) {
                    return new c0(m0.f18304l, arrayList);
                }
                i10 = 0;
            } catch (RemoteException e11) {
                zzb.zzk("BillingClient", "Got exception trying to get purchase history, try to reconnect", e11);
                k0 k0Var2 = fVar2.f18247f;
                h hVar2 = m0.f18305m;
                k0Var2.b(j0.a(59, 11, hVar2));
                return new c0(hVar2, (List) null);
            }
        }
        zzb.zzj("BillingClient", "getPurchaseHistory is not supported on current device");
        return new c0(m0.f18309q, (List) null);
    }

    private void q(Context context, o oVar, y0 y0Var, @Nullable d dVar, String str, @Nullable k0 k0Var) {
        this.f18246e = context.getApplicationContext();
        zzfl zzv = zzfm.zzv();
        zzv.zzj(str);
        zzv.zzi(this.f18246e.getPackageName());
        if (k0Var == null) {
            k0Var = new p0(this.f18246e, (zzfm) zzv.zzc());
        }
        this.f18247f = k0Var;
        if (oVar == null) {
            zzb.zzj("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f18245d = new t1(this.f18246e, oVar, dVar, this.f18247f);
        this.f18265x = y0Var;
        this.f18266y = dVar != null;
    }

    private int r(Activity activity, BillingFlowParams billingFlowParams) {
        return g(activity, billingFlowParams).b();
    }

    private void s(long j10) {
        zzaj zzaj = new zzaj(j10);
        if (f()) {
            zzb.zzi("BillingClient", "Service connection is valid. No need to re-initialize.");
            this.f18247f.c(j0.b(6));
            zzaj.a(m0.f18304l);
            return;
        }
        int i10 = 1;
        if (this.f18242a == 1) {
            zzb.zzj("BillingClient", "Client is already in the process of connecting to billing service.");
            k0 k0Var = this.f18247f;
            h hVar = m0.f18296d;
            k0Var.b(j0.a(37, 6, hVar));
            zzaj.a(hVar);
        } else if (this.f18242a == 3) {
            zzb.zzj("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
            k0 k0Var2 = this.f18247f;
            h hVar2 = m0.f18305m;
            k0Var2.b(j0.a(38, 6, hVar2));
            zzaj.a(hVar2);
        } else {
            this.f18242a = 1;
            this.f18245d.e();
            zzb.zzi("BillingClient", "Starting in-app billing setup.");
            this.f18249h = new z(this, zzaj, (y) null);
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            List<ResolveInfo> queryIntentServices = this.f18246e.getPackageManager().queryIntentServices(intent, 0);
            if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                i10 = 41;
            } else {
                ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                if (serviceInfo != null) {
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    if (!"com.android.vending".equals(str) || str2 == null) {
                        zzb.zzj("BillingClient", "The device doesn't have valid Play Store.");
                        i10 = 40;
                    } else {
                        ComponentName componentName = new ComponentName(str, str2);
                        Intent intent2 = new Intent(intent);
                        intent2.setComponent(componentName);
                        intent2.putExtra("playBillingLibraryVersion", this.f18243b);
                        if (this.f18246e.bindService(intent2, this.f18249h, 1)) {
                            zzb.zzi("BillingClient", "Service was bonded successfully.");
                            return;
                        } else {
                            zzb.zzj("BillingClient", "Connection to Billing service is blocked.");
                            i10 = 39;
                        }
                    }
                }
            }
            this.f18242a = 0;
            zzb.zzi("BillingClient", "Billing service unavailable on device.");
            k0 k0Var3 = this.f18247f;
            h hVar3 = m0.f18295c;
            k0Var3.b(j0.a(i10, 6, hVar3));
            zzaj.a(hVar3);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void A(h hVar) {
        if (this.f18245d.c() != null) {
            this.f18245d.c().f(hVar, (List<Purchase>) null);
            return;
        }
        this.f18245d.b();
        zzb.zzj("BillingClient", "No valid listener is set in BroadcastManager");
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void B(j jVar, i iVar) {
        k0 k0Var = this.f18247f;
        h hVar = m0.f18306n;
        k0Var.b(j0.a(24, 4, hVar));
        jVar.h(hVar, iVar.a());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void C(l lVar) {
        k0 k0Var = this.f18247f;
        h hVar = m0.f18306n;
        k0Var.b(j0.a(24, 7, hVar));
        lVar.c(hVar, new ArrayList());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void D(m mVar) {
        k0 k0Var = this.f18247f;
        h hVar = m0.f18306n;
        k0Var.b(j0.a(24, 11, hVar));
        mVar.e(hVar, (List<PurchaseHistoryRecord>) null);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void E(n nVar) {
        k0 k0Var = this.f18247f;
        h hVar = m0.f18306n;
        k0Var.b(j0.a(24, 9, hVar));
        nVar.b(hVar, zzu.zzk());
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void F(t tVar) {
        k0 k0Var = this.f18247f;
        h hVar = m0.f18306n;
        k0Var.b(j0.a(24, 8, hVar));
        tVar.d(hVar, (List<SkuDetails>) null);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Bundle R(int i10, String str, String str2, BillingFlowParams billingFlowParams, Bundle bundle) throws Exception {
        return this.f18248g.zzg(i10, this.f18246e.getPackageName(), str, str2, (String) null, bundle);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Bundle S(String str, String str2) throws Exception {
        return this.f18248g.zzf(3, this.f18246e.getPackageName(), str, str2, (String) null);
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object Y(b bVar, c cVar) throws Exception {
        try {
            zze zze = this.f18248g;
            String packageName = this.f18246e.getPackageName();
            String a10 = bVar.a();
            String str = this.f18243b;
            Bundle bundle = new Bundle();
            bundle.putString("playBillingLibraryVersion", str);
            Bundle zzd = zze.zzd(9, packageName, a10, bundle);
            int zzb = zzb.zzb(zzd, "BillingClient");
            String zzf = zzb.zzf(zzd, "BillingClient");
            h.a c10 = h.c();
            c10.c(zzb);
            c10.b(zzf);
            cVar.g(c10.a());
            return null;
        } catch (Exception e10) {
            zzb.zzk("BillingClient", "Error acknowledge purchase!", e10);
            k0 k0Var = this.f18247f;
            h hVar = m0.f18305m;
            k0Var.b(j0.a(28, 3, hVar));
            cVar.g(hVar);
            return null;
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object Z(i iVar, j jVar) throws Exception {
        int i10;
        String str;
        String a10 = iVar.a();
        try {
            zzb.zzi("BillingClient", "Consuming purchase with token: " + a10);
            if (this.f18255n) {
                zze zze = this.f18248g;
                String packageName = this.f18246e.getPackageName();
                boolean z10 = this.f18255n;
                String str2 = this.f18243b;
                Bundle bundle = new Bundle();
                if (z10) {
                    bundle.putString("playBillingLibraryVersion", str2);
                }
                Bundle zze2 = zze.zze(9, packageName, a10, bundle);
                i10 = zze2.getInt("RESPONSE_CODE");
                str = zzb.zzf(zze2, "BillingClient");
            } else {
                i10 = this.f18248g.zza(3, this.f18246e.getPackageName(), a10);
                str = "";
            }
            h.a c10 = h.c();
            c10.c(i10);
            c10.b(str);
            h a11 = c10.a();
            if (i10 == 0) {
                zzb.zzi("BillingClient", "Successfully consumed purchase.");
            } else {
                zzb.zzj("BillingClient", "Error consuming purchase with token. Response code: " + i10);
                this.f18247f.b(j0.a(23, 4, a11));
            }
            jVar.h(a11, a10);
            return null;
        } catch (Exception e10) {
            zzb.zzk("BillingClient", "Error consuming purchase!", e10);
            k0 k0Var = this.f18247f;
            h hVar = m0.f18305m;
            k0Var.b(j0.a(29, 4, hVar));
            jVar.h(hVar, a10);
            return null;
        }
    }

    public final void a(b bVar, c cVar) {
        if (!f()) {
            k0 k0Var = this.f18247f;
            h hVar = m0.f18305m;
            k0Var.b(j0.a(2, 3, hVar));
            cVar.g(hVar);
        } else if (TextUtils.isEmpty(bVar.a())) {
            zzb.zzj("BillingClient", "Please provide a valid purchase token.");
            k0 k0Var2 = this.f18247f;
            h hVar2 = m0.f18301i;
            k0Var2.b(j0.a(26, 3, hVar2));
            cVar.g(hVar2);
        } else if (!this.f18255n) {
            k0 k0Var3 = this.f18247f;
            h hVar3 = m0.f18294b;
            k0Var3.b(j0.a(27, 3, hVar3));
            cVar.g(hVar3);
        } else {
            if (L(new b2(this, bVar, cVar), pe.h.V, new c2(this, cVar), H()) == null) {
                h J = J();
                this.f18247f.b(j0.a(25, 3, J));
                cVar.g(J);
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x011e, code lost:
        r0.b(r2);
        r12 = 4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final /* synthetic */ java.lang.Object a0(com.android.billingclient.api.p r25, com.android.billingclient.api.l r26) throws java.lang.Exception {
        /*
            r24 = this;
            r1 = r24
            java.lang.String r2 = "BillingClient"
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.lang.String r0 = r25.c()
            com.google.android.gms.internal.play_billing.zzu r10 = r25.b()
            int r11 = r10.size()
            r4 = 0
        L_0x0016:
            r13 = 0
            if (r4 >= r11) goto L_0x01fc
            int r14 = r4 + 20
            if (r14 <= r11) goto L_0x001f
            r5 = r11
            goto L_0x0020
        L_0x001f:
            r5 = r14
        L_0x0020:
            java.util.ArrayList r6 = new java.util.ArrayList
            java.util.List r4 = r10.subList(r4, r5)
            r6.<init>(r4)
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r5 = r6.size()
            r7 = 0
        L_0x0033:
            if (r7 >= r5) goto L_0x0045
            java.lang.Object r8 = r6.get(r7)
            com.android.billingclient.api.p$b r8 = (com.android.billingclient.api.p.b) r8
            java.lang.String r8 = r8.b()
            r4.add(r8)
            int r7 = r7 + 1
            goto L_0x0033
        L_0x0045:
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            java.lang.String r5 = "ITEM_ID_LIST"
            r8.putStringArrayList(r5, r4)
            java.lang.String r4 = r1.f18243b
            java.lang.String r5 = "playBillingLibraryVersion"
            r8.putString(r5, r4)
            com.google.android.gms.internal.play_billing.zze r4 = r1.f18248g     // Catch:{ Exception -> 0x01e3 }
            boolean r7 = r1.f18264w     // Catch:{ Exception -> 0x01e3 }
            r9 = 1
            if (r9 == r7) goto L_0x0060
            r7 = 17
            goto L_0x0062
        L_0x0060:
            r7 = 20
        L_0x0062:
            android.content.Context r12 = r1.f18246e     // Catch:{ Exception -> 0x01e3 }
            java.lang.String r12 = r12.getPackageName()     // Catch:{ Exception -> 0x01e3 }
            java.lang.String r15 = r1.f18243b     // Catch:{ Exception -> 0x01e3 }
            boolean r16 = android.text.TextUtils.isEmpty(r13)     // Catch:{ Exception -> 0x01e3 }
            if (r16 == 0) goto L_0x0075
            android.content.Context r13 = r1.f18246e     // Catch:{ Exception -> 0x01e3 }
            r13.getPackageName()     // Catch:{ Exception -> 0x01e3 }
        L_0x0075:
            android.os.Bundle r13 = new android.os.Bundle     // Catch:{ Exception -> 0x01e3 }
            r13.<init>()     // Catch:{ Exception -> 0x01e3 }
            r13.putString(r5, r15)     // Catch:{ Exception -> 0x01e3 }
            java.lang.String r5 = "enablePendingPurchases"
            r13.putBoolean(r5, r9)     // Catch:{ Exception -> 0x01e3 }
            java.lang.String r5 = "SKU_DETAILS_RESPONSE_FORMAT"
            java.lang.String r15 = "PRODUCT_DETAILS"
            r13.putString(r5, r15)     // Catch:{ Exception -> 0x01e3 }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ Exception -> 0x01e3 }
            r5.<init>()     // Catch:{ Exception -> 0x01e3 }
            java.util.ArrayList r15 = new java.util.ArrayList     // Catch:{ Exception -> 0x01e3 }
            r15.<init>()     // Catch:{ Exception -> 0x01e3 }
            int r9 = r6.size()     // Catch:{ Exception -> 0x01e3 }
            r18 = r10
            r10 = 0
            r19 = 0
            r20 = 0
        L_0x009e:
            if (r10 >= r9) goto L_0x00d5
            java.lang.Object r21 = r6.get(r10)     // Catch:{ Exception -> 0x01e3 }
            com.android.billingclient.api.p$b r21 = (com.android.billingclient.api.p.b) r21     // Catch:{ Exception -> 0x01e3 }
            r22 = r6
            r6 = 0
            r5.add(r6)     // Catch:{ Exception -> 0x01e3 }
            boolean r23 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x01e3 }
            r6 = 1
            r17 = r23 ^ 1
            r19 = r19 | r17
            java.lang.String r6 = r21.c()     // Catch:{ Exception -> 0x01e3 }
            r21 = r9
            java.lang.String r9 = "first_party"
            boolean r6 = r6.equals(r9)     // Catch:{ Exception -> 0x01e3 }
            if (r6 == 0) goto L_0x00ce
            java.lang.String r6 = "Serialized DocId is required for constructing ExtraParams to query ProductDetails for all first party products."
            r9 = 0
            com.google.android.gms.internal.play_billing.zzm.zzc(r9, r6)     // Catch:{ Exception -> 0x01e3 }
            r15.add(r9)     // Catch:{ Exception -> 0x01e3 }
            r20 = 1
        L_0x00ce:
            int r10 = r10 + 1
            r9 = r21
            r6 = r22
            goto L_0x009e
        L_0x00d5:
            if (r19 == 0) goto L_0x00dc
            java.lang.String r6 = "SKU_OFFER_ID_TOKEN_LIST"
            r13.putStringArrayList(r6, r5)     // Catch:{ Exception -> 0x01e3 }
        L_0x00dc:
            boolean r5 = r15.isEmpty()     // Catch:{ Exception -> 0x01e3 }
            if (r5 != 0) goto L_0x00e7
            java.lang.String r5 = "SKU_SERIALIZED_DOCID_LIST"
            r13.putStringArrayList(r5, r15)     // Catch:{ Exception -> 0x01e3 }
        L_0x00e7:
            if (r20 == 0) goto L_0x00f5
            r5 = 0
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x01e3 }
            if (r6 != 0) goto L_0x00f5
            java.lang.String r6 = "accountName"
            r13.putString(r6, r5)     // Catch:{ Exception -> 0x01e3 }
        L_0x00f5:
            r5 = r7
            r6 = r12
            r7 = r0
            r10 = 7
            r9 = r13
            android.os.Bundle r4 = r4.zzl(r5, r6, r7, r8, r9)     // Catch:{ Exception -> 0x01e0 }
            java.lang.String r5 = "Item is unavailable for purchase."
            r6 = 4
            if (r4 != 0) goto L_0x0124
            java.lang.String r0 = "queryProductDetailsAsync got empty product details response."
            com.google.android.gms.internal.play_billing.zzb.zzj(r2, r0)
            com.android.billingclient.api.k0 r0 = r1.f18247f
            com.android.billingclient.api.h$a r2 = com.android.billingclient.api.h.c()
            r2.c(r6)
            r2.b(r5)
            com.android.billingclient.api.h r2 = r2.a()
            r4 = 44
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r4, r10, r2)
        L_0x011e:
            r0.b(r2)
            r12 = r6
            goto L_0x01ff
        L_0x0124:
            java.lang.String r7 = "DETAILS_LIST"
            boolean r8 = r4.containsKey(r7)
            if (r8 != 0) goto L_0x017d
            int r12 = com.google.android.gms.internal.play_billing.zzb.zzb(r4, r2)
            java.lang.String r5 = com.google.android.gms.internal.play_billing.zzb.zzf(r4, r2)
            if (r12 == 0) goto L_0x015b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r4 = "getSkuDetails() failed for queryProductDetailsAsync. Response code: "
            r0.append(r4)
            r0.append(r12)
            java.lang.String r0 = r0.toString()
            com.google.android.gms.internal.play_billing.zzb.zzj(r2, r0)
            com.android.billingclient.api.k0 r0 = r1.f18247f
            r2 = 23
            com.android.billingclient.api.h r4 = com.android.billingclient.api.m0.a(r12, r5)
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r2, r10, r4)
            r0.b(r2)
            goto L_0x01ff
        L_0x015b:
            java.lang.String r0 = "getSkuDetails() returned a bundle with neither an error nor a product detail list for queryProductDetailsAsync."
            com.google.android.gms.internal.play_billing.zzb.zzj(r2, r0)
            com.android.billingclient.api.k0 r0 = r1.f18247f
            com.android.billingclient.api.h$a r2 = com.android.billingclient.api.h.c()
            r4 = 6
            r2.c(r4)
            r2.b(r5)
            com.android.billingclient.api.h r2 = r2.a()
            r4 = 45
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r4, r10, r2)
            r0.b(r2)
            r12 = 6
            goto L_0x01ff
        L_0x017d:
            java.util.ArrayList r4 = r4.getStringArrayList(r7)
            if (r4 != 0) goto L_0x0193
            java.lang.String r0 = "queryProductDetailsAsync got null response list"
            com.google.android.gms.internal.play_billing.zzb.zzj(r2, r0)
            com.android.billingclient.api.k0 r0 = r1.f18247f
            r2 = 46
            com.android.billingclient.api.h r4 = com.android.billingclient.api.m0.B
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r2, r10, r4)
            goto L_0x011e
        L_0x0193:
            r5 = 0
        L_0x0194:
            int r6 = r4.size()
            if (r5 >= r6) goto L_0x01db
            java.lang.Object r6 = r4.get(r5)
            java.lang.String r6 = (java.lang.String) r6
            com.android.billingclient.api.ProductDetails r7 = new com.android.billingclient.api.ProductDetails     // Catch:{ JSONException -> 0x01b8 }
            r7.<init>(r6)     // Catch:{ JSONException -> 0x01b8 }
            java.lang.String r6 = r7.toString()
            java.lang.String r8 = "Got product details: "
            java.lang.String r6 = r8.concat(r6)
            com.google.android.gms.internal.play_billing.zzb.zzi(r2, r6)
            r3.add(r7)
            int r5 = r5 + 1
            goto L_0x0194
        L_0x01b8:
            r0 = move-exception
            java.lang.String r4 = "Got a JSON exception trying to decode ProductDetails. \n Exception: "
            com.google.android.gms.internal.play_billing.zzb.zzk(r2, r4, r0)
            com.android.billingclient.api.k0 r0 = r1.f18247f
            com.android.billingclient.api.h$a r2 = com.android.billingclient.api.h.c()
            r4 = 6
            r2.c(r4)
            java.lang.String r5 = "Error trying to decode SkuDetails."
            r2.b(r5)
            com.android.billingclient.api.h r2 = r2.a()
            r6 = 47
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r6, r10, r2)
            r0.b(r2)
            goto L_0x01fa
        L_0x01db:
            r4 = r14
            r10 = r18
            goto L_0x0016
        L_0x01e0:
            r0 = move-exception
            r4 = 6
            goto L_0x01e6
        L_0x01e3:
            r0 = move-exception
            r4 = 6
            r10 = 7
        L_0x01e6:
            java.lang.String r5 = "queryProductDetailsAsync got a remote exception (try to reconnect)."
            com.google.android.gms.internal.play_billing.zzb.zzk(r2, r5, r0)
            com.android.billingclient.api.k0 r0 = r1.f18247f
            r2 = 43
            com.android.billingclient.api.h r5 = com.android.billingclient.api.m0.f18302j
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r2, r10, r5)
            r0.b(r2)
            java.lang.String r5 = "An internal error occurred."
        L_0x01fa:
            r12 = r4
            goto L_0x01ff
        L_0x01fc:
            java.lang.String r5 = ""
            r12 = 0
        L_0x01ff:
            com.android.billingclient.api.h$a r0 = com.android.billingclient.api.h.c()
            r0.c(r12)
            r0.b(r5)
            com.android.billingclient.api.h r0 = r0.a()
            r2 = r26
            r2.c(r0, r3)
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.f.a0(com.android.billingclient.api.p, com.android.billingclient.api.l):java.lang.Object");
    }

    public final void b(i iVar, j jVar) {
        if (!f()) {
            k0 k0Var = this.f18247f;
            h hVar = m0.f18305m;
            k0Var.b(j0.a(2, 4, hVar));
            jVar.h(hVar, iVar.a());
            return;
        }
        if (L(new y1(this, iVar, jVar), pe.h.V, new z1(this, jVar, iVar), H()) == null) {
            h J = J();
            this.f18247f.b(j0.a(25, 4, J));
            jVar.h(J, iVar.a());
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object b0(String str, List list, String str2, t tVar) throws Exception {
        String str3;
        int i10;
        Bundle bundle;
        k0 k0Var;
        int i11;
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size) {
                str3 = "";
                i10 = 0;
                break;
            }
            int i13 = i12 + 20;
            ArrayList arrayList2 = new ArrayList(list.subList(i12, i13 > size ? size : i13));
            Bundle bundle2 = new Bundle();
            bundle2.putStringArrayList("ITEM_ID_LIST", arrayList2);
            bundle2.putString("playBillingLibraryVersion", this.f18243b);
            try {
                if (this.f18256o) {
                    zze zze = this.f18248g;
                    String packageName = this.f18246e.getPackageName();
                    int i14 = this.f18252k;
                    String str4 = this.f18243b;
                    Bundle bundle3 = new Bundle();
                    if (i14 >= 9) {
                        bundle3.putString("playBillingLibraryVersion", str4);
                    }
                    if (i14 >= 9) {
                        bundle3.putBoolean("enablePendingPurchases", true);
                    }
                    bundle = zze.zzl(10, packageName, str, bundle2, bundle3);
                    String str5 = str;
                } else {
                    bundle = this.f18248g.zzk(3, this.f18246e.getPackageName(), str, bundle2);
                }
                str3 = "Item is unavailable for purchase.";
                if (bundle == null) {
                    zzb.zzj("BillingClient", "querySkuDetailsAsync got null sku details list");
                    k0Var = this.f18247f;
                    i11 = 44;
                    break;
                } else if (!bundle.containsKey("DETAILS_LIST")) {
                    int zzb = zzb.zzb(bundle, "BillingClient");
                    str3 = zzb.zzf(bundle, "BillingClient");
                    if (zzb != 0) {
                        zzb.zzj("BillingClient", "getSkuDetails() failed. Response code: " + zzb);
                        this.f18247f.b(j0.a(23, 8, m0.a(zzb, str3)));
                        i10 = zzb;
                    } else {
                        zzb.zzj("BillingClient", "getSkuDetails() returned a bundle with neither an error nor a detail list.");
                        this.f18247f.b(j0.a(45, 8, m0.a(6, str3)));
                    }
                } else {
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("DETAILS_LIST");
                    if (stringArrayList == null) {
                        zzb.zzj("BillingClient", "querySkuDetailsAsync got null response list");
                        k0Var = this.f18247f;
                        i11 = 46;
                        break;
                    }
                    int i15 = 0;
                    while (i15 < stringArrayList.size()) {
                        try {
                            SkuDetails skuDetails = new SkuDetails(stringArrayList.get(i15));
                            zzb.zzi("BillingClient", "Got sku details: ".concat(skuDetails.toString()));
                            arrayList.add(skuDetails);
                            i15++;
                        } catch (JSONException e10) {
                            zzb.zzk("BillingClient", "Got a JSON exception trying to decode SkuDetails.", e10);
                            str3 = "Error trying to decode SkuDetails.";
                            this.f18247f.b(j0.a(47, 8, m0.a(6, str3)));
                            arrayList = null;
                            i10 = 6;
                            h.a c10 = h.c();
                            c10.c(i10);
                            c10.b(str3);
                            tVar.d(c10.a(), arrayList);
                            return null;
                        }
                    }
                    i12 = i13;
                }
            } catch (Exception e11) {
                zzb.zzk("BillingClient", "querySkuDetailsAsync got a remote exception (try to reconnect).", e11);
                this.f18247f.b(j0.a(43, 8, m0.f18305m));
                str3 = "Service connection is disconnected.";
                i10 = -1;
                arrayList = null;
            }
        }
        k0Var.b(j0.a(i11, 8, m0.B));
        arrayList = null;
        i10 = 4;
        h.a c102 = h.c();
        c102.c(i10);
        c102.b(str3);
        tVar.d(c102.a(), arrayList);
        return null;
    }

    public final void c() {
        this.f18247f.c(j0.b(12));
        try {
            this.f18245d.d();
            if (this.f18249h != null) {
                this.f18249h.c();
            }
            if (!(this.f18249h == null || this.f18248g == null)) {
                zzb.zzi("BillingClient", "Unbinding from service.");
                this.f18246e.unbindService(this.f18249h);
                this.f18249h = null;
            }
            this.f18248g = null;
            ExecutorService executorService = this.f18267z;
            if (executorService != null) {
                executorService.shutdownNow();
                this.f18267z = null;
            }
        } catch (Exception e10) {
            zzb.zzk("BillingClient", "There was an exception while ending connection!", e10);
        } finally {
            this.f18242a = 3;
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ Object c0(Bundle bundle, Activity activity, ResultReceiver resultReceiver) throws Exception {
        this.f18248g.zzm(12, this.f18246e.getPackageName(), bundle, new b0(new WeakReference(activity), resultReceiver, (a0) null));
        return null;
    }

    public final int d() {
        return this.f18242a;
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.android.billingclient.api.h e(java.lang.String r13) {
        /*
            r12 = this;
            boolean r0 = r12.f()
            r1 = 2
            r2 = 5
            if (r0 != 0) goto L_0x0024
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18305m
            int r0 = r13.b()
            if (r0 == 0) goto L_0x001a
            com.android.billingclient.api.k0 r0 = r12.f18247f
            com.google.android.gms.internal.play_billing.zzfb r1 = com.android.billingclient.api.j0.a(r1, r2, r13)
            r0.b(r1)
            goto L_0x0023
        L_0x001a:
            com.android.billingclient.api.k0 r0 = r12.f18247f
            com.google.android.gms.internal.play_billing.zzff r1 = com.android.billingclient.api.j0.b(r2)
            r0.c(r1)
        L_0x0023:
            return r13
        L_0x0024:
            int r0 = com.android.billingclient.api.m0.D
            int r0 = r13.hashCode()
            r3 = 11
            r4 = 8
            r5 = 7
            r6 = 6
            r7 = 3
            r8 = 4
            r9 = 1
            r10 = 10
            r11 = 9
            switch(r0) {
                case -422092961: goto L_0x00ad;
                case 96321: goto L_0x00a3;
                case 97314: goto L_0x0099;
                case 98307: goto L_0x008f;
                case 99300: goto L_0x0085;
                case 100293: goto L_0x007b;
                case 101286: goto L_0x0071;
                case 102279: goto L_0x0067;
                case 103272: goto L_0x005d;
                case 104265: goto L_0x0052;
                case 207616302: goto L_0x0047;
                case 1987365622: goto L_0x003c;
                default: goto L_0x003a;
            }
        L_0x003a:
            goto L_0x00b7
        L_0x003c:
            java.lang.String r0 = "subscriptions"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = 0
            goto L_0x00b8
        L_0x0047:
            java.lang.String r0 = "priceChangeConfirmation"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r1
            goto L_0x00b8
        L_0x0052:
            java.lang.String r0 = "iii"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r3
            goto L_0x00b8
        L_0x005d:
            java.lang.String r0 = "hhh"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r10
            goto L_0x00b8
        L_0x0067:
            java.lang.String r0 = "ggg"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r11
            goto L_0x00b8
        L_0x0071:
            java.lang.String r0 = "fff"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r4
            goto L_0x00b8
        L_0x007b:
            java.lang.String r0 = "eee"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r5
            goto L_0x00b8
        L_0x0085:
            java.lang.String r0 = "ddd"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r2
            goto L_0x00b8
        L_0x008f:
            java.lang.String r0 = "ccc"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r6
            goto L_0x00b8
        L_0x0099:
            java.lang.String r0 = "bbb"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r7
            goto L_0x00b8
        L_0x00a3:
            java.lang.String r0 = "aaa"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r8
            goto L_0x00b8
        L_0x00ad:
            java.lang.String r0 = "subscriptionsUpdate"
            boolean r0 = r13.equals(r0)
            if (r0 == 0) goto L_0x00b7
            r0 = r9
            goto L_0x00b8
        L_0x00b7:
            r0 = -1
        L_0x00b8:
            switch(r0) {
                case 0: goto L_0x0175;
                case 1: goto L_0x0168;
                case 2: goto L_0x0159;
                case 3: goto L_0x014a;
                case 4: goto L_0x013b;
                case 5: goto L_0x012c;
                case 6: goto L_0x011d;
                case 7: goto L_0x010e;
                case 8: goto L_0x00ff;
                case 9: goto L_0x00f0;
                case 10: goto L_0x00df;
                case 11: goto L_0x00ce;
                default: goto L_0x00bb;
            }
        L_0x00bb:
            java.lang.String r0 = "BillingClient"
            java.lang.String r1 = "Unsupported feature: "
            java.lang.String r13 = r1.concat(r13)
            com.google.android.gms.internal.play_billing.zzb.zzj(r0, r13)
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18317y
            r0 = 34
            r12.O(r13, r0, r9)
            return r13
        L_0x00ce:
            boolean r13 = r12.f18264w
            if (r13 == 0) goto L_0x00d5
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x00d7
        L_0x00d5:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.C
        L_0x00d7:
            r0 = 60
            r1 = 13
            r12.O(r13, r0, r1)
            return r13
        L_0x00df:
            boolean r13 = r12.f18262u
            if (r13 == 0) goto L_0x00e6
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x00e8
        L_0x00e6:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.A
        L_0x00e8:
            r0 = 33
            r1 = 12
            r12.O(r13, r0, r1)
            return r13
        L_0x00f0:
            boolean r13 = r12.f18262u
            if (r13 == 0) goto L_0x00f7
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x00f9
        L_0x00f7:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18318z
        L_0x00f9:
            r0 = 32
            r12.O(r13, r0, r3)
            return r13
        L_0x00ff:
            boolean r13 = r12.f18261t
            if (r13 == 0) goto L_0x0106
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x0108
        L_0x0106:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18314v
        L_0x0108:
            r0 = 20
            r12.O(r13, r0, r10)
            return r13
        L_0x010e:
            boolean r13 = r12.f18260s
            if (r13 == 0) goto L_0x0115
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x0117
        L_0x0115:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18312t
        L_0x0117:
            r0 = 61
            r12.O(r13, r0, r11)
            return r13
        L_0x011d:
            boolean r13 = r12.f18260s
            if (r13 == 0) goto L_0x0124
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x0126
        L_0x0124:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18312t
        L_0x0126:
            r0 = 19
            r12.O(r13, r0, r4)
            return r13
        L_0x012c:
            boolean r13 = r12.f18258q
            if (r13 == 0) goto L_0x0133
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x0135
        L_0x0133:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18313u
        L_0x0135:
            r0 = 21
            r12.O(r13, r0, r5)
            return r13
        L_0x013b:
            boolean r13 = r12.f18259r
            if (r13 == 0) goto L_0x0142
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x0144
        L_0x0142:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18311s
        L_0x0144:
            r0 = 31
            r12.O(r13, r0, r6)
            return r13
        L_0x014a:
            boolean r13 = r12.f18257p
            if (r13 == 0) goto L_0x0151
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x0153
        L_0x0151:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18315w
        L_0x0153:
            r0 = 30
            r12.O(r13, r0, r2)
            return r13
        L_0x0159:
            boolean r13 = r12.f18254m
            if (r13 == 0) goto L_0x0160
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x0162
        L_0x0160:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18310r
        L_0x0162:
            r0 = 35
            r12.O(r13, r0, r8)
            return r13
        L_0x0168:
            boolean r13 = r12.f18251j
            if (r13 == 0) goto L_0x016f
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x0171
        L_0x016f:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18308p
        L_0x0171:
            r12.O(r13, r10, r7)
            return r13
        L_0x0175:
            boolean r13 = r12.f18250i
            if (r13 == 0) goto L_0x017c
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18304l
            goto L_0x017e
        L_0x017c:
            com.android.billingclient.api.h r13 = com.android.billingclient.api.m0.f18307o
        L_0x017e:
            r12.O(r13, r11, r1)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.f.e(java.lang.String):com.android.billingclient.api.h");
    }

    public final boolean f() {
        return (this.f18242a != 2 || this.f18248g == null || this.f18249h == null) ? false : true;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: com.android.billingclient.api.f2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: com.android.billingclient.api.f2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: com.android.billingclient.api.e2} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v15, resolved type: com.android.billingclient.api.f2} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x035a  */
    /* JADX WARNING: Removed duplicated region for block: B:127:0x0367  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x03a0  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x03ab  */
    /* JADX WARNING: Removed duplicated region for block: B:144:0x03b3  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x03ee  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x03f2  */
    /* JADX WARNING: Removed duplicated region for block: B:176:0x0447 A[Catch:{ CancellationException | TimeoutException -> 0x049f, Exception -> 0x0492 }] */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0478 A[Catch:{ CancellationException | TimeoutException -> 0x049f, Exception -> 0x0492 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00f0  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0103  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0112  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x011f  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x013b  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x014b  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x015a  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x016a  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0171  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x0178  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x017b  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x0194  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.android.billingclient.api.h g(android.app.Activity r32, com.android.billingclient.api.BillingFlowParams r33) {
        /*
            r31 = this;
            r8 = r31
            r0 = r32
            java.lang.String r1 = "proxyPackageVersion"
            java.lang.String r9 = "BUY_INTENT"
            boolean r2 = r31.f()
            r10 = 2
            if (r2 != 0) goto L_0x001e
            com.android.billingclient.api.k0 r0 = r8.f18247f
            com.android.billingclient.api.h r1 = com.android.billingclient.api.m0.f18305m
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r10, r10, r1)
        L_0x0017:
            r0.b(r2)
            r8.I(r1)
            return r1
        L_0x001e:
            java.util.ArrayList r2 = r33.h()
            java.util.List r3 = r33.i()
            r4 = 0
            java.lang.Object r5 = com.google.android.gms.internal.play_billing.zzz.zza(r2, r4)
            com.android.billingclient.api.SkuDetails r5 = (com.android.billingclient.api.SkuDetails) r5
            java.lang.Object r6 = com.google.android.gms.internal.play_billing.zzz.zza(r3, r4)
            com.android.billingclient.api.BillingFlowParams$b r6 = (com.android.billingclient.api.BillingFlowParams.b) r6
            if (r5 == 0) goto L_0x003e
            java.lang.String r7 = r5.n()
            java.lang.String r11 = r5.q()
            goto L_0x004e
        L_0x003e:
            com.android.billingclient.api.ProductDetails r7 = r6.b()
            java.lang.String r7 = r7.d()
            com.android.billingclient.api.ProductDetails r11 = r6.b()
            java.lang.String r11 = r11.e()
        L_0x004e:
            java.lang.String r12 = "subs"
            boolean r12 = r11.equals(r12)
            r13 = 9
            java.lang.String r14 = "BillingClient"
            if (r12 == 0) goto L_0x006d
            boolean r12 = r8.f18250i
            if (r12 == 0) goto L_0x005f
            goto L_0x006d
        L_0x005f:
            java.lang.String r0 = "Current client doesn't support subscriptions."
            com.google.android.gms.internal.play_billing.zzb.zzj(r14, r0)
            com.android.billingclient.api.k0 r0 = r8.f18247f
            com.android.billingclient.api.h r1 = com.android.billingclient.api.m0.f18307o
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r13, r10, r1)
            goto L_0x0017
        L_0x006d:
            boolean r12 = r33.r()
            if (r12 == 0) goto L_0x0088
            boolean r12 = r8.f18253l
            if (r12 == 0) goto L_0x0078
            goto L_0x0088
        L_0x0078:
            java.lang.String r0 = "Current client doesn't support extra params for buy intent."
            com.google.android.gms.internal.play_billing.zzb.zzj(r14, r0)
            com.android.billingclient.api.k0 r0 = r8.f18247f
            com.android.billingclient.api.h r1 = com.android.billingclient.api.m0.f18300h
            r2 = 18
        L_0x0083:
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r2, r10, r1)
            goto L_0x0017
        L_0x0088:
            int r12 = r2.size()
            r15 = 1
            if (r12 <= r15) goto L_0x00a0
            boolean r12 = r8.f18260s
            if (r12 == 0) goto L_0x0094
            goto L_0x00a0
        L_0x0094:
            java.lang.String r0 = "Current client doesn't support multi-item purchases."
            com.google.android.gms.internal.play_billing.zzb.zzj(r14, r0)
            com.android.billingclient.api.k0 r0 = r8.f18247f
            com.android.billingclient.api.h r1 = com.android.billingclient.api.m0.f18312t
            r2 = 19
            goto L_0x0083
        L_0x00a0:
            boolean r12 = r3.isEmpty()
            if (r12 != 0) goto L_0x00b7
            boolean r12 = r8.f18261t
            if (r12 == 0) goto L_0x00ab
            goto L_0x00b7
        L_0x00ab:
            java.lang.String r0 = "Current client doesn't support purchases with ProductDetails."
            com.google.android.gms.internal.play_billing.zzb.zzj(r14, r0)
            com.android.billingclient.api.k0 r0 = r8.f18247f
            com.android.billingclient.api.h r1 = com.android.billingclient.api.m0.f18314v
            r2 = 20
            goto L_0x0083
        L_0x00b7:
            boolean r12 = r8.f18253l
            if (r12 == 0) goto L_0x041c
            boolean r12 = r8.f18255n
            boolean r13 = r8.f18266y
            java.lang.String r10 = r8.f18243b
            android.os.Bundle r4 = new android.os.Bundle
            r4.<init>()
            java.lang.String r15 = "playBillingLibraryVersion"
            r4.putString(r15, r10)
            int r10 = r33.c()
            java.lang.String r15 = "prorationMode"
            if (r10 == 0) goto L_0x00db
            int r10 = r33.c()
        L_0x00d7:
            r4.putInt(r15, r10)
            goto L_0x00e6
        L_0x00db:
            int r10 = r33.b()
            if (r10 == 0) goto L_0x00e6
            int r10 = r33.b()
            goto L_0x00d7
        L_0x00e6:
            java.lang.String r10 = r33.d()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L_0x00f9
            java.lang.String r10 = r33.d()
            java.lang.String r15 = "accountId"
            r4.putString(r15, r10)
        L_0x00f9:
            java.lang.String r10 = r33.e()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L_0x010c
            java.lang.String r10 = r33.e()
            java.lang.String r15 = "obfuscatedProfileId"
            r4.putString(r15, r10)
        L_0x010c:
            boolean r10 = r33.q()
            if (r10 == 0) goto L_0x0118
            java.lang.String r10 = "isOfferPersonalizedByDeveloper"
            r15 = 1
            r4.putBoolean(r10, r15)
        L_0x0118:
            r10 = 0
            boolean r15 = android.text.TextUtils.isEmpty(r10)
            if (r15 != 0) goto L_0x0131
            java.util.ArrayList r15 = new java.util.ArrayList
            java.lang.String[] r17 = new java.lang.String[]{r10}
            java.util.List r10 = java.util.Arrays.asList(r17)
            r15.<init>(r10)
            java.lang.String r10 = "skusToReplace"
            r4.putStringArrayList(r10, r15)
        L_0x0131:
            java.lang.String r10 = r33.f()
            boolean r10 = android.text.TextUtils.isEmpty(r10)
            if (r10 != 0) goto L_0x0144
            java.lang.String r10 = r33.f()
            java.lang.String r15 = "oldSkuPurchaseToken"
            r4.putString(r15, r10)
        L_0x0144:
            r10 = 0
            boolean r15 = android.text.TextUtils.isEmpty(r10)
            if (r15 != 0) goto L_0x0150
            java.lang.String r15 = "oldSkuPurchaseId"
            r4.putString(r15, r10)
        L_0x0150:
            java.lang.String r15 = r33.g()
            boolean r15 = android.text.TextUtils.isEmpty(r15)
            if (r15 != 0) goto L_0x0164
            java.lang.String r15 = r33.g()
            java.lang.String r10 = "originalExternalTransactionId"
            r4.putString(r10, r15)
            r10 = 0
        L_0x0164:
            boolean r15 = android.text.TextUtils.isEmpty(r10)
            if (r15 != 0) goto L_0x016f
            java.lang.String r15 = "paymentsPurchaseParams"
            r4.putString(r15, r10)
        L_0x016f:
            if (r12 == 0) goto L_0x0178
            java.lang.String r10 = "enablePendingPurchases"
            r12 = 1
            r4.putBoolean(r10, r12)
            goto L_0x0179
        L_0x0178:
            r12 = 1
        L_0x0179:
            if (r13 == 0) goto L_0x0180
            java.lang.String r10 = "enableAlternativeBilling"
            r4.putBoolean(r10, r12)
        L_0x0180:
            boolean r10 = r2.isEmpty()
            java.lang.String r12 = "additionalSkuTypes"
            java.lang.String r13 = "additionalSkus"
            java.lang.String r15 = "SKU_SERIALIZED_DOCID_LIST"
            r17 = r9
            java.lang.String r9 = "skuDetailsTokens"
            java.lang.String r0 = "SKU_OFFER_ID_TOKEN_LIST"
            r18 = r11
            if (r10 != 0) goto L_0x029a
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            r19 = r7
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r20 = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r21 = r14
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            java.util.Iterator r22 = r2.iterator()
            r23 = 0
            r24 = 0
            r25 = 0
            r26 = 0
        L_0x01bf:
            boolean r27 = r22.hasNext()
            if (r27 == 0) goto L_0x022c
            java.lang.Object r27 = r22.next()
            com.android.billingclient.api.SkuDetails r27 = (com.android.billingclient.api.SkuDetails) r27
            java.lang.String r28 = r27.w()
            boolean r28 = r28.isEmpty()
            if (r28 != 0) goto L_0x01df
            r28 = r6
            java.lang.String r6 = r27.w()
            r10.add(r6)
            goto L_0x01e1
        L_0x01df:
            r28 = r6
        L_0x01e1:
            java.lang.String r6 = r27.t()
            r29 = r5
            java.lang.String r5 = r27.s()
            int r30 = r27.r()
            java.lang.String r8 = r27.v()
            r11.add(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r6)
            r16 = 1
            r6 = r6 ^ 1
            r23 = r23 | r6
            r7.add(r5)
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            r5 = r5 ^ 1
            r24 = r24 | r5
            java.lang.Integer r5 = java.lang.Integer.valueOf(r30)
            r1.add(r5)
            if (r30 == 0) goto L_0x0217
            r5 = r16
            goto L_0x0218
        L_0x0217:
            r5 = 0
        L_0x0218:
            r25 = r25 | r5
            boolean r5 = android.text.TextUtils.isEmpty(r8)
            r5 = r5 ^ 1
            r26 = r26 | r5
            r14.add(r8)
            r8 = r31
            r6 = r28
            r5 = r29
            goto L_0x01bf
        L_0x022c:
            r29 = r5
            r28 = r6
            boolean r5 = r10.isEmpty()
            if (r5 != 0) goto L_0x0239
            r4.putStringArrayList(r9, r10)
        L_0x0239:
            if (r23 == 0) goto L_0x023e
            r4.putStringArrayList(r0, r11)
        L_0x023e:
            if (r24 == 0) goto L_0x0245
            java.lang.String r5 = "SKU_OFFER_ID_LIST"
            r4.putStringArrayList(r5, r7)
        L_0x0245:
            if (r25 == 0) goto L_0x024c
            java.lang.String r5 = "SKU_OFFER_TYPE_LIST"
            r4.putIntegerArrayList(r5, r1)
        L_0x024c:
            if (r26 == 0) goto L_0x0251
            r4.putStringArrayList(r15, r14)
        L_0x0251:
            int r1 = r2.size()
            r5 = 1
            if (r1 <= r5) goto L_0x034d
            java.util.ArrayList r1 = new java.util.ArrayList
            int r6 = r2.size()
            int r6 = r6 + -1
            r1.<init>(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r2.size()
            int r7 = r7 + -1
            r6.<init>(r7)
            r15 = r5
        L_0x026f:
            int r7 = r2.size()
            if (r15 >= r7) goto L_0x0292
            java.lang.Object r7 = r2.get(r15)
            com.android.billingclient.api.SkuDetails r7 = (com.android.billingclient.api.SkuDetails) r7
            java.lang.String r7 = r7.n()
            r1.add(r7)
            java.lang.Object r7 = r2.get(r15)
            com.android.billingclient.api.SkuDetails r7 = (com.android.billingclient.api.SkuDetails) r7
            java.lang.String r7 = r7.q()
            r6.add(r7)
            int r15 = r15 + 1
            goto L_0x026f
        L_0x0292:
            r4.putStringArrayList(r13, r1)
            r4.putStringArrayList(r12, r6)
            goto L_0x034d
        L_0x029a:
            r20 = r1
            r29 = r5
            r28 = r6
            r19 = r7
            r21 = r14
            r5 = 1
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = r3.size()
            int r2 = r2 + -1
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r6 = r3.size()
            int r6 = r6 + -1
            r2.<init>(r6)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r10 = 0
        L_0x02cb:
            int r11 = r3.size()
            if (r10 >= r11) goto L_0x032c
            java.lang.Object r11 = r3.get(r10)
            com.android.billingclient.api.BillingFlowParams$b r11 = (com.android.billingclient.api.BillingFlowParams.b) r11
            com.android.billingclient.api.ProductDetails r14 = r11.b()
            java.lang.String r16 = r14.i()
            boolean r16 = r16.isEmpty()
            if (r16 != 0) goto L_0x02ec
            java.lang.String r5 = r14.i()
            r6.add(r5)
        L_0x02ec:
            java.lang.String r5 = r11.c()
            r7.add(r5)
            java.lang.String r5 = r14.j()
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 != 0) goto L_0x0304
            java.lang.String r5 = r14.j()
            r8.add(r5)
        L_0x0304:
            if (r10 <= 0) goto L_0x0328
            java.lang.Object r5 = r3.get(r10)
            com.android.billingclient.api.BillingFlowParams$b r5 = (com.android.billingclient.api.BillingFlowParams.b) r5
            com.android.billingclient.api.ProductDetails r5 = r5.b()
            java.lang.String r5 = r5.d()
            r1.add(r5)
            java.lang.Object r5 = r3.get(r10)
            com.android.billingclient.api.BillingFlowParams$b r5 = (com.android.billingclient.api.BillingFlowParams.b) r5
            com.android.billingclient.api.ProductDetails r5 = r5.b()
            java.lang.String r5 = r5.e()
            r2.add(r5)
        L_0x0328:
            int r10 = r10 + 1
            r5 = 1
            goto L_0x02cb
        L_0x032c:
            r4.putStringArrayList(r0, r7)
            boolean r5 = r6.isEmpty()
            if (r5 != 0) goto L_0x0338
            r4.putStringArrayList(r9, r6)
        L_0x0338:
            boolean r5 = r8.isEmpty()
            if (r5 != 0) goto L_0x0341
            r4.putStringArrayList(r15, r8)
        L_0x0341:
            boolean r5 = r1.isEmpty()
            if (r5 != 0) goto L_0x034d
            r4.putStringArrayList(r13, r1)
            r4.putStringArrayList(r12, r2)
        L_0x034d:
            boolean r0 = r4.containsKey(r0)
            r8 = r31
            if (r0 == 0) goto L_0x0367
            boolean r0 = r8.f18258q
            if (r0 == 0) goto L_0x035a
            goto L_0x0367
        L_0x035a:
            com.android.billingclient.api.k0 r0 = r8.f18247f
            com.android.billingclient.api.h r1 = com.android.billingclient.api.m0.f18313u
            r2 = 21
        L_0x0360:
            r3 = 2
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r2, r3, r1)
            goto L_0x0017
        L_0x0367:
            java.lang.String r0 = "skuPackageName"
            if (r29 == 0) goto L_0x037f
            java.lang.String r1 = r29.u()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x037f
            java.lang.String r1 = r29.u()
        L_0x0379:
            r4.putString(r0, r1)
            r0 = 0
            r15 = 1
            goto L_0x039a
        L_0x037f:
            if (r28 == 0) goto L_0x0398
            com.android.billingclient.api.ProductDetails r1 = r28.b()
            java.lang.String r1 = r1.h()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0398
            com.android.billingclient.api.ProductDetails r1 = r28.b()
            java.lang.String r1 = r1.h()
            goto L_0x0379
        L_0x0398:
            r0 = 0
            r15 = 0
        L_0x039a:
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto L_0x03a5
            java.lang.String r1 = "accountName"
            r4.putString(r1, r0)
        L_0x03a5:
            android.content.Intent r0 = r32.getIntent()
            if (r0 != 0) goto L_0x03b3
            java.lang.String r0 = "Activity's intent is null."
            r9 = r21
            com.google.android.gms.internal.play_billing.zzb.zzj(r9, r0)
            goto L_0x03e4
        L_0x03b3:
            r9 = r21
            java.lang.String r1 = "PROXY_PACKAGE"
            java.lang.String r2 = r0.getStringExtra(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L_0x03e4
            java.lang.String r0 = r0.getStringExtra(r1)
            java.lang.String r1 = "proxyPackage"
            r4.putString(r1, r0)
            android.content.Context r1 = r8.f18246e     // Catch:{ NameNotFoundException -> 0x03dd }
            android.content.pm.PackageManager r1 = r1.getPackageManager()     // Catch:{ NameNotFoundException -> 0x03dd }
            r2 = 0
            android.content.pm.PackageInfo r0 = r1.getPackageInfo(r0, r2)     // Catch:{ NameNotFoundException -> 0x03dd }
            java.lang.String r0 = r0.versionName     // Catch:{ NameNotFoundException -> 0x03dd }
            r1 = r20
            r4.putString(r1, r0)     // Catch:{ NameNotFoundException -> 0x03df }
            goto L_0x03e4
        L_0x03dd:
            r1 = r20
        L_0x03df:
            java.lang.String r0 = "package not found"
            r4.putString(r1, r0)
        L_0x03e4:
            boolean r0 = r8.f18261t
            if (r0 == 0) goto L_0x03f2
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto L_0x03f2
            r0 = 17
        L_0x03f0:
            r3 = r0
            goto L_0x0404
        L_0x03f2:
            boolean r0 = r8.f18259r
            if (r0 == 0) goto L_0x03fb
            if (r15 == 0) goto L_0x03fb
            r0 = 15
            goto L_0x03f0
        L_0x03fb:
            boolean r0 = r8.f18255n
            if (r0 == 0) goto L_0x0402
            r3 = 9
            goto L_0x0404
        L_0x0402:
            r0 = 6
            goto L_0x03f0
        L_0x0404:
            com.android.billingclient.api.e2 r0 = new com.android.billingclient.api.e2
            r1 = r0
            r2 = r31
            r7 = r4
            r4 = r19
            r5 = r18
            r6 = r33
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r3 = 5000(0x1388, double:2.4703E-320)
            r5 = 0
            android.os.Handler r6 = r8.f18244c
            r1 = r31
            r2 = r0
            goto L_0x042f
        L_0x041c:
            r19 = r7
            r17 = r9
            r18 = r11
            r9 = r14
            com.android.billingclient.api.f2 r2 = new com.android.billingclient.api.f2
            r2.<init>(r8, r7, r11)
            r3 = 5000(0x1388, double:2.4703E-320)
            r5 = 0
            android.os.Handler r6 = r8.f18244c
            r1 = r31
        L_0x042f:
            java.util.concurrent.Future r0 = r1.L(r2, r3, r5, r6)
            java.util.concurrent.TimeUnit r1 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r2 = 5000(0x1388, double:2.4703E-320)
            java.lang.Object r0 = r0.get(r2, r1)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            android.os.Bundle r0 = (android.os.Bundle) r0     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            int r1 = com.google.android.gms.internal.play_billing.zzb.zzb(r0, r9)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            java.lang.String r2 = com.google.android.gms.internal.play_billing.zzb.zzf(r0, r9)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            if (r1 == 0) goto L_0x0478
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r0.<init>()     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            java.lang.String r3 = "Unable to buy item, Error response code: "
            r0.append(r3)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r0.append(r1)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            java.lang.String r0 = r0.toString()     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            com.google.android.gms.internal.play_billing.zzb.zzj(r9, r0)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            com.android.billingclient.api.h$a r0 = com.android.billingclient.api.h.c()     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r0.c(r1)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r0.b(r2)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            com.android.billingclient.api.h r0 = r0.a()     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            com.android.billingclient.api.k0 r1 = r8.f18247f     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r2 = 3
            r3 = 2
            com.google.android.gms.internal.play_billing.zzfb r2 = com.android.billingclient.api.j0.a(r2, r3, r0)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r1.b(r2)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r8.I(r0)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            return r0
        L_0x0478:
            android.content.Intent r1 = new android.content.Intent     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            java.lang.Class<com.android.billingclient.api.ProxyBillingActivity> r2 = com.android.billingclient.api.ProxyBillingActivity.class
            r3 = r32
            r1.<init>(r3, r2)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r2 = r17
            android.os.Parcelable r0 = r0.getParcelable(r2)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            android.app.PendingIntent r0 = (android.app.PendingIntent) r0     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r1.putExtra(r2, r0)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            r3.startActivity(r1)     // Catch:{ TimeoutException -> 0x04a1, CancellationException -> 0x049f, Exception -> 0x0492 }
            com.android.billingclient.api.h r0 = com.android.billingclient.api.m0.f18304l
            return r0
        L_0x0492:
            r0 = move-exception
            java.lang.String r1 = "Exception while launching billing flow. Try to reconnect"
            com.google.android.gms.internal.play_billing.zzb.zzk(r9, r1, r0)
            com.android.billingclient.api.k0 r0 = r8.f18247f
            com.android.billingclient.api.h r1 = com.android.billingclient.api.m0.f18305m
            r2 = 5
            goto L_0x0360
        L_0x049f:
            r0 = move-exception
            goto L_0x04a2
        L_0x04a1:
            r0 = move-exception
        L_0x04a2:
            java.lang.String r1 = "Time out while launching billing flow. Try to reconnect"
            com.google.android.gms.internal.play_billing.zzb.zzk(r9, r1, r0)
            com.android.billingclient.api.k0 r0 = r8.f18247f
            com.android.billingclient.api.h r1 = com.android.billingclient.api.m0.f18306n
            r2 = 4
            goto L_0x0360
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.f.g(android.app.Activity, com.android.billingclient.api.BillingFlowParams):com.android.billingclient.api.h");
    }

    public final void i(p pVar, l lVar) {
        if (!f()) {
            k0 k0Var = this.f18247f;
            h hVar = m0.f18305m;
            k0Var.b(j0.a(2, 7, hVar));
            lVar.c(hVar, new ArrayList());
        } else if (!this.f18261t) {
            zzb.zzj("BillingClient", "Querying product details is not supported.");
            k0 k0Var2 = this.f18247f;
            h hVar2 = m0.f18314v;
            k0Var2.b(j0.a(20, 7, hVar2));
            lVar.c(hVar2, new ArrayList());
        } else {
            if (L(new w1(this, pVar, lVar), pe.h.V, new x1(this, lVar), H()) == null) {
                h J = J();
                this.f18247f.b(j0.a(25, 7, J));
                lVar.c(J, new ArrayList());
            }
        }
    }

    public final void j(q qVar, m mVar) {
        M(qVar.b(), mVar);
    }

    public final void k(String str, m mVar) {
        M(str, mVar);
    }

    public final void l(r rVar, n nVar) {
        N(rVar.b(), nVar);
    }

    public final void m(String str, n nVar) {
        N(str, nVar);
    }

    public final void n(s sVar, t tVar) {
        if (!f()) {
            k0 k0Var = this.f18247f;
            h hVar = m0.f18305m;
            k0Var.b(j0.a(2, 8, hVar));
            tVar.d(hVar, (List<SkuDetails>) null);
            return;
        }
        String a10 = sVar.a();
        List<String> b10 = sVar.b();
        if (TextUtils.isEmpty(a10)) {
            zzb.zzj("BillingClient", "Please fix the input params. SKU type can't be empty.");
            k0 k0Var2 = this.f18247f;
            h hVar2 = m0.f18298f;
            k0Var2.b(j0.a(49, 8, hVar2));
            tVar.d(hVar2, (List<SkuDetails>) null);
        } else if (b10 == null) {
            zzb.zzj("BillingClient", "Please fix the input params. The list of SKUs can't be empty.");
            k0 k0Var3 = this.f18247f;
            h hVar3 = m0.f18297e;
            k0Var3.b(j0.a(48, 8, hVar3));
            tVar.d(hVar3, (List<SkuDetails>) null);
        } else {
            if (L(new v1(this, a10, b10, (String) null, tVar), pe.h.V, new d2(this, tVar), H()) == null) {
                h J = J();
                this.f18247f.b(j0.a(25, 8, J));
                tVar.d(J, (List<SkuDetails>) null);
            }
        }
    }

    public final h o(Activity activity, InAppMessageParams inAppMessageParams, k kVar) {
        if (!f()) {
            zzb.zzj("BillingClient", "Service disconnected.");
            return m0.f18305m;
        } else if (!this.f18257p) {
            zzb.zzj("BillingClient", "Current client doesn't support showing in-app messages.");
            return m0.f18315w;
        } else {
            View findViewById = activity.findViewById(16908290);
            IBinder windowToken = findViewById.getWindowToken();
            Rect rect = new Rect();
            findViewById.getGlobalVisibleRect(rect);
            Bundle bundle = new Bundle();
            p.b(bundle, "KEY_WINDOW_TOKEN", windowToken);
            bundle.putInt("KEY_DIMEN_LEFT", rect.left);
            bundle.putInt("KEY_DIMEN_TOP", rect.top);
            bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
            bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
            bundle.putString("playBillingLibraryVersion", this.f18243b);
            bundle.putIntegerArrayList("KEY_CATEGORY_IDS", inAppMessageParams.b());
            L(new h2(this, bundle, activity, new zzaa(this, this.f18244c, kVar)), CoroutineLiveDataKt.f11872a, (Runnable) null, this.f18244c);
            return m0.f18304l;
        }
    }

    public final void p(g gVar) {
        if (f()) {
            zzb.zzi("BillingClient", "Service connection is valid. No need to re-initialize.");
            this.f18247f.c(j0.b(6));
            gVar.a(m0.f18304l);
            return;
        }
        int i10 = 1;
        if (this.f18242a == 1) {
            zzb.zzj("BillingClient", "Client is already in the process of connecting to billing service.");
            k0 k0Var = this.f18247f;
            h hVar = m0.f18296d;
            k0Var.b(j0.a(37, 6, hVar));
            gVar.a(hVar);
        } else if (this.f18242a == 3) {
            zzb.zzj("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
            k0 k0Var2 = this.f18247f;
            h hVar2 = m0.f18305m;
            k0Var2.b(j0.a(38, 6, hVar2));
            gVar.a(hVar2);
        } else {
            this.f18242a = 1;
            this.f18245d.e();
            zzb.zzi("BillingClient", "Starting in-app billing setup.");
            this.f18249h = new z(this, gVar, (y) null);
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            List<ResolveInfo> queryIntentServices = this.f18246e.getPackageManager().queryIntentServices(intent, 0);
            if (queryIntentServices == null || queryIntentServices.isEmpty()) {
                i10 = 41;
            } else {
                ServiceInfo serviceInfo = queryIntentServices.get(0).serviceInfo;
                if (serviceInfo != null) {
                    String str = serviceInfo.packageName;
                    String str2 = serviceInfo.name;
                    if (!"com.android.vending".equals(str) || str2 == null) {
                        zzb.zzj("BillingClient", "The device doesn't have valid Play Store.");
                        i10 = 40;
                    } else {
                        ComponentName componentName = new ComponentName(str, str2);
                        Intent intent2 = new Intent(intent);
                        intent2.setComponent(componentName);
                        intent2.putExtra("playBillingLibraryVersion", this.f18243b);
                        if (this.f18246e.bindService(intent2, this.f18249h, 1)) {
                            zzb.zzi("BillingClient", "Service was bonded successfully.");
                            return;
                        } else {
                            zzb.zzj("BillingClient", "Connection to Billing service is blocked.");
                            i10 = 39;
                        }
                    }
                }
            }
            this.f18242a = 0;
            zzb.zzi("BillingClient", "Billing service unavailable on device.");
            k0 k0Var3 = this.f18247f;
            h hVar3 = m0.f18295c;
            k0Var3.b(j0.a(i10, 6, hVar3));
            gVar.a(hVar3);
        }
    }

    /* access modifiers changed from: package-private */
    public final /* synthetic */ void z(c cVar) {
        k0 k0Var = this.f18247f;
        h hVar = m0.f18306n;
        k0Var.b(j0.a(24, 3, hVar));
        cVar.g(hVar);
    }
}
