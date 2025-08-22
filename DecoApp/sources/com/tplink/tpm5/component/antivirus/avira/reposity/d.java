package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import io.reactivex.disposables.b;
import java.util.List;
import ol.g;

public final /* synthetic */ class d implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f59734a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f59735b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityType f59736c;

    public /* synthetic */ d(t tVar, List list, AntivirusSecurityType antivirusSecurityType) {
        this.f59734a = tVar;
        this.f59735b = list;
        this.f59736c = antivirusSecurityType;
    }

    public final void accept(Object obj) {
        this.f59734a.W(this.f59735b, this.f59736c, (b) obj);
    }
}
