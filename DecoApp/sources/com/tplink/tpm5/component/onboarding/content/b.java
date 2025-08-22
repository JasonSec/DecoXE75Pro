package com.tplink.tpm5.component.onboarding.content;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.d;
import com.tplink.tpm5.component.onboarding.pager.DefaultPagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.navigation.data.DataWrapper;
import com.tplink.tpm5.component.onboarding.template.navigation.data.PageNavigationData;
import com.tplink.tpm5.component.onboarding.template.navigation.data.PageStringData;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;
import com.tplink.tpm5.component.quicksetup.bean.OnboardingDeviceModel;
import java.lang.reflect.Type;
import td.a;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final String f75219a = "b";

    /* renamed from: b  reason: collision with root package name */
    private static final RuntimeTypeAdapterFactory<DataWrapper> f75220b;

    /* renamed from: c  reason: collision with root package name */
    private static final Gson f75221c;

    static {
        RuntimeTypeAdapterFactory<DataWrapper> g10 = RuntimeTypeAdapterFactory.e(DataWrapper.class).g(PageNavigationData.class).g(PageStringData.class);
        f75220b = g10;
        f75221c = new d().l(g10).d();
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [java.lang.Class, java.lang.Class<D>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static <T, D> T a(android.content.Intent r0, java.lang.String r1, java.lang.Class<T> r2, java.lang.Class<D> r3) {
        /*
            android.os.Bundle r0 = r0.getExtras()
            java.lang.Object r0 = c(r0, r1, r2, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.onboarding.content.b.a(android.content.Intent, java.lang.String, java.lang.Class, java.lang.Class):java.lang.Object");
    }

    @Nullable
    public static <T> T b(Bundle bundle, String str, Class<T> cls) {
        String string = bundle != null ? bundle.getString(str) : null;
        if (!TextUtils.isEmpty(string)) {
            try {
                return f75221c.n(string, cls);
            } catch (JsonSyntaxException | ClassCastException e10) {
                a.h(f75219a, e10, "", new Object[0]);
            }
        }
        return null;
    }

    @Nullable
    public static <T, D> T c(Bundle bundle, String str, Class<T> cls, Class<D> cls2) {
        String string = bundle != null ? bundle.getString(str) : null;
        if (!TextUtils.isEmpty(string)) {
            try {
                return f75221c.o(string, new rd.a(cls, new Class[]{cls2}, (Type) null));
            } catch (JsonSyntaxException | ClassCastException e10) {
                a.h(f75219a, e10, "", new Object[0]);
            }
        }
        return null;
    }

    public static <T> com.tplink.tpm5.component.onboarding.flow.b<T> d(Bundle bundle, Class<T> cls) {
        if (bundle == null) {
            return null;
        }
        return (com.tplink.tpm5.component.onboarding.flow.b) c(bundle, com.tplink.tpm5.component.onboarding.flow.b.f75223c, com.tplink.tpm5.component.onboarding.flow.b.class, cls);
    }

    public static <T> com.tplink.tpm5.component.onboarding.flow.b<T> e(Bundle bundle, Class<T> cls) {
        if (bundle == null) {
            return null;
        }
        return (com.tplink.tpm5.component.onboarding.flow.b) c(bundle, com.tplink.tpm5.component.onboarding.flow.b.f75223c, com.tplink.tpm5.component.onboarding.flow.b.class, cls);
    }

    public static com.tplink.tpm5.component.onboarding.flow.b f(Intent intent) {
        if (intent == null) {
            return null;
        }
        return (com.tplink.tpm5.component.onboarding.flow.b) a(intent, com.tplink.tpm5.component.onboarding.flow.b.f75223c, com.tplink.tpm5.component.onboarding.flow.b.class, OnboardingDeviceModel.class);
    }

    public static com.tplink.tpm5.component.onboarding.flow.b g(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (com.tplink.tpm5.component.onboarding.flow.b) c(bundle, com.tplink.tpm5.component.onboarding.flow.b.f75223c, com.tplink.tpm5.component.onboarding.flow.b.class, OnboardingDeviceModel.class);
    }

    @Nullable
    public static PagerPageViewModel h(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        return (PagerPageViewModel) b(bundle, "EXTRA_PAGE_VIEW_MODEL", PagerPageViewModel.class);
    }

    @Nullable
    public static <T extends ParcelableViewModel> PagerPageViewModel<T> i(Bundle bundle, Class<T> cls) {
        if (bundle == null) {
            return null;
        }
        return (PagerPageViewModel) c(bundle, "EXTRA_PAGE_VIEW_MODEL", DefaultPagerPageViewModel.class, cls);
    }

    public static void j(Bundle bundle, String str, Object obj) {
        bundle.putString(str, f75221c.z(obj));
    }

    public static void k(Intent intent, com.tplink.tpm5.component.onboarding.flow.b bVar) {
        intent.putExtra(com.tplink.tpm5.component.onboarding.flow.b.f75223c, f75221c.z(bVar));
    }

    public static <T> void l(Bundle bundle, com.tplink.tpm5.component.onboarding.flow.b<T> bVar) {
        bundle.putString(com.tplink.tpm5.component.onboarding.flow.b.f75223c, f75221c.z(bVar));
    }

    public static void m(Intent intent, com.tplink.tpm5.component.onboarding.flow.b<OnboardingDeviceModel> bVar) {
        intent.putExtra(com.tplink.tpm5.component.onboarding.flow.b.f75223c, f75221c.z(bVar));
    }

    public static <T> void n(Bundle bundle, com.tplink.tpm5.component.onboarding.flow.b<T> bVar) {
        bundle.putString(com.tplink.tpm5.component.onboarding.flow.b.f75223c, f75221c.z(bVar));
    }

    public static <T extends ParcelableViewModel> void o(Bundle bundle, PagerPageViewModel<T> pagerPageViewModel) {
        bundle.putString("EXTRA_PAGE_VIEW_MODEL", f75221c.z(pagerPageViewModel));
    }
}
