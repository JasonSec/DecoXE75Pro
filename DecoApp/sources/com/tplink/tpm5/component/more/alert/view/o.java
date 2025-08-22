package com.tplink.tpm5.component.more.alert.view;

import android.view.View;
import androidx.activity.result.g;

public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ConnectionAlertsActivity f61156a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f61157b;

    public /* synthetic */ o(ConnectionAlertsActivity connectionAlertsActivity, g gVar) {
        this.f61156a = connectionAlertsActivity;
        this.f61157b = gVar;
    }

    public final void onClick(View view) {
        this.f61156a.x2(this.f61157b, view);
    }
}
