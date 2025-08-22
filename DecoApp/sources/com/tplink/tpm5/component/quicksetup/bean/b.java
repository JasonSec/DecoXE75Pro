package com.tplink.tpm5.component.quicksetup.bean;

import com.tplink.libtpnetwork.mesh.context.c;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f76468a;

    /* renamed from: b  reason: collision with root package name */
    private c f76469b;

    public b() {
        this.f76468a = -1;
    }

    public b(int i10, c cVar) {
        this.f76468a = i10;
        this.f76469b = cVar;
    }

    public b(boolean z10, c cVar) {
        int i10 = -1;
        this.f76468a = -1;
        this.f76468a = z10 ? 0 : i10;
        this.f76469b = cVar;
    }

    public c a() {
        return this.f76469b;
    }

    public int b() {
        return this.f76468a;
    }

    public boolean c() {
        return this.f76468a == 0;
    }
}
