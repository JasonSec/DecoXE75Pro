package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleableRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.app.c;
import androidx.appcompat.view.menu.p;
import androidx.core.util.m;
import androidx.core.view.ViewCompat;
import androidx.core.view.v1;
import d.a;

public class AppCompatSpinner extends Spinner implements v1 {
    @StyleableRes
    @SuppressLint({"ResourceType"})

    /* renamed from: i  reason: collision with root package name */
    private static final int[] f1067i = {16843505};

    /* renamed from: j  reason: collision with root package name */
    private static final int f1068j = 15;

    /* renamed from: k  reason: collision with root package name */
    private static final String f1069k = "AppCompatSpinner";

    /* renamed from: l  reason: collision with root package name */
    private static final int f1070l = 0;

    /* renamed from: m  reason: collision with root package name */
    private static final int f1071m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f1072n = -1;

    /* renamed from: a  reason: collision with root package name */
    private final d f1073a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f1074b;

    /* renamed from: c  reason: collision with root package name */
    private l0 f1075c;

    /* renamed from: d  reason: collision with root package name */
    private SpinnerAdapter f1076d;

    /* renamed from: e  reason: collision with root package name */
    private final boolean f1077e;

    /* renamed from: f  reason: collision with root package name */
    private i f1078f;

    /* renamed from: g  reason: collision with root package name */
    int f1079g;

    /* renamed from: h  reason: collision with root package name */
    final Rect f1080h;

    static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        boolean f1081a;

        class a implements Parcelable.Creator<SavedState> {
            a() {
            }

            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* renamed from: b */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        SavedState(Parcel parcel) {
            super(parcel);
            this.f1081a = parcel.readByte() != 0;
        }

        SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f1081a ? (byte) 1 : 0);
        }
    }

    class a extends l0 {

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ h f1082j;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        a(View view, h hVar) {
            super(view);
            this.f1082j = hVar;
        }

        public p b() {
            return this.f1082j;
        }

        @SuppressLint({"SyntheticAccessor"})
        public boolean c() {
            if (AppCompatSpinner.this.getInternalPopup().isShowing()) {
                return true;
            }
            AppCompatSpinner.this.b();
            return true;
        }
    }

    class b implements ViewTreeObserver.OnGlobalLayoutListener {
        b() {
        }

        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().isShowing()) {
                AppCompatSpinner.this.b();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                c.a(viewTreeObserver, this);
            }
        }
    }

    @RequiresApi(16)
    private static final class c {
        private c() {
        }

        @DoNotInline
        static void a(@NonNull ViewTreeObserver viewTreeObserver, @Nullable ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    @RequiresApi(17)
    private static final class d {
        private d() {
        }

        @DoNotInline
        static int a(@NonNull View view) {
            return view.getTextAlignment();
        }

        @DoNotInline
        static int b(@NonNull View view) {
            return view.getTextDirection();
        }

        @DoNotInline
        static void c(@NonNull View view, int i10) {
            view.setTextAlignment(i10);
        }

        @DoNotInline
        static void d(@NonNull View view, int i10) {
            view.setTextDirection(i10);
        }
    }

    @RequiresApi(23)
    private static final class e {
        private e() {
        }

        @DoNotInline
        static void a(@NonNull ThemedSpinnerAdapter themedSpinnerAdapter, @Nullable Resources.Theme theme) {
            if (!m.a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                themedSpinnerAdapter.setDropDownViewTheme(theme);
            }
        }
    }

    @VisibleForTesting
    class f implements i, DialogInterface.OnClickListener {
        @VisibleForTesting

        /* renamed from: a  reason: collision with root package name */
        androidx.appcompat.app.c f1085a;

        /* renamed from: b  reason: collision with root package name */
        private ListAdapter f1086b;

        /* renamed from: c  reason: collision with root package name */
        private CharSequence f1087c;

        f() {
        }

        public void b(Drawable drawable) {
            Log.e(AppCompatSpinner.f1069k, "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        public int c() {
            return 0;
        }

        public void dismiss() {
            androidx.appcompat.app.c cVar = this.f1085a;
            if (cVar != null) {
                cVar.dismiss();
                this.f1085a = null;
            }
        }

        public void e(int i10) {
            Log.e(AppCompatSpinner.f1069k, "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        public CharSequence f() {
            return this.f1087c;
        }

        public Drawable g() {
            return null;
        }

        public void h(CharSequence charSequence) {
            this.f1087c = charSequence;
        }

        public void i(int i10) {
            Log.e(AppCompatSpinner.f1069k, "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        public boolean isShowing() {
            androidx.appcompat.app.c cVar = this.f1085a;
            if (cVar != null) {
                return cVar.isShowing();
            }
            return false;
        }

        public void j(int i10) {
            Log.e(AppCompatSpinner.f1069k, "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        public void k(int i10, int i11) {
            if (this.f1086b != null) {
                c.a aVar = new c.a(AppCompatSpinner.this.getPopupContext());
                CharSequence charSequence = this.f1087c;
                if (charSequence != null) {
                    aVar.K(charSequence);
                }
                androidx.appcompat.app.c a10 = aVar.H(this.f1086b, AppCompatSpinner.this.getSelectedItemPosition(), this).a();
                this.f1085a = a10;
                ListView m10 = a10.m();
                d.d(m10, i10);
                d.c(m10, i11);
                this.f1085a.show();
            }
        }

        public int l() {
            return 0;
        }

        public int m() {
            return 0;
        }

        public void n(ListAdapter listAdapter) {
            this.f1086b = listAdapter;
        }

        public void onClick(DialogInterface dialogInterface, int i10) {
            AppCompatSpinner.this.setSelection(i10);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick((View) null, i10, this.f1086b.getItemId(i10));
            }
            dismiss();
        }
    }

    private static class g implements ListAdapter, SpinnerAdapter {

        /* renamed from: a  reason: collision with root package name */
        private SpinnerAdapter f1089a;

        /* renamed from: b  reason: collision with root package name */
        private ListAdapter f1090b;

        public g(@Nullable SpinnerAdapter spinnerAdapter, @Nullable Resources.Theme theme) {
            this.f1089a = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f1090b = (ListAdapter) spinnerAdapter;
            }
            if (theme == null) {
                return;
            }
            if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                e.a((ThemedSpinnerAdapter) spinnerAdapter, theme);
            } else if (spinnerAdapter instanceof a1) {
                a1 a1Var = (a1) spinnerAdapter;
                if (a1Var.getDropDownViewTheme() == null) {
                    a1Var.setDropDownViewTheme(theme);
                }
            }
        }

        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f1090b;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f1089a;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        public View getDropDownView(int i10, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f1089a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i10, view, viewGroup);
        }

        public Object getItem(int i10) {
            SpinnerAdapter spinnerAdapter = this.f1089a;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i10);
        }

        public long getItemId(int i10) {
            SpinnerAdapter spinnerAdapter = this.f1089a;
            if (spinnerAdapter == null) {
                return -1;
            }
            return spinnerAdapter.getItemId(i10);
        }

        public int getItemViewType(int i10) {
            return 0;
        }

        public View getView(int i10, View view, ViewGroup viewGroup) {
            return getDropDownView(i10, view, viewGroup);
        }

        public int getViewTypeCount() {
            return 1;
        }

        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f1089a;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        public boolean isEmpty() {
            return getCount() == 0;
        }

        public boolean isEnabled(int i10) {
            ListAdapter listAdapter = this.f1090b;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i10);
            }
            return true;
        }

        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1089a;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f1089a;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    @VisibleForTesting
    class h extends ListPopupWindow implements i {
        private CharSequence Z;

        /* renamed from: b1  reason: collision with root package name */
        ListAdapter f1091b1;

        /* renamed from: i1  reason: collision with root package name */
        private final Rect f1092i1 = new Rect();

        /* renamed from: v1  reason: collision with root package name */
        private int f1093v1;

        class a implements AdapterView.OnItemClickListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ AppCompatSpinner f1095a;

            a(AppCompatSpinner appCompatSpinner) {
                this.f1095a = appCompatSpinner;
            }

            public void onItemClick(AdapterView<?> adapterView, View view, int i10, long j10) {
                AppCompatSpinner.this.setSelection(i10);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    h hVar = h.this;
                    AppCompatSpinner.this.performItemClick(view, i10, hVar.f1091b1.getItemId(i10));
                }
                h.this.dismiss();
            }
        }

        class b implements ViewTreeObserver.OnGlobalLayoutListener {
            b() {
            }

            public void onGlobalLayout() {
                h hVar = h.this;
                if (!hVar.q0(AppCompatSpinner.this)) {
                    h.this.dismiss();
                    return;
                }
                h.this.p0();
                h.super.a();
            }
        }

        class c implements PopupWindow.OnDismissListener {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f1098a;

            c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f1098a = onGlobalLayoutListener;
            }

            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f1098a);
                }
            }
        }

        public h(Context context, AttributeSet attributeSet, int i10) {
            super(context, attributeSet, i10);
            R(AppCompatSpinner.this);
            c0(true);
            i0(0);
            e0(new a(AppCompatSpinner.this));
        }

        public CharSequence f() {
            return this.Z;
        }

        public void h(CharSequence charSequence) {
            this.Z = charSequence;
        }

        public void j(int i10) {
            this.f1093v1 = i10;
        }

        public void k(int i10, int i11) {
            ViewTreeObserver viewTreeObserver;
            boolean isShowing = isShowing();
            p0();
            Z(2);
            super.a();
            ListView p10 = p();
            p10.setChoiceMode(1);
            d.d(p10, i10);
            d.c(p10, i11);
            k0(AppCompatSpinner.this.getSelectedItemPosition());
            if (!isShowing && (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) != null) {
                b bVar = new b();
                viewTreeObserver.addOnGlobalLayoutListener(bVar);
                d0(new c(bVar));
            }
        }

        public int m() {
            return this.f1093v1;
        }

        public void n(ListAdapter listAdapter) {
            super.n(listAdapter);
            this.f1091b1 = listAdapter;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Removed duplicated region for block: B:20:0x008d  */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x009a  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void p0() {
            /*
                r8 = this;
                android.graphics.drawable.Drawable r0 = r8.g()
                if (r0 == 0) goto L_0x0024
                androidx.appcompat.widget.AppCompatSpinner r1 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r1 = r1.f1080h
                r0.getPadding(r1)
                androidx.appcompat.widget.AppCompatSpinner r0 = androidx.appcompat.widget.AppCompatSpinner.this
                boolean r0 = androidx.appcompat.widget.p1.b(r0)
                if (r0 == 0) goto L_0x001c
                androidx.appcompat.widget.AppCompatSpinner r0 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r0 = r0.f1080h
                int r0 = r0.right
                goto L_0x002e
            L_0x001c:
                androidx.appcompat.widget.AppCompatSpinner r0 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r0 = r0.f1080h
                int r0 = r0.left
                int r0 = -r0
                goto L_0x002e
            L_0x0024:
                androidx.appcompat.widget.AppCompatSpinner r0 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r0 = r0.f1080h
                r1 = 0
                r0.right = r1
                r0.left = r1
                r0 = r1
            L_0x002e:
                androidx.appcompat.widget.AppCompatSpinner r1 = androidx.appcompat.widget.AppCompatSpinner.this
                int r1 = r1.getPaddingLeft()
                androidx.appcompat.widget.AppCompatSpinner r2 = androidx.appcompat.widget.AppCompatSpinner.this
                int r2 = r2.getPaddingRight()
                androidx.appcompat.widget.AppCompatSpinner r3 = androidx.appcompat.widget.AppCompatSpinner.this
                int r3 = r3.getWidth()
                androidx.appcompat.widget.AppCompatSpinner r4 = androidx.appcompat.widget.AppCompatSpinner.this
                int r5 = r4.f1079g
                r6 = -2
                if (r5 != r6) goto L_0x0078
                android.widget.ListAdapter r5 = r8.f1091b1
                android.widget.SpinnerAdapter r5 = (android.widget.SpinnerAdapter) r5
                android.graphics.drawable.Drawable r6 = r8.g()
                int r4 = r4.a(r5, r6)
                androidx.appcompat.widget.AppCompatSpinner r5 = androidx.appcompat.widget.AppCompatSpinner.this
                android.content.Context r5 = r5.getContext()
                android.content.res.Resources r5 = r5.getResources()
                android.util.DisplayMetrics r5 = r5.getDisplayMetrics()
                int r5 = r5.widthPixels
                androidx.appcompat.widget.AppCompatSpinner r6 = androidx.appcompat.widget.AppCompatSpinner.this
                android.graphics.Rect r6 = r6.f1080h
                int r7 = r6.left
                int r5 = r5 - r7
                int r6 = r6.right
                int r5 = r5 - r6
                if (r4 <= r5) goto L_0x0070
                r4 = r5
            L_0x0070:
                int r5 = r3 - r1
                int r5 = r5 - r2
                int r4 = java.lang.Math.max(r4, r5)
                goto L_0x007e
            L_0x0078:
                r4 = -1
                if (r5 != r4) goto L_0x0082
                int r4 = r3 - r1
                int r4 = r4 - r2
            L_0x007e:
                r8.T(r4)
                goto L_0x0085
            L_0x0082:
                r8.T(r5)
            L_0x0085:
                androidx.appcompat.widget.AppCompatSpinner r4 = androidx.appcompat.widget.AppCompatSpinner.this
                boolean r4 = androidx.appcompat.widget.p1.b(r4)
                if (r4 == 0) goto L_0x009a
                int r3 = r3 - r2
                int r1 = r8.G()
                int r3 = r3 - r1
                int r1 = r8.m()
                int r3 = r3 - r1
                int r0 = r0 + r3
                goto L_0x00a0
            L_0x009a:
                int r2 = r8.m()
                int r1 = r1 + r2
                int r0 = r0 + r1
            L_0x00a0:
                r8.e(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.h.p0():void");
        }

        /* access modifiers changed from: package-private */
        public boolean q0(View view) {
            return ViewCompat.O0(view) && view.getGlobalVisibleRect(this.f1092i1);
        }
    }

    @VisibleForTesting
    interface i {
        void b(Drawable drawable);

        int c();

        void dismiss();

        void e(int i10);

        CharSequence f();

        Drawable g();

        void h(CharSequence charSequence);

        void i(int i10);

        boolean isShowing();

        void j(int i10);

        void k(int i10, int i11);

        int l();

        int m();

        void n(ListAdapter listAdapter);
    }

    public AppCompatSpinner(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public AppCompatSpinner(@NonNull Context context, int i10) {
        this(context, (AttributeSet) null, a.b.spinnerStyle, i10);
    }

    public AppCompatSpinner(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.b.spinnerStyle);
    }

    public AppCompatSpinner(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, -1);
    }

    public AppCompatSpinner(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10, int i11) {
        this(context, attributeSet, i10, i11, (Resources.Theme) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005e, code lost:
        if (r11 != null) goto L_0x004d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x003d A[SYNTHETIC, Splitter:B:10:0x003d] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x006c  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x00d7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public AppCompatSpinner(@androidx.annotation.NonNull android.content.Context r7, @androidx.annotation.Nullable android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) {
        /*
            r6 = this;
            r6.<init>(r7, r8, r9)
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r6.f1080h = r0
            android.content.Context r0 = r6.getContext()
            androidx.appcompat.widget.z0.a(r6, r0)
            int[] r0 = d.a.m.Spinner
            r1 = 0
            androidx.appcompat.widget.e1 r0 = androidx.appcompat.widget.e1.G(r7, r8, r0, r9, r1)
            androidx.appcompat.widget.d r2 = new androidx.appcompat.widget.d
            r2.<init>(r6)
            r6.f1073a = r2
            if (r11 == 0) goto L_0x0029
            androidx.appcompat.view.d r2 = new androidx.appcompat.view.d
            r2.<init>((android.content.Context) r7, (android.content.res.Resources.Theme) r11)
        L_0x0026:
            r6.f1074b = r2
            goto L_0x0039
        L_0x0029:
            int r11 = d.a.m.Spinner_popupTheme
            int r11 = r0.u(r11, r1)
            if (r11 == 0) goto L_0x0037
            androidx.appcompat.view.d r2 = new androidx.appcompat.view.d
            r2.<init>((android.content.Context) r7, (int) r11)
            goto L_0x0026
        L_0x0037:
            r6.f1074b = r7
        L_0x0039:
            r11 = -1
            r2 = 0
            if (r10 != r11) goto L_0x0069
            int[] r11 = f1067i     // Catch:{ Exception -> 0x0055, all -> 0x0053 }
            android.content.res.TypedArray r11 = r7.obtainStyledAttributes(r8, r11, r9, r1)     // Catch:{ Exception -> 0x0055, all -> 0x0053 }
            boolean r3 = r11.hasValue(r1)     // Catch:{ Exception -> 0x0051 }
            if (r3 == 0) goto L_0x004d
            int r10 = r11.getInt(r1, r1)     // Catch:{ Exception -> 0x0051 }
        L_0x004d:
            r11.recycle()
            goto L_0x0069
        L_0x0051:
            r3 = move-exception
            goto L_0x0057
        L_0x0053:
            r7 = move-exception
            goto L_0x0063
        L_0x0055:
            r3 = move-exception
            r11 = r2
        L_0x0057:
            java.lang.String r4 = "AppCompatSpinner"
            java.lang.String r5 = "Could not read android:spinnerMode"
            android.util.Log.i(r4, r5, r3)     // Catch:{ all -> 0x0061 }
            if (r11 == 0) goto L_0x0069
            goto L_0x004d
        L_0x0061:
            r7 = move-exception
            r2 = r11
        L_0x0063:
            if (r2 == 0) goto L_0x0068
            r2.recycle()
        L_0x0068:
            throw r7
        L_0x0069:
            r11 = 1
            if (r10 == 0) goto L_0x00a6
            if (r10 == r11) goto L_0x006f
            goto L_0x00b6
        L_0x006f:
            androidx.appcompat.widget.AppCompatSpinner$h r10 = new androidx.appcompat.widget.AppCompatSpinner$h
            android.content.Context r3 = r6.f1074b
            r10.<init>(r3, r8, r9)
            android.content.Context r3 = r6.f1074b
            int[] r4 = d.a.m.Spinner
            androidx.appcompat.widget.e1 r1 = androidx.appcompat.widget.e1.G(r3, r8, r4, r9, r1)
            int r3 = d.a.m.Spinner_android_dropDownWidth
            r4 = -2
            int r3 = r1.q(r3, r4)
            r6.f1079g = r3
            int r3 = d.a.m.Spinner_android_popupBackground
            android.graphics.drawable.Drawable r3 = r1.h(r3)
            r10.b(r3)
            int r3 = d.a.m.Spinner_android_prompt
            java.lang.String r3 = r0.w(r3)
            r10.h(r3)
            r1.I()
            r6.f1078f = r10
            androidx.appcompat.widget.AppCompatSpinner$a r1 = new androidx.appcompat.widget.AppCompatSpinner$a
            r1.<init>(r6, r10)
            r6.f1075c = r1
            goto L_0x00b6
        L_0x00a6:
            androidx.appcompat.widget.AppCompatSpinner$f r10 = new androidx.appcompat.widget.AppCompatSpinner$f
            r10.<init>()
            r6.f1078f = r10
            int r1 = d.a.m.Spinner_android_prompt
            java.lang.String r1 = r0.w(r1)
            r10.h(r1)
        L_0x00b6:
            int r10 = d.a.m.Spinner_android_entries
            java.lang.CharSequence[] r10 = r0.y(r10)
            if (r10 == 0) goto L_0x00ce
            android.widget.ArrayAdapter r1 = new android.widget.ArrayAdapter
            r3 = 17367048(0x1090008, float:2.5162948E-38)
            r1.<init>(r7, r3, r10)
            int r7 = d.a.j.support_simple_spinner_dropdown_item
            r1.setDropDownViewResource(r7)
            r6.setAdapter((android.widget.SpinnerAdapter) r1)
        L_0x00ce:
            r0.I()
            r6.f1077e = r11
            android.widget.SpinnerAdapter r7 = r6.f1076d
            if (r7 == 0) goto L_0x00dc
            r6.setAdapter((android.widget.SpinnerAdapter) r7)
            r6.f1076d = r2
        L_0x00dc:
            androidx.appcompat.widget.d r7 = r6.f1073a
            r7.e(r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }

    /* access modifiers changed from: package-private */
    public int a(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i10 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int max = Math.max(0, getSelectedItemPosition());
        int min = Math.min(spinnerAdapter.getCount(), max + 15);
        View view = null;
        int i11 = 0;
        for (int max2 = Math.max(0, max - (15 - (min - max))); max2 < min; max2++) {
            int itemViewType = spinnerAdapter.getItemViewType(max2);
            if (itemViewType != i10) {
                view = null;
                i10 = itemViewType;
            }
            view = spinnerAdapter.getView(max2, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            i11 = Math.max(i11, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return i11;
        }
        drawable.getPadding(this.f1080h);
        Rect rect = this.f1080h;
        return i11 + rect.left + rect.right;
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f1078f.k(d.b(this), d.a(this));
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        d dVar = this.f1073a;
        if (dVar != null) {
            dVar.b();
        }
    }

    public int getDropDownHorizontalOffset() {
        i iVar = this.f1078f;
        return iVar != null ? iVar.c() : super.getDropDownHorizontalOffset();
    }

    public int getDropDownVerticalOffset() {
        i iVar = this.f1078f;
        return iVar != null ? iVar.l() : super.getDropDownVerticalOffset();
    }

    public int getDropDownWidth() {
        return this.f1078f != null ? this.f1079g : super.getDropDownWidth();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final i getInternalPopup() {
        return this.f1078f;
    }

    public Drawable getPopupBackground() {
        i iVar = this.f1078f;
        return iVar != null ? iVar.g() : super.getPopupBackground();
    }

    public Context getPopupContext() {
        return this.f1074b;
    }

    public CharSequence getPrompt() {
        i iVar = this.f1078f;
        return iVar != null ? iVar.f() : super.getPrompt();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public ColorStateList getSupportBackgroundTintList() {
        d dVar = this.f1073a;
        if (dVar != null) {
            return dVar.c();
        }
        return null;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d dVar = this.f1073a;
        if (dVar != null) {
            return dVar.d();
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        i iVar = this.f1078f;
        if (iVar != null && iVar.isShowing()) {
            this.f1078f.dismiss();
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f1078f != null && View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
            setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), a(getAdapter(), getBackground())), View.MeasureSpec.getSize(i10)), getMeasuredHeight());
        }
    }

    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (savedState.f1081a && (viewTreeObserver = getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new b());
        }
    }

    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        i iVar = this.f1078f;
        savedState.f1081a = iVar != null && iVar.isShowing();
        return savedState;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        l0 l0Var = this.f1075c;
        if (l0Var == null || !l0Var.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    public boolean performClick() {
        i iVar = this.f1078f;
        if (iVar == null) {
            return super.performClick();
        }
        if (iVar.isShowing()) {
            return true;
        }
        b();
        return true;
    }

    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.f1077e) {
            this.f1076d = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.f1078f != null) {
            Context context = this.f1074b;
            if (context == null) {
                context = getContext();
            }
            this.f1078f.n(new g(spinnerAdapter, context.getTheme()));
        }
    }

    public void setBackgroundDrawable(@Nullable Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        d dVar = this.f1073a;
        if (dVar != null) {
            dVar.f(drawable);
        }
    }

    public void setBackgroundResource(@DrawableRes int i10) {
        super.setBackgroundResource(i10);
        d dVar = this.f1073a;
        if (dVar != null) {
            dVar.g(i10);
        }
    }

    public void setDropDownHorizontalOffset(int i10) {
        i iVar = this.f1078f;
        if (iVar != null) {
            iVar.j(i10);
            this.f1078f.e(i10);
            return;
        }
        super.setDropDownHorizontalOffset(i10);
    }

    public void setDropDownVerticalOffset(int i10) {
        i iVar = this.f1078f;
        if (iVar != null) {
            iVar.i(i10);
        } else {
            super.setDropDownVerticalOffset(i10);
        }
    }

    public void setDropDownWidth(int i10) {
        if (this.f1078f != null) {
            this.f1079g = i10;
        } else {
            super.setDropDownWidth(i10);
        }
    }

    public void setPopupBackgroundDrawable(Drawable drawable) {
        i iVar = this.f1078f;
        if (iVar != null) {
            iVar.b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    public void setPopupBackgroundResource(@DrawableRes int i10) {
        setPopupBackgroundDrawable(e.a.b(getPopupContext(), i10));
    }

    public void setPrompt(CharSequence charSequence) {
        i iVar = this.f1078f;
        if (iVar != null) {
            iVar.h(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintList(@Nullable ColorStateList colorStateList) {
        d dVar = this.f1073a;
        if (dVar != null) {
            dVar.i(colorStateList);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode mode) {
        d dVar = this.f1073a;
        if (dVar != null) {
            dVar.j(mode);
        }
    }
}
