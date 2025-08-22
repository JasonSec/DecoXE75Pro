package com.tplink.tpm5.component.quicksetup.view.easymesh.step.wps;

import android.view.View;
import com.tplink.design.bottomsheet.TPModalBottomSheet;

public final /* synthetic */ class e implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ EasyMeshWpsPrepareFragment f78123a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TPModalBottomSheet f78124b;

    public /* synthetic */ e(EasyMeshWpsPrepareFragment easyMeshWpsPrepareFragment, TPModalBottomSheet tPModalBottomSheet) {
        this.f78123a = easyMeshWpsPrepareFragment;
        this.f78124b = tPModalBottomSheet;
    }

    public final void onClick(View view) {
        this.f78123a.O1(this.f78124b, view);
    }
}
