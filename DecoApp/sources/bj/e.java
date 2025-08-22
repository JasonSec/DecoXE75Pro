package bj;

import android.view.View;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.DeviceNumberBean;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f68491a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DeviceNumberBean f68492b;

    public /* synthetic */ e(f fVar, DeviceNumberBean deviceNumberBean) {
        this.f68491a = fVar;
        this.f68492b = deviceNumberBean;
    }

    public final void onClick(View view) {
        this.f68491a.f(this.f68492b, view);
    }
}
