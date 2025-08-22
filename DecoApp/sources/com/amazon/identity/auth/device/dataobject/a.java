package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import com.amazon.identity.auth.device.datastore.EncryptionException;
import com.amazon.identity.auth.device.datastore.c;

public abstract class a {

    /* renamed from: c  reason: collision with root package name */
    public static final int f17681c = -1;

    /* renamed from: a  reason: collision with root package name */
    private long f17682a = -1;

    /* renamed from: b  reason: collision with root package name */
    private String f17683b = a.class.getSimpleName();

    /* access modifiers changed from: protected */
    public boolean b(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public boolean c(Context context) {
        boolean c10 = d(context).c(f());
        if (c10) {
            n(-1);
        }
        return c10;
    }

    public abstract <K extends a> c<K> d(Context context);

    public abstract boolean equals(Object obj);

    public long f() {
        return this.f17682a;
    }

    public abstract ContentValues i(Context context) throws EncryptionException;

    public long k(Context context) {
        return d(context).r(this, context);
    }

    public boolean m(Context context) {
        return f() == -1 ? k(context) != -1 : o(context);
    }

    public void n(long j10) {
        this.f17682a = j10;
    }

    public boolean o(Context context) {
        try {
            return d(context).s(f(), i(context));
        } catch (EncryptionException e10) {
            com.amazon.identity.auth.map.device.utils.a.d(this.f17683b, "Update failed", e10);
            return false;
        }
    }

    public String toString() {
        try {
            return "rowid = " + f() + com.amazon.identity.auth.device.datastore.a.f17691i + i((Context) null).toString();
        } catch (EncryptionException unused) {
            return "rowid = " + f() + " | toString failed";
        }
    }
}
