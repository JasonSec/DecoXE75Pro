package com.tplink.tpm5.component.more.firmware.notification;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.core.notification.a;
import com.tplink.tpm5.component.more.firmware.repository.m;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import java.util.Arrays;
import java.util.List;

public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private static final int f62881c = 1;

    /* renamed from: d  reason: collision with root package name */
    private static final int f62882d = 2;

    /* renamed from: e  reason: collision with root package name */
    private static final int f62883e = 3;

    /* renamed from: f  reason: collision with root package name */
    public static final b f62884f = new b();

    private b() {
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(RemoteMessage remoteMessage) {
        CloudMessageBean b10 = super.b(remoteMessage);
        if (EnumMsgSubscribeType.NEW_FIRMWARE.toString().equals(b10.getMessageType())) {
            b10.setMessageType(EnumMsgSubscribeType.DECO_NEW_FIRMWARE.toString());
        }
        return b10;
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.DECO_NEW_FIRMWARE.getName(), R.string.m6_advanced_notify_new_firmware_title, R.string.m6_advanced_notify_new_firmware_content);
    }

    /* access modifiers changed from: protected */
    public int e(CloudMessageBean cloudMessageBean) {
        EnumMsgSubscribeType fromString = EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType());
        if (EnumMsgSubscribeType.DECO_NEW_FIRMWARE == fromString) {
            return 1;
        }
        if (EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD == fromString) {
            return 2;
        }
        if (EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD_FAILED == fromString) {
            return 3;
        }
        return super.e(cloudMessageBean);
    }

    public List<String> f() {
        return Arrays.asList(new String[]{EnumMsgSubscribeType.DECO_NEW_FIRMWARE.getName(), EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD.getName(), EnumMsgSubscribeType.NEW_FIRMWARE_DOWNLOAD_FAILED.getName()});
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        super.j(cloudMessageBean, cVar, z10);
        if (EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType()) == EnumMsgSubscribeType.DECO_NEW_FIRMWARE) {
            ((m) t.a(cVar, m.class)).q().subscribe();
        }
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setClass(context, FirmwareActivity.class);
        return intent;
    }
}
