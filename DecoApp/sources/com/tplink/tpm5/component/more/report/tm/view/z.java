package com.tplink.tpm5.component.more.report.tm.view;

import android.view.View;
import android.widget.AdapterView;
import com.tplink.tpm5.component.more.report.tm.repository.bo.OwnerInfoBean;

public final /* synthetic */ class z implements AdapterView.OnItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TMParentControlFragment f64597a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f64598b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f64599c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ OwnerInfoBean f64600d;

    public /* synthetic */ z(TMParentControlFragment tMParentControlFragment, boolean z10, String str, OwnerInfoBean ownerInfoBean) {
        this.f64597a = tMParentControlFragment;
        this.f64598b = z10;
        this.f64599c = str;
        this.f64600d = ownerInfoBean;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        this.f64597a.P1(this.f64598b, this.f64599c, this.f64600d, adapterView, view, i10, j10);
    }
}
