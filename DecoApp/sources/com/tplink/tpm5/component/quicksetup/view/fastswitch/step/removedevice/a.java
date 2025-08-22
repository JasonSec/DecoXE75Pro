package com.tplink.tpm5.component.quicksetup.view.fastswitch.step.removedevice;

import android.content.DialogInterface;
import java.util.List;

public final /* synthetic */ class a implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MeshFastSwitchRemoveDeviceFragment f78146a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f78147b;

    public /* synthetic */ a(MeshFastSwitchRemoveDeviceFragment meshFastSwitchRemoveDeviceFragment, List list) {
        this.f78146a = meshFastSwitchRemoveDeviceFragment;
        this.f78147b = list;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f78146a.N1(this.f78147b, dialogInterface, i10);
    }
}
