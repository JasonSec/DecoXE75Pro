package com.tplink.tpm5.component.more.usb.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineUsbBean;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f65620a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TimeMachineUsbBean.PartitionBean f65621b;

    public /* synthetic */ e(f fVar, TimeMachineUsbBean.PartitionBean partitionBean) {
        this.f65620a = fVar;
        this.f65621b = partitionBean;
    }

    public final void onClick(View view) {
        this.f65620a.f(this.f65621b, view);
    }
}
