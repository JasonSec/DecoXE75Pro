package com.tplink.cloud.core.https;

import retrofit2.t;

public class c {

    /* renamed from: a  reason: collision with root package name */
    private final a f45921a;

    /* renamed from: b  reason: collision with root package name */
    private final e f45922b;

    public interface a {
        t create();
    }

    public c(e eVar, a aVar) {
        this.f45921a = aVar;
        this.f45922b = eVar;
    }

    public t a(String str) {
        String str2;
        String obj = this.f45921a.toString();
        if (str != null) {
            str2 = str + obj;
        } else {
            str2 = str + this.f45921a.getClass().getCanonicalName();
        }
        t a10 = this.f45922b.a(str2);
        if (a10 != null) {
            return a10;
        }
        t create = this.f45921a.create();
        this.f45922b.b(str2, create);
        return create;
    }
}
