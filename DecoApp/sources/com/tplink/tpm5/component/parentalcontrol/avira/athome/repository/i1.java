package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import java.util.Date;
import java.util.concurrent.Callable;

public final /* synthetic */ class i1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f75401a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f75402b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Date f75403c;

    public /* synthetic */ i1(String str, String str2, Date date) {
        this.f75401a = str;
        this.f75402b = str2;
        this.f75403c = date;
    }

    public final Object call() {
        return TopoAtHomeRepository.y4(this.f75401a, this.f75402b, this.f75403c);
    }
}
