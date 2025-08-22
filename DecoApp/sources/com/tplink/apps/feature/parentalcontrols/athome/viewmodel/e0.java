package com.tplink.apps.feature.parentalcontrols.athome.viewmodel;

import android.content.Context;
import com.tplink.apps.data.parentalcontrols.athome.model.a;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import ol.o;

public final /* synthetic */ class e0 implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ AtHomeProfileDetailViewModel f37331a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f37332b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ProfileBasicInfoBean f37333c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f37334d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ String f37335e;

    public /* synthetic */ e0(AtHomeProfileDetailViewModel atHomeProfileDetailViewModel, a aVar, ProfileBasicInfoBean profileBasicInfoBean, Context context, String str) {
        this.f37331a = atHomeProfileDetailViewModel;
        this.f37332b = aVar;
        this.f37333c = profileBasicInfoBean;
        this.f37334d = context;
        this.f37335e = str;
    }

    public final Object apply(Object obj) {
        return this.f37331a.i3(this.f37332b, this.f37333c, this.f37334d, this.f37335e, (String) obj);
    }
}
