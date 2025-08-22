package com.tplink.tpm5.component.network.message.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.message.adapter.v;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;

public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v f74098a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MessageListItem f74099b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v.c f74100c;

    public /* synthetic */ n(v vVar, MessageListItem messageListItem, v.c cVar) {
        this.f74098a = vVar;
        this.f74099b = messageListItem;
        this.f74100c = cVar;
    }

    public final void onClick(View view) {
        this.f74098a.t(this.f74099b, this.f74100c, view);
    }
}
