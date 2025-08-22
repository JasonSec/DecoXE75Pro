package com.tplink.tpm5.component.parentalcontrol.avira.athome.repository;

import java.util.Date;
import java.util.concurrent.Callable;

public final /* synthetic */ class o1 implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Date f75431a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Date f75432b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f75433c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f75434d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f75435e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Integer f75436f;

    public /* synthetic */ o1(Date date, Date date2, String str, String str2, Integer num, Integer num2) {
        this.f75431a = date;
        this.f75432b = date2;
        this.f75433c = str;
        this.f75434d = str2;
        this.f75435e = num;
        this.f75436f = num2;
    }

    public final Object call() {
        return TopoAtHomeRepository.I4(this.f75431a, this.f75432b, this.f75433c, this.f75434d, this.f75435e, this.f75436f);
    }
}
