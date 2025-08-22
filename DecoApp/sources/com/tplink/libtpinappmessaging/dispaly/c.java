package com.tplink.libtpinappmessaging.dispaly;

import android.view.ViewGroup;
import com.tplink.libtpinappmessaging.model.a;

public final /* synthetic */ class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f55544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ViewGroup f55545b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ a f55546c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Long f55547d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ dd.a f55548e;

    public /* synthetic */ c(h hVar, ViewGroup viewGroup, a aVar, Long l10, dd.a aVar2) {
        this.f55544a = hVar;
        this.f55545b = viewGroup;
        this.f55546c = aVar;
        this.f55547d = l10;
        this.f55548e = aVar2;
    }

    public final void run() {
        this.f55544a.X(this.f55545b, this.f55546c, this.f55547d, this.f55548e);
    }
}
