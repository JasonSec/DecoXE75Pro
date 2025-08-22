package com.tplink.tpresourceupdate;

import android.content.Context;
import android.widget.ImageView;
import com.tplink.tpresourceupdate.TPResourceUpdate;

public final /* synthetic */ class k implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f80025a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f80026b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImageView f80027c;

    public /* synthetic */ k(d dVar, Context context, ImageView imageView) {
        this.f80025a = dVar;
        this.f80026b = context;
        this.f80027c = imageView;
    }

    public final void run() {
        TPResourceUpdate.f.j(this.f80025a, this.f80026b, this.f80027c);
    }
}
