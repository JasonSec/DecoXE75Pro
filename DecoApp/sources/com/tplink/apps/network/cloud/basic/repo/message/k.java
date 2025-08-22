package com.tplink.apps.network.cloud.basic.repo.message;

import androidx.lifecycle.f0;
import com.tplink.apps.network.cloud.basic.model.message.UnsubscribeMsgBean;
import com.tplink.cloud.bean.push.AccountSubscribeMsgBean;
import com.tplink.cloud.bean.push.SubscribeMsgBean;
import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import com.tplink.cloud.bean.push.result.NotificationMsgListResult;
import io.reactivex.a;
import io.reactivex.z;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&JB\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004H&JL\u0010\u000f\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H&J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H&J\u0016\u0010\u0018\u001a\u00020\f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H&J\b\u0010\u0019\u001a\u00020\fH&J\u0014\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u001aH&J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\u001cH&J\u001a\u0010 \u001a\u00020\f2\u0010\u0010\u001f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0015H&¨\u0006!À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/basic/repo/message/k;", "", "Lcom/tplink/apps/network/cloud/basic/model/message/UnsubscribeMsgBean;", "F", "", "mobileType", "", "versionCode", "appPackageName", "deviceToken", "appType", "locale", "Lio/reactivex/a;", "E1", "terminalUUID", "D", "Lcom/tplink/cloud/bean/push/params/NotificationMsgParam;", "param", "Lio/reactivex/z;", "Lcom/tplink/cloud/bean/push/result/NotificationMsgListResult;", "I0", "", "Lcom/tplink/cloud/bean/push/AccountSubscribeMsgBean;", "subscribeMsgList", "X", "C1", "Landroidx/lifecycle/f0;", "P0", "Lcom/tplink/cloud/bean/push/SubscribeMsgBean;", "subscribeInfo", "z1", "msgTypes", "S1", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface k {
    @NotNull
    a C1();

    @NotNull
    a D(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6);

    @NotNull
    a E1(@Nullable String str, int i10, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5);

    @NotNull
    UnsubscribeMsgBean F();

    @NotNull
    z<NotificationMsgListResult> I0(@Nullable NotificationMsgParam notificationMsgParam);

    @NotNull
    f0<List<AccountSubscribeMsgBean>> P0();

    @NotNull
    a S1(@Nullable List<String> list);

    @NotNull
    a X(@NotNull List<? extends AccountSubscribeMsgBean> list);

    @NotNull
    a z1(@NotNull SubscribeMsgBean subscribeMsgBean);
}
