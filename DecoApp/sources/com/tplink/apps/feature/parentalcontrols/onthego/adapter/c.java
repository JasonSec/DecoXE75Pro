package com.tplink.apps.feature.parentalcontrols.onthego.adapter;

import android.content.Context;
import com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiAppLimitRule;
import com.tplink.apps.data.parentalcontrols.athome.model.e;
import com.tplink.apps.feature.parentalcontrols.athome.adapter.i;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.nbu.bean.kidshield.ProfileAppMetaData;
import java.util.ArrayList;
import java.util.List;

public class c extends i {

    /* renamed from: e  reason: collision with root package name */
    private final List<ProfileAppMetaData> f37582e;

    public c(e eVar, List<ProfileAppMetaData> list) {
        super(eVar);
        ArrayList arrayList = new ArrayList();
        this.f37582e = arrayList;
        arrayList.clear();
        arrayList.addAll(list);
    }

    /* access modifiers changed from: protected */
    public String h(Context context, ProfileDpiAppLimitRule profileDpiAppLimitRule) {
        return n0.c(context, profileDpiAppLimitRule, this.f37582e);
    }
}
