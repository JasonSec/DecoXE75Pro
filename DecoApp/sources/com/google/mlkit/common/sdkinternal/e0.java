package com.google.mlkit.common.sdkinternal;

import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;

public final /* synthetic */ class e0 implements OnFailureListener {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ e0 f26370a = new e0();

    private /* synthetic */ e0() {
    }

    public final void onFailure(Exception exc) {
        Log.e("OptionalModuleUtils", "Failed to check feature availability", exc);
    }
}
