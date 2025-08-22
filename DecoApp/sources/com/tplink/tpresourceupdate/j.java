package com.tplink.tpresourceupdate;

import android.content.Context;
import android.widget.ImageView;
import com.tplink.tpresourceupdate.TPResourceUpdate;

public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d f80022a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Context f80023b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ImageView f80024c;

    public /* synthetic */ j(d dVar, Context context, ImageView imageView) {
        this.f80022a = dVar;
        this.f80023b = context;
        this.f80024c = imageView;
    }

    public final void run() {
        TPResourceUpdate.f.i(this.f80022a, this.f80023b, this.f80024c);
    }
}
