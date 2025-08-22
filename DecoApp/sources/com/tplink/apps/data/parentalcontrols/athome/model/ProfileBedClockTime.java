package com.tplink.apps.data.parentalcontrols.athome.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0011\b\b\u0018\u0000 *2\u00020\u0001:\u0001\u001cB-\b\u0007\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b'\u0010(B\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b'\u0010)J\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0004\u001a\u00020\u0002J\u0013\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0002H\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0013J4\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\t\u0010\u001b\u001a\u00020\u001aHÖ\u0001R$\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0011\"\u0004\b\u001f\u0010 R$\u0010\u0016\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010$R$\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010!\u001a\u0004\b%\u0010\u0013\"\u0004\b&\u0010$¨\u0006+"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;", "Landroid/os/Parcelable;", "", "m", "p", "", "other", "", "equals", "hashCode", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "describeContents", "b", "()Ljava/lang/Boolean;", "c", "()Ljava/lang/Integer;", "d", "enable", "begin", "end", "f", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;", "", "toString", "a", "Ljava/lang/Boolean;", "n", "t", "(Ljava/lang/Boolean;)V", "Ljava/lang/Integer;", "k", "s", "(Ljava/lang/Integer;)V", "o", "u", "<init>", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Integer;)V", "(Landroid/os/Parcel;)V", "CREATOR", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class ProfileBedClockTime implements Parcelable {
    @NotNull
    public static final a CREATOR = new a((u) null);
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private Boolean f28706a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Integer f28707b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private Integer f28708c;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime$a;", "Landroid/os/Parcelable$Creator;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;", "Landroid/os/Parcel;", "parcel", "a", "", "size", "", "b", "(I)[Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileBedClockTime;", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Parcelable.Creator<ProfileBedClockTime> {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public ProfileBedClockTime createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ProfileBedClockTime(parcel);
        }

        @NotNull
        /* renamed from: b */
        public ProfileBedClockTime[] newArray(int i10) {
            return new ProfileBedClockTime[i10];
        }
    }

    @JvmOverloads
    public ProfileBedClockTime() {
        this((Boolean) null, (Integer) null, (Integer) null, 7, (u) null);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.Integer} */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ProfileBedClockTime(@org.jetbrains.annotations.NotNull android.os.Parcel r6) {
        /*
            r5 = this;
            java.lang.String r0 = "parcel"
            kotlin.jvm.internal.f0.p(r6, r0)
            java.lang.Class r0 = java.lang.Boolean.TYPE
            java.lang.ClassLoader r0 = r0.getClassLoader()
            java.lang.Object r0 = r6.readValue(r0)
            boolean r1 = r0 instanceof java.lang.Boolean
            r2 = 0
            if (r1 == 0) goto L_0x0017
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            goto L_0x0018
        L_0x0017:
            r0 = r2
        L_0x0018:
            java.lang.Class r1 = java.lang.Integer.TYPE
            java.lang.ClassLoader r3 = r1.getClassLoader()
            java.lang.Object r3 = r6.readValue(r3)
            boolean r4 = r3 instanceof java.lang.Integer
            if (r4 == 0) goto L_0x0029
            java.lang.Integer r3 = (java.lang.Integer) r3
            goto L_0x002a
        L_0x0029:
            r3 = r2
        L_0x002a:
            java.lang.ClassLoader r1 = r1.getClassLoader()
            java.lang.Object r6 = r6.readValue(r1)
            boolean r1 = r6 instanceof java.lang.Integer
            if (r1 == 0) goto L_0x0039
            r2 = r6
            java.lang.Integer r2 = (java.lang.Integer) r2
        L_0x0039:
            r5.<init>(r0, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.ProfileBedClockTime.<init>(android.os.Parcel):void");
    }

    @JvmOverloads
    public ProfileBedClockTime(@Nullable Boolean bool) {
        this(bool, (Integer) null, (Integer) null, 6, (u) null);
    }

    @JvmOverloads
    public ProfileBedClockTime(@Nullable Boolean bool, @Nullable Integer num) {
        this(bool, num, (Integer) null, 4, (u) null);
    }

    @JvmOverloads
    public ProfileBedClockTime(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2) {
        this.f28706a = bool;
        this.f28707b = num;
        this.f28708c = num2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProfileBedClockTime(Boolean bool, Integer num, Integer num2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : bool, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : num2);
    }

    public static /* synthetic */ ProfileBedClockTime i(ProfileBedClockTime profileBedClockTime, Boolean bool, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = profileBedClockTime.f28706a;
        }
        if ((i10 & 2) != 0) {
            num = profileBedClockTime.f28707b;
        }
        if ((i10 & 4) != 0) {
            num2 = profileBedClockTime.f28708c;
        }
        return profileBedClockTime.f(bool, num, num2);
    }

    @Nullable
    public final Boolean b() {
        return this.f28706a;
    }

    @Nullable
    public final Integer c() {
        return this.f28707b;
    }

    @Nullable
    public final Integer d() {
        return this.f28708c;
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !f0.g(ProfileBedClockTime.class, obj.getClass())) {
            return false;
        }
        ProfileBedClockTime profileBedClockTime = (ProfileBedClockTime) obj;
        return f0.g(this.f28706a, profileBedClockTime.f28706a) && f0.g(this.f28707b, profileBedClockTime.f28707b) && f0.g(this.f28708c, profileBedClockTime.f28708c);
    }

    @NotNull
    public final ProfileBedClockTime f(@Nullable Boolean bool, @Nullable Integer num, @Nullable Integer num2) {
        return new ProfileBedClockTime(bool, num, num2);
    }

    public int hashCode() {
        return Objects.hash(new Object[]{this.f28706a, this.f28707b, this.f28708c});
    }

    @Nullable
    public final Integer k() {
        return this.f28707b;
    }

    public final int m() {
        Integer num = this.f28707b;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Nullable
    public final Boolean n() {
        return this.f28706a;
    }

    @Nullable
    public final Integer o() {
        return this.f28708c;
    }

    public final int p() {
        Integer num = this.f28708c;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final void s(@Nullable Integer num) {
        this.f28707b = num;
    }

    public final void t(@Nullable Boolean bool) {
        this.f28706a = bool;
    }

    @NotNull
    public String toString() {
        return "ProfileBedClockTime(enable=" + this.f28706a + ", begin=" + this.f28707b + ", end=" + this.f28708c + ')';
    }

    public final void u(@Nullable Integer num) {
        this.f28708c = num;
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "parcel");
        parcel.writeValue(this.f28706a);
        parcel.writeValue(this.f28707b);
        parcel.writeValue(this.f28708c);
    }
}
