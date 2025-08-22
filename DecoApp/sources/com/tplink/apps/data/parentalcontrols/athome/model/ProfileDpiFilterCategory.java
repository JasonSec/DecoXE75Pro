package com.tplink.apps.data.parentalcontrols.athome.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiFilterCategory;", "Ljava/io/Serializable;", "categoryList", "", "", "appList", "(Ljava/util/List;Ljava/util/List;)V", "getAppList", "()Ljava/util/List;", "setAppList", "(Ljava/util/List;)V", "getCategoryList", "setCategoryList", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ProfileDpiFilterCategory implements Serializable {
    @Nullable
    private List<String> appList;
    @Nullable
    private List<String> categoryList;

    @JvmOverloads
    public ProfileDpiFilterCategory() {
        this((List) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public ProfileDpiFilterCategory(@Nullable List<String> list) {
        this(list, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public ProfileDpiFilterCategory(@Nullable List<String> list, @Nullable List<String> list2) {
        this.categoryList = list;
        this.appList = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProfileDpiFilterCategory(List list, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }

    public static /* synthetic */ ProfileDpiFilterCategory copy$default(ProfileDpiFilterCategory profileDpiFilterCategory, List<String> list, List<String> list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = profileDpiFilterCategory.categoryList;
        }
        if ((i10 & 2) != 0) {
            list2 = profileDpiFilterCategory.appList;
        }
        return profileDpiFilterCategory.copy(list, list2);
    }

    @Nullable
    public final List<String> component1() {
        return this.categoryList;
    }

    @Nullable
    public final List<String> component2() {
        return this.appList;
    }

    @NotNull
    public final ProfileDpiFilterCategory copy(@Nullable List<String> list, @Nullable List<String> list2) {
        return new ProfileDpiFilterCategory(list, list2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileDpiFilterCategory)) {
            return false;
        }
        ProfileDpiFilterCategory profileDpiFilterCategory = (ProfileDpiFilterCategory) obj;
        return f0.g(this.categoryList, profileDpiFilterCategory.categoryList) && f0.g(this.appList, profileDpiFilterCategory.appList);
    }

    @Nullable
    public final List<String> getAppList() {
        return this.appList;
    }

    @Nullable
    public final List<String> getCategoryList() {
        return this.categoryList;
    }

    public int hashCode() {
        List<String> list = this.categoryList;
        int i10 = 0;
        int hashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.appList;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return hashCode + i10;
    }

    public final void setAppList(@Nullable List<String> list) {
        this.appList = list;
    }

    public final void setCategoryList(@Nullable List<String> list) {
        this.categoryList = list;
    }

    @NotNull
    public String toString() {
        return "ProfileDpiFilterCategory(categoryList=" + this.categoryList + ", appList=" + this.appList + ')';
    }
}
