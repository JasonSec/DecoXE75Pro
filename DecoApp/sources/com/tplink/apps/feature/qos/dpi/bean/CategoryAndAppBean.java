package com.tplink.apps.feature.qos.dpi.bean;

import android.content.Context;
import com.tplink.apps.data.qos.dpi.model.SceneAppMetadata;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0016¢\u0006\u0004\b!\u0010\"B\u001d\b\u0016\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010#B\u0011\b\u0016\u0012\u0006\u0010$\u001a\u00020\u0000¢\u0006\u0004\b!\u0010%J\u0011\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\nR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R(\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u00168\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001d¨\u0006&"}, d2 = {"Lcom/tplink/apps/feature/qos/dpi/bean/CategoryAndAppBean;", "", "Ljava/io/Serializable;", "other", "", "compareTo", "", "name", "Lkotlin/d1;", "setCategoryName", "Landroid/content/Context;", "context", "getCategoryName", "customCategoryName", "Ljava/lang/String;", "categoryNameRes", "Ljava/lang/Integer;", "categoryId", "getCategoryId", "()Ljava/lang/String;", "setCategoryId", "(Ljava/lang/String;)V", "", "Lcom/tplink/apps/data/qos/dpi/model/SceneAppMetadata;", "appList", "Ljava/util/List;", "getAppList", "()Ljava/util/List;", "setAppList", "(Ljava/util/List;)V", "appIdList", "getAppIdList", "setAppIdList", "<init>", "()V", "(Ljava/lang/String;Ljava/lang/Integer;)V", "bean", "(Lcom/tplink/apps/feature/qos/dpi/bean/CategoryAndAppBean;)V", "dpi_release"}, k = 1, mv = {1, 7, 1})
public final class CategoryAndAppBean implements Comparable<CategoryAndAppBean>, Serializable {
    @NotNull
    private List<String> appIdList = new ArrayList();
    @NotNull
    private List<SceneAppMetadata> appList = new ArrayList();
    @Nullable
    private String categoryId;
    @Nullable
    private Integer categoryNameRes;
    @Nullable
    private String customCategoryName;

    public CategoryAndAppBean() {
    }

    public CategoryAndAppBean(@NotNull CategoryAndAppBean categoryAndAppBean) {
        f0.p(categoryAndAppBean, "bean");
        this.categoryId = categoryAndAppBean.categoryId;
        this.categoryNameRes = categoryAndAppBean.categoryNameRes;
        List<SceneAppMetadata> list = this.appList;
        f0.n(list, "null cannot be cast to non-null type java.util.ArrayList<com.tplink.apps.data.qos.dpi.model.SceneAppMetadata>");
        ((ArrayList) list).addAll(categoryAndAppBean.appList);
        List<String> list2 = this.appIdList;
        f0.n(list2, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        ((ArrayList) list2).addAll(categoryAndAppBean.appIdList);
    }

    public CategoryAndAppBean(@Nullable String str, @Nullable Integer num) {
        this.categoryId = str;
        this.categoryNameRes = num;
    }

    public int compareTo(@NotNull CategoryAndAppBean categoryAndAppBean) {
        f0.p(categoryAndAppBean, "other");
        return f0.t(a.e(this.categoryId), a.e(categoryAndAppBean.categoryId));
    }

    @NotNull
    public final List<String> getAppIdList() {
        return this.appIdList;
    }

    @NotNull
    public final List<SceneAppMetadata> getAppList() {
        return this.appList;
    }

    @Nullable
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    public final String getCategoryName(@NotNull Context context) {
        f0.p(context, "context");
        String str = this.customCategoryName;
        if (str != null) {
            return str;
        }
        Integer num = this.categoryNameRes;
        if (num != null) {
            return context.getString(num.intValue());
        }
        return null;
    }

    public final void setAppIdList(@NotNull List<String> list) {
        f0.p(list, "<set-?>");
        this.appIdList = list;
    }

    public final void setAppList(@NotNull List<SceneAppMetadata> list) {
        f0.p(list, "<set-?>");
        this.appList = list;
    }

    public final void setCategoryId(@Nullable String str) {
        this.categoryId = str;
    }

    public final void setCategoryName(@NotNull String str) {
        f0.p(str, "name");
        this.customCategoryName = str;
    }
}
