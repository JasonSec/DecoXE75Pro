package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eJ\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\rHÆ\u0003JQ\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u000203HÖ\u0001J\t\u00104\u001a\u000205HÖ\u0001R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00066"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/InternetMultiWanProfile;", "Ljava/io/Serializable;", "profileInfo", "Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;", "vlanInfo", "Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "macClone", "Lcom/tplink/apps/data/internet/wan/model/MacClone;", "ipv4Info", "Lcom/tplink/apps/data/internet/wan/model/IPv4Info;", "ipv6Info", "Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "iptvInfo", "Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;", "(Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;Lcom/tplink/apps/data/internet/wan/model/VlanInfo;Lcom/tplink/apps/data/internet/wan/model/MacClone;Lcom/tplink/apps/data/internet/wan/model/IPv4Info;Lcom/tplink/apps/data/internet/wan/model/IPv6Info;Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;)V", "getIptvInfo", "()Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;", "setIptvInfo", "(Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;)V", "getIpv4Info", "()Lcom/tplink/apps/data/internet/wan/model/IPv4Info;", "setIpv4Info", "(Lcom/tplink/apps/data/internet/wan/model/IPv4Info;)V", "getIpv6Info", "()Lcom/tplink/apps/data/internet/wan/model/IPv6Info;", "setIpv6Info", "(Lcom/tplink/apps/data/internet/wan/model/IPv6Info;)V", "getMacClone", "()Lcom/tplink/apps/data/internet/wan/model/MacClone;", "setMacClone", "(Lcom/tplink/apps/data/internet/wan/model/MacClone;)V", "getProfileInfo", "()Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;", "setProfileInfo", "(Lcom/tplink/apps/data/internet/wan/model/ProfileInfo;)V", "getVlanInfo", "()Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "setVlanInfo", "(Lcom/tplink/apps/data/internet/wan/model/VlanInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class InternetMultiWanProfile implements Serializable {
    @Nullable
    private IPTVInfo iptvInfo;
    @Nullable
    private IPv4Info ipv4Info;
    @Nullable
    private IPv6Info ipv6Info;
    @Nullable
    private MacClone macClone;
    @Nullable
    private ProfileInfo profileInfo;
    @Nullable
    private VlanInfo vlanInfo;

    public InternetMultiWanProfile() {
        this((ProfileInfo) null, (VlanInfo) null, (MacClone) null, (IPv4Info) null, (IPv6Info) null, (IPTVInfo) null, 63, (u) null);
    }

    public InternetMultiWanProfile(@Nullable ProfileInfo profileInfo2, @Nullable VlanInfo vlanInfo2, @Nullable MacClone macClone2, @Nullable IPv4Info iPv4Info, @Nullable IPv6Info iPv6Info, @Nullable IPTVInfo iPTVInfo) {
        this.profileInfo = profileInfo2;
        this.vlanInfo = vlanInfo2;
        this.macClone = macClone2;
        this.ipv4Info = iPv4Info;
        this.ipv6Info = iPv6Info;
        this.iptvInfo = iPTVInfo;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ InternetMultiWanProfile(com.tplink.apps.data.internet.wan.model.ProfileInfo r6, com.tplink.apps.data.internet.wan.model.VlanInfo r7, com.tplink.apps.data.internet.wan.model.MacClone r8, com.tplink.apps.data.internet.wan.model.IPv4Info r9, com.tplink.apps.data.internet.wan.model.IPv6Info r10, com.tplink.apps.data.internet.wan.model.IPTVInfo r11, int r12, kotlin.jvm.internal.u r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.internet.wan.model.InternetMultiWanProfile.<init>(com.tplink.apps.data.internet.wan.model.ProfileInfo, com.tplink.apps.data.internet.wan.model.VlanInfo, com.tplink.apps.data.internet.wan.model.MacClone, com.tplink.apps.data.internet.wan.model.IPv4Info, com.tplink.apps.data.internet.wan.model.IPv6Info, com.tplink.apps.data.internet.wan.model.IPTVInfo, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ InternetMultiWanProfile copy$default(InternetMultiWanProfile internetMultiWanProfile, ProfileInfo profileInfo2, VlanInfo vlanInfo2, MacClone macClone2, IPv4Info iPv4Info, IPv6Info iPv6Info, IPTVInfo iPTVInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            profileInfo2 = internetMultiWanProfile.profileInfo;
        }
        if ((i10 & 2) != 0) {
            vlanInfo2 = internetMultiWanProfile.vlanInfo;
        }
        VlanInfo vlanInfo3 = vlanInfo2;
        if ((i10 & 4) != 0) {
            macClone2 = internetMultiWanProfile.macClone;
        }
        MacClone macClone3 = macClone2;
        if ((i10 & 8) != 0) {
            iPv4Info = internetMultiWanProfile.ipv4Info;
        }
        IPv4Info iPv4Info2 = iPv4Info;
        if ((i10 & 16) != 0) {
            iPv6Info = internetMultiWanProfile.ipv6Info;
        }
        IPv6Info iPv6Info2 = iPv6Info;
        if ((i10 & 32) != 0) {
            iPTVInfo = internetMultiWanProfile.iptvInfo;
        }
        return internetMultiWanProfile.copy(profileInfo2, vlanInfo3, macClone3, iPv4Info2, iPv6Info2, iPTVInfo);
    }

    @Nullable
    public final ProfileInfo component1() {
        return this.profileInfo;
    }

    @Nullable
    public final VlanInfo component2() {
        return this.vlanInfo;
    }

    @Nullable
    public final MacClone component3() {
        return this.macClone;
    }

    @Nullable
    public final IPv4Info component4() {
        return this.ipv4Info;
    }

    @Nullable
    public final IPv6Info component5() {
        return this.ipv6Info;
    }

    @Nullable
    public final IPTVInfo component6() {
        return this.iptvInfo;
    }

    @NotNull
    public final InternetMultiWanProfile copy(@Nullable ProfileInfo profileInfo2, @Nullable VlanInfo vlanInfo2, @Nullable MacClone macClone2, @Nullable IPv4Info iPv4Info, @Nullable IPv6Info iPv6Info, @Nullable IPTVInfo iPTVInfo) {
        return new InternetMultiWanProfile(profileInfo2, vlanInfo2, macClone2, iPv4Info, iPv6Info, iPTVInfo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InternetMultiWanProfile)) {
            return false;
        }
        InternetMultiWanProfile internetMultiWanProfile = (InternetMultiWanProfile) obj;
        return f0.g(this.profileInfo, internetMultiWanProfile.profileInfo) && f0.g(this.vlanInfo, internetMultiWanProfile.vlanInfo) && f0.g(this.macClone, internetMultiWanProfile.macClone) && f0.g(this.ipv4Info, internetMultiWanProfile.ipv4Info) && f0.g(this.ipv6Info, internetMultiWanProfile.ipv6Info) && f0.g(this.iptvInfo, internetMultiWanProfile.iptvInfo);
    }

    @Nullable
    public final IPTVInfo getIptvInfo() {
        return this.iptvInfo;
    }

    @Nullable
    public final IPv4Info getIpv4Info() {
        return this.ipv4Info;
    }

    @Nullable
    public final IPv6Info getIpv6Info() {
        return this.ipv6Info;
    }

    @Nullable
    public final MacClone getMacClone() {
        return this.macClone;
    }

    @Nullable
    public final ProfileInfo getProfileInfo() {
        return this.profileInfo;
    }

    @Nullable
    public final VlanInfo getVlanInfo() {
        return this.vlanInfo;
    }

    public int hashCode() {
        ProfileInfo profileInfo2 = this.profileInfo;
        int i10 = 0;
        int hashCode = (profileInfo2 == null ? 0 : profileInfo2.hashCode()) * 31;
        VlanInfo vlanInfo2 = this.vlanInfo;
        int hashCode2 = (hashCode + (vlanInfo2 == null ? 0 : vlanInfo2.hashCode())) * 31;
        MacClone macClone2 = this.macClone;
        int hashCode3 = (hashCode2 + (macClone2 == null ? 0 : macClone2.hashCode())) * 31;
        IPv4Info iPv4Info = this.ipv4Info;
        int hashCode4 = (hashCode3 + (iPv4Info == null ? 0 : iPv4Info.hashCode())) * 31;
        IPv6Info iPv6Info = this.ipv6Info;
        int hashCode5 = (hashCode4 + (iPv6Info == null ? 0 : iPv6Info.hashCode())) * 31;
        IPTVInfo iPTVInfo = this.iptvInfo;
        if (iPTVInfo != null) {
            i10 = iPTVInfo.hashCode();
        }
        return hashCode5 + i10;
    }

    public final void setIptvInfo(@Nullable IPTVInfo iPTVInfo) {
        this.iptvInfo = iPTVInfo;
    }

    public final void setIpv4Info(@Nullable IPv4Info iPv4Info) {
        this.ipv4Info = iPv4Info;
    }

    public final void setIpv6Info(@Nullable IPv6Info iPv6Info) {
        this.ipv6Info = iPv6Info;
    }

    public final void setMacClone(@Nullable MacClone macClone2) {
        this.macClone = macClone2;
    }

    public final void setProfileInfo(@Nullable ProfileInfo profileInfo2) {
        this.profileInfo = profileInfo2;
    }

    public final void setVlanInfo(@Nullable VlanInfo vlanInfo2) {
        this.vlanInfo = vlanInfo2;
    }

    @NotNull
    public String toString() {
        return "InternetMultiWanProfile(profileInfo=" + this.profileInfo + ", vlanInfo=" + this.vlanInfo + ", macClone=" + this.macClone + ", ipv4Info=" + this.ipv4Info + ", ipv6Info=" + this.ipv6Info + ", iptvInfo=" + this.iptvInfo + ')';
    }
}
