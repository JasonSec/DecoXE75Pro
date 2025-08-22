package com.github.mikephil.charting.jobs;

import android.view.View;
import com.github.mikephil.charting.utils.h;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.l;

public class d extends e {

    /* renamed from: i  reason: collision with root package name */
    private static h<d> f20669i;

    static {
        h<d> a10 = h.a(2, new d((l) null, 0.0f, 0.0f, (i) null, (View) null));
        f20669i = a10;
        a10.l(0.5f);
    }

    public d(l lVar, float f10, float f11, i iVar, View view) {
        super(lVar, f10, f11, iVar, view);
    }

    public static d d(l lVar, float f10, float f11, i iVar, View view) {
        d b10 = f20669i.b();
        b10.f20671d = lVar;
        b10.f20672e = f10;
        b10.f20673f = f11;
        b10.f20674g = iVar;
        b10.f20675h = view;
        return b10;
    }

    public static void e(d dVar) {
        f20669i.g(dVar);
    }

    /* access modifiers changed from: protected */
    public h.a a() {
        return new d(this.f20671d, this.f20672e, this.f20673f, this.f20674g, this.f20675h);
    }

    public void run() {
        float[] fArr = this.f20670c;
        fArr[0] = this.f20672e;
        fArr[1] = this.f20673f;
        this.f20674g.o(fArr);
        this.f20671d.e(this.f20670c, this.f20675h);
        e(this);
    }
}
