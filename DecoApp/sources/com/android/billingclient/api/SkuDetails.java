package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
public class SkuDetails {

    /* renamed from: a  reason: collision with root package name */
    private final String f18207a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f18208b;

    public SkuDetails(@NonNull String str) throws JSONException {
        this.f18207a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f18208b = jSONObject;
        if (TextUtils.isEmpty(jSONObject.optString("productId"))) {
            throw new IllegalArgumentException("SKU cannot be empty.");
        } else if (TextUtils.isEmpty(jSONObject.optString("type"))) {
            throw new IllegalArgumentException("SkuType cannot be empty.");
        }
    }

    @NonNull
    public String a() {
        return this.f18208b.optString("description");
    }

    @NonNull
    public String b() {
        return this.f18208b.optString("freeTrialPeriod");
    }

    @NonNull
    public String c() {
        return this.f18208b.optString("iconUrl");
    }

    @NonNull
    public String d() {
        return this.f18208b.optString("introductoryPrice");
    }

    public long e() {
        return this.f18208b.optLong("introductoryPriceAmountMicros");
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuDetails)) {
            return false;
        }
        return TextUtils.equals(this.f18207a, ((SkuDetails) obj).f18207a);
    }

    public int f() {
        return this.f18208b.optInt("introductoryPriceCycles");
    }

    @NonNull
    public String g() {
        return this.f18208b.optString("introductoryPricePeriod");
    }

    @NonNull
    public String h() {
        return this.f18207a;
    }

    public int hashCode() {
        return this.f18207a.hashCode();
    }

    @NonNull
    public String i() {
        return this.f18208b.has("original_price") ? this.f18208b.optString("original_price") : k();
    }

    public long j() {
        return this.f18208b.has("original_price_micros") ? this.f18208b.optLong("original_price_micros") : l();
    }

    @NonNull
    public String k() {
        return this.f18208b.optString("price");
    }

    public long l() {
        return this.f18208b.optLong("price_amount_micros");
    }

    @NonNull
    public String m() {
        return this.f18208b.optString("price_currency_code");
    }

    @NonNull
    public String n() {
        return this.f18208b.optString("productId");
    }

    @NonNull
    public String o() {
        return this.f18208b.optString("subscriptionPeriod");
    }

    @NonNull
    public String p() {
        return this.f18208b.optString("title");
    }

    @NonNull
    public String q() {
        return this.f18208b.optString("type");
    }

    public int r() {
        return this.f18208b.optInt("offer_type");
    }

    @NonNull
    public String s() {
        return this.f18208b.optString("offer_id");
    }

    @NonNull
    public String t() {
        String optString = this.f18208b.optString("offerIdToken");
        return optString.isEmpty() ? this.f18208b.optString("offer_id_token") : optString;
    }

    @NonNull
    public String toString() {
        return "SkuDetails: ".concat(String.valueOf(this.f18207a));
    }

    @NonNull
    public final String u() {
        return this.f18208b.optString("packageName");
    }

    @NonNull
    public String v() {
        return this.f18208b.optString("serializedDocid");
    }

    /* access modifiers changed from: package-private */
    public final String w() {
        return this.f18208b.optString("skuDetailsToken");
    }
}
