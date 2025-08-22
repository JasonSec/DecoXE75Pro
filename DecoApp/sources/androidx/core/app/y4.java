package androidx.core.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Html;
import android.text.Spanned;
import android.util.Log;
import android.view.ActionProvider;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ShareActionProvider;
import androidx.annotation.DoNotInline;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.core.content.h;
import androidx.core.util.r;
import java.util.ArrayList;

public final class y4 {

    /* renamed from: a  reason: collision with root package name */
    public static final String f8605a = "androidx.core.app.EXTRA_CALLING_PACKAGE";

    /* renamed from: b  reason: collision with root package name */
    public static final String f8606b = "android.support.v4.app.EXTRA_CALLING_PACKAGE";

    /* renamed from: c  reason: collision with root package name */
    public static final String f8607c = "androidx.core.app.EXTRA_CALLING_ACTIVITY";

    /* renamed from: d  reason: collision with root package name */
    public static final String f8608d = "android.support.v4.app.EXTRA_CALLING_ACTIVITY";

    /* renamed from: e  reason: collision with root package name */
    private static final String f8609e = ".sharecompat_";

    @RequiresApi(16)
    private static class a {
        private a() {
        }

        @DoNotInline
        static String a(CharSequence charSequence) {
            return Html.escapeHtml(charSequence);
        }

        @DoNotInline
        static void b(@NonNull Intent intent, @NonNull ArrayList<Uri> arrayList) {
            ClipData clipData = new ClipData((CharSequence) null, new String[]{intent.getType()}, new ClipData.Item(intent.getCharSequenceExtra("android.intent.extra.TEXT"), intent.getStringExtra(h.f8656b), (Intent) null, arrayList.get(0)));
            int size = arrayList.size();
            for (int i10 = 1; i10 < size; i10++) {
                clipData.addItem(new ClipData.Item(arrayList.get(i10)));
            }
            intent.setClipData(clipData);
            intent.addFlags(1);
        }

        @DoNotInline
        static void c(@NonNull Intent intent) {
            intent.setClipData((ClipData) null);
            intent.setFlags(intent.getFlags() & -2);
        }
    }

    public static class b {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f8610a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final Intent f8611b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f8612c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private ArrayList<String> f8613d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<String> f8614e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private ArrayList<String> f8615f;
        @Nullable

        /* renamed from: g  reason: collision with root package name */
        private ArrayList<Uri> f8616g;

        public b(@NonNull Context context) {
            Activity activity;
            this.f8610a = (Context) r.l(context);
            Intent action = new Intent().setAction("android.intent.action.SEND");
            this.f8611b = action;
            action.putExtra(y4.f8605a, context.getPackageName());
            action.putExtra(y4.f8606b, context.getPackageName());
            action.addFlags(524288);
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (activity != null) {
                ComponentName componentName = activity.getComponentName();
                this.f8611b.putExtra(y4.f8607c, componentName);
                this.f8611b.putExtra(y4.f8608d, componentName);
            }
        }

        private void h(String str, ArrayList<String> arrayList) {
            String[] stringArrayExtra = this.f8611b.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr = new String[(arrayList.size() + length)];
            arrayList.toArray(strArr);
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr, arrayList.size(), length);
            }
            this.f8611b.putExtra(str, strArr);
        }

        private void i(@Nullable String str, @NonNull String[] strArr) {
            Intent m10 = m();
            String[] stringArrayExtra = m10.getStringArrayExtra(str);
            int length = stringArrayExtra != null ? stringArrayExtra.length : 0;
            String[] strArr2 = new String[(strArr.length + length)];
            if (stringArrayExtra != null) {
                System.arraycopy(stringArrayExtra, 0, strArr2, 0, length);
            }
            System.arraycopy(strArr, 0, strArr2, length, strArr.length);
            m10.putExtra(str, strArr2);
        }

        @NonNull
        @Deprecated
        public static b k(@NonNull Activity activity) {
            return new b(activity);
        }

        @NonNull
        public b a(@NonNull String str) {
            if (this.f8615f == null) {
                this.f8615f = new ArrayList<>();
            }
            this.f8615f.add(str);
            return this;
        }

        @NonNull
        public b b(@NonNull String[] strArr) {
            i("android.intent.extra.BCC", strArr);
            return this;
        }

        @NonNull
        public b c(@NonNull String str) {
            if (this.f8614e == null) {
                this.f8614e = new ArrayList<>();
            }
            this.f8614e.add(str);
            return this;
        }

        @NonNull
        public b d(@NonNull String[] strArr) {
            i("android.intent.extra.CC", strArr);
            return this;
        }

        @NonNull
        public b e(@NonNull String str) {
            if (this.f8613d == null) {
                this.f8613d = new ArrayList<>();
            }
            this.f8613d.add(str);
            return this;
        }

        @NonNull
        public b f(@NonNull String[] strArr) {
            i("android.intent.extra.EMAIL", strArr);
            return this;
        }

        @NonNull
        public b g(@NonNull Uri uri) {
            if (this.f8616g == null) {
                this.f8616g = new ArrayList<>();
            }
            this.f8616g.add(uri);
            return this;
        }

        @NonNull
        public Intent j() {
            return Intent.createChooser(m(), this.f8612c);
        }

        /* access modifiers changed from: package-private */
        @NonNull
        public Context l() {
            return this.f8610a;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:12:0x002c, code lost:
            if (r0.size() > 1) goto L_0x0030;
         */
        @androidx.annotation.NonNull
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public android.content.Intent m() {
            /*
                r4 = this;
                java.util.ArrayList<java.lang.String> r0 = r4.f8613d
                r1 = 0
                if (r0 == 0) goto L_0x000c
                java.lang.String r2 = "android.intent.extra.EMAIL"
                r4.h(r2, r0)
                r4.f8613d = r1
            L_0x000c:
                java.util.ArrayList<java.lang.String> r0 = r4.f8614e
                if (r0 == 0) goto L_0x0017
                java.lang.String r2 = "android.intent.extra.CC"
                r4.h(r2, r0)
                r4.f8614e = r1
            L_0x0017:
                java.util.ArrayList<java.lang.String> r0 = r4.f8615f
                if (r0 == 0) goto L_0x0022
                java.lang.String r2 = "android.intent.extra.BCC"
                r4.h(r2, r0)
                r4.f8615f = r1
            L_0x0022:
                java.util.ArrayList<android.net.Uri> r0 = r4.f8616g
                r1 = 0
                if (r0 == 0) goto L_0x002f
                int r0 = r0.size()
                r2 = 1
                if (r0 <= r2) goto L_0x002f
                goto L_0x0030
            L_0x002f:
                r2 = r1
            L_0x0030:
                java.lang.String r0 = "android.intent.extra.STREAM"
                if (r2 != 0) goto L_0x005e
                android.content.Intent r2 = r4.f8611b
                java.lang.String r3 = "android.intent.action.SEND"
                r2.setAction(r3)
                java.util.ArrayList<android.net.Uri> r2 = r4.f8616g
                if (r2 == 0) goto L_0x0053
                boolean r2 = r2.isEmpty()
                if (r2 != 0) goto L_0x0053
                android.content.Intent r2 = r4.f8611b
                java.util.ArrayList<android.net.Uri> r3 = r4.f8616g
                java.lang.Object r1 = r3.get(r1)
                android.os.Parcelable r1 = (android.os.Parcelable) r1
                r2.putExtra(r0, r1)
                goto L_0x006c
            L_0x0053:
                android.content.Intent r1 = r4.f8611b
                r1.removeExtra(r0)
                android.content.Intent r0 = r4.f8611b
                androidx.core.app.y4.a.c(r0)
                goto L_0x0073
            L_0x005e:
                android.content.Intent r1 = r4.f8611b
                java.lang.String r2 = "android.intent.action.SEND_MULTIPLE"
                r1.setAction(r2)
                android.content.Intent r1 = r4.f8611b
                java.util.ArrayList<android.net.Uri> r2 = r4.f8616g
                r1.putParcelableArrayListExtra(r0, r2)
            L_0x006c:
                android.content.Intent r0 = r4.f8611b
                java.util.ArrayList<android.net.Uri> r1 = r4.f8616g
                androidx.core.app.y4.a.b(r0, r1)
            L_0x0073:
                android.content.Intent r0 = r4.f8611b
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.app.y4.b.m():android.content.Intent");
        }

        @NonNull
        public b n(@StringRes int i10) {
            return o(this.f8610a.getText(i10));
        }

        @NonNull
        public b o(@Nullable CharSequence charSequence) {
            this.f8612c = charSequence;
            return this;
        }

        @NonNull
        public b p(@Nullable String[] strArr) {
            this.f8611b.putExtra("android.intent.extra.BCC", strArr);
            return this;
        }

        @NonNull
        public b q(@Nullable String[] strArr) {
            this.f8611b.putExtra("android.intent.extra.CC", strArr);
            return this;
        }

        @NonNull
        public b r(@Nullable String[] strArr) {
            if (this.f8613d != null) {
                this.f8613d = null;
            }
            this.f8611b.putExtra("android.intent.extra.EMAIL", strArr);
            return this;
        }

        @NonNull
        public b s(@Nullable String str) {
            this.f8611b.putExtra(h.f8656b, str);
            if (!this.f8611b.hasExtra("android.intent.extra.TEXT")) {
                v(Html.fromHtml(str));
            }
            return this;
        }

        @NonNull
        public b t(@Nullable Uri uri) {
            this.f8616g = null;
            if (uri != null) {
                g(uri);
            }
            return this;
        }

        @NonNull
        public b u(@Nullable String str) {
            this.f8611b.putExtra("android.intent.extra.SUBJECT", str);
            return this;
        }

        @NonNull
        public b v(@Nullable CharSequence charSequence) {
            this.f8611b.putExtra("android.intent.extra.TEXT", charSequence);
            return this;
        }

        @NonNull
        public b w(@Nullable String str) {
            this.f8611b.setType(str);
            return this;
        }

        public void x() {
            this.f8610a.startActivity(j());
        }
    }

    public static class c {

        /* renamed from: f  reason: collision with root package name */
        private static final String f8617f = "IntentReader";
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        private final Context f8618a;
        @NonNull

        /* renamed from: b  reason: collision with root package name */
        private final Intent f8619b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        private final String f8620c;
        @Nullable

        /* renamed from: d  reason: collision with root package name */
        private final ComponentName f8621d;
        @Nullable

        /* renamed from: e  reason: collision with root package name */
        private ArrayList<Uri> f8622e;

        public c(@NonNull Activity activity) {
            this((Context) r.l(activity), activity.getIntent());
        }

        public c(@NonNull Context context, @NonNull Intent intent) {
            this.f8618a = (Context) r.l(context);
            this.f8619b = (Intent) r.l(intent);
            this.f8620c = y4.f(intent);
            this.f8621d = y4.d(intent);
        }

        @NonNull
        @Deprecated
        public static c a(@NonNull Activity activity) {
            return new c(activity);
        }

        private static void t(StringBuilder sb2, CharSequence charSequence, int i10, int i11) {
            String str;
            while (i10 < i11) {
                char charAt = charSequence.charAt(i10);
                if (charAt == '<') {
                    str = "&lt;";
                } else if (charAt == '>') {
                    str = "&gt;";
                } else if (charAt == '&') {
                    str = "&amp;";
                } else if (charAt > '~' || charAt < ' ') {
                    sb2.append("&#");
                    sb2.append(charAt);
                    str = ";";
                } else {
                    if (charAt == ' ') {
                        while (true) {
                            int i12 = i10 + 1;
                            if (i12 >= i11 || charSequence.charAt(i12) != ' ') {
                                sb2.append(' ');
                            } else {
                                sb2.append("&nbsp;");
                                i10 = i12;
                            }
                        }
                        sb2.append(' ');
                    } else {
                        sb2.append(charAt);
                    }
                    i10++;
                }
                sb2.append(str);
                i10++;
            }
        }

        @Nullable
        public ComponentName b() {
            return this.f8621d;
        }

        @Nullable
        public Drawable c() {
            if (this.f8621d == null) {
                return null;
            }
            try {
                return this.f8618a.getPackageManager().getActivityIcon(this.f8621d);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.e(f8617f, "Could not retrieve icon for calling activity", e10);
                return null;
            }
        }

        @Nullable
        public Drawable d() {
            if (this.f8620c == null) {
                return null;
            }
            try {
                return this.f8618a.getPackageManager().getApplicationIcon(this.f8620c);
            } catch (PackageManager.NameNotFoundException e10) {
                Log.e(f8617f, "Could not retrieve icon for calling application", e10);
                return null;
            }
        }

        @Nullable
        public CharSequence e() {
            if (this.f8620c == null) {
                return null;
            }
            PackageManager packageManager = this.f8618a.getPackageManager();
            try {
                return packageManager.getApplicationLabel(packageManager.getApplicationInfo(this.f8620c, 0));
            } catch (PackageManager.NameNotFoundException e10) {
                Log.e(f8617f, "Could not retrieve label for calling application", e10);
                return null;
            }
        }

        @Nullable
        public String f() {
            return this.f8620c;
        }

        @Nullable
        public String[] g() {
            return this.f8619b.getStringArrayExtra("android.intent.extra.BCC");
        }

        @Nullable
        public String[] h() {
            return this.f8619b.getStringArrayExtra("android.intent.extra.CC");
        }

        @Nullable
        public String[] i() {
            return this.f8619b.getStringArrayExtra("android.intent.extra.EMAIL");
        }

        @Nullable
        public String j() {
            String stringExtra = this.f8619b.getStringExtra(h.f8656b);
            if (stringExtra != null) {
                return stringExtra;
            }
            CharSequence o10 = o();
            return o10 instanceof Spanned ? Html.toHtml((Spanned) o10) : o10 != null ? a.a(o10) : stringExtra;
        }

        @Nullable
        public Uri k() {
            return (Uri) this.f8619b.getParcelableExtra("android.intent.extra.STREAM");
        }

        @Nullable
        public Uri l(int i10) {
            Object parcelableExtra;
            if (this.f8622e == null && q()) {
                this.f8622e = this.f8619b.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList arrayList = this.f8622e;
            if (arrayList != null) {
                parcelableExtra = arrayList.get(i10);
            } else if (i10 == 0) {
                parcelableExtra = this.f8619b.getParcelableExtra("android.intent.extra.STREAM");
            } else {
                throw new IndexOutOfBoundsException("Stream items available: " + m() + " index requested: " + i10);
            }
            return (Uri) parcelableExtra;
        }

        public int m() {
            if (this.f8622e == null && q()) {
                this.f8622e = this.f8619b.getParcelableArrayListExtra("android.intent.extra.STREAM");
            }
            ArrayList<Uri> arrayList = this.f8622e;
            return arrayList != null ? arrayList.size() : this.f8619b.hasExtra("android.intent.extra.STREAM") ? 1 : 0;
        }

        @Nullable
        public String n() {
            return this.f8619b.getStringExtra("android.intent.extra.SUBJECT");
        }

        @Nullable
        public CharSequence o() {
            return this.f8619b.getCharSequenceExtra("android.intent.extra.TEXT");
        }

        @Nullable
        public String p() {
            return this.f8619b.getType();
        }

        public boolean q() {
            return "android.intent.action.SEND_MULTIPLE".equals(this.f8619b.getAction());
        }

        public boolean r() {
            String action = this.f8619b.getAction();
            return "android.intent.action.SEND".equals(action) || "android.intent.action.SEND_MULTIPLE".equals(action);
        }

        public boolean s() {
            return "android.intent.action.SEND".equals(this.f8619b.getAction());
        }
    }

    private y4() {
    }

    @Deprecated
    public static void a(@NonNull Menu menu, @IdRes int i10, @NonNull b bVar) {
        MenuItem findItem = menu.findItem(i10);
        if (findItem != null) {
            b(findItem, bVar);
            return;
        }
        throw new IllegalArgumentException("Could not find menu item with id " + i10 + " in the supplied menu");
    }

    @Deprecated
    public static void b(@NonNull MenuItem menuItem, @NonNull b bVar) {
        ActionProvider actionProvider = menuItem.getActionProvider();
        ShareActionProvider shareActionProvider = !(actionProvider instanceof ShareActionProvider) ? new ShareActionProvider(bVar.l()) : (ShareActionProvider) actionProvider;
        shareActionProvider.setShareHistoryFileName(f8609e + bVar.l().getClass().getName());
        shareActionProvider.setShareIntent(bVar.m());
        menuItem.setActionProvider(shareActionProvider);
    }

    @Nullable
    public static ComponentName c(@NonNull Activity activity) {
        Intent intent = activity.getIntent();
        ComponentName callingActivity = activity.getCallingActivity();
        return callingActivity == null ? d(intent) : callingActivity;
    }

    @Nullable
    static ComponentName d(@NonNull Intent intent) {
        ComponentName componentName = (ComponentName) intent.getParcelableExtra(f8607c);
        return componentName == null ? (ComponentName) intent.getParcelableExtra(f8608d) : componentName;
    }

    @Nullable
    public static String e(@NonNull Activity activity) {
        Intent intent = activity.getIntent();
        String callingPackage = activity.getCallingPackage();
        return (callingPackage != null || intent == null) ? callingPackage : f(intent);
    }

    @Nullable
    static String f(@NonNull Intent intent) {
        String stringExtra = intent.getStringExtra(f8605a);
        return stringExtra == null ? intent.getStringExtra(f8606b) : stringExtra;
    }
}
