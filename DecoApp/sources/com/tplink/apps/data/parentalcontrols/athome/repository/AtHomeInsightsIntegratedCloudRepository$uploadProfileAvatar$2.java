package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.c;
import com.tplink.nbu.bean.homecare.ProfileAvatarResult;
import com.tplink.nbu.bean.homecare.ProfileAvatarUploadResult;
import gm.l;
import io.reactivex.a;
import io.reactivex.g;
import io.reactivex.z;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00010\u00040\u00042\u0014\u0010\u0003\u001a\u0010\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lcom/tplink/nbu/bean/homecare/ProfileAvatarResult;", "Lcom/tplink/nbu/bean/homecare/ProfileAvatarUploadResult;", "kotlin.jvm.PlatformType", "it", "Lio/reactivex/g;", "b", "(Lcom/tplink/nbu/bean/homecare/ProfileAvatarResult;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$uploadProfileAvatar$2 extends Lambda implements l<ProfileAvatarResult<ProfileAvatarUploadResult>, g> {
    final /* synthetic */ byte[] $avatarData;
    final /* synthetic */ String $avatarType;
    final /* synthetic */ byte[] $encryptKey;
    final /* synthetic */ String $ownerId;
    final /* synthetic */ AtHomeInsightsIntegratedCloudRepository this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$uploadProfileAvatar$2(AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository, String str, String str2, byte[] bArr, byte[] bArr2) {
        super(1);
        this.this$0 = atHomeInsightsIntegratedCloudRepository;
        this.$ownerId = str;
        this.$avatarType = str2;
        this.$avatarData = bArr;
        this.$encryptKey = bArr2;
    }

    /* access modifiers changed from: private */
    public static final g c(l lVar, Object obj) {
        f0.p(lVar, "$tmp0");
        return (g) lVar.invoke(obj);
    }

    /* renamed from: b */
    public final g invoke(@NotNull ProfileAvatarResult<ProfileAvatarUploadResult> profileAvatarResult) {
        f0.p(profileAvatarResult, "it");
        if (profileAvatarResult.getData() == null || profileAvatarResult.getData().getCustomAvatarInfo() == null) {
            this.this$0.n3(new c(this.$ownerId, this.$avatarType, (String) null, System.currentTimeMillis()));
            return a.w();
        }
        final ProfileAvatarUploadResult.AvatarUploadInfoBean customAvatarInfo = profileAvatarResult.getData().getCustomAvatarInfo();
        AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository = this.this$0;
        ProfileAvatarUploadResult.AvatarUploadHttpInfo uploadInfo = customAvatarInfo.getUploadInfo();
        f0.o(uploadInfo, "info.uploadInfo");
        byte[] bArr = this.$avatarData;
        f0.m(bArr);
        z q22 = atHomeInsightsIntegratedCloudRepository.D3(uploadInfo, bArr, this.$encryptKey);
        final AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository2 = this.this$0;
        final String str = this.$ownerId;
        final byte[] bArr2 = this.$avatarData;
        return q22.flatMapCompletable(new d0(new l<String, g>() {
            /* renamed from: a */
            public final g invoke(@NotNull String str) {
                f0.p(str, "digestValue");
                AtHomeInsightsIntegratedCloudRepository atHomeInsightsIntegratedCloudRepository = atHomeInsightsIntegratedCloudRepository2;
                String uid = customAvatarInfo.getUid();
                f0.o(uid, "info.uid");
                return atHomeInsightsIntegratedCloudRepository.j3(uid, str, xd.a.f(bArr2), str);
            }
        }));
    }
}
