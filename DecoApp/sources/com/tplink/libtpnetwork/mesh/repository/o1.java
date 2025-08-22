package com.tplink.libtpnetwork.mesh.repository;

import java.util.List;
import ol.g;

public final /* synthetic */ class o1 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s1 f56696a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f56697b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f56698c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f56699d;

    public /* synthetic */ o1(s1 s1Var, List list, boolean z10, boolean z11) {
        this.f56696a = s1Var;
        this.f56697b = list;
        this.f56698c = z10;
        this.f56699d = z11;
    }

    public final void accept(Object obj) {
        this.f56696a.C0(this.f56697b, this.f56698c, this.f56699d, (Throwable) obj);
    }
}
