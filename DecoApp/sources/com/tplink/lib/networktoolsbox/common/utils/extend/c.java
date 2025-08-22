package com.tplink.lib.networktoolsbox.common.utils.extend;

import android.view.View;
import kotlinx.coroutines.channels.SendChannel;

public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SendChannel f54082a;

    public /* synthetic */ c(SendChannel sendChannel) {
        this.f54082a = sendChannel;
    }

    public final void onClick(View view) {
        ExtensionKt.X(this.f54082a, view);
    }
}
