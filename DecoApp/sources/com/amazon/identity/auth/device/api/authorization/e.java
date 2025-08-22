package com.amazon.identity.auth.device.api.authorization;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private String f17398a;

    /* renamed from: b  reason: collision with root package name */
    private String f17399b;

    public e(String str, String str2) {
        this.f17398a = str;
        this.f17399b = str2;
    }

    public String a() {
        return this.f17398a;
    }

    public String b() {
        return this.f17399b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        String str = this.f17398a;
        if (str == null) {
            if (eVar.f17398a != null) {
                return false;
            }
        } else if (!str.equals(eVar.f17398a)) {
            return false;
        }
        String str2 = this.f17399b;
        String str3 = eVar.f17399b;
        if (str2 == null) {
            if (str3 != null) {
                return false;
            }
        } else if (!str2.equals(str3)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f17398a;
        int i10 = 0;
        int hashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.f17399b;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }
}
