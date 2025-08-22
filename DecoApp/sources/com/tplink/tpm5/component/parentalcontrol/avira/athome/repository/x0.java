package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import java.util.Date;
import java.util.concurrent.Callable;

public final /* synthetic */ class x0 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ String f75501a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f75502b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Date f75503c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Date f75504d;

    public /* synthetic */ x0(String str, String str2, Date date, Date date2) {
        this.f75501a = str;
        this.f75502b = str2;
        this.f75503c = date;
        this.f75504d = date2;
    }

    public final Object call() {
        return TopoAtHomeRepository.L4(this.f75501a, this.f75502b, this.f75503c, this.f75504d);
    }
}
