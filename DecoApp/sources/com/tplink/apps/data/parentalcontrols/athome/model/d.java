package com.tplink.apps.data.parentalcontrols.athome.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b'\b\b\u0018\u00002\u00020\u0001BW\b\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012¢\u0006\u0004\b7\u00108J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002J\u0016\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0006J\u000b\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012HÆ\u0003J^\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u0010\u001c\u001a\u00020\u000bHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0014\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\r\u0010%\u001a\u0004\b&\u0010\u000e\"\u0004\b'\u0010(R$\u0010\u0016\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R$\u0010\u0017\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010)\u001a\u0004\b.\u0010+\"\u0004\b/\u0010-R$\u0010\u0018\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00128\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/d;", "", "", "index", "", "p", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;", "i", "clockTime", "Lkotlin/d1;", "q", "", "a", "b", "()Ljava/lang/Boolean;", "c", "d", "e", "", "f", "mode", "enable", "dailyBedTime", "workdayBedTime", "weekendBedTime", "customBedTime", "g", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;Ljava/util/List;)Lcom/tplink/apps/data/parentalcontrols/athome/model/d;", "toString", "hashCode", "other", "equals", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "u", "(Ljava/lang/String;)V", "Ljava/lang/Boolean;", "l", "t", "(Ljava/lang/Boolean;)V", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;", "k", "()Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;", "s", "(Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;)V", "o", "w", "n", "v", "Ljava/util/List;", "j", "()Ljava/util/List;", "r", "(Ljava/util/List;)V", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;Ljava/util/List;)V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class d {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private String f28744a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Boolean f28745b;
    @SerializedName("daily")
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private ProfileBedClockTime f28746c;
    @SerializedName("workday")
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private ProfileBedClockTime f28747d;
    @SerializedName("weekend")
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private ProfileBedClockTime f28748e;
    @SerializedName("custom")
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private List<ProfileBedClockTime> f28749f;

    @JvmOverloads
    public d() {
        this((String) null, (Boolean) null, (ProfileBedClockTime) null, (ProfileBedClockTime) null, (ProfileBedClockTime) null, (List) null, 63, (u) null);
    }

    @JvmOverloads
    public d(@Nullable String str) {
        this(str, (Boolean) null, (ProfileBedClockTime) null, (ProfileBedClockTime) null, (ProfileBedClockTime) null, (List) null, 62, (u) null);
    }

    @JvmOverloads
    public d(@Nullable String str, @Nullable Boolean bool) {
        this(str, bool, (ProfileBedClockTime) null, (ProfileBedClockTime) null, (ProfileBedClockTime) null, (List) null, 60, (u) null);
    }

    @JvmOverloads
    public d(@Nullable String str, @Nullable Boolean bool, @Nullable ProfileBedClockTime profileBedClockTime) {
        this(str, bool, profileBedClockTime, (ProfileBedClockTime) null, (ProfileBedClockTime) null, (List) null, 56, (u) null);
    }

    @JvmOverloads
    public d(@Nullable String str, @Nullable Boolean bool, @Nullable ProfileBedClockTime profileBedClockTime, @Nullable ProfileBedClockTime profileBedClockTime2) {
        this(str, bool, profileBedClockTime, profileBedClockTime2, (ProfileBedClockTime) null, (List) null, 48, (u) null);
    }

    @JvmOverloads
    public d(@Nullable String str, @Nullable Boolean bool, @Nullable ProfileBedClockTime profileBedClockTime, @Nullable ProfileBedClockTime profileBedClockTime2, @Nullable ProfileBedClockTime profileBedClockTime3) {
        this(str, bool, profileBedClockTime, profileBedClockTime2, profileBedClockTime3, (List) null, 32, (u) null);
    }

    @JvmOverloads
    public d(@Nullable String str, @Nullable Boolean bool, @Nullable ProfileBedClockTime profileBedClockTime, @Nullable ProfileBedClockTime profileBedClockTime2, @Nullable ProfileBedClockTime profileBedClockTime3, @Nullable List<ProfileBedClockTime> list) {
        this.f28744a = str;
        this.f28745b = bool;
        this.f28746c = profileBedClockTime;
        this.f28747d = profileBedClockTime2;
        this.f28748e = profileBedClockTime3;
        this.f28749f = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ d(java.lang.String r6, java.lang.Boolean r7, com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r8, com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r9, com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime r10, java.util.List r11, int r12, kotlin.jvm.internal.u r13) {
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.d.<init>(java.lang.String, java.lang.Boolean, com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime, com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime, com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime, java.util.List, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ d h(d dVar, String str, Boolean bool, ProfileBedClockTime profileBedClockTime, ProfileBedClockTime profileBedClockTime2, ProfileBedClockTime profileBedClockTime3, List<ProfileBedClockTime> list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = dVar.f28744a;
        }
        if ((i10 & 2) != 0) {
            bool = dVar.f28745b;
        }
        Boolean bool2 = bool;
        if ((i10 & 4) != 0) {
            profileBedClockTime = dVar.f28746c;
        }
        ProfileBedClockTime profileBedClockTime4 = profileBedClockTime;
        if ((i10 & 8) != 0) {
            profileBedClockTime2 = dVar.f28747d;
        }
        ProfileBedClockTime profileBedClockTime5 = profileBedClockTime2;
        if ((i10 & 16) != 0) {
            profileBedClockTime3 = dVar.f28748e;
        }
        ProfileBedClockTime profileBedClockTime6 = profileBedClockTime3;
        if ((i10 & 32) != 0) {
            list = dVar.f28749f;
        }
        return dVar.g(str, bool2, profileBedClockTime4, profileBedClockTime5, profileBedClockTime6, list);
    }

    @Nullable
    public final String a() {
        return this.f28744a;
    }

    @Nullable
    public final Boolean b() {
        return this.f28745b;
    }

    @Nullable
    public final ProfileBedClockTime c() {
        return this.f28746c;
    }

    @Nullable
    public final ProfileBedClockTime d() {
        return this.f28747d;
    }

    @Nullable
    public final ProfileBedClockTime e() {
        return this.f28748e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return f0.g(this.f28744a, dVar.f28744a) && f0.g(this.f28745b, dVar.f28745b) && f0.g(this.f28746c, dVar.f28746c) && f0.g(this.f28747d, dVar.f28747d) && f0.g(this.f28748e, dVar.f28748e) && f0.g(this.f28749f, dVar.f28749f);
    }

    @Nullable
    public final List<ProfileBedClockTime> f() {
        return this.f28749f;
    }

    @NotNull
    public final d g(@Nullable String str, @Nullable Boolean bool, @Nullable ProfileBedClockTime profileBedClockTime, @Nullable ProfileBedClockTime profileBedClockTime2, @Nullable ProfileBedClockTime profileBedClockTime3, @Nullable List<ProfileBedClockTime> list) {
        return new d(str, bool, profileBedClockTime, profileBedClockTime2, profileBedClockTime3, list);
    }

    public int hashCode() {
        String str = this.f28744a;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.f28745b;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        ProfileBedClockTime profileBedClockTime = this.f28746c;
        int hashCode3 = (hashCode2 + (profileBedClockTime == null ? 0 : profileBedClockTime.hashCode())) * 31;
        ProfileBedClockTime profileBedClockTime2 = this.f28747d;
        int hashCode4 = (hashCode3 + (profileBedClockTime2 == null ? 0 : profileBedClockTime2.hashCode())) * 31;
        ProfileBedClockTime profileBedClockTime3 = this.f28748e;
        int hashCode5 = (hashCode4 + (profileBedClockTime3 == null ? 0 : profileBedClockTime3.hashCode())) * 31;
        List<ProfileBedClockTime> list = this.f28749f;
        if (list != null) {
            i10 = list.hashCode();
        }
        return hashCode5 + i10;
    }

    @NotNull
    public final ProfileBedClockTime i(int i10) {
        List<ProfileBedClockTime> list = this.f28749f;
        if (list != null) {
            f0.m(list);
            if (list.size() > i10) {
                List<ProfileBedClockTime> list2 = this.f28749f;
                f0.m(list2);
                return list2.get(i10);
            }
        }
        return new ProfileBedClockTime((Boolean) null, (Integer) null, (Integer) null, 7, (u) null);
    }

    @Nullable
    public final List<ProfileBedClockTime> j() {
        return this.f28749f;
    }

    @Nullable
    public final ProfileBedClockTime k() {
        return this.f28746c;
    }

    @Nullable
    public final Boolean l() {
        return this.f28745b;
    }

    @Nullable
    public final String m() {
        return this.f28744a;
    }

    @Nullable
    public final ProfileBedClockTime n() {
        return this.f28748e;
    }

    @Nullable
    public final ProfileBedClockTime o() {
        return this.f28747d;
    }

    public final boolean p(int i10) {
        Boolean n10 = i(i10).n();
        if (n10 != null) {
            return n10.booleanValue();
        }
        return false;
    }

    public final void q(int i10, @NotNull ProfileBedClockTime profileBedClockTime) {
        f0.p(profileBedClockTime, "clockTime");
        Collection collection = this.f28749f;
        if (collection == null || collection.isEmpty()) {
            Boolean bool = Boolean.FALSE;
            this.f28749f = CollectionsKt__CollectionsKt.s(new ProfileBedClockTime(bool, 0, 0), new ProfileBedClockTime(bool, 0, 0), new ProfileBedClockTime(bool, 0, 0), new ProfileBedClockTime(bool, 0, 0), new ProfileBedClockTime(bool, 0, 0), new ProfileBedClockTime(bool, 0, 0), new ProfileBedClockTime(bool, 0, 0));
        }
        List<ProfileBedClockTime> list = this.f28749f;
        f0.n(list, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime>");
        if (((ArrayList) list).size() > i10) {
            List<ProfileBedClockTime> list2 = this.f28749f;
            f0.n(list2, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime>");
            ((ArrayList) list2).set(i10, profileBedClockTime);
        }
    }

    public final void r(@Nullable List<ProfileBedClockTime> list) {
        this.f28749f = list;
    }

    public final void s(@Nullable ProfileBedClockTime profileBedClockTime) {
        this.f28746c = profileBedClockTime;
    }

    public final void t(@Nullable Boolean bool) {
        this.f28745b = bool;
    }

    @NotNull
    public String toString() {
        return "ProfileBedTime(mode=" + this.f28744a + ", enable=" + this.f28745b + ", dailyBedTime=" + this.f28746c + ", workdayBedTime=" + this.f28747d + ", weekendBedTime=" + this.f28748e + ", customBedTime=" + this.f28749f + ')';
    }

    public final void u(@Nullable String str) {
        this.f28744a = str;
    }

    public final void v(@Nullable ProfileBedClockTime profileBedClockTime) {
        this.f28748e = profileBedClockTime;
    }

    public final void w(@Nullable ProfileBedClockTime profileBedClockTime) {
        this.f28747d = profileBedClockTime;
    }
}
