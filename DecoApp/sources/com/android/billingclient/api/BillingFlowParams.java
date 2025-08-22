package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzm;
import com.google.android.gms.internal.play_billing.zzu;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

public class BillingFlowParams {
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public static final String f18123h = "accountId";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public boolean f18124a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f18125b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public String f18126c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public SubscriptionUpdateParams f18127d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public zzu f18128e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public ArrayList f18129f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f18130g;

    @Deprecated
    @Retention(RetentionPolicy.SOURCE)
    public @interface ProrationMode {
        public static final int DEFERRED = 4;
        public static final int IMMEDIATE_AND_CHARGE_FULL_PRICE = 5;
        public static final int IMMEDIATE_AND_CHARGE_PRORATED_PRICE = 2;
        public static final int IMMEDIATE_WITHOUT_PRORATION = 3;
        public static final int IMMEDIATE_WITH_TIME_PRORATION = 1;
        public static final int UNKNOWN_SUBSCRIPTION_UPGRADE_DOWNGRADE_POLICY = 0;
    }

    public static class SubscriptionUpdateParams {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f18131a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public String f18132b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f18133c = 0;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f18134d = 0;

        @Retention(RetentionPolicy.SOURCE)
        public @interface ReplacementMode {
            public static final int CHARGE_FULL_PRICE = 5;
            public static final int CHARGE_PRORATED_PRICE = 2;
            public static final int DEFERRED = 6;
            public static final int UNKNOWN_REPLACEMENT_MODE = 0;
            public static final int WITHOUT_PRORATION = 3;
            public static final int WITH_TIME_PRORATION = 1;
        }

        public static class a {

            /* renamed from: a  reason: collision with root package name */
            private String f18135a;

            /* renamed from: b  reason: collision with root package name */
            private String f18136b;
            /* access modifiers changed from: private */

            /* renamed from: c  reason: collision with root package name */
            public boolean f18137c;

            /* renamed from: d  reason: collision with root package name */
            private int f18138d = 0;

            /* renamed from: e  reason: collision with root package name */
            private int f18139e = 0;

            private a() {
            }

            /* synthetic */ a(g0 g0Var) {
            }

            @NonNull
            public SubscriptionUpdateParams a() {
                boolean z10 = !TextUtils.isEmpty(this.f18135a) || !TextUtils.isEmpty((CharSequence) null);
                boolean isEmpty = true ^ TextUtils.isEmpty(this.f18136b);
                if (z10 && isEmpty) {
                    throw new IllegalArgumentException("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
                } else if (this.f18137c || z10 || isEmpty) {
                    SubscriptionUpdateParams subscriptionUpdateParams = new SubscriptionUpdateParams((h0) null);
                    subscriptionUpdateParams.f18131a = this.f18135a;
                    subscriptionUpdateParams.f18133c = this.f18138d;
                    subscriptionUpdateParams.f18134d = this.f18139e;
                    subscriptionUpdateParams.f18132b = this.f18136b;
                    return subscriptionUpdateParams;
                } else {
                    throw new IllegalArgumentException("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                }
            }

            @NonNull
            public a b(@NonNull String str) {
                this.f18135a = str;
                return this;
            }

            @NonNull
            @Deprecated
            public a c(@NonNull String str) {
                this.f18135a = str;
                return this;
            }

            @NonNull
            @zzd
            public a d(@NonNull String str) {
                this.f18136b = str;
                return this;
            }

            @NonNull
            @Deprecated
            public a e(int i10) {
                this.f18138d = i10;
                return this;
            }

            @NonNull
            @Deprecated
            public a f(int i10) {
                this.f18138d = i10;
                return this;
            }

            @NonNull
            public a g(int i10) {
                this.f18139e = i10;
                return this;
            }
        }

        private SubscriptionUpdateParams() {
        }

        /* synthetic */ SubscriptionUpdateParams(h0 h0Var) {
        }

        @NonNull
        public static a a() {
            return new a((g0) null);
        }

        static /* bridge */ /* synthetic */ a d(SubscriptionUpdateParams subscriptionUpdateParams) {
            a a10 = a();
            a10.c(subscriptionUpdateParams.f18131a);
            a10.f(subscriptionUpdateParams.f18133c);
            a10.g(subscriptionUpdateParams.f18134d);
            a10.d(subscriptionUpdateParams.f18132b);
            return a10;
        }

        /* access modifiers changed from: package-private */
        @Deprecated
        public final int b() {
            return this.f18133c;
        }

        /* access modifiers changed from: package-private */
        public final int c() {
            return this.f18134d;
        }

        /* access modifiers changed from: package-private */
        public final String e() {
            return this.f18131a;
        }

        /* access modifiers changed from: package-private */
        public final String f() {
            return this.f18132b;
        }
    }

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private String f18140a;

        /* renamed from: b  reason: collision with root package name */
        private String f18141b;

        /* renamed from: c  reason: collision with root package name */
        private List f18142c;

        /* renamed from: d  reason: collision with root package name */
        private ArrayList f18143d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f18144e;

        /* renamed from: f  reason: collision with root package name */
        private SubscriptionUpdateParams.a f18145f;

        private a() {
            SubscriptionUpdateParams.a a10 = SubscriptionUpdateParams.a();
            SubscriptionUpdateParams.a unused = a10.f18137c = true;
            this.f18145f = a10;
        }

        /* synthetic */ a(d0 d0Var) {
            SubscriptionUpdateParams.a a10 = SubscriptionUpdateParams.a();
            SubscriptionUpdateParams.a unused = a10.f18137c = true;
            this.f18145f = a10;
        }

        @NonNull
        public BillingFlowParams a() {
            ArrayList arrayList;
            ArrayList arrayList2 = this.f18143d;
            boolean z10 = true;
            boolean z11 = arrayList2 != null && !arrayList2.isEmpty();
            List list = this.f18142c;
            boolean z12 = list != null && !list.isEmpty();
            if (!z11 && !z12) {
                throw new IllegalArgumentException("Details of the products must be provided.");
            } else if (!z11 || !z12) {
                if (!z11) {
                    b bVar = (b) this.f18142c.get(0);
                    int i10 = 0;
                    while (i10 < this.f18142c.size()) {
                        b bVar2 = (b) this.f18142c.get(i10);
                        if (bVar2 == null) {
                            throw new IllegalArgumentException("ProductDetailsParams cannot be null.");
                        } else if (i10 == 0 || bVar2.b().e().equals(bVar.b().e()) || bVar2.b().e().equals("play_pass_subs")) {
                            i10++;
                        } else {
                            throw new IllegalArgumentException("All products should have same ProductType.");
                        }
                    }
                    String h10 = bVar.b().h();
                    for (b bVar3 : this.f18142c) {
                        if (!bVar.b().e().equals("play_pass_subs") && !bVar3.b().e().equals("play_pass_subs") && !h10.equals(bVar3.b().h())) {
                            throw new IllegalArgumentException("All products must have the same package name.");
                        }
                    }
                } else if (this.f18143d.contains((Object) null)) {
                    throw new IllegalArgumentException("SKU cannot be null.");
                } else if (this.f18143d.size() > 1) {
                    SkuDetails skuDetails = (SkuDetails) this.f18143d.get(0);
                    String q10 = skuDetails.q();
                    ArrayList arrayList3 = this.f18143d;
                    int size = arrayList3.size();
                    int i11 = 0;
                    while (i11 < size) {
                        SkuDetails skuDetails2 = (SkuDetails) arrayList3.get(i11);
                        if (q10.equals("play_pass_subs") || skuDetails2.q().equals("play_pass_subs") || q10.equals(skuDetails2.q())) {
                            i11++;
                        } else {
                            throw new IllegalArgumentException("SKUs should have the same type.");
                        }
                    }
                    String u10 = skuDetails.u();
                    ArrayList arrayList4 = this.f18143d;
                    int size2 = arrayList4.size();
                    int i12 = 0;
                    while (i12 < size2) {
                        SkuDetails skuDetails3 = (SkuDetails) arrayList4.get(i12);
                        if (q10.equals("play_pass_subs") || skuDetails3.q().equals("play_pass_subs") || u10.equals(skuDetails3.u())) {
                            i12++;
                        } else {
                            throw new IllegalArgumentException("All SKUs must have the same package name.");
                        }
                    }
                }
                BillingFlowParams billingFlowParams = new BillingFlowParams((i0) null);
                if ((!z11 || ((SkuDetails) this.f18143d.get(0)).u().isEmpty()) && (!z12 || ((b) this.f18142c.get(0)).b().h().isEmpty())) {
                    z10 = false;
                }
                billingFlowParams.f18124a = z10;
                billingFlowParams.f18125b = this.f18140a;
                billingFlowParams.f18126c = this.f18141b;
                billingFlowParams.f18127d = this.f18145f.a();
                ArrayList arrayList5 = this.f18143d;
                if (arrayList5 == null) {
                    arrayList = new ArrayList();
                }
                billingFlowParams.f18129f = arrayList;
                billingFlowParams.f18130g = this.f18144e;
                List list2 = this.f18142c;
                billingFlowParams.f18128e = list2 != null ? zzu.zzj(list2) : zzu.zzk();
                return billingFlowParams;
            } else {
                throw new IllegalArgumentException("Set SkuDetails or ProductDetailsParams, not both.");
            }
        }

        @NonNull
        public a b(boolean z10) {
            this.f18144e = z10;
            return this;
        }

        @NonNull
        public a c(@NonNull String str) {
            this.f18140a = str;
            return this;
        }

        @NonNull
        public a d(@NonNull String str) {
            this.f18141b = str;
            return this;
        }

        @NonNull
        public a e(@NonNull List<b> list) {
            this.f18142c = new ArrayList(list);
            return this;
        }

        @NonNull
        @Deprecated
        public a f(@NonNull SkuDetails skuDetails) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(skuDetails);
            this.f18143d = arrayList;
            return this;
        }

        @NonNull
        public a g(@NonNull SubscriptionUpdateParams subscriptionUpdateParams) {
            this.f18145f = SubscriptionUpdateParams.d(subscriptionUpdateParams);
            return this;
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final ProductDetails f18146a;

        /* renamed from: b  reason: collision with root package name */
        private final String f18147b;

        public static class a {
            /* access modifiers changed from: private */

            /* renamed from: a  reason: collision with root package name */
            public ProductDetails f18148a;
            /* access modifiers changed from: private */

            /* renamed from: b  reason: collision with root package name */
            public String f18149b;

            private a() {
            }

            /* synthetic */ a(e0 e0Var) {
            }

            @NonNull
            public b a() {
                zzm.zzc(this.f18148a, "ProductDetails is required for constructing ProductDetailsParams.");
                zzm.zzc(this.f18149b, "offerToken is required for constructing ProductDetailsParams.");
                return new b(this, (f0) null);
            }

            @NonNull
            public a b(@NonNull String str) {
                this.f18149b = str;
                return this;
            }

            @NonNull
            public a c(@NonNull ProductDetails productDetails) {
                this.f18148a = productDetails;
                if (productDetails.c() != null) {
                    productDetails.c().getClass();
                    this.f18149b = productDetails.c().d();
                }
                return this;
            }
        }

        /* synthetic */ b(a aVar, f0 f0Var) {
            this.f18146a = aVar.f18148a;
            this.f18147b = aVar.f18149b;
        }

        @NonNull
        public static a a() {
            return new a((e0) null);
        }

        @NonNull
        public final ProductDetails b() {
            return this.f18146a;
        }

        @NonNull
        public final String c() {
            return this.f18147b;
        }
    }

    private BillingFlowParams() {
    }

    /* synthetic */ BillingFlowParams(i0 i0Var) {
    }

    @NonNull
    public static a a() {
        return new a((d0) null);
    }

    @Deprecated
    public final int b() {
        return this.f18127d.b();
    }

    public final int c() {
        return this.f18127d.c();
    }

    @Nullable
    public final String d() {
        return this.f18125b;
    }

    @Nullable
    public final String e() {
        return this.f18126c;
    }

    @Nullable
    public final String f() {
        return this.f18127d.e();
    }

    @Nullable
    public final String g() {
        return this.f18127d.f();
    }

    @NonNull
    public final ArrayList h() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f18129f);
        return arrayList;
    }

    @NonNull
    public final List i() {
        return this.f18128e;
    }

    public final boolean q() {
        return this.f18130g;
    }

    /* access modifiers changed from: package-private */
    public final boolean r() {
        return (this.f18125b == null && this.f18126c == null && this.f18127d.f() == null && this.f18127d.b() == 0 && this.f18127d.c() == 0 && !this.f18124a && !this.f18130g) ? false : true;
    }
}
