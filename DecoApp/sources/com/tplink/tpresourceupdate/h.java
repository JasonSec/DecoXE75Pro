package com.tplink.tpresourceupdate;

import android.content.Context;
import android.widget.ImageView;
import com.tplink.tpresourceupdate.TPResourceUpdate;

public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f80014a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f80015b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImageView f80016c;

    public /* synthetic */ h(d dVar, Context context, ImageView imageView) {
        this.f80014a = dVar;
        this.f80015b = context;
        this.f80016c = imageView;
    }

    public final void run() {
        TPResourceUpdate.f.m(this.f80014a, this.f80015b, this.f80016c);
    }
}
