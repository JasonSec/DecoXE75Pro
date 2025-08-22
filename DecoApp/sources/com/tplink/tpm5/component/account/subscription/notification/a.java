package com.tplink.tpm5.component.account.subscription.notification;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.network.cloud.nbu.repo.subscription.NbuBillingIntegratedRepository;
import com.tplink.apps.network.notification.model.CloudMessageBean;
import com.tplink.libtpnetwork.cloud.basic.bean.EnumMsgSubscribeType;
import com.tplink.libtpnetwork.mesh.context.base.t;
import com.tplink.libtpnetwork.mesh.context.c;
import com.tplink.libtpnetwork.mesh.repository.s1;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.account.iac.view.IacContainerActivity;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import xd.b;

public class a extends com.tplink.tpm5.component.core.notification.a {

    /* renamed from: c  reason: collision with root package name */
    public static final a f59034c = new a();

    private a() {
    }

    /* access modifiers changed from: protected */
    public CloudMessageBean b(RemoteMessage remoteMessage) {
        String name;
        CloudMessageBean b10 = super.b(remoteMessage);
        Map<String, String> data = remoteMessage.getData();
        String m10 = m(data, "nbuMsgType");
        String m11 = m(data, "msgType");
        if (b.i(m10) || !String.valueOf(7).equals(m10)) {
            if (!b.i(m11)) {
                EnumMsgSubscribeType enumMsgSubscribeType = EnumMsgSubscribeType.RENEWAL_FAIL;
                if (enumMsgSubscribeType.getName().equals(m11)) {
                    name = enumMsgSubscribeType.getName();
                }
            }
            return b10;
        }
        name = EnumMsgSubscribeType.SUBSCRIPTION.getName();
        b10.setMessageType(name);
        return b10;
    }

    /* access modifiers changed from: protected */
    public ya.a c(CloudMessageBean cloudMessageBean) {
        EnumMsgSubscribeType enumMsgSubscribeType = EnumMsgSubscribeType.RENEWAL_FAIL;
        return enumMsgSubscribeType.getName().equals(cloudMessageBean.getMessageType()) ? new ya.a(enumMsgSubscribeType.getName(), R.string.message_center_renewal_failed_title, R.string.message_center_renewal_failed_detail) : new ya.a(EnumMsgSubscribeType.SUBSCRIPTION.getName(), R.string.advanced_notify_subscription_title, R.string.advanced_notify_subscription_content);
    }

    public List<String> f() {
        return Arrays.asList(new String[]{EnumMsgSubscribeType.SUBSCRIPTION.getName(), EnumMsgSubscribeType.RENEWAL_FAIL.getName()});
    }

    /* access modifiers changed from: protected */
    public void j(CloudMessageBean cloudMessageBean, c cVar, boolean z10) {
        super.j(cloudMessageBean, cVar, z10);
        ((NbuBillingIntegratedRepository) com.tplink.apps.network.cloud.c.a(cVar.g(), NbuBillingIntegratedRepository.class)).f().subscribe();
        ((s1) t.a(cVar, s1.class)).Y0();
    }

    public Intent k(Context context, CloudMessageBean cloudMessageBean, c cVar) {
        if (!EnumMsgSubscribeType.RENEWAL_FAIL.getName().equals(cloudMessageBean.getMessageType())) {
            return super.k(context, cloudMessageBean, cVar);
        }
        Intent intent = new Intent(context.getPackageName() + ".apps.intent.action.VIEW", Uri.parse("tplink://modular.platform/feature/account/subscription/billing"));
        intent.setPackage(context.getPackageName());
        Bundle bundle = new Bundle();
        bundle.putString(IacContainerActivity.S, "homepage");
        intent.putExtras(bundle);
        return intent;
    }
}
