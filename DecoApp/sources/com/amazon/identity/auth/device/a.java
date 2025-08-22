package com.amazon.identity.auth.device;

import android.content.Context;
import android.net.Uri;
import com.amazon.identity.auth.device.interactive.InteractiveRequestRecord;
import com.amazon.identity.auth.device.interactive.e;
import java.util.UUID;

public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    protected final e<?, ?, ?, ?> f17350a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f17351b = UUID.randomUUID().toString();

    /* renamed from: c  reason: collision with root package name */
    private int f17352c = 0;

    public a(e<?, ?, ?, ?> eVar) {
        this.f17350a = eVar;
    }

    public boolean a() {
        return this.f17352c < c();
    }

    public InteractiveRequestRecord b() {
        return new InteractiveRequestRecord(this.f17351b, this.f17350a.o());
    }

    public int c() {
        return 1;
    }

    public e<?, ?, ?, ?> d() {
        return this.f17350a;
    }

    public String e() {
        return this.f17351b;
    }

    public abstract String f(Context context) throws AuthError;

    public abstract boolean g(Uri uri, Context context);

    public void h() {
        this.f17352c++;
    }

    public void i() {
        e<?, ?, ?, ?> eVar = this.f17350a;
        if (eVar != null) {
            eVar.n().r(b());
        }
    }
}
