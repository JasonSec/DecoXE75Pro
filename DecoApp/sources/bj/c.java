package bj;

import android.view.View;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DeviceNumberBean;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f68485a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ com.tplink.design.list.c f68486b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DeviceNumberBean f68487c;

    public /* synthetic */ c(d dVar, com.tplink.design.list.c cVar, DeviceNumberBean deviceNumberBean) {
        this.f68485a = dVar;
        this.f68486b = cVar;
        this.f68487c = deviceNumberBean;
    }

    public final void onClick(View view) {
        this.f68485a.h(this.f68486b, this.f68487c, view);
    }
}
