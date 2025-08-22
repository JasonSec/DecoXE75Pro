package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import android.content.Context;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.b0;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.list.TPTwoLineItemView;
import java.util.List;

public class g extends b0 {
    public g(List<ProfileAppMetadata> list, List<String> list2, List<String> list3, boolean z10) {
        super(list, list2, list3, z10);
    }

    /* access modifiers changed from: protected */
    public void r(TPTwoLineItemView tPTwoLineItemView, ProfileAppMetadata profileAppMetadata) {
        Context context = tPTwoLineItemView.getContext();
        String appIcon = profileAppMetadata.getAppIcon();
        int i10 = c.b.svg_default_app;
        tPTwoLineItemView.getStartIcon().setVisibility(0);
        d.u(context, tPTwoLineItemView.getStartIcon(), i10, appIcon);
    }
}
