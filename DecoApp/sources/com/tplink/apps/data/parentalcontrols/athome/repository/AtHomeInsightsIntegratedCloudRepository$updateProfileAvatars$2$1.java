package com.tplink.apps.data.parentalcontrols.athome.repository;

import com.tplink.apps.data.parentalcontrols.athome.model.c;
import com.tplink.nbu.bean.homecare.ProfileAvatarInfoBean;
import gm.l;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import okhttp3.e0;
import retrofit2.s;
import xd.a;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042*\u0010\u0003\u001a&\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001 \u0002*\u0012\u0012\f\u0012\n \u0002*\u0004\u0018\u00010\u00010\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lretrofit2/s;", "Lokhttp3/e0;", "kotlin.jvm.PlatformType", "response", "Lkotlin/d1;", "a", "(Lretrofit2/s;)V"}, k = 3, mv = {1, 7, 1})
final class AtHomeInsightsIntegratedCloudRepository$updateProfileAvatars$2$1 extends Lambda implements l<s<e0>, d1> {
    final /* synthetic */ ArrayList<c> $avatarDataList;
    final /* synthetic */ ProfileAvatarInfoBean $bean;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    AtHomeInsightsIntegratedCloudRepository$updateProfileAvatars$2$1(ProfileAvatarInfoBean profileAvatarInfoBean, ArrayList<c> arrayList) {
        super(1);
        this.$bean = profileAvatarInfoBean;
        this.$avatarDataList = arrayList;
    }

    public final void a(s<e0> sVar) {
        e0 a10;
        if (sVar.b() == 200 && (a10 = sVar.a()) != null) {
            ProfileAvatarInfoBean profileAvatarInfoBean = this.$bean;
            ArrayList<c> arrayList = this.$avatarDataList;
            byte[] c10 = a10.c();
            String encryptionDataKey = profileAvatarInfoBean.getCustomAvatarInfo().getEncryptionDataKey();
            f0.o(encryptionDataKey, "base64Key");
            String f10 = a.f(new com.tplink.libtputility.security.a(a.c(StringsKt__StringsKt.c4(encryptionDataKey, "raw:")), new byte[16], "AES/CTR/NoPadding").c(c10));
            c a11 = e0.a(profileAvatarInfoBean);
            a11.l(f10);
            arrayList.add(a11);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((s) obj);
        return d1.f92397a;
    }
}
