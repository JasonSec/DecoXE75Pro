package com.tplink.tpresourceupdate;

import android.content.Context;
import android.widget.ImageView;
import com.tplink.tpresourceupdate.TPResourceUpdate;

public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TPResourceUpdate f80017a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f80018b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f80019c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f80020d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ ImageView f80021e;

    public /* synthetic */ i(TPResourceUpdate tPResourceUpdate, d dVar, Context context, String str, ImageView imageView) {
        this.f80017a = tPResourceUpdate;
        this.f80018b = dVar;
        this.f80019c = context;
        this.f80020d = str;
        this.f80021e = imageView;
    }

    public final void run() {
        TPResourceUpdate.f.l(this.f80017a, this.f80018b, this.f80019c, this.f80020d, this.f80021e);
    }
}
