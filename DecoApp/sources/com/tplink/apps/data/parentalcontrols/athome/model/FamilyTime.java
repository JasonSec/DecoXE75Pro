package com.tplink.apps.data.parentalcontrols.athome.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0018\b\b\u0018\u00002\u00020\u0001BK\b\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b5\u00106B\u0019\b\u0016\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013¢\u0006\u0004\b5\u00104J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\u0006\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0000J\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0003JR\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\t\u0010\u001d\u001a\u00020\u0014HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0004HÖ\u0001J\u0013\u0010!\u001a\u00020\u00022\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\"\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010%R$\u0010\u0017\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010&\u001a\u0004\b'\u0010\u000f\"\u0004\b(\u0010)R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010&\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010)R$\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010,\u001a\u0004\b-\u0010\u0012\"\u0004\b.\u0010/R*\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001a\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00067"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/FamilyTime;", "Ljava/io/Serializable;", "", "isEnable", "", "getTimeValue", "getRemainingTimeValue", "", "getEndTimestampValue", "that", "Lkotlin/d1;", "merge", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/lang/Integer;", "component3", "component4", "()Ljava/lang/Long;", "", "", "component5", "enable", "time", "remainingTime", "endTimestamp", "clientList", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/List;)Lcom/tplink/apps/data/parentalcontrols/athome/model/FamilyTime;", "toString", "hashCode", "", "other", "equals", "Ljava/lang/Boolean;", "getEnable", "setEnable", "(Ljava/lang/Boolean;)V", "Ljava/lang/Integer;", "getTime", "setTime", "(Ljava/lang/Integer;)V", "getRemainingTime", "setRemainingTime", "Ljava/lang/Long;", "getEndTimestamp", "setEndTimestamp", "(Ljava/lang/Long;)V", "Ljava/util/List;", "getClientList", "()Ljava/util/List;", "setClientList", "(Ljava/util/List;)V", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class FamilyTime implements Serializable {
    @Nullable
    private List<String> clientList;
    @Nullable
    private Boolean enable;
    @Nullable
    private Long endTimestamp;
    @Nullable
    private Integer remainingTime;
    @Nullable
    private Integer time;

    @JvmOverloads
    public FamilyTime() {
        this((Boolean) null, (Integer) null, (Integer) null, (Long) null, (List) null, 31, (u) null);
    }

    @JvmOverloads
    public FamilyTime(@Nullable Boolean bool) {
        this(bool, (Integer) null, (Integer) null, (Long) null, (List) null, 30, (u) null);
    }

    @JvmOverloads
    public FamilyTime(@Nullable Boolean bool, @Nullable Integer num) {
        this(bool, num, (Integer) null, (Long) null, (List) null, 28, (u) null);
    }

    @JvmOverloads
    public FamilyTime(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2) {
        this(bool, num, num2, (Long) null, (List) null, 24, (u) null);
    }

    @JvmOverloads
    public FamilyTime(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l10) {
        this(bool, num, num2, l10, (List) null, 16, (u) null);
    }

    @JvmOverloads
    public FamilyTime(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l10, @Nullable List<String> list) {
        this.enable = bool;
        this.time = num;
        this.remainingTime = num2;
        this.endTimestamp = l10;
        this.clientList = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FamilyTime(java.lang.Boolean r5, java.lang.Integer r6, java.lang.Integer r7, java.lang.Long r8, java.util.List r9, int r10, kotlin.jvm.internal.u r11) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.FamilyTime.<init>(java.lang.Boolean, java.lang.Integer, java.lang.Integer, java.lang.Long, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public FamilyTime(@Nullable List<String> list) {
        this((Boolean) null, (Integer) null, (Integer) null, (Long) null, (List) null, 31, (u) null);
        this.clientList = list;
    }

    public static /* synthetic */ FamilyTime copy$default(FamilyTime familyTime, Boolean bool, Integer num, Integer num2, Long l10, List<String> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = familyTime.enable;
        }
        if ((i10 & 2) != 0) {
            num = familyTime.time;
        }
        Integer num3 = num;
        if ((i10 & 4) != 0) {
            num2 = familyTime.remainingTime;
        }
        Integer num4 = num2;
        if ((i10 & 8) != 0) {
            l10 = familyTime.endTimestamp;
        }
        Long l11 = l10;
        if ((i10 & 16) != 0) {
            list = familyTime.clientList;
        }
        return familyTime.copy(bool, num3, num4, l11, list);
    }

    @Nullable
    public final Boolean component1() {
        return this.enable;
    }

    @Nullable
    public final Integer component2() {
        return this.time;
    }

    @Nullable
    public final Integer component3() {
        return this.remainingTime;
    }

    @Nullable
    public final Long component4() {
        return this.endTimestamp;
    }

    @Nullable
    public final List<String> component5() {
        return this.clientList;
    }

    @NotNull
    public final FamilyTime copy(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2, @Nullable Long l10, @Nullable List<String> list) {
        return new FamilyTime(bool, num, num2, l10, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FamilyTime)) {
            return false;
        }
        FamilyTime familyTime = (FamilyTime) obj;
        return f0.g(this.enable, familyTime.enable) && f0.g(this.time, familyTime.time) && f0.g(this.remainingTime, familyTime.remainingTime) && f0.g(this.endTimestamp, familyTime.endTimestamp) && f0.g(this.clientList, familyTime.clientList);
    }

    @Nullable
    public final List<String> getClientList() {
        return this.clientList;
    }

    @Nullable
    public final Boolean getEnable() {
        return this.enable;
    }

    @Nullable
    public final Long getEndTimestamp() {
        return this.endTimestamp;
    }

    public final long getEndTimestampValue() {
        Long l10 = this.endTimestamp;
        if (l10 != null) {
            return l10.longValue();
        }
        return 0;
    }

    @Nullable
    public final Integer getRemainingTime() {
        return this.remainingTime;
    }

    public final int getRemainingTimeValue() {
        Integer num = this.remainingTime;
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Nullable
    public final Integer getTime() {
        return this.time;
    }

    public final int getTimeValue() {
        Integer num = this.time;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int hashCode() {
        Boolean bool = this.enable;
        int i10 = 0;
        int hashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.time;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.remainingTime;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l10 = this.endTimestamp;
        int hashCode4 = (hashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        List<String> list = this.clientList;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode4 + i10;
    }

    public final boolean isEnable() {
        Boolean bool = this.enable;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void merge(@NotNull FamilyTime familyTime) {
        f0.p(familyTime, "that");
        Boolean bool = familyTime.enable;
        if (bool != null) {
            this.enable = bool;
        }
        Integer num = familyTime.time;
        if (num != null) {
            this.time = num;
        }
        Integer num2 = familyTime.remainingTime;
        if (num2 != null) {
            this.remainingTime = num2;
        }
        Long l10 = familyTime.endTimestamp;
        if (l10 != null) {
            this.endTimestamp = l10;
        }
        List<String> list = familyTime.clientList;
        if (list != null) {
            this.clientList = list;
        }
    }

    public final void setClientList(@Nullable List<String> list) {
        this.clientList = list;
    }

    public final void setEnable(@Nullable Boolean bool) {
        this.enable = bool;
    }

    public final void setEndTimestamp(@Nullable Long l10) {
        this.endTimestamp = l10;
    }

    public final void setRemainingTime(@Nullable Integer num) {
        this.remainingTime = num;
    }

    public final void setTime(@Nullable Integer num) {
        this.time = num;
    }

    @NotNull
    public String toString() {
        return "FamilyTime(enable=" + this.enable + ", time=" + this.time + ", remainingTime=" + this.remainingTime + ", endTimestamp=" + this.endTimestamp + ", clientList=" + this.clientList + ')';
    }
}
