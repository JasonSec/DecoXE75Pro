package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b$\u0010%J\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0007\u0010\u0006J\t\u0010\t\u001a\u00020\bHÆ\u0003J<\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u0011\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0002HÖ\u0001J\u0019\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0002HÖ\u0001R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001f\u001a\u0004\b \u0010\u0006R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b!\u0010\u0006R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b\r\u0010#¨\u0006&"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/WebpageData;", "Landroid/os/Parcelable;", "", "component1", "", "component2", "()Ljava/lang/Long;", "component3", "", "component4", "level", "responseTime", "accessTime", "isFailed", "copy", "(ILjava/lang/Long;Ljava/lang/Long;Z)Lcom/tplink/lib/networktoolsbox/ui/monitor/model/WebpageData;", "", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "I", "getLevel", "()I", "Ljava/lang/Long;", "getResponseTime", "getAccessTime", "Z", "()Z", "<init>", "(ILjava/lang/Long;Ljava/lang/Long;Z)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class WebpageData implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<WebpageData> CREATOR = new Creator();
    @Nullable
    private final Long accessTime;
    private final boolean isFailed;
    private final int level;
    @Nullable
    private final Long responseTime;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WebpageData> {
        @NotNull
        public final WebpageData createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            int readInt = parcel.readInt();
            Long l10 = null;
            Long valueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            if (parcel.readInt() != 0) {
                l10 = Long.valueOf(parcel.readLong());
            }
            return new WebpageData(readInt, valueOf, l10, parcel.readInt() != 0);
        }

        @NotNull
        public final WebpageData[] newArray(int i10) {
            return new WebpageData[i10];
        }
    }

    public WebpageData() {
        this(0, (Long) null, (Long) null, false, 15, (u) null);
    }

    public WebpageData(int i10, @Nullable Long l10, @Nullable Long l11, boolean z10) {
        this.level = i10;
        this.responseTime = l10;
        this.accessTime = l11;
        this.isFailed = z10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WebpageData(int i10, Long l10, Long l11, boolean z10, int i11, u uVar) {
        this((i11 & 1) != 0 ? 0 : i10, (i11 & 2) != 0 ? null : l10, (i11 & 4) != 0 ? null : l11, (i11 & 8) != 0 ? false : z10);
    }

    public static /* synthetic */ WebpageData copy$default(WebpageData webpageData, int i10, Long l10, Long l11, boolean z10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = webpageData.level;
        }
        if ((i11 & 2) != 0) {
            l10 = webpageData.responseTime;
        }
        if ((i11 & 4) != 0) {
            l11 = webpageData.accessTime;
        }
        if ((i11 & 8) != 0) {
            z10 = webpageData.isFailed;
        }
        return webpageData.copy(i10, l10, l11, z10);
    }

    public final int component1() {
        return this.level;
    }

    @Nullable
    public final Long component2() {
        return this.responseTime;
    }

    @Nullable
    public final Long component3() {
        return this.accessTime;
    }

    public final boolean component4() {
        return this.isFailed;
    }

    @NotNull
    public final WebpageData copy(int i10, @Nullable Long l10, @Nullable Long l11, boolean z10) {
        return new WebpageData(i10, l10, l11, z10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebpageData)) {
            return false;
        }
        WebpageData webpageData = (WebpageData) obj;
        return this.level == webpageData.level && f0.g(this.responseTime, webpageData.responseTime) && f0.g(this.accessTime, webpageData.accessTime) && this.isFailed == webpageData.isFailed;
    }

    @Nullable
    public final Long getAccessTime() {
        return this.accessTime;
    }

    public final int getLevel() {
        return this.level;
    }

    @Nullable
    public final Long getResponseTime() {
        return this.responseTime;
    }

    public int hashCode() {
        int hashCode = Integer.hashCode(this.level) * 31;
        Long l10 = this.responseTime;
        int i10 = 0;
        int hashCode2 = (hashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Long l11 = this.accessTime;
        if (l11 != null) {
            i10 = l11.hashCode();
        }
        int i11 = (hashCode2 + i10) * 31;
        boolean z10 = this.isFailed;
        if (z10) {
            z10 = true;
        }
        return i11 + (z10 ? 1 : 0);
    }

    public final boolean isFailed() {
        return this.isFailed;
    }

    @NotNull
    public String toString() {
        return "WebpageData(level=" + this.level + ", responseTime=" + this.responseTime + ", accessTime=" + this.accessTime + ", isFailed=" + this.isFailed + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        parcel.writeInt(this.level);
        Long l10 = this.responseTime;
        if (l10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l10.longValue());
        }
        Long l11 = this.accessTime;
        if (l11 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l11.longValue());
        }
        parcel.writeInt(this.isFailed ? 1 : 0);
    }
}
