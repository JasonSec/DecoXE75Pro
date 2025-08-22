package com.tplink.apps.network.cloud.nbu.repo.abtest;

import androidx.lifecycle.LiveData;
import com.tplink.nbu.bean.abtest.AbTestInfoResult;
import io.reactivex.z;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J \u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H&J\n\u0010\t\u001a\u0004\u0018\u00010\u0006H&J\n\u0010\n\u001a\u0004\u0018\u00010\u0002H&J\b\u0010\f\u001a\u00020\u000bH&J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0005H&J\b\u0010\u000f\u001a\u00020\u000bH&J\u000e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\u0005H&J\u0010\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0011H&¨\u0006\u0013À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/abtest/m;", "", "", "deviceId", "testId", "Lio/reactivex/z;", "Lcom/tplink/nbu/bean/abtest/AbTestInfoResult;", "F0", "R", "l1", "p", "Lkotlin/d1;", "p1", "", "b", "Z0", "g1", "Landroidx/lifecycle/LiveData;", "g2", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface m {
    @NotNull
    z<AbTestInfoResult> F0(@NotNull String str, @NotNull String str2);

    @NotNull
    z<AbTestInfoResult> R(@NotNull String str, @NotNull String str2);

    void Z0();

    @NotNull
    z<Boolean> b();

    @NotNull
    z<Boolean> g1();

    @NotNull
    LiveData<AbTestInfoResult> g2();

    @Nullable
    AbTestInfoResult l1();

    @Nullable
    String p();

    void p1();
}
