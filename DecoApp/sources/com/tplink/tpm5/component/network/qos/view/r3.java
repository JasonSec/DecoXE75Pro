package com.tplink.tpm5.component.network.qos.view;

import android.content.DialogInterface;
import com.tplink.apps.data.client.model.ClientSampleModel;

public final /* synthetic */ class r3 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ QosClientAccelerationActivity f74579a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientSampleModel f74580b;

    public /* synthetic */ r3(QosClientAccelerationActivity qosClientAccelerationActivity, ClientSampleModel clientSampleModel) {
        this.f74579a = qosClientAccelerationActivity;
        this.f74580b = clientSampleModel;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f74579a.F2(this.f74580b, dialogInterface, i10);
    }
}
