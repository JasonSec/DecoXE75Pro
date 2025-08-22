package androidx.browser.trusted.sharing;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ShareTarget {
    @SuppressLint({"IntentName"})

    /* renamed from: e  reason: collision with root package name */
    public static final String f2741e = "androidx.browser.trusted.sharing.KEY_ACTION";

    /* renamed from: f  reason: collision with root package name */
    public static final String f2742f = "androidx.browser.trusted.sharing.KEY_METHOD";

    /* renamed from: g  reason: collision with root package name */
    public static final String f2743g = "androidx.browser.trusted.sharing.KEY_ENCTYPE";

    /* renamed from: h  reason: collision with root package name */
    public static final String f2744h = "androidx.browser.trusted.sharing.KEY_PARAMS";

    /* renamed from: i  reason: collision with root package name */
    public static final String f2745i = "GET";

    /* renamed from: j  reason: collision with root package name */
    public static final String f2746j = "POST";

    /* renamed from: k  reason: collision with root package name */
    public static final String f2747k = "application/x-www-form-urlencoded";

    /* renamed from: l  reason: collision with root package name */
    public static final String f2748l = "multipart/form-data";
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    public final String f2749a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    public final String f2750b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public final String f2751c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final b f2752d;

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface EncodingType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface RequestMethod {
    }

    public static final class a {

        /* renamed from: c  reason: collision with root package name */
        public static final String f2753c = "androidx.browser.trusted.sharing.KEY_FILE_NAME";

        /* renamed from: d  reason: collision with root package name */
        public static final String f2754d = "androidx.browser.trusted.sharing.KEY_ACCEPTED_TYPES";
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        public final String f2755a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        public final List<String> f2756b;

        public a(@NonNull String str, @NonNull List<String> list) {
            this.f2755a = str;
            this.f2756b = Collections.unmodifiableList(list);
        }

        @Nullable
        static a a(@Nullable Bundle bundle) {
            if (bundle == null) {
                return null;
            }
            String string = bundle.getString(f2753c);
            ArrayList<String> stringArrayList = bundle.getStringArrayList(f2754d);
            if (string == null || stringArrayList == null) {
                return null;
            }
            return new a(string, stringArrayList);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString(f2753c, this.f2755a);
            bundle.putStringArrayList(f2754d, new ArrayList(this.f2756b));
            return bundle;
        }
    }

    public static class b {

        /* renamed from: d  reason: collision with root package name */
        public static final String f2757d = "androidx.browser.trusted.sharing.KEY_TITLE";

        /* renamed from: e  reason: collision with root package name */
        public static final String f2758e = "androidx.browser.trusted.sharing.KEY_TEXT";

        /* renamed from: f  reason: collision with root package name */
        public static final String f2759f = "androidx.browser.trusted.sharing.KEY_FILES";
        @Nullable

        /* renamed from: a  reason: collision with root package name */
        public final String f2760a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        public final String f2761b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        public final List<a> f2762c;

        public b(@Nullable String str, @Nullable String str2, @Nullable List<a> list) {
            this.f2760a = str;
            this.f2761b = str2;
            this.f2762c = list;
        }

        @Nullable
        static b a(@Nullable Bundle bundle) {
            ArrayList arrayList = null;
            if (bundle == null) {
                return null;
            }
            ArrayList<Bundle> parcelableArrayList = bundle.getParcelableArrayList(f2759f);
            if (parcelableArrayList != null) {
                arrayList = new ArrayList();
                for (Bundle a10 : parcelableArrayList) {
                    arrayList.add(a.a(a10));
                }
            }
            return new b(bundle.getString("androidx.browser.trusted.sharing.KEY_TITLE"), bundle.getString("androidx.browser.trusted.sharing.KEY_TEXT"), arrayList);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putString("androidx.browser.trusted.sharing.KEY_TITLE", this.f2760a);
            bundle.putString("androidx.browser.trusted.sharing.KEY_TEXT", this.f2761b);
            if (this.f2762c != null) {
                ArrayList arrayList = new ArrayList();
                for (a b10 : this.f2762c) {
                    arrayList.add(b10.b());
                }
                bundle.putParcelableArrayList(f2759f, arrayList);
            }
            return bundle;
        }
    }

    public ShareTarget(@NonNull String str, @Nullable String str2, @Nullable String str3, @NonNull b bVar) {
        this.f2749a = str;
        this.f2750b = str2;
        this.f2751c = str3;
        this.f2752d = bVar;
    }

    @Nullable
    public static ShareTarget a(@NonNull Bundle bundle) {
        String string = bundle.getString(f2741e);
        String string2 = bundle.getString(f2742f);
        String string3 = bundle.getString(f2743g);
        b a10 = b.a(bundle.getBundle(f2744h));
        if (string == null || a10 == null) {
            return null;
        }
        return new ShareTarget(string, string2, string3, a10);
    }

    @NonNull
    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putString(f2741e, this.f2749a);
        bundle.putString(f2742f, this.f2750b);
        bundle.putString(f2743g, this.f2751c);
        bundle.putBundle(f2744h, this.f2752d.b());
        return bundle;
    }
}
