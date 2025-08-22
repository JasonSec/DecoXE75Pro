package com.tplink.tpm5.component.network.client.adapter;

import android.view.View;
import com.tplink.tpm5.component.network.client.adapter.ClientAccessControlAdapter;
import kj.b;

public final /* synthetic */ class a implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientAccessControlAdapter f72189a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ b f72190b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ClientAccessControlAdapter.b f72191c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f72192d;

    public /* synthetic */ a(ClientAccessControlAdapter clientAccessControlAdapter, b bVar, ClientAccessControlAdapter.b bVar2, int i10) {
        this.f72189a = clientAccessControlAdapter;
        this.f72190b = bVar;
        this.f72191c = bVar2;
        this.f72192d = i10;
    }

    public final void onClick(View view) {
        this.f72189a.j(this.f72190b, this.f72191c, this.f72192d, view);
    }
}
