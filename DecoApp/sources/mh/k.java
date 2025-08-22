package mh;

import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import ol.g;

public final /* synthetic */ class k implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f67370a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LanIPBean f67371b;

    public /* synthetic */ k(p pVar, LanIPBean lanIPBean) {
        this.f67370a = pVar;
        this.f67371b = lanIPBean;
    }

    public final void accept(Object obj) {
        this.f67370a.F(this.f67371b, (Throwable) obj);
    }
}
