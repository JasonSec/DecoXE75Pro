package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;
import com.tplink.apps.data.client.model.ClientSampleModel;

public final /* synthetic */ class t implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosClientAccelerationFragment f38658a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientSampleModel f38659b;

    public /* synthetic */ t(DpiQosClientAccelerationFragment dpiQosClientAccelerationFragment, ClientSampleModel clientSampleModel) {
        this.f38658a = dpiQosClientAccelerationFragment;
        this.f38659b = clientSampleModel;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        DpiQosClientAccelerationFragment.U1(this.f38658a, this.f38659b, dialogInterface, i10);
    }
}
