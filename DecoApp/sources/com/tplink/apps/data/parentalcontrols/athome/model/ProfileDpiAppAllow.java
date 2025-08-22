package com.tplink.apps.data.parentalcontrols.athome.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0016\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Lcom/tplink/apps/data/parentalcontrols/athome/model/ProfileDpiAppAllow;", "Ljava/io/Serializable;", "categoryList", "", "", "appList", "(Ljava/util/List;Ljava/util/List;)V", "getAppList", "()Ljava/util/List;", "setAppList", "(Ljava/util/List;)V", "getCategoryList", "setCategoryList", "homeshield_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class ProfileDpiAppAllow implements Serializable {
    @Nullable
    private List<String> appList;
    @Nullable
    private List<String> categoryList;

    @JvmOverloads
    public ProfileDpiAppAllow() {
        this((List) null, (List) null, 3, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppAllow(@Nullable List<String> list) {
        this(list, (List) null, 2, (u) null);
    }

    @JvmOverloads
    public ProfileDpiAppAllow(@Nullable List<String> list, @Nullable List<String> list2) {
        this.categoryList = list;
        this.appList = list2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ProfileDpiAppAllow(List list, List list2, int i10, u uVar) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : list2);
    }

    @Nullable
    public final List<String> getAppList() {
        return this.appList;
    }

    @Nullable
    public final List<String> getCategoryList() {
        return this.categoryList;
    }

    public final void setAppList(@Nullable List<String> list) {
        this.appList = list;
    }

    public final void setCategoryList(@Nullable List<String> list) {
        this.categoryList = list;
    }
}
