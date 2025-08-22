package com.tplink.apps.design.view.flow.content;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.d;
import com.tplink.apps.design.view.flow.c;
import com.tplink.apps.design.view.flow.template.navigation.data.DataWrapper;
import com.tplink.apps.design.view.flow.template.navigation.data.PageNavigationData;
import com.tplink.apps.design.view.flow.template.navigation.data.PageStringData;
import com.tplink.apps.design.view.flow.template.page.PagerPageViewModel;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;
import java.lang.reflect.Type;
import td.a;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f29631a = "b";

    /* renamed from: b  reason: collision with root package name */
    private static final RuntimeTypeAdapterFactory<DataWrapper> f29632b;

    /* renamed from: c  reason: collision with root package name */
    private static final Gson f29633c;

    static {
        RuntimeTypeAdapterFactory<DataWrapper> g10 = RuntimeTypeAdapterFactory.e(DataWrapper.class).g(PageNavigationData.class).g(PageStringData.class);
        f29632b = g10;
        f29633c = new d().l(g10).d();
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Class, java.lang.Class<D>] */
    /* JADX WARNING: type inference failed for: r4v0, types: [java.lang.Class, java.lang.Class<S>] */
    /* JADX WARNING: Unknown variable types count: 2 */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T, D, S> T a(android.content.Intent r0, java.lang.String r1, java.lang.Class<T> r2, java.lang.Class<D> r3, java.lang.Class<S> r4) {
        /*
            android.os.Bundle r0 = r0.getExtras()
            java.lang.Object r0 = c(r0, r1, r2, r3, r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.design.view.flow.content.b.a(android.content.Intent, java.lang.String, java.lang.Class, java.lang.Class, java.lang.Class):java.lang.Object");
    }

    @Nullable
    public static <T> T b(Bundle bundle, String str, Class<T> cls) {
        String string = bundle != null ? bundle.getString(str) : null;
        if (!TextUtils.isEmpty(string)) {
            try {
                return f29633c.n(string, cls);
            } catch (JsonSyntaxException | ClassCastException e10) {
                a.h(f29631a, e10, "", new Object[0]);
            }
        }
        return null;
    }

    @Nullable
    public static <T, D, S> T c(Bundle bundle, String str, Class<T> cls, Class<D> cls2, @Nullable Class<S> cls3) {
        Class[] clsArr;
        String string = bundle != null ? bundle.getString(str) : null;
        if (!TextUtils.isEmpty(string)) {
            if (cls3 != null) {
                try {
                    clsArr = new Class[]{cls2, cls3};
                } catch (JsonSyntaxException | ClassCastException e10) {
                    a.h(f29631a, e10, "", new Object[0]);
                }
            } else {
                clsArr = new Class[]{cls2};
            }
            return f29633c.o(string, new rd.a(cls, clsArr, (Type) null));
        }
        return null;
    }

    public static <T, R extends com.tplink.apps.design.view.flow.d> c<T, R> d(Bundle bundle, Class<T> cls, Class<R> cls2) {
        if (bundle == null) {
            return null;
        }
        return (c) c(bundle, c.f29618c, c.class, cls, cls2);
    }

    public static void e(Bundle bundle, String str, Object obj) {
        bundle.putString(str, f29633c.z(obj));
    }

    public static <T, R extends com.tplink.apps.design.view.flow.d> void f(Intent intent, c<T, R> cVar) {
        intent.putExtra(c.f29618c, f29633c.z(cVar));
    }

    public static <T, R extends com.tplink.apps.design.view.flow.d> void g(Bundle bundle, c<T, R> cVar) {
        bundle.putString(c.f29618c, f29633c.z(cVar));
    }

    public static <T extends ParcelableViewModel> void h(Bundle bundle, PagerPageViewModel<T> pagerPageViewModel) {
        bundle.putString("EXTRA_PAGE_VIEW_MODEL", f29633c.z(pagerPageViewModel));
    }
}
