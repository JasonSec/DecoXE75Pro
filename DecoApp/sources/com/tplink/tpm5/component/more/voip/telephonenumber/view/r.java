package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import android.view.View;
import android.widget.AdapterView;
import java.util.List;

public final /* synthetic */ class r implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TelephoneNumberFragment f69037a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f69038b;

    public /* synthetic */ r(TelephoneNumberFragment telephoneNumberFragment, List list) {
        this.f69037a = telephoneNumberFragment;
        this.f69038b = list;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f69037a.M5(this.f69038b, adapterView, view, i10, j10);
    }
}
