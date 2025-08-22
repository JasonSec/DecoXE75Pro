package com.tplink.apps.feature.smart.management.client.view;

import android.content.DialogInterface;

public final /* synthetic */ class l1 implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SmartClientLinkPriorityActivity f40310a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f40311b;

    public /* synthetic */ l1(SmartClientLinkPriorityActivity smartClientLinkPriorityActivity, int i10) {
        this.f40310a = smartClientLinkPriorityActivity;
        this.f40311b = i10;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f40310a.C2(this.f40311b, dialogInterface, i10);
    }
}
