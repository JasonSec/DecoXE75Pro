package com.tplink.tpm5.component.network.message.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.message.adapter.v;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;

public final /* synthetic */ class m implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f74095a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MessageListItem f74096b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v.c f74097c;

    public /* synthetic */ m(v vVar, MessageListItem messageListItem, v.c cVar) {
        this.f74095a = vVar;
        this.f74096b = messageListItem;
        this.f74097c = cVar;
    }

    public final void onClick(View view) {
        this.f74095a.s(this.f74096b, this.f74097c, view);
    }
}
