package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import java.util.Date;
import java.util.concurrent.Callable;

public final /* synthetic */ class l1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Date f75416a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Date f75417b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f75418c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f75419d;

    public /* synthetic */ l1(Date date, Date date2, String str, String str2) {
        this.f75416a = date;
        this.f75417b = date2;
        this.f75418c = str;
        this.f75419d = str2;
    }

    public final Object call() {
        return TopoAtHomeRepository.F4(this.f75416a, this.f75417b, this.f75418c, this.f75419d);
    }
}
