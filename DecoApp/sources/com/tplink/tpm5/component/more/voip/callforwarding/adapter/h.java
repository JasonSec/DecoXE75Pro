package com.tplink.tpm5.component.more.voip.callforwarding.adapter;

import android.view.View;
import com.tplink.design.list.c;
import com.tplink.tpm5.component.more.voip.callforwarding.bean.NumberSelectBean;

public final /* synthetic */ class h implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f68604a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ c f68605b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ NumberSelectBean f68606c;

    public /* synthetic */ h(i iVar, c cVar, NumberSelectBean numberSelectBean) {
        this.f68604a = iVar;
        this.f68605b = cVar;
        this.f68606c = numberSelectBean;
    }

    public final void onClick(View view) {
        this.f68604a.f(this.f68605b, this.f68606c, view);
    }
}
