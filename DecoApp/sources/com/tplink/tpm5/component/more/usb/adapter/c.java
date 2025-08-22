package com.tplink.tpm5.component.more.usb.adapter;

import android.view.View;
import com.tplink.tpm5.component.more.usb.adapter.f;
import com.tplink.tpm5.component.more.usb.repository.bo.TimeMachineUsbBean;

public final /* synthetic */ class c implements f.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f65615a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TimeMachineUsbBean f65616b;

    public /* synthetic */ c(d dVar, TimeMachineUsbBean timeMachineUsbBean) {
        this.f65615a = dVar;
        this.f65616b = timeMachineUsbBean;
    }

    public final void a(View view, String str) {
        this.f65615a.f(this.f65616b, view, str);
    }
}
