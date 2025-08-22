package androidx.appcompat.widget;

import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.cursoradapter.widget.c;
import com.tplink.tpm5.component.more.wan.b;
import d.a;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;
import sb.d;

class y0 extends c implements View.OnClickListener {
    private static final boolean D = false;
    private static final String E = "SuggestionsAdapter";
    private static final int F = 50;
    static final int G = 0;
    static final int H = 1;
    static final int I = 2;
    static final int J = -1;
    private int A = -1;
    private int B = -1;
    private sb.c C;

    /* renamed from: o  reason: collision with root package name */
    private final SearchView f1687o;

    /* renamed from: p  reason: collision with root package name */
    private final SearchableInfo f1688p;

    /* renamed from: q  reason: collision with root package name */
    private final Context f1689q;

    /* renamed from: r  reason: collision with root package name */
    private final WeakHashMap<String, Drawable.ConstantState> f1690r;

    /* renamed from: s  reason: collision with root package name */
    private final int f1691s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f1692t = false;

    /* renamed from: u  reason: collision with root package name */
    private int f1693u = 1;

    /* renamed from: v  reason: collision with root package name */
    private ColorStateList f1694v;

    /* renamed from: w  reason: collision with root package name */
    private int f1695w = -1;

    /* renamed from: x  reason: collision with root package name */
    private int f1696x = -1;

    /* renamed from: y  reason: collision with root package name */
    private int f1697y = -1;

    /* renamed from: z  reason: collision with root package name */
    private int f1698z = -1;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final TextView f1699a;

        /* renamed from: b  reason: collision with root package name */
        public final TextView f1700b;

        /* renamed from: c  reason: collision with root package name */
        public final ImageView f1701c;

        /* renamed from: d  reason: collision with root package name */
        public final ImageView f1702d;

        /* renamed from: e  reason: collision with root package name */
        public final ImageView f1703e;

        public a(View view) {
            this.f1699a = (TextView) view.findViewById(16908308);
            this.f1700b = (TextView) view.findViewById(16908309);
            this.f1701c = (ImageView) view.findViewById(16908295);
            this.f1702d = (ImageView) view.findViewById(16908296);
            this.f1703e = (ImageView) view.findViewById(a.g.edit_query);
        }
    }

    public y0(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap<String, Drawable.ConstantState> weakHashMap) {
        super(context, searchView.getSuggestionRowLayout(), (Cursor) null, true);
        this.f1687o = searchView;
        this.f1688p = searchableInfo;
        this.f1691s = searchView.getSuggestionCommitIconResId();
        this.f1689q = context;
        this.f1690r = weakHashMap;
    }

    private Drawable A(Cursor cursor) {
        int i10 = this.f1698z;
        if (i10 == -1) {
            return null;
        }
        Drawable z10 = z(cursor.getString(i10));
        return z10 != null ? z10 : w();
    }

    private Drawable B(Cursor cursor) {
        int i10 = this.A;
        if (i10 == -1) {
            return null;
        }
        return z(cursor.getString(i10));
    }

    private static String E(Cursor cursor, int i10) {
        if (i10 == -1) {
            return null;
        }
        try {
            return cursor.getString(i10);
        } catch (Exception e10) {
            Log.e(E, "unexpected error retrieving valid column from cursor, did the remote process die?", e10);
            return null;
        }
    }

    private void G(ImageView imageView, Drawable drawable, int i10) {
        imageView.setImageDrawable(drawable);
        if (drawable == null) {
            imageView.setVisibility(i10);
            return;
        }
        imageView.setVisibility(0);
        drawable.setVisible(false, false);
        drawable.setVisible(true, false);
    }

    private void H(TextView textView, CharSequence charSequence) {
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    private void I(String str, Drawable drawable) {
        if (drawable != null) {
            this.f1690r.put(str, drawable.getConstantState());
        }
    }

    private void J(Cursor cursor) {
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    private Drawable p(String str) {
        Drawable.ConstantState constantState = this.f1690r.get(str);
        if (constantState == null) {
            return null;
        }
        return constantState.newDrawable();
    }

    private CharSequence r(CharSequence charSequence) {
        if (this.f1694v == null) {
            TypedValue typedValue = new TypedValue();
            this.f1689q.getTheme().resolveAttribute(a.b.textColorSearchUrl, typedValue, true);
            this.f1694v = this.f1689q.getResources().getColorStateList(typedValue.resourceId);
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new TextAppearanceSpan((String) null, 0, 0, this.f1694v, (ColorStateList) null), 0, charSequence.length(), 33);
        return spannableString;
    }

    private Drawable s(ComponentName componentName) {
        String obj;
        PackageManager packageManager = this.f1689q.getPackageManager();
        try {
            ActivityInfo activityInfo = packageManager.getActivityInfo(componentName, 128);
            int iconResource = activityInfo.getIconResource();
            if (iconResource == 0) {
                return null;
            }
            Drawable drawable = packageManager.getDrawable(componentName.getPackageName(), iconResource, activityInfo.applicationInfo);
            if (drawable != null) {
                return drawable;
            }
            obj = "Invalid icon resource " + iconResource + " for " + componentName.flattenToShortString();
            Log.w(E, obj);
            return null;
        } catch (PackageManager.NameNotFoundException e10) {
            obj = e10.toString();
        }
    }

    private Drawable t(ComponentName componentName) {
        String flattenToShortString = componentName.flattenToShortString();
        Drawable.ConstantState constantState = null;
        if (this.f1690r.containsKey(flattenToShortString)) {
            Drawable.ConstantState constantState2 = this.f1690r.get(flattenToShortString);
            if (constantState2 == null) {
                return null;
            }
            return constantState2.newDrawable(this.f1689q.getResources());
        }
        Drawable s10 = s(componentName);
        if (s10 != null) {
            constantState = s10.getConstantState();
        }
        this.f1690r.put(flattenToShortString, constantState);
        return s10;
    }

    public static String v(Cursor cursor, String str) {
        return E(cursor, cursor.getColumnIndex(str));
    }

    private Drawable w() {
        Drawable t10 = t(this.f1688p.getSearchActivity());
        return t10 != null ? t10 : this.f1689q.getPackageManager().getDefaultActivityIcon();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:7|8|9) */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002c, code lost:
        throw new java.io.FileNotFoundException("Resource does not exist: " + r7);
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0016 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.drawable.Drawable x(android.net.Uri r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Error closing icon stream for "
            java.lang.String r1 = "SuggestionsAdapter"
            r2 = 0
            java.lang.String r3 = r7.getScheme()     // Catch:{ FileNotFoundException -> 0x0085 }
            java.lang.String r4 = "android.resource"
            boolean r3 = r4.equals(r3)     // Catch:{ FileNotFoundException -> 0x0085 }
            if (r3 == 0) goto L_0x002d
            android.graphics.drawable.Drawable r7 = r6.y(r7)     // Catch:{ NotFoundException -> 0x0016 }
            return r7
        L_0x0016:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException     // Catch:{ FileNotFoundException -> 0x0085 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x0085 }
            r3.<init>()     // Catch:{ FileNotFoundException -> 0x0085 }
            java.lang.String r4 = "Resource does not exist: "
            r3.append(r4)     // Catch:{ FileNotFoundException -> 0x0085 }
            r3.append(r7)     // Catch:{ FileNotFoundException -> 0x0085 }
            java.lang.String r3 = r3.toString()     // Catch:{ FileNotFoundException -> 0x0085 }
            r0.<init>(r3)     // Catch:{ FileNotFoundException -> 0x0085 }
            throw r0     // Catch:{ FileNotFoundException -> 0x0085 }
        L_0x002d:
            android.content.Context r3 = r6.f1689q     // Catch:{ FileNotFoundException -> 0x0085 }
            android.content.ContentResolver r3 = r3.getContentResolver()     // Catch:{ FileNotFoundException -> 0x0085 }
            java.io.InputStream r3 = r3.openInputStream(r7)     // Catch:{ FileNotFoundException -> 0x0085 }
            if (r3 == 0) goto L_0x006e
            android.graphics.drawable.Drawable r4 = android.graphics.drawable.Drawable.createFromStream(r3, r2)     // Catch:{ all -> 0x0055 }
            r3.close()     // Catch:{ IOException -> 0x0041 }
            goto L_0x0054
        L_0x0041:
            r3 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x0085 }
            r5.<init>()     // Catch:{ FileNotFoundException -> 0x0085 }
            r5.append(r0)     // Catch:{ FileNotFoundException -> 0x0085 }
            r5.append(r7)     // Catch:{ FileNotFoundException -> 0x0085 }
            java.lang.String r0 = r5.toString()     // Catch:{ FileNotFoundException -> 0x0085 }
            android.util.Log.e(r1, r0, r3)     // Catch:{ FileNotFoundException -> 0x0085 }
        L_0x0054:
            return r4
        L_0x0055:
            r4 = move-exception
            r3.close()     // Catch:{ IOException -> 0x005a }
            goto L_0x006d
        L_0x005a:
            r3 = move-exception
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x0085 }
            r5.<init>()     // Catch:{ FileNotFoundException -> 0x0085 }
            r5.append(r0)     // Catch:{ FileNotFoundException -> 0x0085 }
            r5.append(r7)     // Catch:{ FileNotFoundException -> 0x0085 }
            java.lang.String r0 = r5.toString()     // Catch:{ FileNotFoundException -> 0x0085 }
            android.util.Log.e(r1, r0, r3)     // Catch:{ FileNotFoundException -> 0x0085 }
        L_0x006d:
            throw r4     // Catch:{ FileNotFoundException -> 0x0085 }
        L_0x006e:
            java.io.FileNotFoundException r0 = new java.io.FileNotFoundException     // Catch:{ FileNotFoundException -> 0x0085 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ FileNotFoundException -> 0x0085 }
            r3.<init>()     // Catch:{ FileNotFoundException -> 0x0085 }
            java.lang.String r4 = "Failed to open "
            r3.append(r4)     // Catch:{ FileNotFoundException -> 0x0085 }
            r3.append(r7)     // Catch:{ FileNotFoundException -> 0x0085 }
            java.lang.String r3 = r3.toString()     // Catch:{ FileNotFoundException -> 0x0085 }
            r0.<init>(r3)     // Catch:{ FileNotFoundException -> 0x0085 }
            throw r0     // Catch:{ FileNotFoundException -> 0x0085 }
        L_0x0085:
            r0 = move-exception
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "Icon not found: "
            r3.append(r4)
            r3.append(r7)
            java.lang.String r7 = ", "
            r3.append(r7)
            java.lang.String r7 = r0.getMessage()
            r3.append(r7)
            java.lang.String r7 = r3.toString()
            android.util.Log.w(r1, r7)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.y0.x(android.net.Uri):android.graphics.drawable.Drawable");
    }

    private Drawable z(String str) {
        if (str == null || str.isEmpty() || "0".equals(str)) {
            return null;
        }
        try {
            int parseInt = Integer.parseInt(str);
            String str2 = "android.resource://" + this.f1689q.getPackageName() + b.K + parseInt;
            Drawable p10 = p(str2);
            if (p10 != null) {
                return p10;
            }
            Drawable drawable = ContextCompat.getDrawable(this.f1689q, parseInt);
            I(str2, drawable);
            return drawable;
        } catch (NumberFormatException unused) {
            Drawable p11 = p(str);
            if (p11 != null) {
                return p11;
            }
            Drawable x10 = x(Uri.parse(str));
            I(str, x10);
            return x10;
        } catch (Resources.NotFoundException unused2) {
            Log.w(E, "Icon resource not found: " + str);
            return null;
        }
    }

    public int C() {
        return this.f1693u;
    }

    /* access modifiers changed from: package-private */
    public Cursor D(SearchableInfo searchableInfo, String str, int i10) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        if (i10 > 0) {
            fragment.appendQueryParameter("limit", String.valueOf(i10));
        }
        return this.f1689q.getContentResolver().query(fragment.build(), (String[]) null, suggestSelection, strArr2, (String) null);
    }

    public void F(int i10) {
        this.f1693u = i10;
    }

    public CharSequence a(Cursor cursor) {
        String v10;
        String v11;
        if (cursor == null) {
            return null;
        }
        String v12 = v(cursor, "suggest_intent_query");
        if (v12 != null) {
            return v12;
        }
        if (this.f1688p.shouldRewriteQueryFromData() && (v11 = v(cursor, "suggest_intent_data")) != null) {
            return v11;
        }
        if (!this.f1688p.shouldRewriteQueryFromText() || (v10 = v(cursor, "suggest_text_1")) == null) {
            return null;
        }
        return v10;
    }

    public void b(Cursor cursor) {
        if (this.f1692t) {
            Log.w(E, "Tried to change cursor after adapter was closed.");
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        try {
            super.b(cursor);
            if (cursor != null) {
                this.f1695w = cursor.getColumnIndex("suggest_text_1");
                this.f1696x = cursor.getColumnIndex("suggest_text_2");
                this.f1697y = cursor.getColumnIndex("suggest_text_2_url");
                this.f1698z = cursor.getColumnIndex("suggest_icon_1");
                this.A = cursor.getColumnIndex("suggest_icon_2");
                this.B = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e10) {
            Log.e(E, "error changing cursor and caching columns", e10);
        }
    }

    public Cursor c(CharSequence charSequence) {
        String charSequence2 = charSequence == null ? "" : charSequence.toString();
        if (this.f1687o.getVisibility() == 0 && this.f1687o.getWindowVisibility() == 0) {
            try {
                Cursor D2 = D(this.f1688p, charSequence2, 50);
                if (D2 != null) {
                    D2.getCount();
                    return D2;
                }
            } catch (RuntimeException e10) {
                Log.w(E, "Search suggestions query threw an exception.", e10);
            }
        }
        return null;
    }

    public void e(View view, Context context, Cursor cursor) {
        a aVar = (a) view.getTag();
        int i10 = this.B;
        int i11 = i10 != -1 ? cursor.getInt(i10) : 0;
        if (aVar.f1699a != null) {
            H(aVar.f1699a, E(cursor, this.f1695w));
        }
        if (aVar.f1700b != null) {
            String E2 = E(cursor, this.f1697y);
            CharSequence r10 = E2 != null ? r(E2) : E(cursor, this.f1696x);
            if (TextUtils.isEmpty(r10)) {
                TextView textView = aVar.f1699a;
                if (textView != null) {
                    textView.setSingleLine(false);
                    aVar.f1699a.setMaxLines(2);
                }
            } else {
                TextView textView2 = aVar.f1699a;
                if (textView2 != null) {
                    textView2.setSingleLine(true);
                    aVar.f1699a.setMaxLines(1);
                }
            }
            H(aVar.f1700b, r10);
        }
        ImageView imageView = aVar.f1701c;
        if (imageView != null) {
            G(imageView, A(cursor), 4);
        }
        ImageView imageView2 = aVar.f1702d;
        if (imageView2 != null) {
            G(imageView2, B(cursor), 8);
        }
        int i12 = this.f1693u;
        if (i12 == 2 || (i12 == 1 && (i11 & 1) != 0)) {
            aVar.f1703e.setVisibility(0);
            aVar.f1703e.setTag(aVar.f1699a.getText());
            aVar.f1703e.setOnClickListener(this);
            return;
        }
        aVar.f1703e.setVisibility(8);
    }

    public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w(E, "Search suggestions cursor threw exception.", e10);
            View i11 = i(this.f1689q, d(), viewGroup);
            if (i11 != null) {
                ((a) i11.getTag()).f1699a.setText(e10.toString());
            }
            return i11;
        }
    }

    public View getView(int i10, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i10, view, viewGroup);
        } catch (RuntimeException e10) {
            Log.w(E, "Search suggestions cursor threw exception.", e10);
            View j10 = j(this.f1689q, d(), viewGroup);
            if (j10 != null) {
                ((a) j10.getTag()).f1699a.setText(e10.toString());
            }
            return j10;
        }
    }

    public boolean hasStableIds() {
        return false;
    }

    public View j(Context context, Cursor cursor, ViewGroup viewGroup) {
        View j10 = super.j(context, cursor, viewGroup);
        j10.setTag(new a(j10));
        ((ImageView) j10.findViewById(a.g.edit_query)).setImageResource(this.f1691s);
        return j10;
    }

    public void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        J(d());
    }

    public void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        J(d());
    }

    public void onClick(View view) {
        if (this.C == null) {
            this.C = new sb.c();
        }
        if (!this.C.b(d.b("androidx/appcompat/widget/SuggestionsAdapter", "onClick", new Object[]{view}))) {
            Object tag = view.getTag();
            if (tag instanceof CharSequence) {
                this.f1687o.a0((CharSequence) tag);
            }
        }
    }

    public void q() {
        b((Cursor) null);
        this.f1692t = true;
    }

    /* access modifiers changed from: package-private */
    public Drawable y(Uri uri) throws FileNotFoundException {
        int i10;
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            try {
                Resources resourcesForApplication = this.f1689q.getPackageManager().getResourcesForApplication(authority);
                List<String> pathSegments = uri.getPathSegments();
                if (pathSegments != null) {
                    int size = pathSegments.size();
                    if (size == 1) {
                        try {
                            i10 = Integer.parseInt(pathSegments.get(0));
                        } catch (NumberFormatException unused) {
                            throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                        }
                    } else if (size == 2) {
                        i10 = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
                    } else {
                        throw new FileNotFoundException("More than two path segments: " + uri);
                    }
                    if (i10 != 0) {
                        return resourcesForApplication.getDrawable(i10);
                    }
                    throw new FileNotFoundException("No resource found for: " + uri);
                }
                throw new FileNotFoundException("No path: " + uri);
            } catch (PackageManager.NameNotFoundException unused2) {
                throw new FileNotFoundException("No package found for authority: " + uri);
            }
        } else {
            throw new FileNotFoundException("No authority: " + uri);
        }
    }
}
