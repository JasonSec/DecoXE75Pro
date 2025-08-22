package com.tplink.apps.network.cloud.nbu.repo.homecare;

import ae.g;
import android.content.Context;
import com.tplink.nbu.bean.homecare.AppInfoBean;
import com.tplink.nbu.bean.homecare.MessageConfigBean;
import io.reactivex.z;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H&J\u000e\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\u001c\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\t2\u0006\u0010\b\u001a\u00020\u0007H&J*\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\t2\u0006\u0010\b\u001a\u00020\u0007H&J\"\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00100\u000f0\t2\u0006\u0010\b\u001a\u00020\u0007H&J\"\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00140\u000f0\t2\u0006\u0010\u0013\u001a\u00020\u0012H&¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/tplink/apps/network/cloud/nbu/repo/homecare/a;", "", "Lae/g;", "h", "", "Lcom/tplink/nbu/bean/homecare/MessageConfigBean;", "G0", "", "deviceId", "Lio/reactivex/z;", "x1", "messageConfigs", "f0", "", "m", "", "", "M1", "Landroid/content/Context;", "context", "Lcom/tplink/nbu/bean/homecare/AppInfoBean;", "I1", "cloud_release"}, k = 1, mv = {1, 7, 1})
public interface a {
    @NotNull
    List<MessageConfigBean> G0();

    @NotNull
    z<Map<Integer, AppInfoBean>> I1(@NotNull Context context);

    @NotNull
    z<Map<String, Integer>> M1(@NotNull String str);

    @NotNull
    z<List<MessageConfigBean>> f0(@NotNull String str, @NotNull List<? extends MessageConfigBean> list);

    @NotNull
    g h();

    @NotNull
    z<Boolean> m(@NotNull String str);

    @NotNull
    z<List<MessageConfigBean>> x1(@NotNull String str);
}
