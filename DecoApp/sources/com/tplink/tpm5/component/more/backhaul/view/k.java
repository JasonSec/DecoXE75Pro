package com.tplink.tpm5.component.more.backhaul.view;

import android.content.DialogInterface;
import com.tplink.tpm5.component.more.backhaul.repository.bo.DedicatedBackhaulBean;

public final /* synthetic */ class k implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ DedicatedBackhaulActivity f61369a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DedicatedBackhaulBean f61370b;

    public /* synthetic */ k(DedicatedBackhaulActivity dedicatedBackhaulActivity, DedicatedBackhaulBean dedicatedBackhaulBean) {
        this.f61369a = dedicatedBackhaulActivity;
        this.f61370b = dedicatedBackhaulBean;
    }

    public final void onClick(DialogInterface dialogInterface, int i10) {
        this.f61369a.v2(this.f61370b, dialogInterface, i10);
    }
}
