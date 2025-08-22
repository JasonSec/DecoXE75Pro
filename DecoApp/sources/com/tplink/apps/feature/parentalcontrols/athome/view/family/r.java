package com.tplink.apps.feature.parentalcontrols.athome.view.family;

import android.content.DialogInterface;
import com.tplink.apps.data.client.model.ClientSampleModel;

public final /* synthetic */ class r implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ParentControlFamilySettingFragment f36604a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientSampleModel f36605b;

    public /* synthetic */ r(ParentControlFamilySettingFragment parentControlFamilySettingFragment, ClientSampleModel clientSampleModel) {
        this.f36604a = parentControlFamilySettingFragment;
        this.f36605b = clientSampleModel;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36604a.h4(this.f36605b, dialogInterface, i10);
    }
}
