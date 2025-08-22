package com.tplink.lib.networktoolsbox.ui.monitor.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tplink.apps.feature.security.homeshield.bean.analysis.AntivirusAnalysis;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlinx.android.parcel.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002¢\u0006\u0004\b.\u0010/J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0003\u0010\u0004J\u000b\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\b\u001a\u00020\u0007HÆ\u0003J\t\u0010\n\u001a\u00020\tHÆ\u0003J\t\u0010\u000b\u001a\u00020\u0002HÆ\u0003JF\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0010\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0014HÖ\u0001J\u0013\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0014HÖ\u0001J\u0019\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u0014HÖ\u0001R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\u0004R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u000e\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010+\u001a\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "Landroid/os/Parcelable;", "", "component1", "()Ljava/lang/Long;", "", "component2", "", "component3", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/Detail;", "component4", "component5", "id", "ssid", "examineResult", "detail", "time", "copy", "(Ljava/lang/Long;Ljava/lang/String;FLcom/tplink/lib/networktoolsbox/ui/monitor/model/Detail;J)Lcom/tplink/lib/networktoolsbox/ui/monitor/model/ExamineResult;", "toString", "", "hashCode", "", "other", "", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lkotlin/d1;", "writeToParcel", "Ljava/lang/Long;", "getId", "Ljava/lang/String;", "getSsid", "()Ljava/lang/String;", "F", "getExamineResult", "()F", "Lcom/tplink/lib/networktoolsbox/ui/monitor/model/Detail;", "getDetail", "()Lcom/tplink/lib/networktoolsbox/ui/monitor/model/Detail;", "J", "getTime", "()J", "<init>", "(Ljava/lang/Long;Ljava/lang/String;FLcom/tplink/lib/networktoolsbox/ui/monitor/model/Detail;J)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
@Parcelize
public final class ExamineResult implements Parcelable {
    @NotNull
    public static final Parcelable.Creator<ExamineResult> CREATOR = new Creator();
    @NotNull
    private final Detail detail;
    private final float examineResult;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private final Long f54409id;
    @Nullable
    private final String ssid;
    private final long time;

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ExamineResult> {
        @NotNull
        public final ExamineResult createFromParcel(@NotNull Parcel parcel) {
            f0.p(parcel, "parcel");
            return new ExamineResult(parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readString(), parcel.readFloat(), Detail.CREATOR.createFromParcel(parcel), parcel.readLong());
        }

        @NotNull
        public final ExamineResult[] newArray(int i10) {
            return new ExamineResult[i10];
        }
    }

    public ExamineResult() {
        this((Long) null, (String) null, 0.0f, (Detail) null, 0, 31, (u) null);
    }

    public ExamineResult(@Nullable Long l10, @Nullable String str, float f10, @NotNull Detail detail2, long j10) {
        f0.p(detail2, AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_DETAIL);
        this.f54409id = l10;
        this.ssid = str;
        this.examineResult = f10;
        this.detail = detail2;
        this.time = j10;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ ExamineResult(java.lang.Long r17, java.lang.String r18, float r19, com.tplink.lib.networktoolsbox.ui.monitor.model.Detail r20, long r21, int r23, kotlin.jvm.internal.u r24) {
        /*
            r16 = this;
            r0 = r23 & 1
            r1 = 0
            if (r0 == 0) goto L_0x0007
            r0 = r1
            goto L_0x0009
        L_0x0007:
            r0 = r17
        L_0x0009:
            r2 = r23 & 2
            if (r2 == 0) goto L_0x000e
            goto L_0x0010
        L_0x000e:
            r1 = r18
        L_0x0010:
            r2 = r23 & 4
            if (r2 == 0) goto L_0x0016
            r2 = 0
            goto L_0x0018
        L_0x0016:
            r2 = r19
        L_0x0018:
            r3 = r23 & 8
            if (r3 == 0) goto L_0x002f
            com.tplink.lib.networktoolsbox.ui.monitor.model.Detail r3 = new com.tplink.lib.networktoolsbox.ui.monitor.model.Detail
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 511(0x1ff, float:7.16E-43)
            r15 = 0
            r4 = r3
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            goto L_0x0031
        L_0x002f:
            r3 = r20
        L_0x0031:
            r4 = r23 & 16
            if (r4 == 0) goto L_0x0038
            r4 = 0
            goto L_0x003a
        L_0x0038:
            r4 = r21
        L_0x003a:
            r17 = r16
            r18 = r0
            r19 = r1
            r20 = r2
            r21 = r3
            r22 = r4
            r17.<init>(r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.ui.monitor.model.ExamineResult.<init>(java.lang.Long, java.lang.String, float, com.tplink.lib.networktoolsbox.ui.monitor.model.Detail, long, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ ExamineResult copy$default(ExamineResult examineResult2, Long l10, String str, float f10, Detail detail2, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = examineResult2.f54409id;
        }
        if ((i10 & 2) != 0) {
            str = examineResult2.ssid;
        }
        String str2 = str;
        if ((i10 & 4) != 0) {
            f10 = examineResult2.examineResult;
        }
        float f11 = f10;
        if ((i10 & 8) != 0) {
            detail2 = examineResult2.detail;
        }
        Detail detail3 = detail2;
        if ((i10 & 16) != 0) {
            j10 = examineResult2.time;
        }
        return examineResult2.copy(l10, str2, f11, detail3, j10);
    }

    @Nullable
    public final Long component1() {
        return this.f54409id;
    }

    @Nullable
    public final String component2() {
        return this.ssid;
    }

    public final float component3() {
        return this.examineResult;
    }

    @NotNull
    public final Detail component4() {
        return this.detail;
    }

    public final long component5() {
        return this.time;
    }

    @NotNull
    public final ExamineResult copy(@Nullable Long l10, @Nullable String str, float f10, @NotNull Detail detail2, long j10) {
        f0.p(detail2, AntivirusAnalysis.LABEL_SECURITY_LOCATION_TYPE_DETAIL);
        return new ExamineResult(l10, str, f10, detail2, j10);
    }

    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExamineResult)) {
            return false;
        }
        ExamineResult examineResult2 = (ExamineResult) obj;
        return f0.g(this.f54409id, examineResult2.f54409id) && f0.g(this.ssid, examineResult2.ssid) && Float.compare(this.examineResult, examineResult2.examineResult) == 0 && f0.g(this.detail, examineResult2.detail) && this.time == examineResult2.time;
    }

    @NotNull
    public final Detail getDetail() {
        return this.detail;
    }

    public final float getExamineResult() {
        return this.examineResult;
    }

    @Nullable
    public final Long getId() {
        return this.f54409id;
    }

    @Nullable
    public final String getSsid() {
        return this.ssid;
    }

    public final long getTime() {
        return this.time;
    }

    public int hashCode() {
        Long l10 = this.f54409id;
        int i10 = 0;
        int hashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        String str = this.ssid;
        if (str != null) {
            i10 = str.hashCode();
        }
        return ((((((hashCode + i10) * 31) + Float.hashCode(this.examineResult)) * 31) + this.detail.hashCode()) * 31) + Long.hashCode(this.time);
    }

    @NotNull
    public String toString() {
        return "ExamineResult(id=" + this.f54409id + ", ssid=" + this.ssid + ", examineResult=" + this.examineResult + ", detail=" + this.detail + ", time=" + this.time + ')';
    }

    public void writeToParcel(@NotNull Parcel parcel, int i10) {
        f0.p(parcel, "out");
        Long l10 = this.f54409id;
        if (l10 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l10.longValue());
        }
        parcel.writeString(this.ssid);
        parcel.writeFloat(this.examineResult);
        this.detail.writeToParcel(parcel, i10);
        parcel.writeLong(this.time);
    }
}
