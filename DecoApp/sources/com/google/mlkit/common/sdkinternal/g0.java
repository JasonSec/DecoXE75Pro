package com.google.mlkit.common.sdkinternal;

import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;

public final /* synthetic */ class g0 implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ g0 f26372a = new g0();

    private /* synthetic */ g0() {
    }

    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to request modules install request", exc);
    }
}
