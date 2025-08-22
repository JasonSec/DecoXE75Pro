package com.tplink.tpm5.component.more.report.tm.view;

import android.view.View;
import android.widget.AdapterView;

public final /* synthetic */ class a0 implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TMParentControlFragment f64560a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f64561b;

    public /* synthetic */ a0(TMParentControlFragment tMParentControlFragment, String str) {
        this.f64560a = tMParentControlFragment;
        this.f64561b = str;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f64560a.Q1(this.f64561b, adapterView, view, i10, j10);
    }
}
