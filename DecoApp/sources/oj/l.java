package oj;

import com.tplink.tpm5.component.network.scan.repository.bo.AviraScanResult;
import ol.g;

public final /* synthetic */ class l implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ s f87244a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f87245b;

    public /* synthetic */ l(s sVar, String str) {
        this.f87244a = sVar;
        this.f87245b = str;
    }

    public final void accept(Object obj) {
        this.f87244a.H(this.f87245b, (AviraScanResult) obj);
    }
}
