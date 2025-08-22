package jg;

import com.tplink.design.list.e;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import gm.a;

public final /* synthetic */ class c implements a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ e f67075a;

    public /* synthetic */ c(e eVar) {
        this.f67075a = eVar;
    }

    public final Object invoke() {
        return g.s(this.f67075a.T().getTitle().getText().toString(), this.f67075a.T().getContext().getString(R.string.easy_mesh_device_mac, new Object[]{this.f67075a.T().getContent().getText().toString().replace("-", "")}));
    }
}
