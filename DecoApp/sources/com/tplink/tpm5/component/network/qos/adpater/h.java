package com.tplink.tpm5.component.network.qos.adpater;

import android.view.View;
import com.tplink.tpm5.component.network.qos.adpater.i;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f74300a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f74301b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ i.a f74302c;

    public /* synthetic */ h(i iVar, String str, i.a aVar) {
        this.f74300a = iVar;
        this.f74301b = str;
        this.f74302c = aVar;
    }

    public final void onClick(View view) {
        this.f74300a.g(this.f74301b, this.f74302c, view);
    }
}
