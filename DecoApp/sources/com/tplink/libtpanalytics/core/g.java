package com.tplink.libtpanalytics.core;

import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.libtpanalytics.core.define.TAException;
import com.tplink.libtpanalytics.utils.encrypt.d;
import com.tplink.libtpanalytics.utils.f;
import com.tplink.libtpanalytics.utils.i;
import com.tplink.libtpanalytics.utils.j;
import com.tplink.libtpanalytics.utils.k;
import com.tplink.libtpanalytics.utils.l;
import java.util.UUID;
import qc.c;
import qc.d;
import qc.e;

public class g extends ContentProvider {

    /* renamed from: a  reason: collision with root package name */
    private Context f55194a;

    /* renamed from: b  reason: collision with root package name */
    private String f55195b;

    /* renamed from: c  reason: collision with root package name */
    private String f55196c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f55197d = true;

    private d a() {
        d dVar = new d();
        dVar.k(j.a());
        dVar.l(j.e());
        return dVar;
    }

    private c b() {
        c cVar = new c();
        cVar.p(this.f55195b);
        cVar.B(this.f55196c);
        cVar.t(this.f55197d ? f.f55170b : f.f55171c);
        cVar.s(i.c(this.f55194a));
        cVar.r(this.f55194a.getPackageName());
        cVar.w(j.c());
        cVar.A(j.b());
        cVar.z(j.f());
        cVar.v(true);
        cVar.x(a());
        e(cVar);
        return cVar;
    }

    private e c() {
        e eVar = new e();
        eVar.h((Application) getContext());
        eVar.i(new d.b().j(com.tplink.libtpanalytics.utils.encrypt.e.a(this.f55194a, f.f55169a)).k(com.tplink.libtpanalytics.utils.encrypt.e.b(this.f55194a, f.f55169a)).a());
        eVar.g(new com.tplink.libtpanalytics.utils.encrypt.g());
        eVar.j(b());
        return eVar;
    }

    private void d() {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = this.f55194a.getPackageManager().getApplicationInfo(this.f55194a.getPackageName(), 128);
        } catch (PackageManager.NameNotFoundException e10) {
            e10.printStackTrace();
            applicationInfo = null;
        }
        if (applicationInfo != null) {
            this.f55197d = applicationInfo.metaData.getBoolean("IS_BETA");
            this.f55196c = applicationInfo.metaData.getString("SECRET");
            this.f55195b = applicationInfo.metaData.getString("ACCESS_KEY");
            if (TextUtils.isEmpty(this.f55196c)) {
                throw new TAException("please configure secret in build.gradle");
            } else if (!TextUtils.isEmpty(this.f55195b)) {
                k.c("IS_BETA:" + this.f55197d + "\nSECRET:" + this.f55196c + "\nACCESS_KEY:" + this.f55195b);
            } else {
                throw new TAException("please configure accessKey in build.gradle");
            }
        }
    }

    private void e(c cVar) {
        String A = l.y(this.f55194a).A();
        if (TextUtils.isEmpty(A)) {
            A = f.e(this.f55194a);
            if (!TextUtils.isEmpty(A)) {
                l.y(this.f55194a).H(A);
            }
        }
        if (TextUtils.isEmpty(A)) {
            A = UUID.randomUUID().toString();
            if (!TextUtils.isEmpty(A)) {
                l.y(this.f55194a).H(A);
            }
        }
        cVar.C(A);
    }

    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Nullable
    public String getType(@NonNull Uri uri) {
        return null;
    }

    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    public boolean onCreate() {
        return false;
    }

    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        return null;
    }

    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}
