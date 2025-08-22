package com.tplink.apps.data.parentalcontrols.athome.model;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B)\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0000H\u0002J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J+\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileInsightDpiUsedAppCategory;", "", "Ljava/io/Serializable;", "categoryId", "", "categoryName", "elapsedTime", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getCategoryId", "()Ljava/lang/String;", "setCategoryId", "(Ljava/lang/String;)V", "getCategoryName", "setCategoryName", "getElapsedTime", "()I", "setElapsedTime", "(I)V", "compareTo", "other", "component1", "component2", "component3", "copy", "equals", "", "", "hashCode", "toString", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileInsightDpiUsedAppCategory implements Comparable<ProfileInsightDpiUsedAppCategory>, Serializable {
    @Nullable
    private String categoryId;
    @Nullable
    private String categoryName;
    private int elapsedTime;

    @JvmOverloads
    public ProfileInsightDpiUsedAppCategory() {
        this((String) null, (String) null, 0, 7, (u) null);
    }

    @JvmOverloads
    public ProfileInsightDpiUsedAppCategory(@Nullable String str) {
        this(str, (String) null, 0, 6, (u) null);
    }

    @JvmOverloads
    public ProfileInsightDpiUsedAppCategory(@Nullable String str, @Nullable String str2) {
        this(str, str2, 0, 4, (u) null);
    }

    @JvmOverloads
    public ProfileInsightDpiUsedAppCategory(@Nullable String str, @Nullable String str2, int i10) {
        this.categoryId = str;
        this.categoryName = str2;
        this.elapsedTime = i10;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProfileInsightDpiUsedAppCategory(String str, String str2, int i10, int i11, u uVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? 0 : i10);
    }

    public static /* synthetic */ ProfileInsightDpiUsedAppCategory copy$default(ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory, String str, String str2, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = profileInsightDpiUsedAppCategory.categoryId;
        }
        if ((i11 & 2) != 0) {
            str2 = profileInsightDpiUsedAppCategory.categoryName;
        }
        if ((i11 & 4) != 0) {
            i10 = profileInsightDpiUsedAppCategory.elapsedTime;
        }
        return profileInsightDpiUsedAppCategory.copy(str, str2, i10);
    }

    public int compareTo(@NotNull ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory) {
        f0.p(profileInsightDpiUsedAppCategory, "other");
        return profileInsightDpiUsedAppCategory.elapsedTime - this.elapsedTime;
    }

    @Nullable
    public final String component1() {
        return this.categoryId;
    }

    @Nullable
    public final String component2() {
        return this.categoryName;
    }

    public final int component3() {
        return this.elapsedTime;
    }

    @NotNull
    public final ProfileInsightDpiUsedAppCategory copy(@Nullable String str, @Nullable String str2, int i10) {
        return new ProfileInsightDpiUsedAppCategory(str, str2, i10);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileInsightDpiUsedAppCategory)) {
            return false;
        }
        ProfileInsightDpiUsedAppCategory profileInsightDpiUsedAppCategory = (ProfileInsightDpiUsedAppCategory) obj;
        return f0.g(this.categoryId, profileInsightDpiUsedAppCategory.categoryId) && f0.g(this.categoryName, profileInsightDpiUsedAppCategory.categoryName) && this.elapsedTime == profileInsightDpiUsedAppCategory.elapsedTime;
    }

    @Nullable
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    public final String getCategoryName() {
        return this.categoryName;
    }

    public final int getElapsedTime() {
        return this.elapsedTime;
    }

    public int hashCode() {
        String str = this.categoryId;
        int i10 = 0;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.categoryName;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return ((hashCode + i10) * 31) + Integer.hashCode(this.elapsedTime);
    }

    public final void setCategoryId(@Nullable String str) {
        this.categoryId = str;
    }

    public final void setCategoryName(@Nullable String str) {
        this.categoryName = str;
    }

    public final void setElapsedTime(int i10) {
        this.elapsedTime = i10;
    }

    @NotNull
    public String toString() {
        return "ProfileInsightDpiUsedAppCategory(categoryId=" + this.categoryId + ", categoryName=" + this.categoryName + ", elapsedTime=" + this.elapsedTime + ')';
    }
}
