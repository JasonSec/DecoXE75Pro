package com.tplink.base.util.wireless.tdp.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/tplink/base/util/wireless/tdp/bean/EncryptedInfo;", "Ljava/io/Serializable;", "symmetricScheme", "", "key", "data", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getData", "()Ljava/lang/String;", "setData", "(Ljava/lang/String;)V", "getKey", "setKey", "getSymmetricScheme", "setSymmetricScheme", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libNTC_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class EncryptedInfo implements Serializable {
    @SerializedName("data")
    @Nullable
    private String data;
    @SerializedName("key")
    @Nullable
    private String key;
    @SerializedName("sym_schm")
    @Nullable
    private String symmetricScheme;

    @JvmOverloads
    public EncryptedInfo() {
        this((String) null, (String) null, (String) null, 7, (u) null);
    }

    @JvmOverloads
    public EncryptedInfo(@Nullable String str) {
        this(str, (String) null, (String) null, 6, (u) null);
    }

    @JvmOverloads
    public EncryptedInfo(@Nullable String str, @Nullable String str2) {
        this(str, str2, (String) null, 4, (u) null);
    }

    @JvmOverloads
    public EncryptedInfo(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.symmetricScheme = str;
        this.key = str2;
        this.data = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ EncryptedInfo(String str, String str2, String str3, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3);
    }

    public static /* synthetic */ EncryptedInfo copy$default(EncryptedInfo encryptedInfo, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = encryptedInfo.symmetricScheme;
        }
        if ((i10 & 2) != 0) {
            str2 = encryptedInfo.key;
        }
        if ((i10 & 4) != 0) {
            str3 = encryptedInfo.data;
        }
        return encryptedInfo.copy(str, str2, str3);
    }

    @Nullable
    public final String component1() {
        return this.symmetricScheme;
    }

    @Nullable
    public final String component2() {
        return this.key;
    }

    @Nullable
    public final String component3() {
        return this.data;
    }

    @NotNull
    public final EncryptedInfo copy(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        return new EncryptedInfo(str, str2, str3);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EncryptedInfo)) {
            return false;
        }
        EncryptedInfo encryptedInfo = (EncryptedInfo) obj;
        return f0.g(this.symmetricScheme, encryptedInfo.symmetricScheme) && f0.g(this.key, encryptedInfo.key) && f0.g(this.data, encryptedInfo.data);
    }

    @Nullable
    public final String getData() {
        return this.data;
    }

    @Nullable
    public final String getKey() {
        return this.key;
    }

    @Nullable
    public final String getSymmetricScheme() {
        return this.symmetricScheme;
    }

    public int hashCode() {
        String str = this.symmetricScheme;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.key;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.data;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setData(@Nullable String str) {
        this.data = str;
    }

    public final void setKey(@Nullable String str) {
        this.key = str;
    }

    public final void setSymmetricScheme(@Nullable String str) {
        this.symmetricScheme = str;
    }

    @NotNull
    public String toString() {
        return "EncryptedInfo(symmetricScheme=" + this.symmetricScheme + ", key=" + this.key + ", data=" + this.data + ')';
    }
}
