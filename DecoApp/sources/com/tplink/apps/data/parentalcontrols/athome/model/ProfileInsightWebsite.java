package com.tplink.apps.data.parentalcontrols.athome.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\b\u0018\u0000 12\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u00022\u00020\u0003:\u00012B3\b\u0007\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b.\u0010/B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b.\u00100J\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0000H\u0002J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0011HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u0011HÆ\u0001J\t\u0010\u0018\u001a\u00020\rHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\u0013\u0010\u001c\u001a\u00020\u001b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u001aHÖ\u0003R$\u0010\u0013\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0014\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\"\u0010\u0016\u001a\u00020\u00118\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u00063"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightWebsite;", "Landroid/os/Parcelable;", "", "Ljava/io/Serializable;", "other", "", "compareTo", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "describeContents", "", "component1", "component2", "component3", "", "component4", "url", "count", "spendTime", "flow", "copy", "toString", "hashCode", "", "", "equals", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "setUrl", "(Ljava/lang/String;)V", "I", "getCount", "()I", "setCount", "(I)V", "getSpendTime", "setSpendTime", "J", "getFlow", "()J", "setFlow", "(J)V", "<init>", "(Ljava/lang/String;IIJ)V", "(Landroid/os/Parcel;)V", "CREATOR", "a", "homeshield_release"}, k = 1, mv = {1, 7, 1})
public final class ProfileInsightWebsite implements Parcelable, Comparable<ProfileInsightWebsite>, Serializable {
    @NotNull
    public static final a CREATOR = new a((u) null);
    private int count;
    private long flow;
    private int spendTime;
    @Nullable
    private String url;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightWebsite$a;", "Landroid/os/Parcelable$Creator;", "Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightWebsite;", "Landroid/os/Parcel;", "parcel", "a", "", "size", "", "b", "(I)[Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightWebsite;", "<init>", "()V", "homeshield_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements Parcelable.Creator<ProfileInsightWebsite> {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public ProfileInsightWebsite createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ProfileInsightWebsite(parcel);
        }

        @NotNull
        /* renamed from: b */
        public ProfileInsightWebsite[] newArray(int i10) {
            return new ProfileInsightWebsite[i10];
        }
    }

    @JvmOverloads
    public ProfileInsightWebsite() {
        this((String) null, 0, 0, 0, 15, (u) null);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public ProfileInsightWebsite(@NotNull Parcel parcel) {
        this(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readLong());
        f0.p(parcel, "parcel");
    }

    @JvmOverloads
    public ProfileInsightWebsite(@Nullable String str) {
        this(str, 0, 0, 0, 14, (u) null);
    }

    @JvmOverloads
    public ProfileInsightWebsite(@Nullable String str, int i10) {
        this(str, i10, 0, 0, 12, (u) null);
    }

    @JvmOverloads
    public ProfileInsightWebsite(@Nullable String str, int i10, int i11) {
        this(str, i10, i11, 0, 8, (u) null);
    }

    @JvmOverloads
    public ProfileInsightWebsite(@Nullable String str, int i10, int i11, long j10) {
        this.url = str;
        this.count = i10;
        this.spendTime = i11;
        this.flow = j10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ProfileInsightWebsite(java.lang.String r4, int r5, int r6, long r7, int r9, kotlin.jvm.internal.u r10) {
        /*
            r3 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L_0x0005
            r4 = 0
        L_0x0005:
            r10 = r9 & 2
            r0 = 0
            if (r10 == 0) goto L_0x000c
            r10 = r0
            goto L_0x000d
        L_0x000c:
            r10 = r5
        L_0x000d:
            r5 = r9 & 4
            if (r5 == 0) goto L_0x0012
            goto L_0x0013
        L_0x0012:
            r0 = r6
        L_0x0013:
            r5 = r9 & 8
            if (r5 == 0) goto L_0x0019
            r7 = 0
        L_0x0019:
            r1 = r7
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r5.<init>(r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.data.parentalcontrols.athome.model.ProfileInsightWebsite.<init>(java.lang.String, int, int, long, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ProfileInsightWebsite copy$default(ProfileInsightWebsite profileInsightWebsite, String str, int i10, int i11, long j10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = profileInsightWebsite.url;
        }
        if ((i12 & 2) != 0) {
            i10 = profileInsightWebsite.count;
        }
        int i13 = i10;
        if ((i12 & 4) != 0) {
            i11 = profileInsightWebsite.spendTime;
        }
        int i14 = i11;
        if ((i12 & 8) != 0) {
            j10 = profileInsightWebsite.flow;
        }
        return profileInsightWebsite.copy(str, i13, i14, j10);
    }

    public int compareTo(@NotNull ProfileInsightWebsite profileInsightWebsite) {
        f0.p(profileInsightWebsite, "other");
        int i10 = this.count;
        int i11 = profileInsightWebsite.count;
        if (i10 > i11) {
            return -1;
        }
        if (i10 >= i11) {
            int i12 = this.spendTime;
            int i13 = profileInsightWebsite.spendTime;
            if (i12 > i13) {
                return -1;
            }
            if (i12 >= i13) {
                return f0.u(profileInsightWebsite.flow, this.flow);
            }
        }
        return 1;
    }

    @Nullable
    public final String component1() {
        return this.url;
    }

    public final int component2() {
        return this.count;
    }

    public final int component3() {
        return this.spendTime;
    }

    public final long component4() {
        return this.flow;
    }

    @NotNull
    public final ProfileInsightWebsite copy(@Nullable String str, int i10, int i11, long j10) {
        return new ProfileInsightWebsite(str, i10, i11, j10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileInsightWebsite)) {
            return false;
        }
        ProfileInsightWebsite profileInsightWebsite = (ProfileInsightWebsite) obj;
        return f0.g(this.url, profileInsightWebsite.url) && this.count == profileInsightWebsite.count && this.spendTime == profileInsightWebsite.spendTime && this.flow == profileInsightWebsite.flow;
    }

    public final int getCount() {
        return this.count;
    }

    public final long getFlow() {
        return this.flow;
    }

    public final int getSpendTime() {
        return this.spendTime;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        String str = this.url;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.count)) * 31) + Integer.hashCode(this.spendTime)) * 31) + Long.hashCode(this.flow);
    }

    public final void setCount(int i10) {
        this.count = i10;
    }

    public final void setFlow(long j10) {
        this.flow = j10;
    }

    public final void setSpendTime(int i10) {
        this.spendTime = i10;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    @NotNull
    public String toString() {
        return "ProfileInsightWebsite(url=" + this.url + ", count=" + this.count + ", spendTime=" + this.spendTime + ", flow=" + this.flow + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "parcel");
        parcel.writeString(this.url);
        parcel.writeInt(this.count);
        parcel.writeInt(this.spendTime);
        parcel.writeLong(this.flow);
    }
}
