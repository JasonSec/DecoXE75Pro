package com.tplink.tpm5.component.quicksetup.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.cpe.repository.bo.CpeProfileBean;

public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ r f76418a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CpeProfileBean f76419b;

    public /* synthetic */ q(r rVar, CpeProfileBean cpeProfileBean) {
        this.f76418a = rVar;
        this.f76419b = cpeProfileBean;
    }

    public final void onClick(View view) {
        this.f76418a.f(this.f76419b, view);
    }
}
