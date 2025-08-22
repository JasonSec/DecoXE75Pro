package com.tplink.apps.data.internet.wan.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJJ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\u00032\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0005HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u001e\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\r¨\u0006'"}, d2 = {"Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "Ljava/io/Serializable;", "enable", "", "id", "", "priority", "enableTagQ", "supportTagQ", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getEnable", "()Ljava/lang/Boolean;", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getEnableTagQ", "setEnableTagQ", "getId", "()Ljava/lang/Integer;", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getPriority", "setPriority", "getSupportTagQ", "setSupportTagQ", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tplink/apps/data/internet/wan/model/VlanInfo;", "equals", "other", "", "hashCode", "toString", "", "internet_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class VlanInfo implements Serializable {
    @Nullable
    private Boolean enable;
    @Nullable
    private Boolean enableTagQ;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private Integer f28310id;
    @Nullable
    private Integer priority;
    @Nullable
    private Boolean supportTagQ;

    public VlanInfo() {
        this((Boolean) null, (Integer) null, (Integer) null, (Boolean) null, (Boolean) null, 31, (u) null);
    }

    public VlanInfo(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        this.enable = bool;
        this.f28310id = num;
        this.priority = num2;
        this.enableTagQ = bool2;
        this.supportTagQ = bool3;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ VlanInfo(java.lang.Boolean r5, java.lang.Integer r6, java.lang.Integer r7, java.lang.Boolean r8, java.lang.Boolean r9, int r10, kotlin.jvm.internal.u r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.internet.wan.model.VlanInfo.<init>(java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Boolean, java.lang.Boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ VlanInfo copy$default(VlanInfo vlanInfo, Boolean bool, Integer num, Integer num2, Boolean bool2, Boolean bool3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = vlanInfo.enable;
        }
        if ((i10 & 2) != 0) {
            num = vlanInfo.f28310id;
        }
        Integer num3 = num;
        if ((i10 & 4) != 0) {
            num2 = vlanInfo.priority;
        }
        Integer num4 = num2;
        if ((i10 & 8) != 0) {
            bool2 = vlanInfo.enableTagQ;
        }
        Boolean bool4 = bool2;
        if ((i10 & 16) != 0) {
            bool3 = vlanInfo.supportTagQ;
        }
        return vlanInfo.copy(bool, num3, num4, bool4, bool3);
    }

    @Nullable
    public final Boolean component1() {
        return this.enable;
    }

    @Nullable
    public final Integer component2() {
        return this.f28310id;
    }

    @Nullable
    public final Integer component3() {
        return this.priority;
    }

    @Nullable
    public final Boolean component4() {
        return this.enableTagQ;
    }

    @Nullable
    public final Boolean component5() {
        return this.supportTagQ;
    }

    @NotNull
    public final VlanInfo copy(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Boolean bool2, @Nullable Boolean bool3) {
        return new VlanInfo(bool, num, num2, bool2, bool3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VlanInfo)) {
            return false;
        }
        VlanInfo vlanInfo = (VlanInfo) obj;
        return f0.g(this.enable, vlanInfo.enable) && f0.g(this.f28310id, vlanInfo.f28310id) && f0.g(this.priority, vlanInfo.priority) && f0.g(this.enableTagQ, vlanInfo.enableTagQ) && f0.g(this.supportTagQ, vlanInfo.supportTagQ);
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Boolean getEnableTagQ() {
        return this.enableTagQ;
    }

    @Nullable
    public final Integer getId() {
        return this.f28310id;
    }

    @Nullable
    public final Integer getPriority() {
        return this.priority;
    }

    @Nullable
    public final Boolean getSupportTagQ() {
        return this.supportTagQ;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.f28310id;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.priority;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.enableTagQ;
        int hashCode4 = (hashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.supportTagQ;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return hashCode4 + i10;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setEnableTagQ(@Nullable Boolean bool) {
        this.enableTagQ = bool;
    }

    public final void setId(@Nullable Integer num) {
        this.f28310id = num;
    }

    public final void setPriority(@Nullable Integer num) {
        this.priority = num;
    }

    public final void setSupportTagQ(@Nullable Boolean bool) {
        this.supportTagQ = bool;
    }

    @NotNull
    public String toString() {
        return "VlanInfo(enable=" + this.enable + ", id=" + this.f28310id + ", priority=" + this.priority + ", enableTagQ=" + this.enableTagQ + ", supportTagQ=" + this.supportTagQ + ')';
    }
}
