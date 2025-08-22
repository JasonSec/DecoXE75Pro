package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.play_billing.zzu;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class ProductDetails {

    /* renamed from: a  reason: collision with root package name */
    private final String f18154a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f18155b;

    /* renamed from: c  reason: collision with root package name */
    private final String f18156c;

    /* renamed from: d  reason: collision with root package name */
    private final String f18157d;

    /* renamed from: e  reason: collision with root package name */
    private final String f18158e;

    /* renamed from: f  reason: collision with root package name */
    private final String f18159f;

    /* renamed from: g  reason: collision with root package name */
    private final String f18160g;

    /* renamed from: h  reason: collision with root package name */
    private final String f18161h;

    /* renamed from: i  reason: collision with root package name */
    private final String f18162i;

    /* renamed from: j  reason: collision with root package name */
    private final String f18163j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private final String f18164k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private final List f18165l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private final List f18166m;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RecurrenceMode {
        public static final int FINITE_RECURRING = 2;
        public static final int INFINITE_RECURRING = 1;
        public static final int NON_RECURRING = 3;
    }

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f18167a;

        /* renamed from: b  reason: collision with root package name */
        private final long f18168b;

        /* renamed from: c  reason: collision with root package name */
        private final String f18169c;

        /* renamed from: d  reason: collision with root package name */
        private final String f18170d;

        /* renamed from: e  reason: collision with root package name */
        private final String f18171e;

        /* renamed from: f  reason: collision with root package name */
        private final zzu f18172f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private final Long f18173g;
        @Nullable

        /* renamed from: h  reason: collision with root package name */
        private final a1 f18174h;
        @Nullable

        /* renamed from: i  reason: collision with root package name */
        private final c1 f18175i;
        @Nullable

        /* renamed from: j  reason: collision with root package name */
        private final b1 f18176j;

        a(JSONObject jSONObject) throws JSONException {
            this.f18167a = jSONObject.optString("formattedPrice");
            this.f18168b = jSONObject.optLong("priceAmountMicros");
            this.f18169c = jSONObject.optString("priceCurrencyCode");
            this.f18170d = jSONObject.optString("offerIdToken");
            this.f18171e = jSONObject.optString("offerId");
            jSONObject.optInt("offerType");
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.getString(i10));
                }
            }
            this.f18172f = zzu.zzj(arrayList);
            b1 b1Var = null;
            this.f18173g = jSONObject.has("fullPriceMicros") ? Long.valueOf(jSONObject.optLong("fullPriceMicros")) : null;
            JSONObject optJSONObject = jSONObject.optJSONObject("discountDisplayInfo");
            this.f18174h = optJSONObject == null ? null : new a1(optJSONObject);
            JSONObject optJSONObject2 = jSONObject.optJSONObject("validTimeWindow");
            this.f18175i = optJSONObject2 == null ? null : new c1(optJSONObject2);
            JSONObject optJSONObject3 = jSONObject.optJSONObject("limitedQuantityInfo");
            this.f18176j = optJSONObject3 != null ? new b1(optJSONObject3) : b1Var;
        }

        @NonNull
        public String a() {
            return this.f18167a;
        }

        public long b() {
            return this.f18168b;
        }

        @NonNull
        public String c() {
            return this.f18169c;
        }

        @NonNull
        public final String d() {
            return this.f18170d;
        }
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final String f18177a;

        /* renamed from: b  reason: collision with root package name */
        private final long f18178b;

        /* renamed from: c  reason: collision with root package name */
        private final String f18179c;

        /* renamed from: d  reason: collision with root package name */
        private final String f18180d;

        /* renamed from: e  reason: collision with root package name */
        private final int f18181e;

        /* renamed from: f  reason: collision with root package name */
        private final int f18182f;

        b(JSONObject jSONObject) {
            this.f18180d = jSONObject.optString("billingPeriod");
            this.f18179c = jSONObject.optString("priceCurrencyCode");
            this.f18177a = jSONObject.optString("formattedPrice");
            this.f18178b = jSONObject.optLong("priceAmountMicros");
            this.f18182f = jSONObject.optInt("recurrenceMode");
            this.f18181e = jSONObject.optInt("billingCycleCount");
        }

        public int a() {
            return this.f18181e;
        }

        @NonNull
        public String b() {
            return this.f18180d;
        }

        @NonNull
        public String c() {
            return this.f18177a;
        }

        public long d() {
            return this.f18178b;
        }

        @NonNull
        public String e() {
            return this.f18179c;
        }

        public int f() {
            return this.f18182f;
        }
    }

    public static class c {

        /* renamed from: a  reason: collision with root package name */
        private final List f18183a;

        c(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                    if (optJSONObject != null) {
                        arrayList.add(new b(optJSONObject));
                    }
                }
            }
            this.f18183a = arrayList;
        }

        @NonNull
        public List<b> a() {
            return this.f18183a;
        }
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        private final String f18184a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final String f18185b;

        /* renamed from: c  reason: collision with root package name */
        private final String f18186c;

        /* renamed from: d  reason: collision with root package name */
        private final c f18187d;

        /* renamed from: e  reason: collision with root package name */
        private final List f18188e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private final z0 f18189f;

        d(JSONObject jSONObject) throws JSONException {
            this.f18184a = jSONObject.optString("basePlanId");
            String optString = jSONObject.optString("offerId");
            z0 z0Var = null;
            this.f18185b = true == optString.isEmpty() ? null : optString;
            this.f18186c = jSONObject.getString("offerIdToken");
            this.f18187d = new c(jSONObject.getJSONArray("pricingPhases"));
            JSONObject optJSONObject = jSONObject.optJSONObject("installmentPlanDetails");
            this.f18189f = optJSONObject != null ? new z0(optJSONObject) : z0Var;
            ArrayList arrayList = new ArrayList();
            JSONArray optJSONArray = jSONObject.optJSONArray("offerTags");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.getString(i10));
                }
            }
            this.f18188e = arrayList;
        }

        @NonNull
        public String a() {
            return this.f18184a;
        }

        @Nullable
        public String b() {
            return this.f18185b;
        }

        @NonNull
        public List<String> c() {
            return this.f18188e;
        }

        @NonNull
        public String d() {
            return this.f18186c;
        }

        @NonNull
        public c e() {
            return this.f18187d;
        }
    }

    ProductDetails(String str) throws JSONException {
        this.f18154a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f18155b = jSONObject;
        String optString = jSONObject.optString("productId");
        this.f18156c = optString;
        String optString2 = jSONObject.optString("type");
        this.f18157d = optString2;
        if (TextUtils.isEmpty(optString)) {
            throw new IllegalArgumentException("Product id cannot be empty.");
        } else if (!TextUtils.isEmpty(optString2)) {
            this.f18158e = jSONObject.optString("title");
            this.f18159f = jSONObject.optString("name");
            this.f18160g = jSONObject.optString("description");
            this.f18162i = jSONObject.optString("packageDisplayName");
            this.f18163j = jSONObject.optString("iconUrl");
            this.f18161h = jSONObject.optString("skuDetailsToken");
            this.f18164k = jSONObject.optString("serializedDocid");
            JSONArray optJSONArray = jSONObject.optJSONArray("subscriptionOfferDetails");
            if (optJSONArray != null) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(new d(optJSONArray.getJSONObject(i10)));
                }
                this.f18165l = arrayList;
            } else {
                this.f18165l = (optString2.equals("subs") || optString2.equals("play_pass_subs")) ? new ArrayList() : null;
            }
            JSONObject optJSONObject = this.f18155b.optJSONObject("oneTimePurchaseOfferDetails");
            JSONArray optJSONArray2 = this.f18155b.optJSONArray("oneTimePurchaseOfferDetailsList");
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray2 != null) {
                for (int i11 = 0; i11 < optJSONArray2.length(); i11++) {
                    arrayList2.add(new a(optJSONArray2.getJSONObject(i11)));
                }
                this.f18166m = arrayList2;
            } else if (optJSONObject != null) {
                arrayList2.add(new a(optJSONObject));
                this.f18166m = arrayList2;
            } else {
                this.f18166m = null;
            }
        } else {
            throw new IllegalArgumentException("Product type cannot be empty.");
        }
    }

    @NonNull
    public String a() {
        return this.f18160g;
    }

    @NonNull
    public String b() {
        return this.f18159f;
    }

    @Nullable
    public a c() {
        List list = this.f18166m;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (a) this.f18166m.get(0);
    }

    @NonNull
    public String d() {
        return this.f18156c;
    }

    @NonNull
    public String e() {
        return this.f18157d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductDetails)) {
            return false;
        }
        return TextUtils.equals(this.f18154a, ((ProductDetails) obj).f18154a);
    }

    @Nullable
    public List<d> f() {
        return this.f18165l;
    }

    @NonNull
    public String g() {
        return this.f18158e;
    }

    @NonNull
    public final String h() {
        return this.f18155b.optString("packageName");
    }

    public int hashCode() {
        return this.f18154a.hashCode();
    }

    /* access modifiers changed from: package-private */
    public final String i() {
        return this.f18161h;
    }

    @Nullable
    public String j() {
        return this.f18164k;
    }

    @NonNull
    public String toString() {
        String str = this.f18154a;
        String obj = this.f18155b.toString();
        String str2 = this.f18156c;
        String str3 = this.f18157d;
        String str4 = this.f18158e;
        String str5 = this.f18161h;
        String valueOf = String.valueOf(this.f18165l);
        return "ProductDetails{jsonString='" + str + "', parsedJson=" + obj + ", productId='" + str2 + "', productType='" + str3 + "', title='" + str4 + "', productDetailsToken='" + str5 + "', subscriptionOfferDetails=" + valueOf + "}";
    }
}
