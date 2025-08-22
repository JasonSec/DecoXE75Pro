package com.amazon.identity.auth.device.workflow;

import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.endpoint.y;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private final y f18011a;

    public e(y yVar) {
        this.f18011a = yVar;
    }

    public d a(com.amazon.identity.auth.device.interactive.e<?, ?, ?, ?> eVar, String str, g gVar, int i10) throws AuthError {
        return new d(eVar, str, gVar, i10, this.f18011a);
    }
}
