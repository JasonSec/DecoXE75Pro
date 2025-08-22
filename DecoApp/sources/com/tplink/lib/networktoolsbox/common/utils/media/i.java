package com.tplink.lib.networktoolsbox.common.utils.media;

import android.content.DialogInterface;

public final /* synthetic */ class i implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MediaManager f54122a;

    public /* synthetic */ i(MediaManager mediaManager) {
        this.f54122a = mediaManager;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        MediaManager.o(this.f54122a, dialogInterface, i10);
    }
}
