package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import android.content.Context;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileAppMetadata;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.d0;
import com.tplink.apps.feature.parentalcontrols.athome.utils.d;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.list.TPSingleLineItemView;
import java.util.List;

public class h extends d0 {
    public h(List<ProfileAppMetadata> list, List<String> list2, List<String> list3) {
        super(list, list2, list3);
    }

    /* access modifiers changed from: protected */
    public void j(TPSingleLineItemView tPSingleLineItemView, ProfileAppMetadata profileAppMetadata) {
        Context context = tPSingleLineItemView.getContext();
        String appIcon = profileAppMetadata.getAppIcon();
        int i10 = c.b.svg_default_app;
        tPSingleLineItemView.getStartIcon().setVisibility(0);
        d.u(context, tPSingleLineItemView.getStartIcon(), i10, appIcon);
    }
}
