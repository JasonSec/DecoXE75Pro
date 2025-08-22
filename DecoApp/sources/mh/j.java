package mh;

import com.tplink.tpm5.component.more.lan.repository.bo.LanIPBean;
import ol.g;

public final /* synthetic */ class j implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f67368a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ LanIPBean f67369b;

    public /* synthetic */ j(p pVar, LanIPBean lanIPBean) {
        this.f67368a = pVar;
        this.f67369b = lanIPBean;
    }

    public final void accept(Object obj) {
        this.f67368a.E(this.f67369b, (Boolean) obj);
    }
}
