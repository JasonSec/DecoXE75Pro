package com.tplink.apps.feature.parentalcontrols.athome.view.client;

import android.content.DialogInterface;
import com.tplink.apps.data.client.model.ClientSampleModel;

public final /* synthetic */ class g implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeClientEditActivity f36532a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ClientSampleModel f36533b;

    public /* synthetic */ g(AtHomeClientEditActivity atHomeClientEditActivity, ClientSampleModel clientSampleModel) {
        this.f36532a = atHomeClientEditActivity;
        this.f36533b = clientSampleModel;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f36532a.N2(this.f36533b, dialogInterface, i10);
    }
}
