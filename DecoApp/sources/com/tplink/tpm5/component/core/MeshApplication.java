package com.tplink.tpm5.component.core;

import android.content.Context;
import android.os.Process;
import com.tplink.apps.network.tdp.TDPNetworkService;
import com.tplink.tpm5.base.lifecycle.e;
import com.tplink.tpm5.base.lifecycle.h;
import com.tplink.tpm5.util.extensions.ExtensionsKt;
import dagger.hilt.android.HiltAndroidApp;
import td.a;

@HiltAndroidApp
public class MeshApplication extends d {
    /* access modifiers changed from: protected */
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        ExtensionsKt.S();
    }

    public void onCreate() {
        super.onCreate();
        a.f("MeshApplication:PID=" + Process.myPid());
    }

    public void onTerminate() {
        e.E(this);
        h.b(this);
        TDPNetworkService.f44820a.P();
        super.onTerminate();
    }
}
