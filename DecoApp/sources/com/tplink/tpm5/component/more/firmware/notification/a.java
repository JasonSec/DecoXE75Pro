package com.tplink.tpm5.component.more.firmware.notification;

import android.content.Context;
import android.content.Intent;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.component.more.firmware.repository.m;
import com.tplink.tpm5.component.more.firmware.view.FirmwareActivity;
import java.util.Collections;
import java.util.List;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f62880c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return b.f62884f.c(cloudMessageBean);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.AUTO_UPGRADE.getName());
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        super.j(cloudMessageBean, cVar, z10);
        if (cVar.v8()) {
            ((m) t.a(cVar, m.class)).s().subscribe();
        }
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        Intent intent = new Intent();
        intent.setFlags(268435456);
        intent.setClass(context, FirmwareActivity.class);
        return intent;
    }
}
