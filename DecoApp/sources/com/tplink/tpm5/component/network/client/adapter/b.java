package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.client.adapter.ClientAccessControlAdapter;

public final /* synthetic */ class b implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessControlAdapter f72197a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ kj.b f72198b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientAccessControlAdapter.b f72199c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f72200d;

    public /* synthetic */ b(ClientAccessControlAdapter clientAccessControlAdapter, kj.b bVar, ClientAccessControlAdapter.b bVar2, int i10) {
        this.f72197a = clientAccessControlAdapter;
        this.f72198b = bVar;
        this.f72199c = bVar2;
        this.f72200d = i10;
    }

    public final void onClick(View view) {
        this.f72197a.k(this.f72198b, this.f72199c, this.f72200d, view);
    }
}
