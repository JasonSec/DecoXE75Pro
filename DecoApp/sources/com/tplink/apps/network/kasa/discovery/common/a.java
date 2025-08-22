package com.tplink.apps.network.kasa.discovery.common;

public class a {

    /* renamed from: a  reason: collision with root package name */
    String f44229a;

    /* renamed from: b  reason: collision with root package name */
    String f44230b;

    public a(String str, String str2) {
        this.f44229a = str.trim();
        this.f44230b = str2.trim();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (!this.f44229a.equals(aVar.f44229a)) {
            return false;
        }
        return this.f44230b.equals(aVar.f44230b);
    }

    public int hashCode() {
        return (this.f44229a.hashCode() * 31) + this.f44230b.hashCode();
    }
}
