package com.tplink.tpm5.component.more.workingmode.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.workingmode.bean.WorkingModeItem;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f71931a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ WorkingModeItem f71932b;

    public /* synthetic */ b(d dVar, WorkingModeItem workingModeItem) {
        this.f71931a = dVar;
        this.f71932b = workingModeItem;
    }

    public final void onClick(View view) {
        this.f71931a.h(this.f71932b, view);
    }
}
