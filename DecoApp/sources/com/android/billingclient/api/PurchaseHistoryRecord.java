package com.android.billingclient.api;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class PurchaseHistoryRecord {

    /* renamed from: a  reason: collision with root package name */
    private final String f18204a;

    /* renamed from: b  reason: collision with root package name */
    private final String f18205b;

    /* renamed from: c  reason: collision with root package name */
    private final JSONObject f18206c;

    public PurchaseHistoryRecord(@NonNull String str, @NonNull String str2) throws JSONException {
        this.f18204a = str;
        this.f18205b = str2;
        this.f18206c = new JSONObject(str);
    }

    private final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        if (this.f18206c.has("productIds")) {
            JSONArray optJSONArray = this.f18206c.optJSONArray("productIds");
            if (optJSONArray != null) {
                for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                    arrayList.add(optJSONArray.optString(i10));
                }
            }
        } else if (this.f18206c.has("productId")) {
            arrayList.add(this.f18206c.optString("productId"));
        }
        return arrayList;
    }

    @NonNull
    public String a() {
        return this.f18206c.optString("developerPayload");
    }

    @NonNull
    public String b() {
        return this.f18204a;
    }

    @NonNull
    public List<String> c() {
        return i();
    }

    public long d() {
        return this.f18206c.optLong("purchaseTime");
    }

    @NonNull
    public String e() {
        JSONObject jSONObject = this.f18206c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseHistoryRecord)) {
            return false;
        }
        PurchaseHistoryRecord purchaseHistoryRecord = (PurchaseHistoryRecord) obj;
        return TextUtils.equals(this.f18204a, purchaseHistoryRecord.b()) && TextUtils.equals(this.f18205b, purchaseHistoryRecord.g());
    }

    public int f() {
        return this.f18206c.optInt("quantity", 1);
    }

    @NonNull
    public String g() {
        return this.f18205b;
    }

    @NonNull
    @Deprecated
    public ArrayList<String> h() {
        return i();
    }

    public int hashCode() {
        return this.f18204a.hashCode();
    }

    @NonNull
    public String toString() {
        return "PurchaseHistoryRecord. Json: ".concat(String.valueOf(this.f18204a));
    }
}
