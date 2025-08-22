package com.amazon.identity.auth.device.api.authorization;

import org.json.JSONObject;

public final class o {

    static final class a implements n {

        /* renamed from: a  reason: collision with root package name */
        private final String f17419a;

        /* renamed from: b  reason: collision with root package name */
        private final JSONObject f17420b;

        a(String str) {
            this(str, (JSONObject) null);
        }

        a(String str, JSONObject jSONObject) {
            if (str != null) {
                this.f17419a = str;
                this.f17420b = jSONObject;
                return;
            }
            throw new IllegalArgumentException("Workflow must have a name");
        }

        public JSONObject a() {
            JSONObject jSONObject = this.f17420b;
            return jSONObject == null ? new JSONObject() : jSONObject;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.f17419a;
            if (str == null) {
                if (aVar.f17419a != null) {
                    return false;
                }
            } else if (!str.equals(aVar.f17419a)) {
                return false;
            }
            JSONObject jSONObject = this.f17420b;
            JSONObject jSONObject2 = aVar.f17420b;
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
            return this.f17419a;
        }

        public int hashCode() {
            String str = this.f17419a;
            int i10 = 0;
            int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
            JSONObject jSONObject = this.f17420b;
            if (jSONObject != null) {
                i10 = jSONObject.hashCode();
            }
            return hashCode + i10;
        }
    }

    private o() {
    }

    public static n a(String str) {
        return new a(str);
    }

    public static n b(String str, JSONObject jSONObject) {
        return new a(str, jSONObject);
    }
}
