package com.tplink.apps.feature.smart.management.space.view;

import android.content.DialogInterface;
import com.tplink.apps.data.iot.client.model.space.SpaceBean;

public final /* synthetic */ class h implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientSpaceActivity f40746a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SpaceBean f40747b;

    public /* synthetic */ h(ClientSpaceActivity clientSpaceActivity, SpaceBean spaceBean) {
        this.f40746a = clientSpaceActivity;
        this.f40747b = spaceBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f40746a.G2(this.f40747b, dialogInterface, i10);
    }
}
