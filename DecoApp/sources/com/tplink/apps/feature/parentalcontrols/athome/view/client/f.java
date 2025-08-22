package com.tplink.apps.feature.parentalcontrols.athome.view.client;

import android.content.DialogInterface;
import com.tplink.apps.data.client.model.ClientSampleModel;

public final /* synthetic */ class f implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeClientEditActivity f36525a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientSampleModel f36526b;

    public /* synthetic */ f(AtHomeClientEditActivity atHomeClientEditActivity, ClientSampleModel clientSampleModel) {
        this.f36525a = atHomeClientEditActivity;
        this.f36526b = clientSampleModel;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36525a.M2(this.f36526b, dialogInterface, i10);
    }
}
