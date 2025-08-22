package cg;

import com.tplink.tpm5.component.more.alert.bean.ConnectionAlertBean;
import ol.g;

public final /* synthetic */ class t implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ y f53754a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ConnectionAlertBean f53755b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Integer f53756c;

    public /* synthetic */ t(y yVar, ConnectionAlertBean connectionAlertBean, Integer num) {
        this.f53754a = yVar;
        this.f53755b = connectionAlertBean;
        this.f53756c = num;
    }

    public final void accept(Object obj) {
        this.f53754a.N(this.f53755b, this.f53756c, (Throwable) obj);
    }
}
