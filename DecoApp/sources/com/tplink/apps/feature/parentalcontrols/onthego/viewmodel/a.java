package com.tplink.apps.feature.parentalcontrols.onthego.viewmodel;

import androidx.annotation.NonNull;
import androidx.lifecycle.m0;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.data.parentalcontrols.onthego.repository.v0;
import com.tplink.apps.feature.parentalcontrols.athome.bean.ProfileBasicInfoBean;
import com.tplink.apps.feature.parentalcontrols.athome.viewmodel.j2;

public abstract class a extends j2<ProfileSummaryBean> {

    /* renamed from: d  reason: collision with root package name */
    public static final int f38126d = 16;

    /* renamed from: e  reason: collision with root package name */
    public static final int f38127e = 128;

    /* renamed from: c  reason: collision with root package name */
    protected final v0 f38128c;

    public a(@NonNull m0 m0Var, v0 v0Var) {
        super(m0Var);
        this.f38128c = v0Var;
    }

    public int i() {
        return 128;
    }

    public int j() {
        return 16;
    }

    public int k() {
        return 128;
    }

    public boolean l() {
        return this.f38128c.k();
    }

    public boolean m() {
        return this.f38128c.j();
    }

    public void q() {
    }

    public void r(String str, int i10) {
    }

    /* renamed from: s */
    public void g(ProfileSummaryBean profileSummaryBean, ProfileBasicInfoBean profileBasicInfoBean) {
    }

    /* renamed from: t */
    public void h(ProfileSummaryBean profileSummaryBean, boolean z10) {
    }

    /* renamed from: u */
    public void n(ProfileSummaryBean profileSummaryBean) {
    }

    /* renamed from: v */
    public void o(ProfileSummaryBean profileSummaryBean) {
    }

    /* renamed from: w */
    public void p(ProfileSummaryBean profileSummaryBean) {
    }
}
