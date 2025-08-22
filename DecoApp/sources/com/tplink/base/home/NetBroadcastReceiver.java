package com.tplink.base.home;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.tplink.base.util.WifiUtil;
import com.tplink.base.util.s;

public class NetBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a  reason: collision with root package name */
    public a f45022a;

    public enum NetStatue {
        Wifi,
        Cellular,
        None
    }

    public interface a {
        void a(NetStatue netStatue);
    }

    public NetBroadcastReceiver(a aVar) {
        this.f45022a = aVar;
    }

    public static void a(Context context, NetBroadcastReceiver netBroadcastReceiver) {
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        if (context != null) {
            context.registerReceiver(netBroadcastReceiver, intentFilter);
        }
    }

    public static void b(Context context, NetBroadcastReceiver netBroadcastReceiver) {
        if (context != null) {
            context.unregisterReceiver(netBroadcastReceiver);
        }
    }

    public void onReceive(Context context, Intent intent) {
        a aVar;
        NetStatue netStatue;
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            if (WifiUtil.W(context)) {
                aVar = this.f45022a;
                netStatue = NetStatue.Wifi;
            } else if (s.b(context)) {
                aVar = this.f45022a;
                netStatue = NetStatue.Cellular;
            } else {
                aVar = this.f45022a;
                netStatue = NetStatue.None;
            }
            aVar.a(netStatue);
        }
    }
}
