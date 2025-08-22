package com.tplink.apps.data.security.norton.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\u0004HÆ\u0001J\t\u0010\f\u001a\u00020\u000bHÖ\u0001J\t\u0010\r\u001a\u00020\u0006HÖ\u0001J\u0019\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/tplink/apps/data/security/norton/model/NortonSecurityTPLinkIdBindInfo;", "Landroid/os/Parcelable;", "", "other", "", "equals", "", "hashCode", "b", "isTPLinkIdBound", "c", "", "toString", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "a", "Z", "f", "()Z", "<init>", "(Z)V", "norton_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class NortonSecurityTPLinkIdBindInfo implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<NortonSecurityTPLinkIdBindInfo> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final boolean f29178a;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a implements Parcelable.Creator<NortonSecurityTPLinkIdBindInfo> {
        @NotNull
        /* renamed from: a */
        public final NortonSecurityTPLinkIdBindInfo createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new NortonSecurityTPLinkIdBindInfo(parcel.readInt() != 0);
        }

        @NotNull
        /* renamed from: b */
        public final NortonSecurityTPLinkIdBindInfo[] newArray(int i10) {
            return new NortonSecurityTPLinkIdBindInfo[i10];
        }
    }

    public NortonSecurityTPLinkIdBindInfo(boolean z10) {
        this.f29178a = z10;
    }

    public static /* synthetic */ NortonSecurityTPLinkIdBindInfo d(NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = nortonSecurityTPLinkIdBindInfo.f29178a;
        }
        return nortonSecurityTPLinkIdBindInfo.c(z10);
    }

    public final boolean b() {
        return this.f29178a;
    }

    @NotNull
    public final NortonSecurityTPLinkIdBindInfo c(boolean z10) {
        return new NortonSecurityTPLinkIdBindInfo(z10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.g(obj.getClass(), NortonSecurityTPLinkIdBindInfo.class)) {
            NortonSecurityTPLinkIdBindInfo nortonSecurityTPLinkIdBindInfo = obj instanceof NortonSecurityTPLinkIdBindInfo ? (NortonSecurityTPLinkIdBindInfo) obj : null;
            if (nortonSecurityTPLinkIdBindInfo != null) {
                return this.f29178a == nortonSecurityTPLinkIdBindInfo.f29178a;
            }
        }
        return false;
    }

    public final boolean f() {
        return this.f29178a;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{Boolean.valueOf(this.f29178a)});
    }

    @NotNull
    public String toString() {
        return "NortonSecurityTPLinkIdBindInfo(isTPLinkIdBound=" + this.f29178a + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.f29178a ? 1 : 0);
    }
}
