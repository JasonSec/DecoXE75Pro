package com.tplink.tpm5.component.more.iptv.repository;

import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVMode;
import com.tplink.tpm5.component.more.iptv.repository.bo.EnumIPTVType;
import ol.o;

public final /* synthetic */ class b implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c f63523a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f63524b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ EnumIPTVType f63525c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ EnumIPTVMode f63526d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ Integer f63527e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ Integer f63528f;

    public /* synthetic */ b(c cVar, boolean z10, EnumIPTVType enumIPTVType, EnumIPTVMode enumIPTVMode, Integer num, Integer num2) {
        this.f63523a = cVar;
        this.f63524b = z10;
        this.f63525c = enumIPTVType;
        this.f63526d = enumIPTVMode;
        this.f63527e = num;
        this.f63528f = num2;
    }

    public final Object apply(Object obj) {
        return this.f63523a.k(this.f63524b, this.f63525c, this.f63526d, this.f63527e, this.f63528f, (Boolean) obj);
    }
}
