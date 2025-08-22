package com.tplink.lib.networktoolsbox.ui.permission.viewModel;

import android.app.Application;
import androidx.lifecycle.f0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v0;
import com.tplink.base.entity.wireless.wirelessdata.WiFiData;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.BaseViewModel;
import com.tplink.lib.networktoolsbox.common.utils.CoroutineLaunchExtensionKt;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u00101\u001a\u00020\u0012\u0012\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004J/\u0010\r\u001a\u00020\u00022'\b\u0002\u0010\f\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0007J\u0014\u0010\u0011\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000eR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u001c\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(R\"\u0010,\u001a\u00020\"8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&\"\u0004\b.\u0010(R\"\u0010/\u001a\u0010\u0012\f\u0012\n \u0010*\u0004\u0018\u00010\u000f0\u000f0\u000e8\u0002X\u0004¢\u0006\u0006\n\u0004\b/\u00100¨\u00066"}, d2 = {"Lcom/tplink/lib/networktoolsbox/ui/permission/viewModel/PermissionViewModel;", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "Lkotlin/d1;", "checkWifiAvailable", "", "from", "showTips", "Lkotlin/Function1;", "Lcom/tplink/base/entity/wireless/wirelessdata/WiFiData;", "Lkotlin/ParameterName;", "name", "info", "successBlock", "getCurrentWifiInfo", "Landroidx/lifecycle/f0;", "", "kotlin.jvm.PlatformType", "getIsWifiAvailable", "Landroid/app/Application;", "context", "Landroid/app/Application;", "getContext", "()Landroid/app/Application;", "I", "getFrom", "()I", "setFrom", "(I)V", "showContinueWithoutPermission", "Z", "getShowContinueWithoutPermission", "()Z", "setShowContinueWithoutPermission", "(Z)V", "", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "content", "getContent", "setContent", "noWifiContent", "getNoWifiContent", "setNoWifiContent", "isWifiAvailable", "Landroidx/lifecycle/f0;", "application", "Landroidx/lifecycle/m0;", "savedStateHandle", "<init>", "(Landroid/app/Application;Landroidx/lifecycle/m0;)V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class PermissionViewModel extends BaseViewModel {
    @NotNull
    private String content = getString(c.r.tools_exam_permission_sub_title);
    @NotNull
    private final Application context;
    private int from;
    /* access modifiers changed from: private */
    @NotNull
    public final f0<Boolean> isWifiAvailable = new f0<>(Boolean.TRUE);
    @NotNull
    private String noWifiContent = getString(c.r.tools_wifi_examine_no_wifi);
    private boolean showContinueWithoutPermission = true;
    @NotNull
    private String title = getString(c.r.tools_exam_permission_title);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PermissionViewModel(@NotNull Application application, @NotNull m0 m0Var) {
        super(application, m0Var);
        kotlin.jvm.internal.f0.p(application, "application");
        kotlin.jvm.internal.f0.p(m0Var, "savedStateHandle");
        this.context = application;
        checkWifiAvailable();
    }

    public static /* synthetic */ void getCurrentWifiInfo$default(PermissionViewModel permissionViewModel, l lVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = null;
        }
        permissionViewModel.getCurrentWifiInfo(lVar);
    }

    public final void checkWifiAvailable() {
        CoroutineLaunchExtensionKt.l(v0.a(this), new PermissionViewModel$checkWifiAvailable$1(this, (kotlin.coroutines.c<? super PermissionViewModel$checkWifiAvailable$1>) null), PermissionViewModel$checkWifiAvailable$2.INSTANCE);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final Application getContext() {
        return this.context;
    }

    public final void getCurrentWifiInfo(@Nullable l<? super WiFiData, d1> lVar) {
        CoroutineLaunchExtensionKt.l(v0.a(this), new PermissionViewModel$getCurrentWifiInfo$1(this, lVar, (kotlin.coroutines.c<? super PermissionViewModel$getCurrentWifiInfo$1>) null), PermissionViewModel$getCurrentWifiInfo$2.INSTANCE);
    }

    public final int getFrom() {
        return this.from;
    }

    @NotNull
    public final f0<Boolean> getIsWifiAvailable() {
        return this.isWifiAvailable;
    }

    @NotNull
    public final String getNoWifiContent() {
        return this.noWifiContent;
    }

    public final boolean getShowContinueWithoutPermission() {
        return this.showContinueWithoutPermission;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final void setContent(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.content = str;
    }

    public final void setFrom(int i10) {
        this.from = i10;
    }

    public final void setNoWifiContent(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.noWifiContent = str;
    }

    public final void setShowContinueWithoutPermission(boolean z10) {
        this.showContinueWithoutPermission = z10;
    }

    public final void setTitle(@NotNull String str) {
        kotlin.jvm.internal.f0.p(str, "<set-?>");
        this.title = str;
    }

    public final void showTips(int i10) {
        int i11;
        if (i10 == 0) {
            this.showContinueWithoutPermission = false;
            this.title = getString(c.r.tools_interfer_permission_title);
            this.content = getString(c.r.tools_interfer_permission_sub_title);
            i11 = c.r.tools_wifi_interfer_no_wifi;
        } else if (i10 == 1) {
            this.showContinueWithoutPermission = true;
            this.title = getString(c.r.tools_exam_permission_title);
            this.content = getString(c.r.tools_exam_permission_sub_title);
            i11 = c.r.tools_wifi_examine_no_wifi;
        } else {
            return;
        }
        this.noWifiContent = getString(i11);
    }
}
