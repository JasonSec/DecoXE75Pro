package com.amazon.identity.auth.device.authorization;

import a2.b;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import com.amazon.identity.auth.device.a;
import com.amazon.identity.auth.device.api.authorization.AuthorizeRequest;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.utils.LWAConstants;
import java.net.MalformedURLException;

public class d extends a {

    /* renamed from: d  reason: collision with root package name */
    private final String f17495d;

    /* renamed from: e  reason: collision with root package name */
    private final String[] f17496e;

    /* renamed from: f  reason: collision with root package name */
    private final Bundle f17497f;

    /* renamed from: g  reason: collision with root package name */
    private final AppInfo f17498g;

    /* renamed from: h  reason: collision with root package name */
    private final b f17499h;

    public d(AuthorizeRequest authorizeRequest, String str, String[] strArr, Bundle bundle, AppInfo appInfo, b bVar) {
        super(authorizeRequest);
        this.f17495d = str;
        this.f17496e = strArr;
        this.f17497f = bundle;
        this.f17498g = appInfo;
        this.f17499h = bVar;
        if (authorizeRequest != null) {
            bundle.putString(LWAConstants.f17943b, authorizeRequest.h());
        }
    }

    public String f(Context context) throws AuthError {
        try {
            return c.m(context, context.getPackageName(), this.f17495d, this.f17496e, this.f17351b, true, false, this.f17497f, this.f17498g);
        } catch (MalformedURLException e10) {
            throw new AuthError("MalformedURLException", e10, AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
        }
    }

    public boolean g(Uri uri, Context context) {
        f.b(context, uri, this.f17496e, this.f17350a != null, this.f17499h);
        return true;
    }
}
