package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Purchase {

    /* renamed from: a  reason: collision with root package name */
    private final String f18201a;

    /* renamed from: b  reason: collision with root package name */
    private final String f18202b;

    /* renamed from: c  reason: collision with root package name */
    private final JSONObject f18203c;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PurchaseState {
        public static final int PENDING = 2;
        public static final int PURCHASED = 1;
        public static final int UNSPECIFIED_STATE = 0;
    }

    public Purchase(@NonNull String str, @NonNull String str2) throws JSONException {
        this.f18201a = str;
        this.f18202b = str2;
        this.f18203c = new JSONObject(str);
    }

    private final ArrayList o() {
        ArrayList arrayList = new ArrayList();
        if (this.f18203c.has("productIds")) {
            JSONArray optJSONArray = this.f18203c.optJSONArray("productIds");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.optString(i10));
                }
            }
        } else if (this.f18203c.has("productId")) {
            arrayList.add(this.f18203c.optString("productId"));
        }
        return arrayList;
    }

    @Nullable
    public a a() {
        String optString = this.f18203c.optString("obfuscatedAccountId");
        String optString2 = this.f18203c.optString("obfuscatedProfileId");
        if (optString == null && optString2 == null) {
            return null;
        }
        return new a(optString, optString2);
    }

    @NonNull
    public String b() {
        return this.f18203c.optString("developerPayload");
    }

    @Nullable
    public String c() {
        String optString = this.f18203c.optString("orderId");
        if (TextUtils.isEmpty(optString)) {
            return null;
        }
        return optString;
    }

    @NonNull
    public String d() {
        return this.f18201a;
    }

    @NonNull
    public String e() {
        return this.f18203c.optString("packageName");
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Purchase)) {
            return false;
        }
        Purchase purchase = (Purchase) obj;
        return TextUtils.equals(this.f18201a, purchase.d()) && TextUtils.equals(this.f18202b, purchase.k());
    }

    @NonNull
    public List<String> f() {
        return o();
    }

    public int g() {
        return this.f18203c.optInt("purchaseState", 1) != 4 ? 1 : 2;
    }

    public long h() {
        return this.f18203c.optLong("purchaseTime");
    }

    public int hashCode() {
        return this.f18201a.hashCode();
    }

    @NonNull
    public String i() {
        JSONObject jSONObject = this.f18203c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public int j() {
        return this.f18203c.optInt("quantity", 1);
    }

    @NonNull
    public String k() {
        return this.f18202b;
    }

    @NonNull
    @Deprecated
    public ArrayList<String> l() {
        return o();
    }

    public boolean m() {
        return this.f18203c.optBoolean("acknowledged", true);
    }

    public boolean n() {
        return this.f18203c.optBoolean("autoRenewing");
    }

    @NonNull
    public String toString() {
        return "Purchase. Json: ".concat(String.valueOf(this.f18201a));
    }
}
