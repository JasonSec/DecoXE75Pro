package com.tplink.tpm5.component.network.message.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.network.message.bean.MessageListItem;

public final /* synthetic */ class v implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MessageListActivity f74211a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MessageListItem f74212b;

    public /* synthetic */ v(MessageListActivity messageListActivity, MessageListItem messageListItem) {
        this.f74211a = messageListActivity;
        this.f74212b = messageListItem;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f74211a.a3(this.f74212b, adapterView, view, i10, j10);
    }
}
