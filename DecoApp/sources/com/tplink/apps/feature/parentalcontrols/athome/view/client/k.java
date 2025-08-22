package com.tplink.apps.feature.parentalcontrols.athome.view.client;

import android.content.DialogInterface;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ParentControlClientModel;

public final /* synthetic */ class k implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeClientListFragment f36540a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ParentControlClientModel f36541b;

    public /* synthetic */ k(AtHomeClientListFragment atHomeClientListFragment, ParentControlClientModel parentControlClientModel) {
        this.f36540a = atHomeClientListFragment;
        this.f36541b = parentControlClientModel;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f36540a.s4(this.f36541b, dialogInterface);
    }
}
