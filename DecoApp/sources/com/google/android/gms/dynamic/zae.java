package com.google.android.gms.dynamic;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
import sb.c;
import sb.d;

final class zae implements View.OnClickListener {
    private c $$clickProxy;
    final /* synthetic */ Context zaa;
    final /* synthetic */ Intent zab;

    zae(Context context, Intent intent) {
        this.zaa = context;
        this.zab = intent;
    }

    public final void onClick(View view) {
        if (this.$$clickProxy == null) {
            this.$$clickProxy = new c();
        }
        if (!this.$$clickProxy.b(d.b("com/google/android/gms/dynamic/zae", "onClick", new Object[]{view}))) {
            try {
                this.zaa.startActivity(this.zab);
            } catch (ActivityNotFoundException e10) {
                Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e10);
            }
        }
    }
}
