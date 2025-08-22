package com.tplink.apps.feature.smart.smartaction.schedule.view;

import android.content.DialogInterface;

public final /* synthetic */ class n implements DialogInterface.OnDismissListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartScheduleAddFragment f42650a;

    public /* synthetic */ n(SmartScheduleAddFragment smartScheduleAddFragment) {
        this.f42650a = smartScheduleAddFragment;
    }

    public final void onDismiss(DialogInterface dialogInterface) {
        this.f42650a.y4(dialogInterface);
    }
}
