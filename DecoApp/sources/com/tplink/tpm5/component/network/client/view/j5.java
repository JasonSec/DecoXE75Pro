package com.tplink.tpm5.component.network.client.view;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.component.network.client.adapter.i1;
import gk.in;

public final /* synthetic */ class j5 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ClientListActivity f72763a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ i1 f72764b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ in f72765c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f72766d;

    public /* synthetic */ j5(ClientListActivity clientListActivity, i1 i1Var, in inVar, TPModalBottomSheet tPModalBottomSheet) {
        this.f72763a = clientListActivity;
        this.f72764b = i1Var;
        this.f72765c = inVar;
        this.f72766d = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f72763a.N3(this.f72764b, this.f72765c, this.f72766d, view);
    }
}
