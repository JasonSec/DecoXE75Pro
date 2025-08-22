package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import com.tplink.nbu.bean.kidshield.ProfileDetailBean;
import ol.g;

public final /* synthetic */ class t0 implements g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OnTheGoProfileViewModel f38170a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f38171b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f38172c;

    public /* synthetic */ t0(OnTheGoProfileViewModel onTheGoProfileViewModel, String str, String str2) {
        this.f38170a = onTheGoProfileViewModel;
        this.f38171b = str;
        this.f38172c = str2;
    }

    public final void accept(Object obj) {
        this.f38170a.m0(this.f38171b, this.f38172c, (ProfileDetailBean) obj);
    }
}
