package androidx.core.view.accessibility;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.OptIn;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.os.BuildCompat;
import androidx.core.view.accessibility.m0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import t.a;

public class f0 {
    public static final int A = 128;
    public static final int B = 256;
    public static final int C = 512;
    public static final int D = 1024;
    public static final int E = 2048;
    public static final int F = 4096;
    public static final int G = 8192;
    public static final int H = 16384;
    public static final int I = 32768;
    public static final int J = 65536;
    public static final int K = 131072;
    public static final int L = 262144;
    public static final int M = 524288;
    public static final int N = 1048576;
    public static final int O = 2097152;
    public static final String P = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT";
    public static final String Q = "ACTION_ARGUMENT_HTML_ELEMENT_STRING";
    public static final String R = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN";
    public static final String S = "ACTION_ARGUMENT_SELECTION_START_INT";
    public static final String T = "ACTION_ARGUMENT_SELECTION_END_INT";
    public static final String U = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE";
    public static final String V = "android.view.accessibility.action.ARGUMENT_ROW_INT";
    public static final String W = "android.view.accessibility.action.ARGUMENT_COLUMN_INT";
    public static final String X = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE";
    public static final String Y = "ACTION_ARGUMENT_MOVE_WINDOW_X";
    public static final String Z = "ACTION_ARGUMENT_MOVE_WINDOW_Y";
    @SuppressLint({"ActionValue"})

    /* renamed from: a0  reason: collision with root package name */
    public static final String f9682a0 = "android.view.accessibility.action.ARGUMENT_PRESS_AND_HOLD_DURATION_MILLIS_INT";

    /* renamed from: b0  reason: collision with root package name */
    public static final int f9683b0 = 1;

    /* renamed from: c0  reason: collision with root package name */
    public static final int f9684c0 = 2;

    /* renamed from: d  reason: collision with root package name */
    private static final String f9685d = "AccessibilityNodeInfo.roleDescription";

    /* renamed from: d0  reason: collision with root package name */
    public static final int f9686d0 = 1;

    /* renamed from: e  reason: collision with root package name */
    private static final String f9687e = "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY";

    /* renamed from: e0  reason: collision with root package name */
    public static final int f9688e0 = 2;

    /* renamed from: f  reason: collision with root package name */
    private static final String f9689f = "androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY";

    /* renamed from: f0  reason: collision with root package name */
    public static final int f9690f0 = 4;

    /* renamed from: g  reason: collision with root package name */
    private static final String f9691g = "androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY";

    /* renamed from: g0  reason: collision with root package name */
    public static final int f9692g0 = 8;

    /* renamed from: h  reason: collision with root package name */
    private static final String f9693h = "androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY";

    /* renamed from: h0  reason: collision with root package name */
    public static final int f9694h0 = 16;

    /* renamed from: i  reason: collision with root package name */
    private static final String f9695i = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY";

    /* renamed from: i0  reason: collision with root package name */
    public static final String f9696i0 = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY";

    /* renamed from: j  reason: collision with root package name */
    private static final String f9697j = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY";

    /* renamed from: j0  reason: collision with root package name */
    public static final String f9698j0 = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX";

    /* renamed from: k  reason: collision with root package name */
    private static final String f9699k = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY";

    /* renamed from: k0  reason: collision with root package name */
    public static final String f9700k0 = "android.core.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH";

    /* renamed from: l  reason: collision with root package name */
    private static final String f9701l = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY";

    /* renamed from: l0  reason: collision with root package name */
    public static final int f9702l0 = 20000;

    /* renamed from: m  reason: collision with root package name */
    private static final String f9703m = "androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY";

    /* renamed from: m0  reason: collision with root package name */
    private static int f9704m0 = 0;

    /* renamed from: n  reason: collision with root package name */
    private static final String f9705n = "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY";

    /* renamed from: o  reason: collision with root package name */
    private static final String f9706o = "androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY";

    /* renamed from: p  reason: collision with root package name */
    private static final int f9707p = 1;

    /* renamed from: q  reason: collision with root package name */
    private static final int f9708q = 2;

    /* renamed from: r  reason: collision with root package name */
    private static final int f9709r = 4;

    /* renamed from: s  reason: collision with root package name */
    private static final int f9710s = 8;

    /* renamed from: t  reason: collision with root package name */
    public static final int f9711t = 1;

    /* renamed from: u  reason: collision with root package name */
    public static final int f9712u = 2;

    /* renamed from: v  reason: collision with root package name */
    public static final int f9713v = 4;

    /* renamed from: w  reason: collision with root package name */
    public static final int f9714w = 8;

    /* renamed from: x  reason: collision with root package name */
    public static final int f9715x = 16;

    /* renamed from: y  reason: collision with root package name */
    public static final int f9716y = 32;

    /* renamed from: z  reason: collision with root package name */
    public static final int f9717z = 64;

    /* renamed from: a  reason: collision with root package name */
    private final AccessibilityNodeInfo f9718a;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

    /* renamed from: b  reason: collision with root package name */
    public int f9719b = -1;

    /* renamed from: c  reason: collision with root package name */
    private int f9720c = -1;

    public static class a {
        public static final a A = new a(2097152, (CharSequence) null, (Class<? extends m0.a>) m0.h.class);
        public static final a B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, 16908342, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
        public static final a C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, 16908343, (CharSequence) null, (m0) null, m0.e.class);
        public static final a D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, 16908344, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
        public static final a E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, 16908345, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
        public static final a F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, 16908346, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
        public static final a G = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, 16908347, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
        @NonNull
        public static final a H;
        @NonNull
        public static final a I;
        @NonNull
        public static final a J;
        @NonNull
        public static final a K;
        public static final a L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, 16908348, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
        public static final a M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, 16908349, (CharSequence) null, (m0) null, m0.f.class);
        public static final a N;
        public static final a O;
        public static final a P;
        @NonNull
        public static final a Q;
        @NonNull
        public static final a R;
        @NonNull
        public static final a S;
        @NonNull
        public static final a T;
        @NonNull
        public static final a U;
        @NonNull
        public static final a V;

        /* renamed from: e  reason: collision with root package name */
        private static final String f9721e = "A11yActionCompat";

        /* renamed from: f  reason: collision with root package name */
        public static final a f9722f = new a(1, (CharSequence) null);

        /* renamed from: g  reason: collision with root package name */
        public static final a f9723g = new a(2, (CharSequence) null);

        /* renamed from: h  reason: collision with root package name */
        public static final a f9724h = new a(4, (CharSequence) null);

        /* renamed from: i  reason: collision with root package name */
        public static final a f9725i = new a(8, (CharSequence) null);

        /* renamed from: j  reason: collision with root package name */
        public static final a f9726j = new a(16, (CharSequence) null);

        /* renamed from: k  reason: collision with root package name */
        public static final a f9727k = new a(32, (CharSequence) null);

        /* renamed from: l  reason: collision with root package name */
        public static final a f9728l = new a(64, (CharSequence) null);

        /* renamed from: m  reason: collision with root package name */
        public static final a f9729m = new a(128, (CharSequence) null);

        /* renamed from: n  reason: collision with root package name */
        public static final a f9730n;

        /* renamed from: o  reason: collision with root package name */
        public static final a f9731o;

        /* renamed from: p  reason: collision with root package name */
        public static final a f9732p;

        /* renamed from: q  reason: collision with root package name */
        public static final a f9733q;

        /* renamed from: r  reason: collision with root package name */
        public static final a f9734r = new a(4096, (CharSequence) null);

        /* renamed from: s  reason: collision with root package name */
        public static final a f9735s = new a(8192, (CharSequence) null);

        /* renamed from: t  reason: collision with root package name */
        public static final a f9736t = new a(16384, (CharSequence) null);

        /* renamed from: u  reason: collision with root package name */
        public static final a f9737u = new a(32768, (CharSequence) null);

        /* renamed from: v  reason: collision with root package name */
        public static final a f9738v = new a(65536, (CharSequence) null);

        /* renamed from: w  reason: collision with root package name */
        public static final a f9739w = new a(131072, (CharSequence) null, (Class<? extends m0.a>) m0.g.class);

        /* renamed from: x  reason: collision with root package name */
        public static final a f9740x = new a(262144, (CharSequence) null);

        /* renamed from: y  reason: collision with root package name */
        public static final a f9741y = new a(524288, (CharSequence) null);

        /* renamed from: z  reason: collision with root package name */
        public static final a f9742z = new a(1048576, (CharSequence) null);

        /* renamed from: a  reason: collision with root package name */
        final Object f9743a;

        /* renamed from: b  reason: collision with root package name */
        private final int f9744b;

        /* renamed from: c  reason: collision with root package name */
        private final Class<? extends m0.a> f9745c;
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})

        /* renamed from: d  reason: collision with root package name */
        protected final m0 f9746d;

        static {
            AccessibilityNodeInfo.AccessibilityAction accessibilityAction = null;
            Class<m0.b> cls = m0.b.class;
            f9730n = new a(256, (CharSequence) null, (Class<? extends m0.a>) cls);
            f9731o = new a(512, (CharSequence) null, (Class<? extends m0.a>) cls);
            Class<m0.c> cls2 = m0.c.class;
            f9732p = new a(1024, (CharSequence) null, (Class<? extends m0.a>) cls2);
            f9733q = new a(2048, (CharSequence) null, (Class<? extends m0.a>) cls2);
            int i10 = Build.VERSION.SDK_INT;
            H = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, 16908358, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            I = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, 16908359, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            J = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, 16908360, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            K = new a(i10 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, 16908361, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            N = new a(i10 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, 16908354, (CharSequence) null, (m0) null, m0.d.class);
            O = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, 16908356, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            P = new a(i10 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, 16908357, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, 16908362, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            R = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, 16908372, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, 16908373, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, 16908374, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            U = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, 16908375, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
            if (i10 >= 33) {
                accessibilityAction = AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS;
            }
            V = new a(accessibilityAction, 16908376, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
        }

        public a(int i10, CharSequence charSequence) {
            this((Object) null, i10, charSequence, (m0) null, (Class<? extends m0.a>) null);
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a(int i10, CharSequence charSequence, m0 m0Var) {
            this((Object) null, i10, charSequence, m0Var, (Class<? extends m0.a>) null);
        }

        private a(int i10, CharSequence charSequence, Class<? extends m0.a> cls) {
            this((Object) null, i10, charSequence, (m0) null, cls);
        }

        a(Object obj) {
            this(obj, 0, (CharSequence) null, (m0) null, (Class<? extends m0.a>) null);
        }

        a(Object obj, int i10, CharSequence charSequence, m0 m0Var, Class<? extends m0.a> cls) {
            this.f9744b = i10;
            this.f9746d = m0Var;
            this.f9743a = obj == null ? new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence) : obj;
            this.f9745c = cls;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        public a a(CharSequence charSequence, m0 m0Var) {
            return new a((Object) null, this.f9744b, charSequence, m0Var, this.f9745c);
        }

        public int b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f9743a).getId();
        }

        public CharSequence c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f9743a).getLabel();
        }

        /* JADX WARNING: Removed duplicated region for block: B:14:0x0025  */
        /* JADX WARNING: Removed duplicated region for block: B:15:0x0028  */
        @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean d(android.view.View r5, android.os.Bundle r6) {
            /*
                r4 = this;
                androidx.core.view.accessibility.m0 r0 = r4.f9746d
                r1 = 0
                if (r0 == 0) goto L_0x0049
                java.lang.Class<? extends androidx.core.view.accessibility.m0$a> r0 = r4.f9745c
                r2 = 0
                if (r0 == 0) goto L_0x0042
                java.lang.Class[] r3 = new java.lang.Class[r1]     // Catch:{ Exception -> 0x0020 }
                java.lang.reflect.Constructor r0 = r0.getDeclaredConstructor(r3)     // Catch:{ Exception -> 0x0020 }
                java.lang.Object[] r1 = new java.lang.Object[r1]     // Catch:{ Exception -> 0x0020 }
                java.lang.Object r0 = r0.newInstance(r1)     // Catch:{ Exception -> 0x0020 }
                androidx.core.view.accessibility.m0$a r0 = (androidx.core.view.accessibility.m0.a) r0     // Catch:{ Exception -> 0x0020 }
                r0.a(r6)     // Catch:{ Exception -> 0x001d }
                r2 = r0
                goto L_0x0042
            L_0x001d:
                r6 = move-exception
                r2 = r0
                goto L_0x0021
            L_0x0020:
                r6 = move-exception
            L_0x0021:
                java.lang.Class<? extends androidx.core.view.accessibility.m0$a> r0 = r4.f9745c
                if (r0 != 0) goto L_0x0028
                java.lang.String r0 = "null"
                goto L_0x002c
            L_0x0028:
                java.lang.String r0 = r0.getName()
            L_0x002c:
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r3 = "Failed to execute command with argument class ViewCommandArgument: "
                r1.append(r3)
                r1.append(r0)
                java.lang.String r0 = r1.toString()
                java.lang.String r1 = "A11yActionCompat"
                android.util.Log.e(r1, r0, r6)
            L_0x0042:
                androidx.core.view.accessibility.m0 r6 = r4.f9746d
                boolean r5 = r6.perform(r5, r2)
                return r5
            L_0x0049:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.core.view.accessibility.f0.a.d(android.view.View, android.os.Bundle):boolean");
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            Object obj2 = this.f9743a;
            Object obj3 = ((a) obj).f9743a;
            return obj2 == null ? obj3 == null : obj2.equals(obj3);
        }

        public int hashCode() {
            Object obj = this.f9743a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }
    }

    @RequiresApi(33)
    private static class b {
        private b() {
        }

        @DoNotInline
        public static AccessibilityNodeInfo.ExtraRenderingInfo a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtraRenderingInfo();
        }

        @DoNotInline
        public static boolean b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        @DoNotInline
        public static void c(AccessibilityNodeInfo accessibilityNodeInfo, boolean z10) {
            accessibilityNodeInfo.setTextSelectable(z10);
        }
    }

    public static class c {

        /* renamed from: b  reason: collision with root package name */
        public static final int f9747b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f9748c = 1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f9749d = 2;

        /* renamed from: a  reason: collision with root package name */
        final Object f9750a;

        c(Object obj) {
            this.f9750a = obj;
        }

        public static c e(int i10, int i11, boolean z10) {
            return new c(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        public static c f(int i10, int i11, boolean z10, int i12) {
            return new c(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }

        public int a() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f9750a).getColumnCount();
        }

        public int b() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f9750a).getRowCount();
        }

        public int c() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f9750a).getSelectionMode();
        }

        public boolean d() {
            return ((AccessibilityNodeInfo.CollectionInfo) this.f9750a).isHierarchical();
        }
    }

    public static class d {

        /* renamed from: a  reason: collision with root package name */
        final Object f9751a;

        d(Object obj) {
            this.f9751a = obj;
        }

        public static d g(int i10, int i11, int i12, int i13, boolean z10) {
            return new d(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10));
        }

        public static d h(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new d(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }

        public int a() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f9751a).getColumnIndex();
        }

        public int b() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f9751a).getColumnSpan();
        }

        public int c() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f9751a).getRowIndex();
        }

        public int d() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f9751a).getRowSpan();
        }

        @Deprecated
        public boolean e() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f9751a).isHeading();
        }

        public boolean f() {
            return ((AccessibilityNodeInfo.CollectionItemInfo) this.f9751a).isSelected();
        }
    }

    public static class e {

        /* renamed from: b  reason: collision with root package name */
        public static final int f9752b = 0;

        /* renamed from: c  reason: collision with root package name */
        public static final int f9753c = 1;

        /* renamed from: d  reason: collision with root package name */
        public static final int f9754d = 2;

        /* renamed from: a  reason: collision with root package name */
        final Object f9755a;

        e(Object obj) {
            this.f9755a = obj;
        }

        public static e e(int i10, float f10, float f11, float f12) {
            return new e(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }

        public float a() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f9755a).getCurrent();
        }

        public float b() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f9755a).getMax();
        }

        public float c() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f9755a).getMin();
        }

        public int d() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f9755a).getType();
        }
    }

    public static final class f {

        /* renamed from: a  reason: collision with root package name */
        final AccessibilityNodeInfo.TouchDelegateInfo f9756a;

        f(@NonNull AccessibilityNodeInfo.TouchDelegateInfo touchDelegateInfo) {
            this.f9756a = touchDelegateInfo;
        }

        public f(@NonNull Map<Region, View> map) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f9756a = new AccessibilityNodeInfo.TouchDelegateInfo(map);
            } else {
                this.f9756a = null;
            }
        }

        @Nullable
        public Region a(@IntRange(from = 0) int i10) {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.f9756a.getRegionAt(i10);
            }
            return null;
        }

        @IntRange(from = 0)
        public int b() {
            if (Build.VERSION.SDK_INT >= 29) {
                return this.f9756a.getRegionCount();
            }
            return 0;
        }

        @Nullable
        public f0 c(@NonNull Region region) {
            AccessibilityNodeInfo a10;
            if (Build.VERSION.SDK_INT < 29 || (a10 = this.f9756a.getTargetForRegion(region)) == null) {
                return null;
            }
            return f0.c2(a10);
        }
    }

    private f0(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f9718a = accessibilityNodeInfo;
    }

    @Deprecated
    public f0(Object obj) {
        this.f9718a = (AccessibilityNodeInfo) obj;
    }

    public static f0 F0() {
        return c2(AccessibilityNodeInfo.obtain());
    }

    public static f0 G0(View view) {
        return c2(AccessibilityNodeInfo.obtain(view));
    }

    public static f0 H0(View view, int i10) {
        return d2(AccessibilityNodeInfo.obtain(view, i10));
    }

    public static f0 I0(f0 f0Var) {
        return c2(AccessibilityNodeInfo.obtain(f0Var.f9718a));
    }

    private SparseArray<WeakReference<ClickableSpan>> N(View view) {
        SparseArray<WeakReference<ClickableSpan>> T2 = T(view);
        if (T2 != null) {
            return T2;
        }
        SparseArray<WeakReference<ClickableSpan>> sparseArray = new SparseArray<>();
        view.setTag(a.e.tag_accessibility_clickable_spans, sparseArray);
        return sparseArray;
    }

    private void Q0(View view) {
        SparseArray<WeakReference<ClickableSpan>> T2 = T(view);
        if (T2 != null) {
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < T2.size(); i10++) {
                if (T2.valueAt(i10).get() == null) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                T2.remove(((Integer) arrayList.get(i11)).intValue());
            }
        }
    }

    private SparseArray<WeakReference<ClickableSpan>> T(View view) {
        return (SparseArray) view.getTag(a.e.tag_accessibility_clickable_spans);
    }

    private void T0(int i10, boolean z10) {
        Bundle E2 = E();
        if (E2 != null) {
            int i11 = E2.getInt(f9693h, 0) & (~i10);
            if (!z10) {
                i10 = 0;
            }
            E2.putInt(f9693h, i10 | i11);
        }
    }

    public static f0 c2(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        return new f0(accessibilityNodeInfo);
    }

    static f0 d2(Object obj) {
        if (obj != null) {
            return new f0(obj);
        }
        return null;
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i10) {
        i(f9697j).add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        i(f9699k).add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        i(f9701l).add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        i(f9695i).add(Integer.valueOf(i10));
    }

    private boolean g0() {
        return !i(f9697j).isEmpty();
    }

    private void h() {
        this.f9718a.getExtras().remove(f9697j);
        this.f9718a.getExtras().remove(f9699k);
        this.f9718a.getExtras().remove(f9701l);
        this.f9718a.getExtras().remove(f9695i);
    }

    private int h0(ClickableSpan clickableSpan, SparseArray<WeakReference<ClickableSpan>> sparseArray) {
        if (sparseArray != null) {
            for (int i10 = 0; i10 < sparseArray.size(); i10++) {
                if (clickableSpan.equals((ClickableSpan) sparseArray.valueAt(i10).get())) {
                    return sparseArray.keyAt(i10);
                }
            }
        }
        int i11 = f9704m0;
        f9704m0 = i11 + 1;
        return i11;
    }

    private List<Integer> i(String str) {
        ArrayList<Integer> integerArrayList = this.f9718a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList arrayList = new ArrayList();
        this.f9718a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private static String o(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case 256:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case 512:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case 1024:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case 16908354:
                return "ACTION_MOVE_WINDOW";
            default:
                switch (i10) {
                    case 16908342:
                        return "ACTION_SHOW_ON_SCREEN";
                    case 16908343:
                        return "ACTION_SCROLL_TO_POSITION";
                    case 16908344:
                        return "ACTION_SCROLL_UP";
                    case 16908345:
                        return "ACTION_SCROLL_LEFT";
                    case 16908346:
                        return "ACTION_SCROLL_DOWN";
                    case 16908347:
                        return "ACTION_SCROLL_RIGHT";
                    case 16908348:
                        return "ACTION_CONTEXT_CLICK";
                    case 16908349:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case 16908356:
                                return "ACTION_SHOW_TOOLTIP";
                            case 16908357:
                                return "ACTION_HIDE_TOOLTIP";
                            case 16908358:
                                return "ACTION_PAGE_UP";
                            case 16908359:
                                return "ACTION_PAGE_DOWN";
                            case 16908360:
                                return "ACTION_PAGE_LEFT";
                            case 16908361:
                                return "ACTION_PAGE_RIGHT";
                            case 16908362:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case 16908372:
                                        return "ACTION_IME_ENTER";
                                    case 16908373:
                                        return "ACTION_DRAG_START";
                                    case 16908374:
                                        return "ACTION_DRAG_DROP";
                                    case 16908375:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private boolean r(int i10) {
        Bundle E2 = E();
        return E2 != null && (E2.getInt(f9693h, 0) & i10) == i10;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public static ClickableSpan[] x(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    public CharSequence A() {
        return this.f9718a.getContentDescription();
    }

    public boolean A0() {
        return this.f9718a.isSelected();
    }

    public void A1(CharSequence charSequence) {
        this.f9718a.setPackageName(charSequence);
    }

    public int B() {
        return this.f9718a.getDrawingOrder();
    }

    public boolean B0() {
        return Build.VERSION.SDK_INT >= 26 ? this.f9718a.isShowingHintText() : r(4);
    }

    public void B1(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9718a.setPaneTitle(charSequence);
        } else {
            this.f9718a.getExtras().putCharSequence(f9687e, charSequence);
        }
    }

    public CharSequence C() {
        return this.f9718a.getError();
    }

    public boolean C0() {
        return Build.VERSION.SDK_INT >= 29 ? this.f9718a.isTextEntryKey() : r(8);
    }

    public void C1(View view) {
        this.f9719b = -1;
        this.f9718a.setParent(view);
    }

    @Nullable
    public AccessibilityNodeInfo.ExtraRenderingInfo D() {
        if (Build.VERSION.SDK_INT >= 33) {
            return b.a(this.f9718a);
        }
        return null;
    }

    public boolean D0() {
        if (Build.VERSION.SDK_INT >= 33) {
            return b.b(this.f9718a);
        }
        return false;
    }

    public void D1(View view, int i10) {
        this.f9719b = i10;
        this.f9718a.setParent(view, i10);
    }

    public Bundle E() {
        return this.f9718a.getExtras();
    }

    public boolean E0() {
        return this.f9718a.isVisibleToUser();
    }

    public void E1(boolean z10) {
        this.f9718a.setPassword(z10);
    }

    @Nullable
    public CharSequence F() {
        return Build.VERSION.SDK_INT >= 26 ? this.f9718a.getHintText() : this.f9718a.getExtras().getCharSequence(f9691g);
    }

    public void F1(e eVar) {
        this.f9718a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) eVar.f9755a);
    }

    @Deprecated
    public Object G() {
        return this.f9718a;
    }

    public void G1(@Nullable CharSequence charSequence) {
        this.f9718a.getExtras().putCharSequence(f9685d, charSequence);
    }

    public int H() {
        return this.f9718a.getInputType();
    }

    public void H1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9718a.setScreenReaderFocusable(z10);
        } else {
            T0(1, z10);
        }
    }

    public f0 I() {
        return d2(this.f9718a.getLabelFor());
    }

    public void I1(boolean z10) {
        this.f9718a.setScrollable(z10);
    }

    public f0 J() {
        return d2(this.f9718a.getLabeledBy());
    }

    public boolean J0(int i10) {
        return this.f9718a.performAction(i10);
    }

    public void J1(boolean z10) {
        this.f9718a.setSelected(z10);
    }

    public int K() {
        return this.f9718a.getLiveRegion();
    }

    public boolean K0(int i10, Bundle bundle) {
        return this.f9718a.performAction(i10, bundle);
    }

    public void K1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f9718a.setShowingHintText(z10);
        } else {
            T0(4, z10);
        }
    }

    public int L() {
        return this.f9718a.getMaxTextLength();
    }

    public void L0() {
        this.f9718a.recycle();
    }

    public void L1(View view) {
        this.f9720c = -1;
        this.f9718a.setSource(view);
    }

    public int M() {
        return this.f9718a.getMovementGranularities();
    }

    public boolean M0() {
        return this.f9718a.refresh();
    }

    public void M1(View view, int i10) {
        this.f9720c = i10;
        this.f9718a.setSource(view, i10);
    }

    public boolean N0(a aVar) {
        return this.f9718a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f9743a);
    }

    public void N1(@Nullable CharSequence charSequence) {
        if (BuildCompat.h()) {
            this.f9718a.setStateDescription(charSequence);
        } else {
            this.f9718a.getExtras().putCharSequence(f9705n, charSequence);
        }
    }

    public CharSequence O() {
        return this.f9718a.getPackageName();
    }

    public boolean O0(View view) {
        return this.f9718a.removeChild(view);
    }

    public void O1(CharSequence charSequence) {
        this.f9718a.setText(charSequence);
    }

    @Nullable
    public CharSequence P() {
        return Build.VERSION.SDK_INT >= 28 ? this.f9718a.getPaneTitle() : this.f9718a.getExtras().getCharSequence(f9687e);
    }

    public boolean P0(View view, int i10) {
        return this.f9718a.removeChild(view, i10);
    }

    public void P1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f9718a.setTextEntryKey(z10);
        } else {
            T0(8, z10);
        }
    }

    public f0 Q() {
        return d2(this.f9718a.getParent());
    }

    public void Q1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 33) {
            b.c(this.f9718a, z10);
        }
    }

    public e R() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = this.f9718a.getRangeInfo();
        if (rangeInfo != null) {
            return new e(rangeInfo);
        }
        return null;
    }

    public void R0(boolean z10) {
        this.f9718a.setAccessibilityFocused(z10);
    }

    public void R1(int i10, int i11) {
        this.f9718a.setTextSelection(i10, i11);
    }

    @Nullable
    public CharSequence S() {
        return this.f9718a.getExtras().getCharSequence(f9685d);
    }

    public void S0(@NonNull List<String> list) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f9718a.setAvailableExtraData(list);
        }
    }

    public void S1(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9718a.setTooltipText(charSequence);
        } else {
            this.f9718a.getExtras().putCharSequence(f9689f, charSequence);
        }
    }

    public void T1(@NonNull f fVar) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.f9718a.setTouchDelegateInfo(fVar.f9756a);
        }
    }

    @Nullable
    public CharSequence U() {
        return BuildCompat.h() ? this.f9718a.getStateDescription() : this.f9718a.getExtras().getCharSequence(f9705n);
    }

    @Deprecated
    public void U0(Rect rect) {
        this.f9718a.setBoundsInParent(rect);
    }

    public void U1(View view) {
        this.f9718a.setTraversalAfter(view);
    }

    public CharSequence V() {
        if (!g0()) {
            return this.f9718a.getText();
        }
        List<Integer> i10 = i(f9697j);
        List<Integer> i11 = i(f9699k);
        List<Integer> i12 = i(f9701l);
        List<Integer> i13 = i(f9695i);
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f9718a.getText(), 0, this.f9718a.getText().length()));
        for (int i14 = 0; i14 < i10.size(); i14++) {
            spannableString.setSpan(new a(i13.get(i14).intValue(), this, E().getInt(f9703m)), i10.get(i14).intValue(), i11.get(i14).intValue(), i12.get(i14).intValue());
        }
        return spannableString;
    }

    public void V0(Rect rect) {
        this.f9718a.setBoundsInScreen(rect);
    }

    public void V1(View view, int i10) {
        this.f9718a.setTraversalAfter(view, i10);
    }

    public int W() {
        return this.f9718a.getTextSelectionEnd();
    }

    public void W0(boolean z10) {
        this.f9718a.setCanOpenPopup(z10);
    }

    public void W1(View view) {
        this.f9718a.setTraversalBefore(view);
    }

    public int X() {
        return this.f9718a.getTextSelectionStart();
    }

    public void X0(boolean z10) {
        this.f9718a.setCheckable(z10);
    }

    public void X1(View view, int i10) {
        this.f9718a.setTraversalBefore(view, i10);
    }

    @Nullable
    public CharSequence Y() {
        return Build.VERSION.SDK_INT >= 28 ? this.f9718a.getTooltipText() : this.f9718a.getExtras().getCharSequence(f9689f);
    }

    public void Y0(boolean z10) {
        this.f9718a.setChecked(z10);
    }

    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    public void Y1(@Nullable String str) {
        if (BuildCompat.k()) {
            this.f9718a.setUniqueId(str);
        } else {
            this.f9718a.getExtras().putString(f9706o, str);
        }
    }

    @Nullable
    public f Z() {
        AccessibilityNodeInfo.TouchDelegateInfo a10;
        if (Build.VERSION.SDK_INT < 29 || (a10 = this.f9718a.getTouchDelegateInfo()) == null) {
            return null;
        }
        return new f(a10);
    }

    public void Z0(CharSequence charSequence) {
        this.f9718a.setClassName(charSequence);
    }

    public void Z1(String str) {
        this.f9718a.setViewIdResourceName(str);
    }

    public void a(int i10) {
        this.f9718a.addAction(i10);
    }

    public f0 a0() {
        return d2(this.f9718a.getTraversalAfter());
    }

    public void a1(boolean z10) {
        this.f9718a.setClickable(z10);
    }

    public void a2(boolean z10) {
        this.f9718a.setVisibleToUser(z10);
    }

    public void b(a aVar) {
        this.f9718a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f9743a);
    }

    public f0 b0() {
        return d2(this.f9718a.getTraversalBefore());
    }

    public void b1(Object obj) {
        this.f9718a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((c) obj).f9750a);
    }

    public AccessibilityNodeInfo b2() {
        return this.f9718a;
    }

    public void c(View view) {
        this.f9718a.addChild(view);
    }

    @OptIn(markerClass = {BuildCompat.PrereleaseSdkCheck.class})
    @Nullable
    public String c0() {
        return BuildCompat.k() ? this.f9718a.getUniqueId() : this.f9718a.getExtras().getString(f9706o);
    }

    public void c1(Object obj) {
        this.f9718a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((d) obj).f9751a);
    }

    public void d(View view, int i10) {
        this.f9718a.addChild(view, i10);
    }

    public String d0() {
        return this.f9718a.getViewIdResourceName();
    }

    public void d1(CharSequence charSequence) {
        this.f9718a.setContentDescription(charSequence);
    }

    public n0 e0() {
        return n0.v(this.f9718a.getWindow());
    }

    public void e1(boolean z10) {
        this.f9718a.setContentInvalid(z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f9718a;
        if (accessibilityNodeInfo == null) {
            if (f0Var.f9718a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(f0Var.f9718a)) {
            return false;
        }
        return this.f9720c == f0Var.f9720c && this.f9719b == f0Var.f9719b;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public void f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            h();
            Q0(view);
            ClickableSpan[] x10 = x(charSequence);
            if (x10 != null && x10.length > 0) {
                E().putInt(f9703m, a.e.accessibility_action_clickable_span);
                SparseArray<WeakReference<ClickableSpan>> N2 = N(view);
                for (int i10 = 0; i10 < x10.length; i10++) {
                    int h02 = h0(x10[i10], N2);
                    N2.put(h02, new WeakReference(x10[i10]));
                    e(x10[i10], (Spanned) charSequence, h02);
                }
            }
        }
    }

    public int f0() {
        return this.f9718a.getWindowId();
    }

    public void f1(boolean z10) {
        this.f9718a.setContextClickable(z10);
    }

    public boolean g() {
        return this.f9718a.canOpenPopup();
    }

    public void g1(boolean z10) {
        this.f9718a.setDismissable(z10);
    }

    public void h1(int i10) {
        this.f9718a.setDrawingOrder(i10);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f9718a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public boolean i0() {
        return this.f9718a.isAccessibilityFocused();
    }

    public void i1(boolean z10) {
        this.f9718a.setEditable(z10);
    }

    public List<f0> j(String str) {
        ArrayList arrayList = new ArrayList();
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByText = this.f9718a.findAccessibilityNodeInfosByText(str);
        int size = findAccessibilityNodeInfosByText.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(c2(findAccessibilityNodeInfosByText.get(i10)));
        }
        return arrayList;
    }

    public boolean j0() {
        return this.f9718a.isCheckable();
    }

    public void j1(boolean z10) {
        this.f9718a.setEnabled(z10);
    }

    public List<f0> k(String str) {
        List<AccessibilityNodeInfo> findAccessibilityNodeInfosByViewId = this.f9718a.findAccessibilityNodeInfosByViewId(str);
        ArrayList arrayList = new ArrayList();
        for (AccessibilityNodeInfo c22 : findAccessibilityNodeInfosByViewId) {
            arrayList.add(c2(c22));
        }
        return arrayList;
    }

    public boolean k0() {
        return this.f9718a.isChecked();
    }

    public void k1(CharSequence charSequence) {
        this.f9718a.setError(charSequence);
    }

    public f0 l(int i10) {
        return d2(this.f9718a.findFocus(i10));
    }

    public boolean l0() {
        return this.f9718a.isClickable();
    }

    public void l1(boolean z10) {
        this.f9718a.setFocusable(z10);
    }

    public f0 m(int i10) {
        return d2(this.f9718a.focusSearch(i10));
    }

    public boolean m0() {
        return this.f9718a.isContentInvalid();
    }

    public void m1(boolean z10) {
        this.f9718a.setFocused(z10);
    }

    public List<a> n() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f9718a.getActionList();
        if (actionList == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    public boolean n0() {
        return this.f9718a.isContextClickable();
    }

    public void n1(boolean z10) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f9718a.setHeading(z10);
        } else {
            T0(2, z10);
        }
    }

    public boolean o0() {
        return this.f9718a.isDismissable();
    }

    public void o1(@Nullable CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f9718a.setHintText(charSequence);
        } else {
            this.f9718a.getExtras().putCharSequence(f9691g, charSequence);
        }
    }

    @Deprecated
    public int p() {
        return this.f9718a.getActions();
    }

    public boolean p0() {
        return this.f9718a.isEditable();
    }

    public void p1(boolean z10) {
        this.f9718a.setImportantForAccessibility(z10);
    }

    @NonNull
    public List<String> q() {
        return Build.VERSION.SDK_INT >= 26 ? this.f9718a.getAvailableExtraData() : Collections.emptyList();
    }

    public boolean q0() {
        return this.f9718a.isEnabled();
    }

    public void q1(int i10) {
        this.f9718a.setInputType(i10);
    }

    public boolean r0() {
        return this.f9718a.isFocusable();
    }

    public void r1(View view) {
        this.f9718a.setLabelFor(view);
    }

    @Deprecated
    public void s(Rect rect) {
        this.f9718a.getBoundsInParent(rect);
    }

    public boolean s0() {
        return this.f9718a.isFocused();
    }

    public void s1(View view, int i10) {
        this.f9718a.setLabelFor(view, i10);
    }

    public void t(Rect rect) {
        this.f9718a.getBoundsInScreen(rect);
    }

    public boolean t0() {
        if (Build.VERSION.SDK_INT >= 28) {
            return this.f9718a.isHeading();
        }
        if (r(2)) {
            return true;
        }
        d z10 = z();
        return z10 != null && z10.e();
    }

    public void t1(View view) {
        this.f9718a.setLabeledBy(view);
    }

    @NonNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        s(rect);
        sb2.append("; boundsInParent: " + rect);
        t(rect);
        sb2.append("; boundsInScreen: " + rect);
        sb2.append("; packageName: ");
        sb2.append(O());
        sb2.append("; className: ");
        sb2.append(w());
        sb2.append("; text: ");
        sb2.append(V());
        sb2.append("; contentDescription: ");
        sb2.append(A());
        sb2.append("; viewId: ");
        sb2.append(d0());
        sb2.append("; uniqueId: ");
        sb2.append(c0());
        sb2.append("; checkable: ");
        sb2.append(j0());
        sb2.append("; checked: ");
        sb2.append(k0());
        sb2.append("; focusable: ");
        sb2.append(r0());
        sb2.append("; focused: ");
        sb2.append(s0());
        sb2.append("; selected: ");
        sb2.append(A0());
        sb2.append("; clickable: ");
        sb2.append(l0());
        sb2.append("; longClickable: ");
        sb2.append(v0());
        sb2.append("; enabled: ");
        sb2.append(q0());
        sb2.append("; password: ");
        sb2.append(x0());
        sb2.append("; scrollable: " + z0());
        sb2.append("; [");
        List<a> n10 = n();
        for (int i10 = 0; i10 < n10.size(); i10++) {
            a aVar = n10.get(i10);
            String o10 = o(aVar.b());
            if (o10.equals("ACTION_UNKNOWN") && aVar.c() != null) {
                o10 = aVar.c().toString();
            }
            sb2.append(o10);
            if (i10 != n10.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    public f0 u(int i10) {
        return d2(this.f9718a.getChild(i10));
    }

    public boolean u0() {
        return this.f9718a.isImportantForAccessibility();
    }

    public void u1(View view, int i10) {
        this.f9718a.setLabeledBy(view, i10);
    }

    public int v() {
        return this.f9718a.getChildCount();
    }

    public boolean v0() {
        return this.f9718a.isLongClickable();
    }

    public void v1(int i10) {
        this.f9718a.setLiveRegion(i10);
    }

    public CharSequence w() {
        return this.f9718a.getClassName();
    }

    public boolean w0() {
        return this.f9718a.isMultiLine();
    }

    public void w1(boolean z10) {
        this.f9718a.setLongClickable(z10);
    }

    public boolean x0() {
        return this.f9718a.isPassword();
    }

    public void x1(int i10) {
        this.f9718a.setMaxTextLength(i10);
    }

    public c y() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.f9718a.getCollectionInfo();
        if (collectionInfo != null) {
            return new c(collectionInfo);
        }
        return null;
    }

    public boolean y0() {
        return Build.VERSION.SDK_INT >= 28 ? this.f9718a.isScreenReaderFocusable() : r(1);
    }

    public void y1(int i10) {
        this.f9718a.setMovementGranularities(i10);
    }

    public d z() {
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = this.f9718a.getCollectionItemInfo();
        if (collectionItemInfo != null) {
            return new d(collectionItemInfo);
        }
        return null;
    }

    public boolean z0() {
        return this.f9718a.isScrollable();
    }

    public void z1(boolean z10) {
        this.f9718a.setMultiLine(z10);
    }
}
