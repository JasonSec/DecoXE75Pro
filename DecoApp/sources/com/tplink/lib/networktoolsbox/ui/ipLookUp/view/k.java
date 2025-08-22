package com.tplink.lib.networktoolsbox.ui.ipLookUp.view;

import android.view.View;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.PublicIpLookupListAdapter;
import com.tplink.lib.networktoolsbox.ui.ipLookUp.model.PublicIpLookupResult;

public final /* synthetic */ class k implements PublicIpLookupListAdapter.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PublicIpLookUpHistoryFragment f54370a;

    public /* synthetic */ k(PublicIpLookUpHistoryFragment publicIpLookUpHistoryFragment) {
        this.f54370a = publicIpLookUpHistoryFragment;
    }

    public final void a(View view, float f10, float f11, PublicIpLookupResult publicIpLookupResult) {
        PublicIpLookUpHistoryFragment$adapter$2.c(this.f54370a, view, f10, f11, publicIpLookupResult);
    }
}
