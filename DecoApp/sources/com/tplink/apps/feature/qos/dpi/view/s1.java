package com.tplink.apps.feature.qos.dpi.view;

import android.content.DialogInterface;

public final /* synthetic */ class s1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DpiQosSceneAccelerationFragment f38655a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38656b;

    public /* synthetic */ s1(DpiQosSceneAccelerationFragment dpiQosSceneAccelerationFragment, String str) {
        this.f38655a = dpiQosSceneAccelerationFragment;
        this.f38656b = str;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        DpiQosSceneAccelerationFragment.V1(this.f38655a, this.f38656b, dialogInterface, i10);
    }
}
