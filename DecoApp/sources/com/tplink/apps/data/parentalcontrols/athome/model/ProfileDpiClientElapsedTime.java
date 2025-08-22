package com.tplink.apps.data.parentalcontrols.athome.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001BG\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\nJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0016JN\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0006HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006+"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientElapsedTime;", "Ljava/io/Serializable;", "clientId", "", "clientName", "totalElapsedTime", "", "elapsedTimeList", "", "elapsedTimeVariation", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;)V", "getClientId", "()Ljava/lang/String;", "setClientId", "(Ljava/lang/String;)V", "getClientName", "setClientName", "getElapsedTimeList", "()Ljava/util/List;", "setElapsedTimeList", "(Ljava/util/List;)V", "getElapsedTimeVariation", "()Ljava/lang/Integer;", "setElapsedTimeVariation", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTotalElapsedTime", "()I", "setTotalElapsedTime", "(I)V", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/lang/Integer;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiClientElapsedTime;", "equals", "", "other", "", "hashCode", "toString", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileDpiClientElapsedTime implements Serializable {
    @Nullable
    private String clientId;
    @Nullable
    private String clientName;
    @Nullable
    private List<Integer> elapsedTimeList;
    @Nullable
    private Integer elapsedTimeVariation;
    private int totalElapsedTime;

    @JvmOverloads
    public ProfileDpiClientElapsedTime() {
        this((String) null, (String) null, 0, (List) null, (Integer) null, 31, (u) null);
    }

    @JvmOverloads
    public ProfileDpiClientElapsedTime(@Nullable String str) {
        this(str, (String) null, 0, (List) null, (Integer) null, 30, (u) null);
    }

    @JvmOverloads
    public ProfileDpiClientElapsedTime(@Nullable String str, @Nullable String str2) {
        this(str, str2, 0, (List) null, (Integer) null, 28, (u) null);
    }

    @JvmOverloads
    public ProfileDpiClientElapsedTime(@Nullable String str, @Nullable String str2, int i10) {
        this(str, str2, i10, (List) null, (Integer) null, 24, (u) null);
    }

    @JvmOverloads
    public ProfileDpiClientElapsedTime(@Nullable String str, @Nullable String str2, int i10, @Nullable List<Integer> list) {
        this(str, str2, i10, list, (Integer) null, 16, (u) null);
    }

    @JvmOverloads
    public ProfileDpiClientElapsedTime(@Nullable String str, @Nullable String str2, int i10, @Nullable List<Integer> list, @Nullable Integer num) {
        this.clientId = str;
        this.clientName = str2;
        this.totalElapsedTime = i10;
        this.elapsedTimeList = list;
        this.elapsedTimeVariation = num;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ProfileDpiClientElapsedTime(java.lang.String r5, java.lang.String r6, int r7, java.util.List r8, java.lang.Integer r9, int r10, kotlin.jvm.internal.u r11) {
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
            if (r5 == 0) goto L_0x0014
            r7 = 0
        L_0x0014:
            r2 = r7
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001b
            r3 = r0
            goto L_0x001c
        L_0x001b:
            r3 = r8
        L_0x001c:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0022
            r10 = r0
            goto L_0x0023
        L_0x0022:
            r10 = r9
        L_0x0023:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.ProfileDpiClientElapsedTime.<init>(java.lang.String, java.lang.String, int, java.util.List, java.lang.Integer, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ProfileDpiClientElapsedTime copy$default(ProfileDpiClientElapsedTime profileDpiClientElapsedTime, String str, String str2, int i10, List<Integer> list, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = profileDpiClientElapsedTime.clientId;
        }
        if ((i11 & 2) != 0) {
            str2 = profileDpiClientElapsedTime.clientName;
        }
        String str3 = str2;
        if ((i11 & 4) != 0) {
            i10 = profileDpiClientElapsedTime.totalElapsedTime;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            list = profileDpiClientElapsedTime.elapsedTimeList;
        }
        List<Integer> list2 = list;
        if ((i11 & 16) != 0) {
            num = profileDpiClientElapsedTime.elapsedTimeVariation;
        }
        return profileDpiClientElapsedTime.copy(str, str3, i12, list2, num);
    }

    @Nullable
    public final String component1() {
        return this.clientId;
    }

    @Nullable
    public final String component2() {
        return this.clientName;
    }

    public final int component3() {
        return this.totalElapsedTime;
    }

    @Nullable
    public final List<Integer> component4() {
        return this.elapsedTimeList;
    }

    @Nullable
    public final Integer component5() {
        return this.elapsedTimeVariation;
    }

    @NotNull
    public final ProfileDpiClientElapsedTime copy(@Nullable String str, @Nullable String str2, int i10, @Nullable List<Integer> list, @Nullable Integer num) {
        return new ProfileDpiClientElapsedTime(str, str2, i10, list, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileDpiClientElapsedTime)) {
            return false;
        }
        ProfileDpiClientElapsedTime profileDpiClientElapsedTime = (ProfileDpiClientElapsedTime) obj;
        return f0.g(this.clientId, profileDpiClientElapsedTime.clientId) && f0.g(this.clientName, profileDpiClientElapsedTime.clientName) && this.totalElapsedTime == profileDpiClientElapsedTime.totalElapsedTime && f0.g(this.elapsedTimeList, profileDpiClientElapsedTime.elapsedTimeList) && f0.g(this.elapsedTimeVariation, profileDpiClientElapsedTime.elapsedTimeVariation);
    }

    @Nullable
    public final String getClientId() {
        return this.clientId;
    }

    @Nullable
    public final String getClientName() {
        return this.clientName;
    }

    @Nullable
    public final List<Integer> getElapsedTimeList() {
        return this.elapsedTimeList;
    }

    @Nullable
    public final Integer getElapsedTimeVariation() {
        return this.elapsedTimeVariation;
    }

    public final int getTotalElapsedTime() {
        return this.totalElapsedTime;
    }

    public int hashCode() {
        String str = this.clientId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clientName;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.totalElapsedTime)) * 31;
        List<Integer> list = this.elapsedTimeList;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.elapsedTimeVariation;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode3 + i10;
    }

    public final void setClientId(@Nullable String str) {
        this.clientId = str;
    }

    public final void setClientName(@Nullable String str) {
        this.clientName = str;
    }

    public final void setElapsedTimeList(@Nullable List<Integer> list) {
        this.elapsedTimeList = list;
    }

    public final void setElapsedTimeVariation(@Nullable Integer num) {
        this.elapsedTimeVariation = num;
    }

    public final void setTotalElapsedTime(int i10) {
        this.totalElapsedTime = i10;
    }

    @NotNull
    public String toString() {
        return "ProfileDpiClientElapsedTime(clientId=" + this.clientId + ", clientName=" + this.clientName + ", totalElapsedTime=" + this.totalElapsedTime + ", elapsedTimeList=" + this.elapsedTimeList + ", elapsedTimeVariation=" + this.elapsedTimeVariation + ')';
    }
}
