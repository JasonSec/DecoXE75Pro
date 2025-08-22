package com.tplink.tpm5.component.more.alert.view;

import android.view.View;
import androidx.activity.result.g;

public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConnectionAlertsActivity f61159a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f61160b;

    public /* synthetic */ q(ConnectionAlertsActivity connectionAlertsActivity, g gVar) {
        this.f61159a = connectionAlertsActivity;
        this.f61160b = gVar;
    }

    public final void onClick(View view) {
        this.f61159a.z2(this.f61160b, view);
    }
}
