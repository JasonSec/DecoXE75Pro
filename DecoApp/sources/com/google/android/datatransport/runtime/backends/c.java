package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.datatransport.runtime.time.a;

final class c extends h {

    /* renamed from: b  reason: collision with root package name */
    private final Context f21098b;

    /* renamed from: c  reason: collision with root package name */
    private final a f21099c;

    /* renamed from: d  reason: collision with root package name */
    private final a f21100d;

    /* renamed from: e  reason: collision with root package name */
    private final String f21101e;

    c(Context context, a aVar, a aVar2, String str) {
        if (context != null) {
            this.f21098b = context;
            if (aVar != null) {
                this.f21099c = aVar;
                if (aVar2 != null) {
                    this.f21100d = aVar2;
                    if (str != null) {
                        this.f21101e = str;
                        return;
                    }
                    throw new NullPointerException("Null backendName");
                }
                throw new NullPointerException("Null monotonicClock");
            }
            throw new NullPointerException("Null wallClock");
        }
        throw new NullPointerException("Null applicationContext");
    }

    public Context c() {
        return this.f21098b;
    }

    @NonNull
    public String d() {
        return this.f21101e;
    }

    public a e() {
        return this.f21100d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f21098b.equals(hVar.c()) && this.f21099c.equals(hVar.f()) && this.f21100d.equals(hVar.e()) && this.f21101e.equals(hVar.d());
    }

    public a f() {
        return this.f21099c;
    }

    public int hashCode() {
        return ((((((this.f21098b.hashCode() ^ 1000003) * 1000003) ^ this.f21099c.hashCode()) * 1000003) ^ this.f21100d.hashCode()) * 1000003) ^ this.f21101e.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f21098b + ", wallClock=" + this.f21099c + ", monotonicClock=" + this.f21100d + ", backendName=" + this.f21101e + "}";
    }
}
