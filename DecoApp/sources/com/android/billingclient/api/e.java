package com.android.billingclient.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@zzd
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private final String f18228a;

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f18229b;

    /* renamed from: c  reason: collision with root package name */
    private final List f18230c;

    @zzd
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final String f18231a;

        /* renamed from: b  reason: collision with root package name */
        private final String f18232b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f18233c;

        /* synthetic */ a(JSONObject jSONObject, p1 p1Var) {
            this.f18231a = jSONObject.optString("productId");
            this.f18232b = jSONObject.optString("productType");
            String optString = jSONObject.optString("offerToken");
            this.f18233c = true == optString.isEmpty() ? null : optString;
        }

        @NonNull
        @zzd
        public String a() {
            return this.f18231a;
        }

        @zzd
        @Nullable
        public String b() {
            return this.f18233c;
        }

        @NonNull
        @zzd
        public String c() {
            return this.f18232b;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0024, code lost:
            r1 = r4.f18233c;
            r5 = r5.b();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean equals(@androidx.annotation.Nullable java.lang.Object r5) {
            /*
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L_0x0004
                return r0
            L_0x0004:
                boolean r1 = r5 instanceof com.android.billingclient.api.e.a
                r2 = 0
                if (r1 != 0) goto L_0x000a
                return r2
            L_0x000a:
                com.android.billingclient.api.e$a r5 = (com.android.billingclient.api.e.a) r5
                java.lang.String r1 = r4.f18231a
                java.lang.String r3 = r5.a()
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L_0x0035
                java.lang.String r1 = r4.f18232b
                java.lang.String r3 = r5.c()
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L_0x0035
                java.lang.String r1 = r4.f18233c
                java.lang.String r5 = r5.b()
                if (r1 == r5) goto L_0x0034
                if (r1 == 0) goto L_0x0035
                boolean r5 = r1.equals(r5)
                if (r5 == 0) goto L_0x0035
            L_0x0034:
                return r0
            L_0x0035:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.billingclient.api.e.a.equals(java.lang.Object):boolean");
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{this.f18231a, this.f18232b, this.f18233c});
        }

        @NonNull
        public final String toString() {
            return String.format("{id: %s, type: %s, offer token: %s}", new Object[]{this.f18231a, this.f18232b, this.f18233c});
        }
    }

    e(String str) throws JSONException {
        this.f18228a = str;
        JSONObject jSONObject = new JSONObject(str);
        this.f18229b = jSONObject;
        JSONArray optJSONArray = jSONObject.optJSONArray("products");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null) {
            for (int i10 = 0; i10 < optJSONArray.length(); i10++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
                if (optJSONObject != null) {
                    arrayList.add(new a(optJSONObject, (p1) null));
                }
            }
        }
        this.f18230c = arrayList;
    }

    @NonNull
    @zzd
    public String a() {
        return this.f18229b.optString("externalTransactionToken");
    }

    @zzd
    @Nullable
    public String b() {
        String optString = this.f18229b.optString("originalExternalTransactionId");
        if (optString.isEmpty()) {
            return null;
        }
        return optString;
    }

    @NonNull
    @zzd
    public List<a> c() {
        return this.f18230c;
    }
}
