package com.tplink.tpm5.component.more.voip.telephonenumber.view;

import android.view.View;
import android.widget.AdapterView;
import java.util.List;

public final /* synthetic */ class s implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TelephoneNumberFragment f69039a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ List f69040b;

    public /* synthetic */ s(TelephoneNumberFragment telephoneNumberFragment, List list) {
        this.f69039a = telephoneNumberFragment;
        this.f69040b = list;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f69039a.K5(this.f69040b, adapterView, view, i10, j10);
    }
}
