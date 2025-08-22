package pf;

import android.view.View;
import com.tplink.design.list.e;
import com.tplink.tpm5.component.account.notify.bean.DeviceSelectBean;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f67846a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e f67847b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ DeviceSelectBean f67848c;

    public /* synthetic */ a(b bVar, e eVar, DeviceSelectBean deviceSelectBean) {
        this.f67846a = bVar;
        this.f67847b = eVar;
        this.f67848c = deviceSelectBean;
    }

    public final void onClick(View view) {
        this.f67846a.g(this.f67847b, this.f67848c, view);
    }
}
