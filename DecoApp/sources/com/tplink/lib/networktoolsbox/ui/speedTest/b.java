package com.tplink.lib.networktoolsbox.ui.speedTest;

import android.widget.ImageView;

public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ImageView f54641a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f54642b;

    public /* synthetic */ b(ImageView imageView, float f10) {
        this.f54641a = imageView;
        this.f54642b = f10;
    }

    public final void run() {
        SpeedDashboardHelper$Companion$connectPointerWithData$1.c(this.f54641a, this.f54642b);
    }
}
