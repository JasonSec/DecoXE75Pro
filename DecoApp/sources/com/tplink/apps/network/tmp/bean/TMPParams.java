package com.tplink.apps.network.tmp.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0000\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0011\u001a\u0004\u0018\u00018\u0000HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ,\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0003\u001a\u0004\u0018\u00018\u0000X\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/tplink/apps/network/tmp/bean/TMPParams;", "T", "", "params", "configVersion", "", "(Ljava/lang/Object;Ljava/lang/Long;)V", "getConfigVersion", "()Ljava/lang/Long;", "setConfigVersion", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getParams", "()Ljava/lang/Object;", "setParams", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Long;)Lcom/tplink/apps/network/tmp/bean/TMPParams;", "equals", "", "other", "hashCode", "", "toString", "", "tmp_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TMPParams<T> {
    @SerializedName("config_version")
    @Nullable
    private Long configVersion;
    @Nullable
    private T params;

    @JvmOverloads
    public TMPParams() {
        this((Object) null, (Long) null, 3, (u) null);
    }

    @JvmOverloads
    public TMPParams(@Nullable T t10) {
        this(t10, (Long) null, 2, (u) null);
    }

    @JvmOverloads
    public TMPParams(@Nullable T t10, @Nullable Long l10) {
        this.params = t10;
        this.configVersion = l10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TMPParams(Object obj, Long l10, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : obj, (i10 & 2) != 0 ? null : l10);
    }

    public static /* synthetic */ TMPParams copy$default(TMPParams tMPParams, T t10, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            t10 = tMPParams.params;
        }
        if ((i10 & 2) != 0) {
            l10 = tMPParams.configVersion;
        }
        return tMPParams.copy(t10, l10);
    }

    @Nullable
    public final T component1() {
        return this.params;
    }

    @Nullable
    public final Long component2() {
        return this.configVersion;
    }

    @NotNull
    public final TMPParams<T> copy(@Nullable T t10, @Nullable Long l10) {
        return new TMPParams<>(t10, l10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TMPParams)) {
            return false;
        }
        TMPParams tMPParams = (TMPParams) obj;
        return f0.g(this.params, tMPParams.params) && f0.g(this.configVersion, tMPParams.configVersion);
    }

    @Nullable
    public final Long getConfigVersion() {
        return this.configVersion;
    }

    @Nullable
    public final T getParams() {
        return this.params;
    }

    public int hashCode() {
        T t10 = this.params;
        int i10 = 0;
        int hashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        Long l10 = this.configVersion;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return hashCode + i10;
    }

    public final void setConfigVersion(@Nullable Long l10) {
        this.configVersion = l10;
    }

    public final void setParams(@Nullable T t10) {
        this.params = t10;
    }

    @NotNull
    public String toString() {
        return "TMPParams(params=" + this.params + ", configVersion=" + this.configVersion + ')';
    }
}
