package com.tplink.apps.feature.internet.wan.viewmodel;

import com.tplink.apps.data.internet.wan.model.IPInfo;
import com.tplink.apps.data.internet.wan.model.IPTVInfo;
import com.tplink.apps.data.internet.wan.model.IPv4Info;
import com.tplink.apps.data.internet.wan.model.IPv4Lan;
import com.tplink.apps.data.internet.wan.model.IPv4Wan;
import com.tplink.apps.data.internet.wan.model.IPv6Info;
import com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile;
import com.tplink.apps.data.internet.wan.model.MacClone;
import com.tplink.apps.data.internet.wan.model.ProfileInfo;
import com.tplink.apps.data.internet.wan.model.ServiceInfo;
import com.tplink.apps.data.internet.wan.model.UserInfo;
import com.tplink.apps.data.internet.wan.model.VlanInfo;
import gm.l;
import io.reactivex.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import u4.a;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;", "it", "Lio/reactivex/g;", "kotlin.jvm.PlatformType", "a", "(Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;)Lio/reactivex/g;"}, k = 3, mv = {1, 7, 1})
final class InternetProfileSettingViewModel$addProfile$1 extends Lambda implements l<ProfileInfo, g> {
    final /* synthetic */ InternetProfileSettingViewModel this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    InternetProfileSettingViewModel$addProfile$1(InternetProfileSettingViewModel internetProfileSettingViewModel) {
        super(1);
        this.this$0 = internetProfileSettingViewModel;
    }

    /* renamed from: a */
    public final g invoke(@NotNull ProfileInfo profileInfo) {
        f0.p(profileInfo, "it");
        a r10 = this.this$0.f31618c;
        IPv4Wan o10 = this.this$0.f31630o;
        return r10.t(new InternetMultiWanProfile(profileInfo, (VlanInfo) null, (MacClone) null, new IPv4Info(new IPv4Wan((String) null, (IPInfo) null, o10 != null ? o10.isEnablePing() : null, (Boolean) null, (UserInfo) null, (ServiceInfo) null, (String) null, (IPInfo) null, (IPInfo) null, (IPInfo) null, (String) null, (String) null, (Boolean) null, (Integer) null, 16379, (u) null), (IPv4Lan) null, 2, (u) null), (IPv6Info) null, (IPTVInfo) null, 54, (u) null));
    }
}
