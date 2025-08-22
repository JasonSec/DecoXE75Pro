package com.tplink.apps.data.parentalcontrols.athome.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B5\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0014J<\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0006HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedClient;", "Ljava/io/Serializable;", "clientId", "", "clientName", "elapsedTime", "", "elapsedTimeVariation", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;)V", "getClientId", "()Ljava/lang/String;", "setClientId", "(Ljava/lang/String;)V", "getClientName", "setClientName", "getElapsedTime", "()I", "setElapsedTime", "(I)V", "getElapsedTimeVariation", "()Ljava/lang/Integer;", "setElapsedTimeVariation", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/Integer;)Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedClient;", "equals", "", "other", "", "hashCode", "toString", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileInsightDpiUsedClient implements Serializable {
    @Nullable
    private String clientId;
    @Nullable
    private String clientName;
    private int elapsedTime;
    @Nullable
    private Integer elapsedTimeVariation;

    @JvmOverloads
    public ProfileInsightDpiUsedClient() {
        this((String) null, (String) null, 0, (Integer) null, 15, (u) null);
    }

    @JvmOverloads
    public ProfileInsightDpiUsedClient(@Nullable String str) {
        this(str, (String) null, 0, (Integer) null, 14, (u) null);
    }

    @JvmOverloads
    public ProfileInsightDpiUsedClient(@Nullable String str, @Nullable String str2) {
        this(str, str2, 0, (Integer) null, 12, (u) null);
    }

    @JvmOverloads
    public ProfileInsightDpiUsedClient(@Nullable String str, @Nullable String str2, int i10) {
        this(str, str2, i10, (Integer) null, 8, (u) null);
    }

    @JvmOverloads
    public ProfileInsightDpiUsedClient(@Nullable String str, @Nullable String str2, int i10, @Nullable Integer num) {
        this.clientId = str;
        this.clientName = str2;
        this.elapsedTime = i10;
        this.elapsedTimeVariation = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProfileInsightDpiUsedClient(String str, String str2, int i10, Integer num, int i11, u uVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : num);
    }

    public static /* synthetic */ ProfileInsightDpiUsedClient copy$default(ProfileInsightDpiUsedClient profileInsightDpiUsedClient, String str, String str2, int i10, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = profileInsightDpiUsedClient.clientId;
        }
        if ((i11 & 2) != 0) {
            str2 = profileInsightDpiUsedClient.clientName;
        }
        if ((i11 & 4) != 0) {
            i10 = profileInsightDpiUsedClient.elapsedTime;
        }
        if ((i11 & 8) != 0) {
            num = profileInsightDpiUsedClient.elapsedTimeVariation;
        }
        return profileInsightDpiUsedClient.copy(str, str2, i10, num);
    }

    @Nullable
    public final String component1() {
        return this.clientId;
    }

    @Nullable
    public final String component2() {
        return this.clientName;
    }

    public final int component3() {
        return this.elapsedTime;
    }

    @Nullable
    public final Integer component4() {
        return this.elapsedTimeVariation;
    }

    @NotNull
    public final ProfileInsightDpiUsedClient copy(@Nullable String str, @Nullable String str2, int i10, @Nullable Integer num) {
        return new ProfileInsightDpiUsedClient(str, str2, i10, num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileInsightDpiUsedClient)) {
            return false;
        }
        ProfileInsightDpiUsedClient profileInsightDpiUsedClient = (ProfileInsightDpiUsedClient) obj;
        return f0.g(this.clientId, profileInsightDpiUsedClient.clientId) && f0.g(this.clientName, profileInsightDpiUsedClient.clientName) && this.elapsedTime == profileInsightDpiUsedClient.elapsedTime && f0.g(this.elapsedTimeVariation, profileInsightDpiUsedClient.elapsedTimeVariation);
    }

    @Nullable
    public final String getClientId() {
        return this.clientId;
    }

    @Nullable
    public final String getClientName() {
        return this.clientName;
    }

    public final int getElapsedTime() {
        return this.elapsedTime;
    }

    @Nullable
    public final Integer getElapsedTimeVariation() {
        return this.elapsedTimeVariation;
    }

    public int hashCode() {
        String str = this.clientId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.clientName;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.elapsedTime)) * 31;
        Integer num = this.elapsedTimeVariation;
        if (num != null) {
            i10 = num.hashCode();
        }
        return hashCode2 + i10;
    }

    public final void setClientId(@Nullable String str) {
        this.clientId = str;
    }

    public final void setClientName(@Nullable String str) {
        this.clientName = str;
    }

    public final void setElapsedTime(int i10) {
        this.elapsedTime = i10;
    }

    public final void setElapsedTimeVariation(@Nullable Integer num) {
        this.elapsedTimeVariation = num;
    }

    @NotNull
    public String toString() {
        return "ProfileInsightDpiUsedClient(clientId=" + this.clientId + ", clientName=" + this.clientName + ", elapsedTime=" + this.elapsedTime + ", elapsedTimeVariation=" + this.elapsedTimeVariation + ')';
    }
}
