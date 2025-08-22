package com.tplink.tpble;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

public class BLEStateReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    private b0 f58119a;

    public static IntentFilter a() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        return intentFilter;
    }

    public void b(b0 b0Var) {
        this.f58119a = b0Var;
    }

    public void onReceive(Context context, Intent intent) {
        b0 b0Var;
        if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(intent.getAction())) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
            if (intExtra == 10) {
                b0 b0Var2 = this.f58119a;
                if (b0Var2 != null) {
                    b0Var2.b();
                }
            } else if (intExtra == 12 && (b0Var = this.f58119a) != null) {
                b0Var.a();
            }
        }
    }
}
