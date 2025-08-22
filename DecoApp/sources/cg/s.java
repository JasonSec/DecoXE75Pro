package cg;

import com.tplink.tpm5.component.more.alert.bean.ConnectionAlertBean;
import ol.g;

public final /* synthetic */ class s implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f53752a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConnectionAlertBean f53753b;

    public /* synthetic */ s(y yVar, ConnectionAlertBean connectionAlertBean) {
        this.f53752a = yVar;
        this.f53753b = connectionAlertBean;
    }

    public final void accept(Object obj) {
        this.f53752a.M(this.f53753b, (Throwable) obj);
    }
}
