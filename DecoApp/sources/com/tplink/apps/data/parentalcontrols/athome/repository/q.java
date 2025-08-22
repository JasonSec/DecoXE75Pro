package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.nbu.bean.homecare.ProfileAvatarUploadResult;
import ol.o;

public final /* synthetic */ class q implements o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ProfileAvatarUploadResult.AvatarUploadHttpInfo f28813a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f28814b;

    public /* synthetic */ q(ProfileAvatarUploadResult.AvatarUploadHttpInfo avatarUploadHttpInfo, String str) {
        this.f28813a = avatarUploadHttpInfo;
        this.f28814b = str;
    }

    public final Object apply(Object obj) {
        return AtHomeInsightsIntegratedCloudRepository.w2(this.f28813a, this.f28814b, obj);
    }
}
