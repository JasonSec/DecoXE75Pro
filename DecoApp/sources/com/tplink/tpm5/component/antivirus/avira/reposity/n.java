package com.tplink.tpm5.component.antivirus.avira.reposity;

import com.tplink.apps.data.security.homeshield.model.AntivirusSecurityType;
import io.reactivex.disposables.b;
import java.util.List;
import ol.g;

public final /* synthetic */ class n implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f59756a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AntivirusSecurityType f59757b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ List f59758c;

    public /* synthetic */ n(t tVar, AntivirusSecurityType antivirusSecurityType, List list) {
        this.f59756a = tVar;
        this.f59757b = antivirusSecurityType;
        this.f59758c = list;
    }

    public final void accept(Object obj) {
        this.f59756a.c0(this.f59757b, this.f59758c, (b) obj);
    }
}
