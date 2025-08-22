package com.tplink.cloud.core.https;

import com.tplink.cloud.core.https.c;
import retrofit2.t;

public abstract class b implements c.a {

    /* renamed from: a  reason: collision with root package name */
    protected final String f45918a;

    /* renamed from: b  reason: collision with root package name */
    protected volatile t f45919b;

    /* renamed from: c  reason: collision with root package name */
    protected c.a f45920c;

    public b(String str) {
        this.f45918a = str;
    }

    public b(String str, c.a aVar) {
        this.f45918a = str;
        this.f45920c = aVar;
    }

    public t create() {
        c.a aVar = this.f45920c;
        if (aVar != null) {
            return d.b(aVar).a(this.f45918a);
        }
        return null;
    }

    public void l() {
        String str = this.f45918a;
        if (str != null) {
            d.a(str);
        }
    }

    public final <T> T m(Class<T> cls) {
        if (this.f45919b == null) {
            this.f45919b = create();
        }
        if (this.f45919b != null) {
            return this.f45919b.g(cls);
        }
        throw new IllegalArgumentException("Must be set Retrofit");
    }
}
