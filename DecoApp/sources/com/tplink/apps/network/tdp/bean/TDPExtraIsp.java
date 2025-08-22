package com.tplink.apps.network.tdp.bean;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.tplink.apps.extensions.json.Base64TypeAdapter;
import com.tplink.libtputility.tlv.annotation.TLVStructure;
import com.tplink.libtputility.tlv.annotation.TLVType;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/tplink/apps/network/tdp/bean/TDPExtraIsp;", "Ljava/io/Serializable;", "provider", "", "displayName", "(Ljava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getProvider", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@TLVStructure
public final class TDPExtraIsp implements Serializable {
    @SerializedName("display_name")
    @JsonAdapter(Base64TypeAdapter.class)
    @Nullable
    private final String displayName;
    @Nullable
    @TLVType(1)
    private final String provider;

    @JvmOverloads
    public TDPExtraIsp() {
        this((String) null, (String) null, 3, (u) null);
    }

    @JvmOverloads
    public TDPExtraIsp(@Nullable String str) {
        this(str, (String) null, 2, (u) null);
    }

    @JvmOverloads
    public TDPExtraIsp(@Nullable String str, @Nullable String str2) {
        this.provider = str;
        this.displayName = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TDPExtraIsp(String str, String str2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ TDPExtraIsp copy$default(TDPExtraIsp tDPExtraIsp, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = tDPExtraIsp.provider;
        }
        if ((i10 & 2) != 0) {
            str2 = tDPExtraIsp.displayName;
        }
        return tDPExtraIsp.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.provider;
    }

    @Nullable
    public final String component2() {
        return this.displayName;
    }

    @NotNull
    public final TDPExtraIsp copy(@Nullable String str, @Nullable String str2) {
        return new TDPExtraIsp(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TDPExtraIsp)) {
            return false;
        }
        TDPExtraIsp tDPExtraIsp = (TDPExtraIsp) obj;
        return f0.g(this.provider, tDPExtraIsp.provider) && f0.g(this.displayName, tDPExtraIsp.displayName);
    }

    @Nullable
    public final String getDisplayName() {
        return this.displayName;
    }

    @Nullable
    public final String getProvider() {
        return this.provider;
    }

    public int hashCode() {
        String str = this.provider;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.displayName;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        return "TDPExtraIsp(provider=" + this.provider + ", displayName=" + this.displayName + ')';
    }
}
