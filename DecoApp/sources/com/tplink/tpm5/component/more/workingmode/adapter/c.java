package com.tplink.tpm5.component.more.workingmode.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.workingmode.bean.WorkingModeItem;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f71933a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WorkingModeItem f71934b;

    public /* synthetic */ c(d dVar, WorkingModeItem workingModeItem) {
        this.f71933a = dVar;
        this.f71934b = workingModeItem;
    }

    public final void onClick(View view) {
        this.f71933a.i(this.f71934b, view);
    }
}
