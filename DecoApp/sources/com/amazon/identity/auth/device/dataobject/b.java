package com.amazon.identity.auth.device.dataobject;

import com.amazon.identity.auth.device.dataobject.AuthorizationToken;

public final class b {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f17684a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.amazon.identity.auth.device.dataobject.AuthorizationToken$AUTHZ_TOKEN_TYPE[] r0 = com.amazon.identity.auth.device.dataobject.AuthorizationToken.AUTHZ_TOKEN_TYPE.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f17684a = r0
                com.amazon.identity.auth.device.dataobject.AuthorizationToken$AUTHZ_TOKEN_TYPE r1 = com.amazon.identity.auth.device.dataobject.AuthorizationToken.AUTHZ_TOKEN_TYPE.ACCESS     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f17684a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.amazon.identity.auth.device.dataobject.AuthorizationToken$AUTHZ_TOKEN_TYPE r1 = com.amazon.identity.auth.device.dataobject.AuthorizationToken.AUTHZ_TOKEN_TYPE.REFRESH     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amazon.identity.auth.device.dataobject.b.a.<clinit>():void");
        }
    }

    private b() {
    }

    public static AuthorizationToken a(AuthorizationToken.AUTHZ_TOKEN_TYPE authz_token_type) {
        int i10 = a.f17684a[authz_token_type.ordinal()];
        if (i10 == 1) {
            return new d2.a();
        }
        if (i10 == 2) {
            return new d2.b();
        }
        throw new IllegalArgumentException("Unknown token type for factory " + authz_token_type);
    }

    public static AuthorizationToken b(AuthorizationToken authorizationToken) {
        int i10 = a.f17684a[authorizationToken.G().ordinal()];
        if (i10 == 1) {
            return new d2.a((d2.a) authorizationToken);
        }
        if (i10 == 2) {
            return new d2.b((d2.b) authorizationToken);
        }
        throw new IllegalArgumentException("Unknown token type for copy " + authorizationToken.getType());
    }
}
