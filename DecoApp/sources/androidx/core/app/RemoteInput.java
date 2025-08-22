package androidx.core.app;

import android.app.RemoteInput;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public final class RemoteInput {

    /* renamed from: h  reason: collision with root package name */
    public static final String f8391h = "android.remoteinput.results";

    /* renamed from: i  reason: collision with root package name */
    public static final String f8392i = "android.remoteinput.resultsData";

    /* renamed from: j  reason: collision with root package name */
    private static final String f8393j = "android.remoteinput.dataTypeResultsData";

    /* renamed from: k  reason: collision with root package name */
    private static final String f8394k = "android.remoteinput.resultsSource";

    /* renamed from: l  reason: collision with root package name */
    public static final int f8395l = 0;

    /* renamed from: m  reason: collision with root package name */
    public static final int f8396m = 1;

    /* renamed from: n  reason: collision with root package name */
    public static final int f8397n = 0;

    /* renamed from: o  reason: collision with root package name */
    public static final int f8398o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f8399p = 2;

    /* renamed from: a  reason: collision with root package name */
    private final String f8400a;

    /* renamed from: b  reason: collision with root package name */
    private final CharSequence f8401b;

    /* renamed from: c  reason: collision with root package name */
    private final CharSequence[] f8402c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f8403d;

    /* renamed from: e  reason: collision with root package name */
    private final int f8404e;

    /* renamed from: f  reason: collision with root package name */
    private final Bundle f8405f;

    /* renamed from: g  reason: collision with root package name */
    private final Set<String> f8406g;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface EditChoicesBeforeSending {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface Source {
    }

    @RequiresApi(16)
    static class a {
        private a() {
        }

        @DoNotInline
        static ClipData a(Intent intent) {
            return intent.getClipData();
        }

        @DoNotInline
        static void b(Intent intent, ClipData clipData) {
            intent.setClipData(clipData);
        }
    }

    @RequiresApi(20)
    static class b {
        private b() {
        }

        @DoNotInline
        static void a(Object obj, Intent intent, Bundle bundle) {
            android.app.RemoteInput.addResultsToIntent((android.app.RemoteInput[]) obj, intent, bundle);
        }

        public static android.app.RemoteInput b(RemoteInput remoteInput) {
            Set<String> g10;
            RemoteInput.Builder addExtras = new RemoteInput.Builder(remoteInput.o()).setLabel(remoteInput.n()).setChoices(remoteInput.h()).setAllowFreeFormInput(remoteInput.f()).addExtras(remoteInput.m());
            if (Build.VERSION.SDK_INT >= 26 && (g10 = remoteInput.g()) != null) {
                for (String d10 : g10) {
                    c.d(addExtras, d10, true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                e.b(addExtras, remoteInput.k());
            }
            return addExtras.build();
        }

        static RemoteInput c(Object obj) {
            Set<String> b10;
            android.app.RemoteInput remoteInput = (android.app.RemoteInput) obj;
            f a10 = new f(remoteInput.getResultKey()).h(remoteInput.getLabel()).f(remoteInput.getChoices()).e(remoteInput.getAllowFreeFormInput()).a(remoteInput.getExtras());
            if (Build.VERSION.SDK_INT >= 26 && (b10 = c.b(remoteInput)) != null) {
                for (String d10 : b10) {
                    a10.d(d10, true);
                }
            }
            if (Build.VERSION.SDK_INT >= 29) {
                a10.g(e.a(remoteInput));
            }
            return a10.b();
        }

        @DoNotInline
        static Bundle d(Intent intent) {
            return android.app.RemoteInput.getResultsFromIntent(intent);
        }
    }

    @RequiresApi(26)
    static class c {
        private c() {
        }

        @DoNotInline
        static void a(RemoteInput remoteInput, Intent intent, Map<String, Uri> map) {
            android.app.RemoteInput.addDataResultToIntent(RemoteInput.c(remoteInput), intent, map);
        }

        @DoNotInline
        static Set<String> b(Object obj) {
            return ((android.app.RemoteInput) obj).getAllowedDataTypes();
        }

        @DoNotInline
        static Map<String, Uri> c(Intent intent, String str) {
            return android.app.RemoteInput.getDataResultsFromIntent(intent, str);
        }

        @DoNotInline
        static RemoteInput.Builder d(RemoteInput.Builder builder, String str, boolean z10) {
            return builder.setAllowDataType(str, z10);
        }
    }

    @RequiresApi(28)
    static class d {
        private d() {
        }

        @DoNotInline
        static int a(Intent intent) {
            return android.app.RemoteInput.getResultsSource(intent);
        }

        @DoNotInline
        static void b(Intent intent, int i10) {
            android.app.RemoteInput.setResultsSource(intent, i10);
        }
    }

    @RequiresApi(29)
    static class e {
        private e() {
        }

        @DoNotInline
        static int a(Object obj) {
            return ((android.app.RemoteInput) obj).getEditChoicesBeforeSending();
        }

        @DoNotInline
        static RemoteInput.Builder b(RemoteInput.Builder builder, int i10) {
            return builder.setEditChoicesBeforeSending(i10);
        }
    }

    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        private final String f8407a;

        /* renamed from: b  reason: collision with root package name */
        private final Set<String> f8408b = new HashSet();

        /* renamed from: c  reason: collision with root package name */
        private final Bundle f8409c = new Bundle();

        /* renamed from: d  reason: collision with root package name */
        private CharSequence f8410d;

        /* renamed from: e  reason: collision with root package name */
        private CharSequence[] f8411e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f8412f = true;

        /* renamed from: g  reason: collision with root package name */
        private int f8413g = 0;

        public f(@NonNull String str) {
            if (str != null) {
                this.f8407a = str;
                return;
            }
            throw new IllegalArgumentException("Result key can't be null");
        }

        @NonNull
        public f a(@NonNull Bundle bundle) {
            if (bundle != null) {
                this.f8409c.putAll(bundle);
            }
            return this;
        }

        @NonNull
        public RemoteInput b() {
            return new RemoteInput(this.f8407a, this.f8410d, this.f8411e, this.f8412f, this.f8413g, this.f8409c, this.f8408b);
        }

        @NonNull
        public Bundle c() {
            return this.f8409c;
        }

        @NonNull
        public f d(@NonNull String str, boolean z10) {
            if (z10) {
                this.f8408b.add(str);
            } else {
                this.f8408b.remove(str);
            }
            return this;
        }

        @NonNull
        public f e(boolean z10) {
            this.f8412f = z10;
            return this;
        }

        @NonNull
        public f f(@Nullable CharSequence[] charSequenceArr) {
            this.f8411e = charSequenceArr;
            return this;
        }

        @NonNull
        public f g(int i10) {
            this.f8413g = i10;
            return this;
        }

        @NonNull
        public f h(@Nullable CharSequence charSequence) {
            this.f8410d = charSequence;
            return this;
        }
    }

    RemoteInput(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z10, int i10, Bundle bundle, Set<String> set) {
        this.f8400a = str;
        this.f8401b = charSequence;
        this.f8402c = charSequenceArr;
        this.f8403d = z10;
        this.f8404e = i10;
        this.f8405f = bundle;
        this.f8406g = set;
        if (k() == 2 && !f()) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }

    public static void a(@NonNull RemoteInput remoteInput, @NonNull Intent intent, @NonNull Map<String, Uri> map) {
        if (Build.VERSION.SDK_INT >= 26) {
            c.a(remoteInput, intent, map);
            return;
        }
        Intent i10 = i(intent);
        if (i10 == null) {
            i10 = new Intent();
        }
        for (Map.Entry next : map.entrySet()) {
            String str = (String) next.getKey();
            Uri uri = (Uri) next.getValue();
            if (str != null) {
                Bundle bundleExtra = i10.getBundleExtra(l(str));
                if (bundleExtra == null) {
                    bundleExtra = new Bundle();
                }
                bundleExtra.putString(remoteInput.o(), uri.toString());
                i10.putExtra(l(str), bundleExtra);
            }
        }
        a.b(intent, ClipData.newIntent(f8391h, i10));
    }

    public static void b(@NonNull RemoteInput[] remoteInputArr, @NonNull Intent intent, @NonNull Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            b.a(d(remoteInputArr), intent, bundle);
            return;
        }
        Bundle p10 = p(intent);
        int q10 = q(intent);
        if (p10 != null) {
            p10.putAll(bundle);
            bundle = p10;
        }
        for (RemoteInput remoteInput : remoteInputArr) {
            Map<String, Uri> j10 = j(intent, remoteInput.o());
            b.a(d(new RemoteInput[]{remoteInput}), intent, bundle);
            if (j10 != null) {
                a(remoteInput, intent, j10);
            }
        }
        s(intent, q10);
    }

    @RequiresApi(20)
    static android.app.RemoteInput c(RemoteInput remoteInput) {
        return b.b(remoteInput);
    }

    @RequiresApi(20)
    static android.app.RemoteInput[] d(RemoteInput[] remoteInputArr) {
        if (remoteInputArr == null) {
            return null;
        }
        android.app.RemoteInput[] remoteInputArr2 = new android.app.RemoteInput[remoteInputArr.length];
        for (int i10 = 0; i10 < remoteInputArr.length; i10++) {
            remoteInputArr2[i10] = c(remoteInputArr[i10]);
        }
        return remoteInputArr2;
    }

    @RequiresApi(20)
    static RemoteInput e(android.app.RemoteInput remoteInput) {
        return b.c(remoteInput);
    }

    @RequiresApi(16)
    private static Intent i(Intent intent) {
        ClipData a10 = a.a(intent);
        if (a10 == null) {
            return null;
        }
        ClipDescription description = a10.getDescription();
        if (description.hasMimeType("text/vnd.android.intent") && description.getLabel().toString().contentEquals(f8391h)) {
            return a10.getItemAt(0).getIntent();
        }
        return null;
    }

    @Nullable
    public static Map<String, Uri> j(@NonNull Intent intent, @NonNull String str) {
        String string;
        if (Build.VERSION.SDK_INT >= 26) {
            return c.c(intent, str);
        }
        Intent i10 = i(intent);
        if (i10 == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        for (String next : i10.getExtras().keySet()) {
            if (next.startsWith(f8393j)) {
                String substring = next.substring(39);
                if (!substring.isEmpty() && (string = i10.getBundleExtra(next).getString(str)) != null && !string.isEmpty()) {
                    hashMap.put(substring, Uri.parse(string));
                }
            }
        }
        if (hashMap.isEmpty()) {
            return null;
        }
        return hashMap;
    }

    private static String l(String str) {
        return f8393j + str;
    }

    @Nullable
    public static Bundle p(@NonNull Intent intent) {
        return b.d(intent);
    }

    public static int q(@NonNull Intent intent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return d.a(intent);
        }
        Intent i10 = i(intent);
        if (i10 == null) {
            return 0;
        }
        return i10.getExtras().getInt(f8394k, 0);
    }

    public static void s(@NonNull Intent intent, int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            d.b(intent, i10);
            return;
        }
        Intent i11 = i(intent);
        if (i11 == null) {
            i11 = new Intent();
        }
        i11.putExtra(f8394k, i10);
        a.b(intent, ClipData.newIntent(f8391h, i11));
    }

    public boolean f() {
        return this.f8403d;
    }

    @Nullable
    public Set<String> g() {
        return this.f8406g;
    }

    @Nullable
    public CharSequence[] h() {
        return this.f8402c;
    }

    public int k() {
        return this.f8404e;
    }

    @NonNull
    public Bundle m() {
        return this.f8405f;
    }

    @Nullable
    public CharSequence n() {
        return this.f8401b;
    }

    @NonNull
    public String o() {
        return this.f8400a;
    }

    public boolean r() {
        return !f() && (h() == null || h().length == 0) && g() != null && !g().isEmpty();
    }
}
