package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b$\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B_\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0010\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0010\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016J\u0010\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fHÆ\u0003Jh\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010.J\u0013\u0010/\u001a\u00020\u00032\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020\bHÖ\u0001J\t\u00103\u001a\u00020\u0006HÖ\u0001R\u001e\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u00064"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;", "Ljava/io/Serializable;", "supportIptvTagQ", "", "enableIptvTagQ", "type", "", "id", "", "priority", "enableDhcpOption", "vendorIds", "", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V", "getEnableDhcpOption", "()Ljava/lang/Boolean;", "setEnableDhcpOption", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getEnableIptvTagQ", "setEnableIptvTagQ", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPriority", "setPriority", "getSupportIptvTagQ", "setSupportIptvTagQ", "getType", "()Ljava/lang/String;", "setType", "(Ljava/lang/String;)V", "getVendorIds", "()Ljava/util/List;", "setVendorIds", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)Lcom/tplink/apps/data/internet/wan/model/IPTVInfo;", "equals", "other", "", "hashCode", "toString", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class IPTVInfo implements Serializable {
    @Nullable
    private Boolean enableDhcpOption;
    @Nullable
    private Boolean enableIptvTagQ;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private Integer f28272id;
    @Nullable
    private Integer priority;
    @Nullable
    private Boolean supportIptvTagQ;
    @Nullable
    private String type;
    @Nullable
    private List<String> vendorIds;

    public IPTVInfo() {
        this((Boolean) null, (Boolean) null, (String) null, (Integer) null, (Integer) null, (Boolean) null, (List) null, 127, (u) null);
    }

    public IPTVInfo(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable List<String> list) {
        this.supportIptvTagQ = bool;
        this.enableIptvTagQ = bool2;
        this.type = str;
        this.f28272id = num;
        this.priority = num2;
        this.enableDhcpOption = bool3;
        this.vendorIds = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ IPTVInfo(java.lang.Boolean r7, java.lang.Boolean r8, java.lang.String r9, java.lang.Integer r10, java.lang.Integer r11, java.lang.Boolean r12, java.util.List r13, int r14, kotlin.jvm.internal.u r15) {
        /*
            r6 = this;
            r15 = r14 & 1
            r0 = 0
            if (r15 == 0) goto L_0x0007
            r15 = r0
            goto L_0x0008
        L_0x0007:
            r15 = r7
        L_0x0008:
            r7 = r14 & 2
            if (r7 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r8
        L_0x000f:
            r7 = r14 & 4
            if (r7 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r9
        L_0x0016:
            r7 = r14 & 8
            if (r7 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r10
        L_0x001d:
            r7 = r14 & 16
            if (r7 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r11
        L_0x0024:
            r7 = r14 & 32
            if (r7 == 0) goto L_0x002a
            r5 = r0
            goto L_0x002b
        L_0x002a:
            r5 = r12
        L_0x002b:
            r7 = r14 & 64
            if (r7 == 0) goto L_0x0031
            r14 = r0
            goto L_0x0032
        L_0x0031:
            r14 = r13
        L_0x0032:
            r7 = r6
            r8 = r15
            r9 = r1
            r10 = r2
            r11 = r3
            r12 = r4
            r13 = r5
            r7.<init>(r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.internet.wan.model.IPTVInfo.<init>(java.lang.Boolean, java.lang.Boolean, java.lang.String, java.lang.Integer, java.lang.Integer, java.lang.Boolean, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ IPTVInfo copy$default(IPTVInfo iPTVInfo, Boolean bool, Boolean bool2, String str, Integer num, Integer num2, Boolean bool3, List<String> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = iPTVInfo.supportIptvTagQ;
        }
        if ((i10 & 2) != 0) {
            bool2 = iPTVInfo.enableIptvTagQ;
        }
        Boolean bool4 = bool2;
        if ((i10 & 4) != 0) {
            str = iPTVInfo.type;
        }
        String str2 = str;
        if ((i10 & 8) != 0) {
            num = iPTVInfo.f28272id;
        }
        Integer num3 = num;
        if ((i10 & 16) != 0) {
            num2 = iPTVInfo.priority;
        }
        Integer num4 = num2;
        if ((i10 & 32) != 0) {
            bool3 = iPTVInfo.enableDhcpOption;
        }
        Boolean bool5 = bool3;
        if ((i10 & 64) != 0) {
            list = iPTVInfo.vendorIds;
        }
        return iPTVInfo.copy(bool, bool4, str2, num3, num4, bool5, list);
    }

    @Nullable
    public final Boolean component1() {
        return this.supportIptvTagQ;
    }

    @Nullable
    public final Boolean component2() {
        return this.enableIptvTagQ;
    }

    @Nullable
    public final String component3() {
        return this.type;
    }

    @Nullable
    public final Integer component4() {
        return this.f28272id;
    }

    @Nullable
    public final Integer component5() {
        return this.priority;
    }

    @Nullable
    public final Boolean component6() {
        return this.enableDhcpOption;
    }

    @Nullable
    public final List<String> component7() {
        return this.vendorIds;
    }

    @NotNull
    public final IPTVInfo copy(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool3, @Nullable List<String> list) {
        return new IPTVInfo(bool, bool2, str, num, num2, bool3, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IPTVInfo)) {
            return false;
        }
        IPTVInfo iPTVInfo = (IPTVInfo) obj;
        return f0.g(this.supportIptvTagQ, iPTVInfo.supportIptvTagQ) && f0.g(this.enableIptvTagQ, iPTVInfo.enableIptvTagQ) && f0.g(this.type, iPTVInfo.type) && f0.g(this.f28272id, iPTVInfo.f28272id) && f0.g(this.priority, iPTVInfo.priority) && f0.g(this.enableDhcpOption, iPTVInfo.enableDhcpOption) && f0.g(this.vendorIds, iPTVInfo.vendorIds);
    }

    @Nullable
    public final Boolean getEnableDhcpOption() {
        return this.enableDhcpOption;
    }

    @Nullable
    public final Boolean getEnableIptvTagQ() {
        return this.enableIptvTagQ;
    }

    @Nullable
    public final Integer getId() {
        return this.f28272id;
    }

    @Nullable
    public final Integer getPriority() {
        return this.priority;
    }

    @Nullable
    public final Boolean getSupportIptvTagQ() {
        return this.supportIptvTagQ;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final List<String> getVendorIds() {
        return this.vendorIds;
    }

    public int hashCode() {
        Boolean bool = this.supportIptvTagQ;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.enableIptvTagQ;
        int hashCode2 = (hashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.type;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f28272id;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.priority;
        int hashCode5 = (hashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool3 = this.enableDhcpOption;
        int hashCode6 = (hashCode5 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<String> list = this.vendorIds;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode6 + i10;
    }

    public final void setEnableDhcpOption(@Nullable Boolean bool) {
        this.enableDhcpOption = bool;
    }

    public final void setEnableIptvTagQ(@Nullable Boolean bool) {
        this.enableIptvTagQ = bool;
    }

    public final void setId(@Nullable Integer num) {
        this.f28272id = num;
    }

    public final void setPriority(@Nullable Integer num) {
        this.priority = num;
    }

    public final void setSupportIptvTagQ(@Nullable Boolean bool) {
        this.supportIptvTagQ = bool;
    }

    public final void setType(@Nullable String str) {
        this.type = str;
    }

    public final void setVendorIds(@Nullable List<String> list) {
        this.vendorIds = list;
    }

    @NotNull
    public String toString() {
        return "IPTVInfo(supportIptvTagQ=" + this.supportIptvTagQ + ", enableIptvTagQ=" + this.enableIptvTagQ + ", type=" + this.type + ", id=" + this.f28272id + ", priority=" + this.priority + ", enableDhcpOption=" + this.enableDhcpOption + ", vendorIds=" + this.vendorIds + ')';
    }
}
