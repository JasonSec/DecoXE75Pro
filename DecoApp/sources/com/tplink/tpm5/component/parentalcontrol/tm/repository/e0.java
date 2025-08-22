package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.BedTimeBean;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.TimeLimitBean;
import ol.o;

public final /* synthetic */ class e0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75801a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f75802b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TimeLimitBean f75803c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ BedTimeBean f75804d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f75805e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Integer f75806f;

    public /* synthetic */ e0(u0 u0Var, String str, TimeLimitBean timeLimitBean, BedTimeBean bedTimeBean, Integer num, Integer num2) {
        this.f75801a = u0Var;
        this.f75802b = str;
        this.f75803c = timeLimitBean;
        this.f75804d = bedTimeBean;
        this.f75805e = num;
        this.f75806f = num2;
    }

    public final Object apply(Object obj) {
        return this.f75801a.B1(this.f75802b, this.f75803c, this.f75804d, this.f75805e, this.f75806f, (Boolean) obj);
    }
}
