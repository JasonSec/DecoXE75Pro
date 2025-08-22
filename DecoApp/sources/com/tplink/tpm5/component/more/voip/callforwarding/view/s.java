package com.tplink.tpm5.component.more.voip.callforwarding.view;

import android.view.View;
import android.widget.AdapterView;
import ri.a;

public final /* synthetic */ class s implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ CallForwardingNewFragment f68667a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f68668b;

    public /* synthetic */ s(CallForwardingNewFragment callForwardingNewFragment, a aVar) {
        this.f68667a = callForwardingNewFragment;
        this.f68668b = aVar;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f68667a.g4(this.f68668b, adapterView, view, i10, j10);
    }
}
