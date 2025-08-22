package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import android.view.View;
import android.widget.AdapterView;
import java.util.List;

public final /* synthetic */ class q implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TelephoneNumberFragment f69035a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f69036b;

    public /* synthetic */ q(TelephoneNumberFragment telephoneNumberFragment, List list) {
        this.f69035a = telephoneNumberFragment;
        this.f69036b = list;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f69035a.N5(this.f69036b, adapterView, view, i10, j10);
    }
}
