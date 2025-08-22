package com.tplink.tpm5.component.account.iac;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.cloud.AppCloudNetworkService;
import com.tplink.apps.network.cloud.c;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpinappmessaging.utils.o;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.global.MeshNetworkManager;
import com.tplink.tpm5.R;
import java.util.Arrays;
import java.util.List;
import xd.b;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f58510c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(RemoteMessage remoteMessage) {
        String c10 = o.c(remoteMessage);
        CloudMessageBean b10 = super.b(remoteMessage);
        if (c10 != null) {
            b10.setTaskId(c10);
            b10.setMessageType(EnumMsgSubscribeType.IAC_EVENTS.getName());
        }
        return b10;
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.IN_APP_MARKETING.getName(), R.string.client_type_other, R.string.client_type_other);
    }

    public Intent d(Context context, CloudMessageBean cloudMessageBean, boolean z10) {
        return com.tplink.tpm5.component.core.notification.a.l(context, ((MeshNetworkManager) c.a(AppCloudNetworkService.o(), MeshNetworkManager.class)).T2());
    }

    public List<String> f() {
        return Arrays.asList(new String[]{EnumMsgSubscribeType.IN_APP_MARKETING.getName(), EnumMsgSubscribeType.IAC_EVENTS.getName(), EnumMsgSubscribeType.HALO_NEW_FIRMWARE.getName(), EnumMsgSubscribeType.BACKUP_ALERT.getName(), EnumMsgSubscribeType.TRIGGER_NOTIFICATION.getName()});
    }

    /* access modifiers changed from: protected */
    public void g(CloudMessageBean cloudMessageBean) {
        super.g(cloudMessageBean);
        String taskId = cloudMessageBean.getTaskId();
        if (!b.i(taskId)) {
            g.z(taskId);
        }
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, com.tplink.libtpnetwork.mesh.context.c cVar, boolean z10) {
    }
}
