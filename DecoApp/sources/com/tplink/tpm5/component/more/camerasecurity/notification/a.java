package com.tplink.tpm5.component.more.camerasecurity.notification;

import android.content.Context;
import android.content.Intent;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.camerasecurity.repository.g;
import com.tplink.tpm5.component.more.camerasecurity.view.CameraSecurityActivity;
import java.util.Collections;
import java.util.List;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f61491c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        return new ya.a(EnumMsgSubscribeType.CAMERA_SECURITY.getName(), R.string.camera_security_title, R.string.camera_security_blocked_tip);
    }

    public List<String> f() {
        return Collections.singletonList(EnumMsgSubscribeType.CAMERA_SECURITY.getName());
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        super.j(cloudMessageBean, cVar, z10);
        if (EnumMsgSubscribeType.fromString(cloudMessageBean.getMessageType()) == EnumMsgSubscribeType.CAMERA_SECURITY && cVar.N1()) {
            ((g) t.a(cVar, g.class)).s().subscribe();
        }
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        Intent intent = new Intent();
        intent.setClass(context, CameraSecurityActivity.class);
        return intent;
    }
}
