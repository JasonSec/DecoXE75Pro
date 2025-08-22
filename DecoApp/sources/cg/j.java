package cg;

import com.tplink.tpm5.component.more.alert.bean.ConnectionAlertBean;
import ol.g;

public final /* synthetic */ class j implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f53739a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConnectionAlertBean f53740b;

    public /* synthetic */ j(y yVar, ConnectionAlertBean connectionAlertBean) {
        this.f53739a = yVar;
        this.f53740b = connectionAlertBean;
    }

    public final void accept(Object obj) {
        this.f53739a.K(this.f53740b, (Throwable) obj);
    }
}
