package com.tplink.apps.network.cloud.nbu.repo.notification;

import com.tplink.nbu.bean.notification.NotificationDeviceBean;
import com.tplink.nbu.bean.notification.NotificationInfoResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H&J0\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\b0\u000e0\u00072\u0006\u0010\n\u001a\u00020\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J$\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H&J3\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010\u001f\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u000bH&¢\u0006\u0004\b\u001f\u0010 J\u0018\u0010!\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H&J\u0010\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u0002H&J\u0010\u0010$\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H&J\b\u0010&\u001a\u00020%H&¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/notification/j;", "", "", "deviceId", "fwVer", "hwId", "oemId", "Lio/reactivex/z;", "", "e1", "userDeviceToken", "", "Lcom/tplink/nbu/bean/notification/NotificationDeviceBean;", "deviceList", "", "m0", "token", "Lcom/tplink/nbu/bean/notification/NotificationInfoResult;", "n0", "", "notificationType", "notificationStatus", "alertMethod", "Lio/reactivex/a;", "J1", "(Ljava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;)Lio/reactivex/a;", "clientId", "clientStatus", "H1", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lio/reactivex/a;", "clientStatusList", "c0", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lio/reactivex/a;", "b2", "networkDeviceGroupId", "V1", "N", "Lkotlin/d1;", "T0", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface j {
    @NotNull
    a H1(@NotNull String str, @Nullable Integer num, @Nullable Integer num2, @NotNull String str2);

    @NotNull
    a J1(@NotNull String str, int i10, @Nullable Integer num, @Nullable Integer num2);

    boolean N(@NotNull String str);

    void T0();

    boolean V1(@NotNull String str);

    @NotNull
    a b2(@NotNull String str, @NotNull String str2);

    @NotNull
    a c0(@NotNull String str, @Nullable Integer num, @NotNull String str2, @NotNull List<Integer> list);

    @NotNull
    z<Boolean> e1(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4);

    @NotNull
    z<Map<String, Boolean>> m0(@NotNull String str, @NotNull List<? extends NotificationDeviceBean> list);

    @NotNull
    z<List<NotificationInfoResult>> n0(@NotNull String str, @NotNull String str2);
}
