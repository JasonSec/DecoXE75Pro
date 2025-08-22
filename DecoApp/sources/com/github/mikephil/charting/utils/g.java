package com.github.mikephil.charting.utils;

import android.os.Parcel;
import android.os.Parcelable;
import com.github.mikephil.charting.utils.h;
import java.util.List;

public class g extends h.a {

    /* renamed from: e  reason: collision with root package name */
    private static h<g> f20845e;

    /* renamed from: f  reason: collision with root package name */
    public static final Parcelable.Creator<g> f20846f = new a();

    /* renamed from: c  reason: collision with root package name */
    public float f20847c;

    /* renamed from: d  reason: collision with root package name */
    public float f20848d;

    static class a implements Parcelable.Creator<g> {
        a() {
        }

        /* renamed from: a */
        public g createFromParcel(Parcel parcel) {
            g gVar = new g(0.0f, 0.0f);
            gVar.g(parcel);
            return gVar;
        }

        /* renamed from: b */
        public g[] newArray(int i10) {
            return new g[i10];
        }
    }

    static {
        h<g> a10 = h.a(32, new g(0.0f, 0.0f));
        f20845e = a10;
        a10.l(0.5f);
    }

    public g() {
    }

    public g(float f10, float f11) {
        this.f20847c = f10;
        this.f20848d = f11;
    }

    public static g b() {
        return f20845e.b();
    }

    public static g c(float f10, float f11) {
        g b10 = f20845e.b();
        b10.f20847c = f10;
        b10.f20848d = f11;
        return b10;
    }

    public static g d(g gVar) {
        g b10 = f20845e.b();
        b10.f20847c = gVar.f20847c;
        b10.f20848d = gVar.f20848d;
        return b10;
    }

    public static void h(g gVar) {
        f20845e.g(gVar);
    }

    public static void i(List<g> list) {
        f20845e.h(list);
    }

    /* access modifiers changed from: protected */
    public h.a a() {
        return new g(0.0f, 0.0f);
    }

    public float e() {
        return this.f20847c;
    }

    public float f() {
        return this.f20848d;
    }

    public void g(Parcel parcel) {
        this.f20847c = parcel.readFloat();
        this.f20848d = parcel.readFloat();
    }
}
