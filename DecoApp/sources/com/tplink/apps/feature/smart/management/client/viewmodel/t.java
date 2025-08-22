package com.tplink.apps.feature.smart.management.client.viewmodel;

import java.util.List;
import ol.o;

public final /* synthetic */ class t implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientViewModel f40430a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f40431b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f40432c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f40433d;

    public /* synthetic */ t(SmartClientViewModel smartClientViewModel, List list, String str, String str2) {
        this.f40430a = smartClientViewModel;
        this.f40431b = list;
        this.f40432c = str;
        this.f40433d = str2;
    }

    public final Object apply(Object obj) {
        return this.f40430a.D0(this.f40431b, this.f40432c, this.f40433d, (Boolean) obj);
    }
}
