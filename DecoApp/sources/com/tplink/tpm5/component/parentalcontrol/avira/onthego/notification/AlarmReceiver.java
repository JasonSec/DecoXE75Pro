package com.tplink.tpm5.component.parentalcontrol.avira.onthego.notification;

import android.content.Context;
import android.content.Intent;
import com.google.firebase.messaging.RemoteMessage;
import com.tplink.apps.feature.parentalcontrols.onthego.view.advancedsetting.ManageAppGuideFragment;
import com.tplink.apps.network.notification.f;
import com.tplink.tpm5.R;
import com.tplink.tpm5.base.lifecycle.e;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.HashMap;
import javax.inject.Inject;
import td.a;

@AndroidEntryPoint
public class AlarmReceiver extends c {
    @Inject

    /* renamed from: d  reason: collision with root package name */
    f f75654d;

    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (intent != null) {
            a.f("receive broadcast!");
            String stringExtra = intent.getStringExtra(ManageAppGuideFragment.f37648t);
            if (stringExtra != null && stringExtra.equals(ManageAppGuideFragment.f37649u) && this.f75654d != null) {
                d dVar = d.f75659c;
                HashMap hashMap = new HashMap();
                hashMap.put("title", context.getString(R.string.kid_shield_reminder));
                hashMap.put("content", context.getString(R.string.kid_shield_advanced_feature_remind));
                hashMap.put("msgType", d.f75660d);
                dVar.i(context, new RemoteMessage.Builder("AlarmReceiver").setData(hashMap).build(), e.r(), false, this.f75654d);
            }
        }
    }
}
