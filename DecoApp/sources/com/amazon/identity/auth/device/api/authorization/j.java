package com.amazon.identity.auth.device.api.authorization;

import android.content.Context;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.dataobject.AuthorizationToken;
import com.amazon.identity.auth.device.dataobject.CodePair;
import com.amazon.identity.auth.device.dataobject.RequestedScope;
import com.amazon.identity.auth.device.endpoint.y;
import com.amazon.identity.auth.map.device.utils.a;
import java.io.IOException;
import java.util.concurrent.ScheduledExecutorService;

public class j implements Runnable {

    /* renamed from: h  reason: collision with root package name */
    private static final String f17409h = "com.amazon.identity.auth.device.api.authorization.j";

    /* renamed from: a  reason: collision with root package name */
    private y f17410a;

    /* renamed from: b  reason: collision with root package name */
    private g f17411b;

    /* renamed from: c  reason: collision with root package name */
    private CodePair f17412c;

    /* renamed from: d  reason: collision with root package name */
    private ScheduledExecutorService f17413d;

    /* renamed from: e  reason: collision with root package name */
    private Context f17414e;

    /* renamed from: f  reason: collision with root package name */
    private AppInfo f17415f;

    /* renamed from: g  reason: collision with root package name */
    private String f17416g;

    public j(y yVar, g gVar, CodePair codePair, ScheduledExecutorService scheduledExecutorService, Context context, AppInfo appInfo, String str) {
        this.f17410a = yVar;
        this.f17411b = gVar;
        this.f17412c = codePair;
        this.f17413d = scheduledExecutorService;
        this.f17414e = context;
        this.f17415f = appInfo;
        this.f17416g = str;
    }

    public void run() {
        AuthorizationToken[] authorizationTokenArr;
        String str = f17409h;
        a.g(str, "Start polling for the token");
        if (d.s(this.f17412c.v())) {
            a.c(str, "Code Pair has already expired");
            this.f17411b.a(new AuthError("Code Pair has already expired", AuthError.ERROR_TYPE.ERROR_BAD_PARAM));
            this.f17413d.shutdownNow();
            return;
        }
        try {
            authorizationTokenArr = this.f17410a.h(this.f17412c.G(), this.f17412c.u(), this.f17414e, this.f17415f);
        } catch (AuthError unused) {
            String str2 = f17409h;
            a.g(str2, "Code Pair has not been authorized, wait for " + this.f17412c.w() + " seconds to call the getToken API again");
            return;
        } catch (IOException e10) {
            a.d(f17409h, "Failed to communicate with server", e10);
            this.f17411b.a(new AuthError("Failed to communicate with server", AuthError.ERROR_TYPE.ERROR_IO));
            this.f17413d.shutdownNow();
            authorizationTokenArr = null;
        }
        AuthorizationToken authorizationToken = authorizationTokenArr[0];
        AuthorizationToken authorizationToken2 = authorizationTokenArr[1];
        String str3 = f17409h;
        a.g(str3, "Get the tokens from Code Pair successfully, update the database now");
        if (authorizationToken.k(this.f17414e) == -1) {
            this.f17411b.a(new AuthError("Failed to insert Access Token", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE));
            this.f17413d.shutdownNow();
            return;
        }
        a.g(str3, "Insert new access token successfully");
        if (authorizationToken2.k(this.f17414e) == -1) {
            a.g(str3, "Failed to insert Refresh token");
            if (authorizationToken.c(this.f17414e)) {
                a.g(str3, "Deleted the access token!");
            } else {
                this.f17411b.a(new AuthError("Failed to delete access token in db", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE));
            }
            this.f17411b.a(new AuthError("Failed to insert Refresh Token", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE));
            this.f17413d.shutdownNow();
            return;
        }
        a.g(str3, "Insert new refresh token successfully");
        if (new RequestedScope(this.f17416g, this.f17415f.u(), (String) null, authorizationToken.f(), authorizationToken2.f()).k(this.f17414e) == -1) {
            this.f17411b.a(new AuthError("Failed to insert Requested Scope", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE));
            this.f17413d.shutdownNow();
            return;
        }
        a.g(str3, "Insert new requestedScope successfully");
        this.f17411b.onSuccess(new i(authorizationToken.E()));
        this.f17413d.shutdown();
    }
}
