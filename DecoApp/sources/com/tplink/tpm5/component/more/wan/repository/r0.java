package com.tplink.tpm5.component.more.wan.repository;

import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.IPv4Info;
import com.tplink.apps.data.internet.wan.model.IPv6Info;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.MacClone;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.VlanInfo;
import com.tplink.apps.data.internet.wan.model.e;
import com.tplink.tpm5.component.more.macclone.repository.bo.MacCloneBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPMultiWanProfileBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.VoIPProfileInfoBean;
import com.tplink.tpm5.component.more.voip.scaffold.repository.bo.result.VoIPMultiWanInfoResult;
import com.tplink.tpm5.component.more.wan.repository.bo.VlanInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import gj.a;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0004\u001a\u00020\u0003*\u00020\u0000\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0005\u001a\n\u0010\n\u001a\u00020\t*\u00020\b\u001a\n\u0010\u000b\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\f\u001a\u00020\b*\u00020\t¨\u0006\r"}, d2 = {"Lcom/tplink/tpm5/component/more/voip/scaffold/repository/bo/result/VoIPMultiWanInfoResult;", "Lcom/tplink/apps/data/voip/model/a;", "f", "Lcom/tplink/apps/data/internet/wan/model/e;", "a", "Lcom/tplink/tpm5/component/more/voip/scaffold/repository/bo/VoIPMultiWanProfileBean;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "b", "Lcom/tplink/tpm5/component/more/voip/scaffold/repository/bo/VoIPProfileInfoBean;", "Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;", "c", "e", "d", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class r0 {
    @NotNull
    public static final e a(@NotNull VoIPMultiWanInfoResult voIPMultiWanInfoResult) {
        f0.p(voIPMultiWanInfoResult, "<this>");
        List<String> supportIPv4DialType = voIPMultiWanInfoResult.getSupportIPv4DialType();
        List<String> supportIPv6DialType = voIPMultiWanInfoResult.getSupportIPv6DialType();
        VoIPMultiWanProfileBean wanInfo = voIPMultiWanInfoResult.getWanInfo();
        return new e(true, supportIPv4DialType, supportIPv6DialType, wanInfo != null ? b(wanInfo) : null, false, (Integer) null, 48, (u) null);
    }

    @NotNull
    public static final InternetMultiWanProfile b(@NotNull VoIPMultiWanProfileBean voIPMultiWanProfileBean) {
        f0.p(voIPMultiWanProfileBean, "<this>");
        VoIPProfileInfoBean profileInfo = voIPMultiWanProfileBean.getProfileInfo();
        ProfileInfo c10 = profileInfo != null ? c(profileInfo) : null;
        VlanInfoBean vlanInfo = voIPMultiWanProfileBean.getVlanInfo();
        VlanInfo A = vlanInfo != null ? a.A(vlanInfo) : null;
        MacCloneBean macCloneBean = voIPMultiWanProfileBean.getMacCloneBean();
        MacClone s10 = macCloneBean != null ? a.s(macCloneBean) : null;
        WanIPv4Result ipv4Info = voIPMultiWanProfileBean.getIpv4Info();
        IPv4Info e10 = ipv4Info != null ? a.e(ipv4Info) : null;
        WanIPv6Result ipv6Info = voIPMultiWanProfileBean.getIpv6Info();
        return new InternetMultiWanProfile(c10, A, s10, e10, ipv6Info != null ? a.k(ipv6Info) : null, (IPTVInfo) null, 32, (u) null);
    }

    @NotNull
    public static final ProfileInfo c(@NotNull VoIPProfileInfoBean voIPProfileInfoBean) {
        f0.p(voIPProfileInfoBean, "<this>");
        return new ProfileInfo(voIPProfileInfoBean.getProfileId(), voIPProfileInfoBean.getProfileName(), voIPProfileInfoBean.getIspType(), voIPProfileInfoBean.getProfileType());
    }

    @NotNull
    public static final VoIPProfileInfoBean d(@NotNull ProfileInfo profileInfo) {
        f0.p(profileInfo, "<this>");
        return new VoIPProfileInfoBean(profileInfo.getProfileId(), profileInfo.getProfileName(), (String) null, profileInfo.getIspType());
    }

    @NotNull
    public static final VoIPMultiWanProfileBean e(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
        f0.p(internetMultiWanProfile, "<this>");
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        VoIPProfileInfoBean d10 = profileInfo != null ? d(profileInfo) : null;
        VlanInfo vlanInfo = internetMultiWanProfile.getVlanInfo();
        VlanInfoBean B = vlanInfo != null ? a.B(vlanInfo) : null;
        MacClone macClone = internetMultiWanProfile.getMacClone();
        MacCloneBean t10 = macClone != null ? a.t(macClone) : null;
        IPv4Info ipv4Info = internetMultiWanProfile.getIpv4Info();
        WanIPv4Result C = ipv4Info != null ? a.C(ipv4Info) : null;
        IPv6Info ipv6Info = internetMultiWanProfile.getIpv6Info();
        return new VoIPMultiWanProfileBean(d10, B, t10, C, ipv6Info != null ? a.D(ipv6Info) : null);
    }

    @NotNull
    public static final com.tplink.apps.data.voip.model.a f(@NotNull VoIPMultiWanInfoResult voIPMultiWanInfoResult) {
        VoIPProfileInfoBean profileInfo;
        f0.p(voIPMultiWanInfoResult, "<this>");
        VoIPMultiWanProfileBean wanInfo = voIPMultiWanInfoResult.getWanInfo();
        String str = null;
        InternetMultiWanProfile b10 = wanInfo != null ? b(wanInfo) : null;
        VoIPMultiWanProfileBean wanInfo2 = voIPMultiWanInfoResult.getWanInfo();
        if (!(wanInfo2 == null || (profileInfo = wanInfo2.getProfileInfo()) == null)) {
            str = profileInfo.getProfileType();
        }
        return new com.tplink.apps.data.voip.model.a(b10, str);
    }
}
