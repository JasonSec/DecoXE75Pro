package com.tplink.tpm5.component.analysis;

import com.tplink.tpm5.component.analysis.bean.SaveResultType;
import java.util.List;
import ol.g;

public final /* synthetic */ class e implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f59654a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f59655b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f59656c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ List f59657d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ SaveResultType f59658e;

    public /* synthetic */ e(p pVar, String str, int i10, List list, SaveResultType saveResultType) {
        this.f59654a = pVar;
        this.f59655b = str;
        this.f59656c = i10;
        this.f59657d = list;
        this.f59658e = saveResultType;
    }

    public final void accept(Object obj) {
        this.f59654a.I(this.f59655b, this.f59656c, this.f59657d, this.f59658e, (Long) obj);
    }
}
