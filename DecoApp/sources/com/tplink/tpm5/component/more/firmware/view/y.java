package com.tplink.tpm5.component.more.firmware.view;

import com.tplink.design.indicator.TPWaveBallProgressIndicator;
import com.tplink.tpm5.component.more.firmware.repository.bo.UpdateProgressBean;

public final /* synthetic */ class y implements TPWaveBallProgressIndicator.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FirmwareFragment f62977a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ UpdateProgressBean f62978b;

    public /* synthetic */ y(FirmwareFragment firmwareFragment, UpdateProgressBean updateProgressBean) {
        this.f62977a = firmwareFragment;
        this.f62978b = updateProgressBean;
    }

    public final void a(float f10) {
        this.f62977a.j2(this.f62978b, f10);
    }
}
