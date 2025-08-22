package com.tplink.apps.feature.smart.onboarding.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.apps.data.iot.client.model.base.hue.HueBridgeBean;

public final /* synthetic */ class r implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IoTHueBridgeListActivity f41085a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HueBridgeBean f41086b;

    public /* synthetic */ r(IoTHueBridgeListActivity ioTHueBridgeListActivity, HueBridgeBean hueBridgeBean) {
        this.f41085a = ioTHueBridgeListActivity;
        this.f41086b = hueBridgeBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f41085a.G2(this.f41086b, adapterView, view, i10, j10);
    }
}
