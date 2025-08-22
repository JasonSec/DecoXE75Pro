package com.tplink.apps.network.tdp.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B?\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJF\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u0007HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0012R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014¨\u0006#"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/EncryptScheme;", "Ljava/io/Serializable;", "isSupportHttps", "", "encryptType", "Lcom/tplink/apps/network/tdp/bean/EnumEncryptType;", "httpPort", "", "klapVer", "ans", "(ZLcom/tplink/apps/network/tdp/bean/EnumEncryptType;ILjava/lang/Integer;Ljava/lang/Boolean;)V", "getAns", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getEncryptType", "()Lcom/tplink/apps/network/tdp/bean/EnumEncryptType;", "getHttpPort", "()I", "()Z", "getKlapVer", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(ZLcom/tplink/apps/network/tdp/bean/EnumEncryptType;ILjava/lang/Integer;Ljava/lang/Boolean;)Lcom/tplink/apps/network/tdp/bean/EncryptScheme;", "equals", "other", "", "hashCode", "toString", "", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EncryptScheme implements Serializable {
    @SerializedName("ANS")
    @Nullable
    private final Boolean ans;
    @SerializedName("encrypt_type")
    @Nullable
    private final EnumEncryptType encryptType;
    @SerializedName("http_port")
    private final int httpPort;
    @SerializedName("is_support_https")
    private final boolean isSupportHttps;
    @SerializedName("new_klap")
    @Nullable
    private final Integer klapVer;

    @JvmOverloads
    public EncryptScheme() {
        this(false, (EnumEncryptType) null, 0, (Integer) null, (Boolean) null, 31, (u) null);
    }

    @JvmOverloads
    public EncryptScheme(boolean z10) {
        this(z10, (EnumEncryptType) null, 0, (Integer) null, (Boolean) null, 30, (u) null);
    }

    @JvmOverloads
    public EncryptScheme(boolean z10, @Nullable EnumEncryptType enumEncryptType) {
        this(z10, enumEncryptType, 0, (Integer) null, (Boolean) null, 28, (u) null);
    }

    @JvmOverloads
    public EncryptScheme(boolean z10, @Nullable EnumEncryptType enumEncryptType, int i10) {
        this(z10, enumEncryptType, i10, (Integer) null, (Boolean) null, 24, (u) null);
    }

    @JvmOverloads
    public EncryptScheme(boolean z10, @Nullable EnumEncryptType enumEncryptType, int i10, @Nullable Integer num) {
        this(z10, enumEncryptType, i10, num, (Boolean) null, 16, (u) null);
    }

    @JvmOverloads
    public EncryptScheme(boolean z10, @Nullable EnumEncryptType enumEncryptType, int i10, @Nullable Integer num, @Nullable Boolean bool) {
        this.isSupportHttps = z10;
        this.encryptType = enumEncryptType;
        this.httpPort = i10;
        this.klapVer = num;
        this.ans = bool;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ EncryptScheme(boolean r5, com.tplink.apps.network.tdp.bean.EnumEncryptType r6, int r7, java.lang.Integer r8, java.lang.Boolean r9, int r10, kotlin.jvm.internal.u r11) {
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
            r1 = 0
            if (r5 == 0) goto L_0x000f
            r2 = r1
            goto L_0x0010
        L_0x000f:
            r2 = r6
        L_0x0010:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            goto L_0x0016
        L_0x0015:
            r0 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r1
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r1
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r2
            r8 = r0
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.network.tdp.bean.EncryptScheme.<init>(boolean, com.tplink.apps.network.tdp.bean.EnumEncryptType, int, java.lang.Integer, java.lang.Boolean, int, kotlin.jvm.internal.u):void");
    }

    public static /* synthetic */ EncryptScheme copy$default(EncryptScheme encryptScheme, boolean z10, EnumEncryptType enumEncryptType, int i10, Integer num, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = encryptScheme.isSupportHttps;
        }
        if ((i11 & 2) != 0) {
            enumEncryptType = encryptScheme.encryptType;
        }
        EnumEncryptType enumEncryptType2 = enumEncryptType;
        if ((i11 & 4) != 0) {
            i10 = encryptScheme.httpPort;
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            num = encryptScheme.klapVer;
        }
        Integer num2 = num;
        if ((i11 & 16) != 0) {
            bool = encryptScheme.ans;
        }
        return encryptScheme.copy(z10, enumEncryptType2, i12, num2, bool);
    }

    public final boolean component1() {
        return this.isSupportHttps;
    }

    @Nullable
    public final EnumEncryptType component2() {
        return this.encryptType;
    }

    public final int component3() {
        return this.httpPort;
    }

    @Nullable
    public final Integer component4() {
        return this.klapVer;
    }

    @Nullable
    public final Boolean component5() {
        return this.ans;
    }

    @NotNull
    public final EncryptScheme copy(boolean z10, @Nullable EnumEncryptType enumEncryptType, int i10, @Nullable Integer num, @Nullable Boolean bool) {
        return new EncryptScheme(z10, enumEncryptType, i10, num, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncryptScheme)) {
            return false;
        }
        EncryptScheme encryptScheme = (EncryptScheme) obj;
        return this.isSupportHttps == encryptScheme.isSupportHttps && this.encryptType == encryptScheme.encryptType && this.httpPort == encryptScheme.httpPort && f0.g(this.klapVer, encryptScheme.klapVer) && f0.g(this.ans, encryptScheme.ans);
    }

    @Nullable
    public final Boolean getAns() {
        return this.ans;
    }

    @Nullable
    public final EnumEncryptType getEncryptType() {
        return this.encryptType;
    }

    public final int getHttpPort() {
        return this.httpPort;
    }

    @Nullable
    public final Integer getKlapVer() {
        return this.klapVer;
    }

    public int hashCode() {
        boolean z10 = this.isSupportHttps;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        EnumEncryptType enumEncryptType = this.encryptType;
        int i11 = 0;
        int hashCode = (((i10 + (enumEncryptType == null ? 0 : enumEncryptType.hashCode())) * 31) + Integer.hashCode(this.httpPort)) * 31;
        Integer num = this.klapVer;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.ans;
        if (bool != null) {
            i11 = bool.hashCode();
        }
        return hashCode2 + i11;
    }

    public final boolean isSupportHttps() {
        return this.isSupportHttps;
    }

    @NotNull
    public String toString() {
        return "EncryptScheme(isSupportHttps=" + this.isSupportHttps + ", encryptType=" + this.encryptType + ", httpPort=" + this.httpPort + ", klapVer=" + this.klapVer + ", ans=" + this.ans + ')';
    }
}
