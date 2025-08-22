package androidx.browser.browseractions;

import android.annotation.SuppressLint;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.ContextCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Deprecated
public class BrowserActionsIntent {

    /* renamed from: b  reason: collision with root package name */
    private static final String f2487b = "BrowserActions";

    /* renamed from: c  reason: collision with root package name */
    private static final String f2488c = "https://www.example.com";

    /* renamed from: d  reason: collision with root package name */
    public static final String f2489d = "androidx.browser.browseractions.APP_ID";

    /* renamed from: e  reason: collision with root package name */
    public static final String f2490e = "androidx.browser.browseractions.browser_action_open";

    /* renamed from: f  reason: collision with root package name */
    public static final String f2491f = "androidx.browser.browseractions.ICON_ID";

    /* renamed from: g  reason: collision with root package name */
    private static final String f2492g = "androidx.browser.browseractions.ICON_URI";

    /* renamed from: h  reason: collision with root package name */
    public static final String f2493h = "androidx.browser.browseractions.TITLE";

    /* renamed from: i  reason: collision with root package name */
    public static final String f2494i = "androidx.browser.browseractions.ACTION";

    /* renamed from: j  reason: collision with root package name */
    public static final String f2495j = "androidx.browser.browseractions.extra.TYPE";

    /* renamed from: k  reason: collision with root package name */
    public static final String f2496k = "androidx.browser.browseractions.extra.MENU_ITEMS";

    /* renamed from: l  reason: collision with root package name */
    public static final String f2497l = "androidx.browser.browseractions.extra.SELECTED_ACTION_PENDING_INTENT";
    @SuppressLint({"MinMaxConstant"})

    /* renamed from: m  reason: collision with root package name */
    public static final int f2498m = 5;

    /* renamed from: n  reason: collision with root package name */
    public static final int f2499n = 0;

    /* renamed from: o  reason: collision with root package name */
    public static final int f2500o = 1;

    /* renamed from: p  reason: collision with root package name */
    public static final int f2501p = 2;

    /* renamed from: q  reason: collision with root package name */
    public static final int f2502q = 3;

    /* renamed from: r  reason: collision with root package name */
    public static final int f2503r = 4;

    /* renamed from: s  reason: collision with root package name */
    public static final int f2504s = 5;

    /* renamed from: t  reason: collision with root package name */
    public static final int f2505t = -1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f2506u = 0;

    /* renamed from: v  reason: collision with root package name */
    public static final int f2507v = 1;

    /* renamed from: w  reason: collision with root package name */
    public static final int f2508w = 2;

    /* renamed from: x  reason: collision with root package name */
    public static final int f2509x = 3;

    /* renamed from: y  reason: collision with root package name */
    public static final int f2510y = 4;
    @Nullable

    /* renamed from: z  reason: collision with root package name */
    private static a f2511z;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Intent f2512a;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface BrowserActionsItemId {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    public @interface BrowserActionsUrlType {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    @VisibleForTesting
    interface a {
        void a();
    }

    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final Intent f2513a = new Intent(BrowserActionsIntent.f2490e);

        /* renamed from: b  reason: collision with root package name */
        private Context f2514b;

        /* renamed from: c  reason: collision with root package name */
        private Uri f2515c;

        /* renamed from: d  reason: collision with root package name */
        private int f2516d = 0;

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<Bundle> f2517e = new ArrayList<>();
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private PendingIntent f2518f = null;

        /* renamed from: g  reason: collision with root package name */
        private List<Uri> f2519g = new ArrayList();

        public b(@NonNull Context context, @NonNull Uri uri) {
            this.f2514b = context;
            this.f2515c = uri;
        }

        @NonNull
        private Bundle b(@NonNull a aVar) {
            Bundle bundle = new Bundle();
            bundle.putString(BrowserActionsIntent.f2493h, aVar.e());
            bundle.putParcelable(BrowserActionsIntent.f2494i, aVar.a());
            if (aVar.b() != 0) {
                bundle.putInt(BrowserActionsIntent.f2491f, aVar.b());
            }
            if (aVar.c() != null) {
                bundle.putParcelable(BrowserActionsIntent.f2492g, aVar.c());
            }
            return bundle;
        }

        @NonNull
        public BrowserActionsIntent a() {
            this.f2513a.setData(this.f2515c);
            this.f2513a.putExtra(BrowserActionsIntent.f2495j, this.f2516d);
            this.f2513a.putParcelableArrayListExtra(BrowserActionsIntent.f2496k, this.f2517e);
            this.f2513a.putExtra(BrowserActionsIntent.f2489d, PendingIntent.getActivity(this.f2514b, 0, new Intent(), 67108864));
            PendingIntent pendingIntent = this.f2518f;
            if (pendingIntent != null) {
                this.f2513a.putExtra(BrowserActionsIntent.f2497l, pendingIntent);
            }
            e.k(this.f2513a, this.f2519g, this.f2514b);
            return new BrowserActionsIntent(this.f2513a);
        }

        @NonNull
        public b c(@NonNull ArrayList<a> arrayList) {
            if (arrayList.size() <= 5) {
                for (int i10 = 0; i10 < arrayList.size(); i10++) {
                    if (TextUtils.isEmpty(arrayList.get(i10).e()) || arrayList.get(i10).a() == null) {
                        throw new IllegalArgumentException("Custom item should contain a non-empty title and non-null intent.");
                    }
                    this.f2517e.add(b(arrayList.get(i10)));
                    if (arrayList.get(i10).c() != null) {
                        this.f2519g.add(arrayList.get(i10).c());
                    }
                }
                return this;
            }
            throw new IllegalStateException("Exceeded maximum toolbar item count of 5");
        }

        @NonNull
        public b d(@NonNull a... aVarArr) {
            return c(new ArrayList(Arrays.asList(aVarArr)));
        }

        @NonNull
        public b e(@NonNull PendingIntent pendingIntent) {
            this.f2518f = pendingIntent;
            return this;
        }

        @NonNull
        public b f(int i10) {
            this.f2516d = i10;
            return this;
        }
    }

    BrowserActionsIntent(@NonNull Intent intent) {
        this.f2512a = intent;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static List<ResolveInfo> a(@NonNull Context context) {
        return context.getPackageManager().queryIntentActivities(new Intent(f2490e, Uri.parse(f2488c)), 131072);
    }

    @Deprecated
    @Nullable
    public static String b(@NonNull Intent intent) {
        return d(intent);
    }

    @Nullable
    public static String d(@NonNull Intent intent) {
        PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra(f2489d);
        if (pendingIntent != null) {
            return pendingIntent.getTargetPackage();
        }
        return null;
    }

    public static void e(@NonNull Context context, @NonNull Intent intent) {
        f(context, intent, a(context));
    }

    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    static void f(Context context, Intent intent, List<ResolveInfo> list) {
        if (list == null || list.size() == 0) {
            i(context, intent);
            return;
        }
        int i10 = 0;
        if (list.size() == 1) {
            intent.setPackage(list.get(0).activityInfo.packageName);
        } else {
            ResolveInfo resolveActivity = context.getPackageManager().resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(f2488c)), 65536);
            if (resolveActivity != null) {
                String str = resolveActivity.activityInfo.packageName;
                while (true) {
                    if (i10 >= list.size()) {
                        break;
                    } else if (str.equals(list.get(i10).activityInfo.packageName)) {
                        intent.setPackage(str);
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        ContextCompat.startActivity(context, intent, (Bundle) null);
    }

    public static void g(@NonNull Context context, @NonNull Uri uri) {
        e(context, new b(context, uri).a().c());
    }

    public static void h(@NonNull Context context, @NonNull Uri uri, int i10, @NonNull ArrayList<a> arrayList, @NonNull PendingIntent pendingIntent) {
        e(context, new b(context, uri).f(i10).c(arrayList).e(pendingIntent).a().c());
    }

    private static void i(Context context, Intent intent) {
        Uri data = intent.getData();
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra(f2496k);
        j(context, data, parcelableArrayListExtra != null ? k(parcelableArrayListExtra) : null);
    }

    private static void j(Context context, Uri uri, List<a> list) {
        new d(context, uri, list).e();
        a aVar = f2511z;
        if (aVar != null) {
            aVar.a();
        }
    }

    @NonNull
    public static List<a> k(@NonNull ArrayList<Bundle> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            Bundle bundle = arrayList.get(i10);
            String string = bundle.getString(f2493h);
            PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f2494i);
            int i11 = bundle.getInt(f2491f);
            Uri uri = (Uri) bundle.getParcelable(f2492g);
            if (TextUtils.isEmpty(string) || pendingIntent == null) {
                throw new IllegalArgumentException("Custom item should contain a non-empty title and non-null intent.");
            }
            arrayList2.add(i11 != 0 ? new a(string, pendingIntent, i11) : new a(string, pendingIntent, uri));
        }
        return arrayList2;
    }

    @VisibleForTesting
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    static void l(a aVar) {
        f2511z = aVar;
    }

    @NonNull
    public Intent c() {
        return this.f2512a;
    }
}
