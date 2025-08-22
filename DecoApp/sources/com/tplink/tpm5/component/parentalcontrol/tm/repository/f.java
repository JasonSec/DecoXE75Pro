package com.tplink.tpm5.component.parentalcontrol.tm.repository;

import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.EnumTMPParentalControlFilterLevel;
import java.util.List;
import ol.o;

public final /* synthetic */ class f implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ u0 f75807a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f75808b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ EnumTMPParentalControlFilterLevel f75809c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f75810d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ List f75811e;

    public /* synthetic */ f(u0 u0Var, String str, EnumTMPParentalControlFilterLevel enumTMPParentalControlFilterLevel, List list, List list2) {
        this.f75807a = u0Var;
        this.f75808b = str;
        this.f75809c = enumTMPParentalControlFilterLevel;
        this.f75810d = list;
        this.f75811e = list2;
    }

    public final Object apply(Object obj) {
        return this.f75807a.x1(this.f75808b, this.f75809c, this.f75810d, this.f75811e, (Boolean) obj);
    }
}
