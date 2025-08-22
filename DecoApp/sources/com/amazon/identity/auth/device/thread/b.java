package com.amazon.identity.auth.device.thread;

import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.map.device.utils.a;

public class b implements a2.b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f17928a = "com.amazon.identity.auth.device.thread.b";

    /* renamed from: b */
    public void a(AuthError authError) {
        a.g(f17928a, "onError");
    }

    /* renamed from: c */
    public void onSuccess(Bundle bundle) {
        a.g(f17928a, "onSuccess");
    }

    /* renamed from: d */
    public void e(Bundle bundle) {
        a.g(f17928a, "onCancel");
    }
}
