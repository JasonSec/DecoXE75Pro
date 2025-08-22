package com.tplink.base.util.wireless.tdp.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0007HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/EncryptScheme;", "Ljava/io/Serializable;", "isSupportHttps", "", "encryptType", "Lcom/tplink/base/util/wireless/tdp/bean/EnumEncryptType;", "httpPort", "", "(ZLcom/tplink/base/util/wireless/tdp/bean/EnumEncryptType;I)V", "getEncryptType", "()Lcom/tplink/base/util/wireless/tdp/bean/EnumEncryptType;", "getHttpPort", "()I", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "", "hashCode", "toString", "", "libNTC_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EncryptScheme implements Serializable {
    @SerializedName("encrypt_type")
    @Nullable
    private final EnumEncryptType encryptType;
    @SerializedName("http_port")
    private final int httpPort;
    @SerializedName("is_support_https")
    private final boolean isSupportHttps;

    @JvmOverloads
    public EncryptScheme() {
        this(false, (EnumEncryptType) null, 0, 7, (u) null);
    }

    @JvmOverloads
    public EncryptScheme(boolean z10) {
        this(z10, (EnumEncryptType) null, 0, 6, (u) null);
    }

    @JvmOverloads
    public EncryptScheme(boolean z10, @Nullable EnumEncryptType enumEncryptType) {
        this(z10, enumEncryptType, 0, 4, (u) null);
    }

    @JvmOverloads
    public EncryptScheme(boolean z10, @Nullable EnumEncryptType enumEncryptType, int i10) {
        this.isSupportHttps = z10;
        this.encryptType = enumEncryptType;
        this.httpPort = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EncryptScheme(boolean z10, EnumEncryptType enumEncryptType, int i10, int i11, u uVar) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? null : enumEncryptType, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ EncryptScheme copy$default(EncryptScheme encryptScheme, boolean z10, EnumEncryptType enumEncryptType, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = encryptScheme.isSupportHttps;
        }
        if ((i11 & 2) != 0) {
            enumEncryptType = encryptScheme.encryptType;
        }
        if ((i11 & 4) != 0) {
            i10 = encryptScheme.httpPort;
        }
        return encryptScheme.copy(z10, enumEncryptType, i10);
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

    @NotNull
    public final EncryptScheme copy(boolean z10, @Nullable EnumEncryptType enumEncryptType, int i10) {
        return new EncryptScheme(z10, enumEncryptType, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncryptScheme)) {
            return false;
        }
        EncryptScheme encryptScheme = (EncryptScheme) obj;
        return this.isSupportHttps == encryptScheme.isSupportHttps && this.encryptType == encryptScheme.encryptType && this.httpPort == encryptScheme.httpPort;
    }

    @Nullable
    public final EnumEncryptType getEncryptType() {
        return this.encryptType;
    }

    public final int getHttpPort() {
        return this.httpPort;
    }

    public int hashCode() {
        boolean z10 = this.isSupportHttps;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        EnumEncryptType enumEncryptType = this.encryptType;
        return ((i10 + (enumEncryptType == null ? 0 : enumEncryptType.hashCode())) * 31) + Integer.hashCode(this.httpPort);
    }

    public final boolean isSupportHttps() {
        return this.isSupportHttps;
    }

    @NotNull
    public String toString() {
        return "EncryptScheme(isSupportHttps=" + this.isSupportHttps + ", encryptType=" + this.encryptType + ", httpPort=" + this.httpPort + ')';
    }
}
