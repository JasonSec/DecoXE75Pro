package com.tplink.tpm5.base;

import com.google.firebase.messaging.FirebaseMessaging;
import io.reactivex.k0;
import io.reactivex.m0;

public final /* synthetic */ class c implements m0 {
    public final void a(k0 k0Var) {
        FirebaseMessaging.getInstance().getToken().addOnCompleteListener(new a(k0Var)).addOnCanceledListener(new b());
    }
}
