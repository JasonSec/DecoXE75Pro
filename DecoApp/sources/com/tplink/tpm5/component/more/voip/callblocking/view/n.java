package com.tplink.tpm5.component.more.voip.callblocking.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.NumberBean;

public final /* synthetic */ class n implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallNumberListActivity f68576a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ NumberBean f68577b;

    public /* synthetic */ n(CallNumberListActivity callNumberListActivity, NumberBean numberBean) {
        this.f68576a = callNumberListActivity;
        this.f68577b = numberBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f68576a.C2(this.f68577b, adapterView, view, i10, j10);
    }
}
