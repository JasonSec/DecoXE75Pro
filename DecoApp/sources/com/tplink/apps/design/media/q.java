package com.tplink.apps.design.media;

import android.content.DialogInterface;

public final /* synthetic */ class q implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaManager f29607a;

    public /* synthetic */ q(MediaManager mediaManager) {
        this.f29607a = mediaManager;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        MediaManager.s(this.f29607a, dialogInterface, i10);
    }
}
