package com.amazon.identity.auth.device.api.authorization;

import org.json.JSONObject;

public final class m {

    static final class a implements l {

        /* renamed from: a  reason: collision with root package name */
        private final String f17417a;

        /* renamed from: b  reason: collision with root package name */
        private final JSONObject f17418b;

        a(String str) {
            this(str, (JSONObject) null);
        }

        a(String str, JSONObject jSONObject) {
            if (str != null) {
                this.f17417a = str;
                this.f17418b = jSONObject;
                return;
            }
            throw new IllegalArgumentException("Scope must have a name");
        }

        public JSONObject a() {
            return this.f17418b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.f17417a;
            if (str == null) {
                if (aVar.f17417a != null) {
                    return false;
                }
            } else if (!str.equals(aVar.f17417a)) {
                return false;
            }
            JSONObject jSONObject = this.f17418b;
            JSONObject jSONObject2 = aVar.f17418b;
            if (jSONObject == null) {
                if (jSONObject2 != null) {
                    return false;
                }
            } else if (!jSONObject.equals(jSONObject2)) {
                return false;
            }
            return true;
        }

        public String getName() {
            return this.f17417a;
        }

        public int hashCode() {
            String str = this.f17417a;
            int i10 = 0;
            int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            JSONObject jSONObject = this.f17418b;
            if (jSONObject != null) {
                i10 = jSONObject.hashCode();
            }
            return hashCode + i10;
        }
    }

    private m() {
    }

    public static l a(String str) {
        return new a(str);
    }

    public static l b(String str, JSONObject jSONObject) {
        return new a(str, jSONObject);
    }
}
