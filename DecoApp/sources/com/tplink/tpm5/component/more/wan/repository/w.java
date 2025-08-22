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
import com.tplink.tpm5.component.more.vlan.repository.bo.IPTVMultiWanProfileBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.VlanBean;
import com.tplink.tpm5.component.more.vlan.repository.bo.results.IPTVMultiWanInfoResult;
import com.tplink.tpm5.component.more.wan.repository.bo.InternetProfileInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.VlanInfoBean;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv4Result;
import com.tplink.tpm5.component.more.wan.repository.bo.result.WanIPv6Result;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import xd.a;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0003\u001a\n\u0010\b\u001a\u00020\u0007*\u00020\u0006\u001a\n\u0010\u000b\u001a\u00020\n*\u00020\t\u001a\n\u0010\f\u001a\u00020\u0006*\u00020\u0007\u001a\n\u0010\r\u001a\u00020\u0003*\u00020\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/tpm5/component/more/vlan/repository/bo/results/IPTVMultiWanInfoResult;", "Lcom/tplink/apps/data/internet/wan/model/e;", "c", "Lcom/tplink/tpm5/component/more/vlan/repository/bo/IPTVMultiWanProfileBean;", "Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "d", "Lcom/tplink/tpm5/component/more/vlan/repository/bo/VlanBean;", "Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;", "a", "Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "Lcom/tplink/tpm5/component/more/wan/repository/bo/VlanInfoBean;", "f", "b", "e", "deco_3.9.98_20250714064516_distRelease"}, k = 2, mv = {1, 7, 1})
public final class w {
    @NotNull
    public static final IPTVInfo a(@NotNull VlanBean vlanBean) {
        ArrayList arrayList;
        f0.p(vlanBean, "<this>");
        Boolean supportIptvQTag = vlanBean.getSupportIptvQTag();
        Boolean enableIptvQTag = vlanBean.getEnableIptvQTag();
        String type = vlanBean.getType();
        Integer iptvVlanId = vlanBean.getIptvVlanId();
        Integer iptvVlanPriority = vlanBean.getIptvVlanPriority();
        Boolean enableDhcpOption = vlanBean.getEnableDhcpOption();
        List<String> vendorIds = vlanBean.getVendorIds();
        if (vendorIds != null) {
            Iterable<String> iterable = vendorIds;
            ArrayList arrayList2 = new ArrayList(v.Z(iterable, 10));
            for (String a10 : iterable) {
                arrayList2.add(a.a(a10));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new IPTVInfo(supportIptvQTag, enableIptvQTag, type, iptvVlanId, iptvVlanPriority, enableDhcpOption, arrayList);
    }

    @NotNull
    public static final VlanBean b(@NotNull IPTVInfo iPTVInfo) {
        ArrayList arrayList;
        f0.p(iPTVInfo, "<this>");
        Integer id2 = iPTVInfo.getId();
        Integer priority = iPTVInfo.getPriority();
        Boolean enableIptvTagQ = iPTVInfo.getEnableIptvTagQ();
        Boolean supportIptvTagQ = iPTVInfo.getSupportIptvTagQ();
        String type = iPTVInfo.getType();
        Boolean enableDhcpOption = iPTVInfo.getEnableDhcpOption();
        List<String> vendorIds = iPTVInfo.getVendorIds();
        if (vendorIds != null) {
            Iterable<String> iterable = vendorIds;
            ArrayList arrayList2 = new ArrayList(v.Z(iterable, 10));
            for (String e10 : iterable) {
                arrayList2.add(a.e(e10));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        return new VlanBean(id2, priority, enableIptvTagQ, supportIptvTagQ, type, enableDhcpOption, arrayList);
    }

    @NotNull
    public static final e c(@NotNull IPTVMultiWanInfoResult iPTVMultiWanInfoResult) {
        f0.p(iPTVMultiWanInfoResult, "<this>");
        boolean isEnable = iPTVMultiWanInfoResult.isEnable();
        List<String> supportIPv4DialType = iPTVMultiWanInfoResult.getSupportIPv4DialType();
        List<String> supportIPv6DialType = iPTVMultiWanInfoResult.getSupportIPv6DialType();
        IPTVMultiWanProfileBean wanInfo = iPTVMultiWanInfoResult.getWanInfo();
        return new e(isEnable, supportIPv4DialType, supportIPv6DialType, wanInfo != null ? d(wanInfo) : null, iPTVMultiWanInfoResult.isSupportDhcpOption60(), iPTVMultiWanInfoResult.getVendorIdCountMax());
    }

    @NotNull
    public static final InternetMultiWanProfile d(@NotNull IPTVMultiWanProfileBean iPTVMultiWanProfileBean) {
        f0.p(iPTVMultiWanProfileBean, "<this>");
        InternetProfileInfoBean profileInfo = iPTVMultiWanProfileBean.getProfileInfo();
        ProfileInfo u10 = profileInfo != null ? gj.a.u(profileInfo) : null;
        VlanInfoBean vlanInfo = iPTVMultiWanProfileBean.getVlanInfo();
        VlanInfo A = vlanInfo != null ? gj.a.A(vlanInfo) : null;
        MacCloneBean macCloneBean = iPTVMultiWanProfileBean.getMacCloneBean();
        MacClone s10 = macCloneBean != null ? gj.a.s(macCloneBean) : null;
        WanIPv4Result ipv4Info = iPTVMultiWanProfileBean.getIpv4Info();
        IPv4Info e10 = ipv4Info != null ? gj.a.e(ipv4Info) : null;
        WanIPv6Result ipv6Info = iPTVMultiWanProfileBean.getIpv6Info();
        IPv6Info k10 = ipv6Info != null ? gj.a.k(ipv6Info) : null;
        VlanBean iptvInfo = iPTVMultiWanProfileBean.getIptvInfo();
        return new InternetMultiWanProfile(u10, A, s10, e10, k10, iptvInfo != null ? a(iptvInfo) : null);
    }

    @NotNull
    public static final IPTVMultiWanProfileBean e(@NotNull InternetMultiWanProfile internetMultiWanProfile) {
        f0.p(internetMultiWanProfile, "<this>");
        ProfileInfo profileInfo = internetMultiWanProfile.getProfileInfo();
        InternetProfileInfoBean v10 = profileInfo != null ? gj.a.v(profileInfo) : null;
        VlanInfo vlanInfo = internetMultiWanProfile.getVlanInfo();
        VlanInfoBean f10 = vlanInfo != null ? f(vlanInfo) : null;
        MacClone macClone = internetMultiWanProfile.getMacClone();
        MacCloneBean t10 = macClone != null ? gj.a.t(macClone) : null;
        IPv4Info ipv4Info = internetMultiWanProfile.getIpv4Info();
        WanIPv4Result C = ipv4Info != null ? gj.a.C(ipv4Info) : null;
        IPv6Info ipv6Info = internetMultiWanProfile.getIpv6Info();
        WanIPv6Result D = ipv6Info != null ? gj.a.D(ipv6Info) : null;
        IPTVInfo iptvInfo = internetMultiWanProfile.getIptvInfo();
        return new IPTVMultiWanProfileBean(v10, f10, t10, C, D, iptvInfo != null ? b(iptvInfo) : null);
    }

    @NotNull
    public static final VlanInfoBean f(@NotNull VlanInfo vlanInfo) {
        f0.p(vlanInfo, "<this>");
        Boolean enable = vlanInfo.getEnable();
        return new VlanInfoBean(enable != null ? enable.booleanValue() : false, vlanInfo.getId(), vlanInfo.getPriority(), vlanInfo.getEnableTagQ(), vlanInfo.getSupportTagQ());
    }
}
