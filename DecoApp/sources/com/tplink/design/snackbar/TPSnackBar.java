package com.tplink.design.snackbar;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.design.util.accessibility.g;
import gm.l;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pb.b;
import sb.d;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 N2\u00020\u0001:\u0002\u0006OB\u0019\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\bG\u0010HB\u0002\b\u0012\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\t\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u00102\u001a\u000200\u0012\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0003\u0010\u001f\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010#\u001a\u0004\u0018\u00010 \u0012\n\b\u0003\u0010%\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010-\u001a\u00020\r\u0012\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u00104\u001a\u000200\u0012\b\b\u0002\u00106\u001a\u00020\r\u0012\b\b\u0002\u00108\u001a\u000200\u0012\b\b\u0002\u0010:\u001a\u000200\u0012\u0010\b\u0002\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010;\u0012\n\b\u0002\u0010C\u001a\u0004\u0018\u00010I¢\u0006\u0004\bG\u0010JB\u0011\b\u0012\u0012\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bG\u0010MJ\b\u0010\u0003\u001a\u00020\u0002H\u0003J\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\u00020\t8\u0002X\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0018\u0010\u0014\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000fR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u000fR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u000fR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u000fR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u000fR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010%\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\u000fR\u001e\u0010)\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\f\n\u0004\b&\u0010\u000f\u0012\u0004\b'\u0010(R\u001c\u0010-\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\f\n\u0004\b*\u0010+\u0012\u0004\b,\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010\u000fR\u0016\u00102\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u00101R\u0016\u00104\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u00101R\u0016\u00106\u001a\u00020\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010+R\u0016\u00108\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00101R\u0016\u0010:\u001a\u0002008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00101R\u001e\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00020@\u0018\u00010?8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010F\u001a\u00020@8\u0002@\u0002X.¢\u0006\u0006\n\u0004\bD\u0010E¨\u0006P"}, d2 = {"Lcom/tplink/design/snackbar/TPSnackBar;", "", "Lkotlin/d1;", "k", "q", "Landroid/view/View;", "a", "Landroid/view/View;", "parent", "", "b", "Ljava/lang/CharSequence;", "content", "", "c", "Ljava/lang/Integer;", "contentColor", "d", "contentIconRes", "e", "contentIconTint", "f", "actionText", "g", "actionIconRes", "h", "actionIconDesRes", "i", "actionColor", "j", "backgroundRes", "backgroundColor", "Landroid/graphics/PorterDuff$Mode;", "l", "Landroid/graphics/PorterDuff$Mode;", "backgroundTintMode", "m", "anchorViewId", "n", "getAnimMode$annotations", "()V", "animMode", "o", "I", "getDuration$annotations", "duration", "p", "maxLines", "", "Z", "actionIconShowTop", "r", "showTop", "s", "topMargin", "t", "belowActionBar", "u", "vertical", "Lkotlin/Function0;", "v", "Lgm/a;", "onClick", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;", "Lcom/google/android/material/snackbar/Snackbar;", "w", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;", "callback", "x", "Lcom/google/android/material/snackbar/Snackbar;", "snackBar", "<init>", "(Landroid/view/View;Ljava/lang/CharSequence;)V", "Lcom/google/android/material/snackbar/Snackbar$a;", "(Landroid/view/View;Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/PorterDuff$Mode;Ljava/lang/Integer;Ljava/lang/Integer;ILjava/lang/Integer;ZIZZLgm/a;Lcom/google/android/material/snackbar/Snackbar$a;)V", "Lcom/tplink/design/snackbar/TPSnackBar$a;", "builder", "(Lcom/tplink/design/snackbar/TPSnackBar$a;)V", "y", "Companion", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
public final class TPSnackBar {
    /* access modifiers changed from: private */
    @NotNull
    public static final BaseTransientBottomBar.BaseCallback<Snackbar> A = new c();
    @NotNull
    private static final BaseTransientBottomBar.BaseCallback<Snackbar> B = new b();
    private static sb.c C;
    @NotNull

    /* renamed from: y  reason: collision with root package name */
    public static final Companion f46707y = new Companion((u) null);
    /* access modifiers changed from: private */

    /* renamed from: z  reason: collision with root package name */
    public static boolean f46708z;
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final View f46709a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final CharSequence f46710b;
    @Nullable
    @ColorInt

    /* renamed from: c  reason: collision with root package name */
    private Integer f46711c;
    @Nullable
    @DrawableRes

    /* renamed from: d  reason: collision with root package name */
    private Integer f46712d;
    @Nullable
    @ColorInt

    /* renamed from: e  reason: collision with root package name */
    private Integer f46713e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private CharSequence f46714f;
    @Nullable
    @DrawableRes

    /* renamed from: g  reason: collision with root package name */
    private Integer f46715g;
    @Nullable
    @StringRes

    /* renamed from: h  reason: collision with root package name */
    private Integer f46716h;
    @Nullable
    @ColorInt

    /* renamed from: i  reason: collision with root package name */
    private Integer f46717i;
    @Nullable
    @DrawableRes

    /* renamed from: j  reason: collision with root package name */
    private Integer f46718j;
    @Nullable
    @ColorInt

    /* renamed from: k  reason: collision with root package name */
    private Integer f46719k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private PorterDuff.Mode f46720l;
    @Nullable
    @IdRes

    /* renamed from: m  reason: collision with root package name */
    private Integer f46721m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private Integer f46722n;

    /* renamed from: o  reason: collision with root package name */
    private int f46723o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    private Integer f46724p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f46725q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f46726r;

    /* renamed from: s  reason: collision with root package name */
    private int f46727s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f46728t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f46729u;
    @Nullable

    /* renamed from: v  reason: collision with root package name */
    private gm.a<d1> f46730v;
    @Nullable

    /* renamed from: w  reason: collision with root package name */
    private BaseTransientBottomBar.BaseCallback<Snackbar> f46731w;
    /* access modifiers changed from: private */

    /* renamed from: x  reason: collision with root package name */
    public Snackbar f46732x;

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b!\u0010\"J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J5\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u001b\b\u0002\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\fH\u0007J5\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u001b\b\u0002\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\fH\u0007J\u0018\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0006H\u0007J$\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u0015H\u0007J&\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0007R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001e\u001a\u00020\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00040\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b \u0010\u001c¨\u0006#"}, d2 = {"Lcom/tplink/design/snackbar/TPSnackBar$Companion;", "", "Lcom/tplink/design/snackbar/TPSnackBar$a;", "builder", "Lcom/google/android/material/snackbar/Snackbar;", "c", "Landroid/view/View;", "parent", "", "content", "Lkotlin/Function1;", "Lkotlin/d1;", "Lkotlin/ExtensionFunctionType;", "block", "b", "k", "root", "h", "Landroid/app/Dialog;", "dialog", "", "", "anchorId", "f", "topOffsetView", "g", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;", "autoFocusCallback", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;", "", "forceDismiss", "Z", "utilCallback", "<init>", "()V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(u uVar) {
            this();
        }

        /* JADX WARNING: Removed duplicated region for block: B:23:0x005a  */
        /* JADX WARNING: Removed duplicated region for block: B:24:0x005e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final com.google.android.material.snackbar.Snackbar c(com.tplink.design.snackbar.TPSnackBar.a r6) {
            /*
                r5 = this;
                com.tplink.design.snackbar.TPSnackBar r0 = r6.a()
                boolean r1 = r6.u()
                r2 = 0
                java.lang.String r3 = "snackBar"
                if (r1 == 0) goto L_0x0023
                r6 = 1
                com.tplink.design.snackbar.TPSnackBar.f46708z = r6
                com.google.android.material.snackbar.Snackbar r6 = r0.f46732x
                if (r6 != 0) goto L_0x001b
                kotlin.jvm.internal.f0.S(r3)
                r6 = r2
            L_0x001b:
                com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback r1 = com.tplink.design.snackbar.TPSnackBar.A
                r6.u(r1)
                goto L_0x0051
            L_0x0023:
                boolean r1 = com.tplink.design.snackbar.TPSnackBar.f46708z
                if (r1 == 0) goto L_0x0051
                com.google.android.material.snackbar.Snackbar$a r1 = r6.n()
                if (r1 == 0) goto L_0x003c
                com.google.android.material.snackbar.Snackbar r4 = r0.f46732x
                if (r4 != 0) goto L_0x0039
                kotlin.jvm.internal.f0.S(r3)
                r4 = r2
            L_0x0039:
                r1.b(r4)
            L_0x003c:
                com.google.android.material.snackbar.Snackbar$a r6 = r6.n()
                if (r6 == 0) goto L_0x0054
                com.google.android.material.snackbar.Snackbar r1 = r0.f46732x
                if (r1 != 0) goto L_0x004c
                kotlin.jvm.internal.f0.S(r3)
                r1 = r2
            L_0x004c:
                r4 = 3
                r6.a(r1, r4)
                goto L_0x0054
            L_0x0051:
                r0.q()
            L_0x0054:
                com.google.android.material.snackbar.Snackbar r6 = r0.f46732x
                if (r6 != 0) goto L_0x005e
                kotlin.jvm.internal.f0.S(r3)
                goto L_0x005f
            L_0x005e:
                r2 = r6
            L_0x005f:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.snackbar.TPSnackBar.Companion.c(com.tplink.design.snackbar.TPSnackBar$a):com.google.android.material.snackbar.Snackbar");
        }

        public static /* synthetic */ Snackbar d(Companion companion, View view, CharSequence charSequence, l lVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                lVar = null;
            }
            return companion.b(view, charSequence, lVar);
        }

        public static /* synthetic */ void i(Companion companion, Dialog dialog, String str, View view, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                view = null;
            }
            companion.g(dialog, str, view);
        }

        public static /* synthetic */ Snackbar l(Companion companion, View view, CharSequence charSequence, l lVar, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                lVar = null;
            }
            return companion.k(view, charSequence, lVar);
        }

        @JvmStatic
        @NotNull
        @JvmOverloads
        public final Snackbar a(@NotNull View view, @NotNull CharSequence charSequence) {
            f0.p(view, "parent");
            f0.p(charSequence, "content");
            return d(this, view, charSequence, (l) null, 4, (Object) null);
        }

        @JvmStatic
        @NotNull
        @JvmOverloads
        public final Snackbar b(@NotNull View view, @NotNull CharSequence charSequence, @Nullable l<? super a, d1> lVar) {
            a aVar;
            f0.p(view, "parent");
            f0.p(charSequence, "content");
            if (lVar == null) {
                aVar = new a(view, charSequence);
            } else {
                a aVar2 = new a(view, charSequence);
                lVar.invoke(aVar2);
                aVar = aVar2;
            }
            return c(aVar);
        }

        @JvmStatic
        @JvmOverloads
        public final void e(@Nullable Dialog dialog, @NotNull String str) {
            f0.p(str, "content");
            i(this, dialog, str, (View) null, 4, (Object) null);
        }

        @JvmStatic
        public final void f(@Nullable Dialog dialog, @NotNull String str, @IdRes int i10) {
            f0.p(str, "content");
            if (dialog != null) {
                Window window = dialog.getWindow();
                f0.m(window);
                View decorView = window.getDecorView();
                f0.o(decorView, "dialog.window!!.decorView");
                b(decorView, str, new TPSnackBar$Companion$showTopActionSnackBar$2(i10));
            }
        }

        @JvmStatic
        @JvmOverloads
        public final void g(@Nullable Dialog dialog, @NotNull String str, @Nullable View view) {
            f0.p(str, "content");
            if (dialog != null) {
                Window window = dialog.getWindow();
                f0.m(window);
                View decorView = window.getDecorView();
                f0.o(decorView, "dialog.window!!.decorView");
                b(decorView, str, new TPSnackBar$Companion$showTopActionSnackBar$3(view));
            }
        }

        @JvmStatic
        public final void h(@NotNull CharSequence charSequence, @NotNull View view) {
            f0.p(charSequence, "content");
            f0.p(view, "root");
            b(view, charSequence, TPSnackBar$Companion$showTopActionSnackBar$1.f46733a);
        }

        @JvmStatic
        @NotNull
        @JvmOverloads
        public final Snackbar j(@NotNull View view, @NotNull CharSequence charSequence) {
            f0.p(view, "parent");
            f0.p(charSequence, "content");
            return l(this, view, charSequence, (l) null, 4, (Object) null);
        }

        @JvmStatic
        @NotNull
        @JvmOverloads
        public final Snackbar k(@NotNull View view, @NotNull CharSequence charSequence, @Nullable l<? super a, d1> lVar) {
            a aVar;
            f0.p(view, "parent");
            f0.p(charSequence, "content");
            if (lVar == null) {
                aVar = new a(view, charSequence);
                aVar.W(true);
            } else {
                a aVar2 = new a(view, charSequence);
                lVar.invoke(aVar2);
                aVar2.W(true);
                aVar = aVar2;
            }
            return c(aVar);
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\bm\u0010nJ\u0006\u0010\u0003\u001a\u00020\u0002R\u0017\u0010\b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR$\u0010\u0016\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001a\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0011\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R$\u0010\u001e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013\"\u0004\b\u001d\u0010\u0015R$\u0010\"\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010!R$\u0010%\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b#\u0010\u0011\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b$\u0010\u0015R$\u0010(\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0011\u001a\u0004\b\u0010\u0010\u0013\"\u0004\b'\u0010\u0015R$\u0010+\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0011\u001a\u0004\b\n\u0010\u0013\"\u0004\b*\u0010\u0015R$\u0010/\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0011\u001a\u0004\b-\u0010\u0013\"\u0004\b.\u0010\u0015R$\u00101\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b-\u0010\u0011\u001a\u0004\b,\u0010\u0013\"\u0004\b0\u0010\u0015R$\u00108\u001a\u0004\u0018\u0001028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b3\u00105\"\u0004\b6\u00107R$\u0010;\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b9\u0010\u0011\u001a\u0004\b#\u0010\u0013\"\u0004\b:\u0010\u0015R*\u0010@\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b<\u0010\u0011\u0012\u0004\b>\u0010?\u001a\u0004\b&\u0010\u0013\"\u0004\b=\u0010\u0015R(\u0010F\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0018\n\u0004\b\f\u00100\u0012\u0004\bE\u0010?\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010I\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0011\u001a\u0004\bG\u0010\u0013\"\u0004\bH\u0010\u0015R\"\u0010O\u001a\u00020J8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010K\u001a\u0004\b\u001b\u0010L\"\u0004\bM\u0010NR\"\u0010R\u001a\u00020J8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010K\u001a\u0004\bP\u0010L\"\u0004\bQ\u0010NR\"\u0010U\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bA\u00100\u001a\u0004\bS\u0010B\"\u0004\bT\u0010DR\"\u0010X\u001a\u00020J8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bV\u0010K\u001a\u0004\b9\u0010L\"\u0004\bW\u0010NR\"\u0010\\\u001a\u00020J8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bY\u0010K\u001a\u0004\bZ\u0010L\"\u0004\b[\u0010NR*\u0010d\u001a\n\u0012\u0004\u0012\u00020^\u0018\u00010]8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bG\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR$\u0010j\u001a\u0004\u0018\u00010e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b`\u0010f\u001a\u0004\b<\u0010g\"\u0004\bh\u0010iR\"\u0010l\u001a\u00020J8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010K\u001a\u0004\bY\u0010L\"\u0004\bk\u0010N¨\u0006o"}, d2 = {"Lcom/tplink/design/snackbar/TPSnackBar$a;", "", "Lcom/tplink/design/snackbar/TPSnackBar;", "a", "Landroid/view/View;", "Landroid/view/View;", "x", "()Landroid/view/View;", "parent", "", "b", "Ljava/lang/CharSequence;", "o", "()Ljava/lang/CharSequence;", "content", "", "c", "Ljava/lang/Integer;", "p", "()Ljava/lang/Integer;", "N", "(Ljava/lang/Integer;)V", "contentColor", "d", "q", "O", "contentIconRes", "e", "r", "P", "contentIconTint", "f", "F", "(Ljava/lang/CharSequence;)V", "actionText", "g", "D", "actionIconRes", "h", "C", "actionIconDesRes", "i", "B", "actionColor", "j", "k", "J", "backgroundRes", "I", "backgroundColor", "Landroid/graphics/PorterDuff$Mode;", "l", "Landroid/graphics/PorterDuff$Mode;", "()Landroid/graphics/PorterDuff$Mode;", "K", "(Landroid/graphics/PorterDuff$Mode;)V", "backgroundTintMode", "m", "G", "anchorViewId", "n", "H", "getAnimMode$annotations", "()V", "animMode", "s", "()I", "Q", "(I)V", "getDuration$annotations", "duration", "v", "S", "maxLines", "", "Z", "()Z", "E", "(Z)V", "actionIconShowTop", "y", "U", "showTop", "z", "V", "topMargin", "t", "L", "belowActionBar", "u", "A", "W", "vertical", "Lkotlin/Function0;", "Lkotlin/d1;", "Lgm/a;", "w", "()Lgm/a;", "T", "(Lgm/a;)V", "onClick", "Lcom/google/android/material/snackbar/Snackbar$a;", "Lcom/google/android/material/snackbar/Snackbar$a;", "()Lcom/google/android/material/snackbar/Snackbar$a;", "M", "(Lcom/google/android/material/snackbar/Snackbar$a;)V", "callback", "R", "irreplaceable", "<init>", "(Landroid/view/View;Ljava/lang/CharSequence;)V", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final View f46734a;
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        private final CharSequence f46735b;
        @Nullable
        @ColorInt

        /* renamed from: c  reason: collision with root package name */
        private Integer f46736c;
        @Nullable
        @DrawableRes

        /* renamed from: d  reason: collision with root package name */
        private Integer f46737d;
        @Nullable
        @ColorInt

        /* renamed from: e  reason: collision with root package name */
        private Integer f46738e;
        @Nullable

        /* renamed from: f  reason: collision with root package name */
        private CharSequence f46739f;
        @Nullable
        @DrawableRes

        /* renamed from: g  reason: collision with root package name */
        private Integer f46740g;
        @Nullable
        @StringRes

        /* renamed from: h  reason: collision with root package name */
        private Integer f46741h;
        @Nullable
        @ColorInt

        /* renamed from: i  reason: collision with root package name */
        private Integer f46742i;
        @Nullable
        @DrawableRes

        /* renamed from: j  reason: collision with root package name */
        private Integer f46743j;
        @Nullable
        @ColorInt

        /* renamed from: k  reason: collision with root package name */
        private Integer f46744k;
        @Nullable

        /* renamed from: l  reason: collision with root package name */
        private PorterDuff.Mode f46745l;
        @Nullable
        @IdRes

        /* renamed from: m  reason: collision with root package name */
        private Integer f46746m;
        @Nullable

        /* renamed from: n  reason: collision with root package name */
        private Integer f46747n;

        /* renamed from: o  reason: collision with root package name */
        private int f46748o = -1;
        @Nullable

        /* renamed from: p  reason: collision with root package name */
        private Integer f46749p;

        /* renamed from: q  reason: collision with root package name */
        private boolean f46750q;

        /* renamed from: r  reason: collision with root package name */
        private boolean f46751r;

        /* renamed from: s  reason: collision with root package name */
        private int f46752s;

        /* renamed from: t  reason: collision with root package name */
        private boolean f46753t;

        /* renamed from: u  reason: collision with root package name */
        private boolean f46754u;
        @Nullable

        /* renamed from: v  reason: collision with root package name */
        private gm.a<d1> f46755v;
        @Nullable

        /* renamed from: w  reason: collision with root package name */
        private Snackbar.a f46756w;

        /* renamed from: x  reason: collision with root package name */
        private boolean f46757x;

        public a(@NotNull View view, @NotNull CharSequence charSequence) {
            f0.p(view, "parent");
            f0.p(charSequence, "content");
            this.f46734a = view;
            this.f46735b = charSequence;
        }

        public static /* synthetic */ void i() {
        }

        public static /* synthetic */ void t() {
        }

        public final boolean A() {
            return this.f46754u;
        }

        public final void B(@Nullable Integer num) {
            this.f46742i = num;
        }

        public final void C(@Nullable Integer num) {
            this.f46741h = num;
        }

        public final void D(@Nullable Integer num) {
            this.f46740g = num;
        }

        public final void E(boolean z10) {
            this.f46750q = z10;
        }

        public final void F(@Nullable CharSequence charSequence) {
            this.f46739f = charSequence;
        }

        public final void G(@Nullable Integer num) {
            this.f46746m = num;
        }

        public final void H(@Nullable Integer num) {
            this.f46747n = num;
        }

        public final void I(@Nullable Integer num) {
            this.f46744k = num;
        }

        public final void J(@Nullable Integer num) {
            this.f46743j = num;
        }

        public final void K(@Nullable PorterDuff.Mode mode) {
            this.f46745l = mode;
        }

        public final void L(boolean z10) {
            this.f46753t = z10;
        }

        public final void M(@Nullable Snackbar.a aVar) {
            this.f46756w = aVar;
        }

        public final void N(@Nullable Integer num) {
            this.f46736c = num;
        }

        public final void O(@Nullable Integer num) {
            this.f46737d = num;
        }

        public final void P(@Nullable Integer num) {
            this.f46738e = num;
        }

        public final void Q(int i10) {
            this.f46748o = i10;
        }

        public final void R(boolean z10) {
            this.f46757x = z10;
        }

        public final void S(@Nullable Integer num) {
            this.f46749p = num;
        }

        public final void T(@Nullable gm.a<d1> aVar) {
            this.f46755v = aVar;
        }

        public final void U(boolean z10) {
            this.f46751r = z10;
        }

        public final void V(int i10) {
            this.f46752s = i10;
        }

        public final void W(boolean z10) {
            this.f46754u = z10;
        }

        @NotNull
        public final TPSnackBar a() {
            return new TPSnackBar(this, (u) null);
        }

        @Nullable
        public final Integer b() {
            return this.f46742i;
        }

        @Nullable
        public final Integer c() {
            return this.f46741h;
        }

        @Nullable
        public final Integer d() {
            return this.f46740g;
        }

        public final boolean e() {
            return this.f46750q;
        }

        @Nullable
        public final CharSequence f() {
            return this.f46739f;
        }

        @Nullable
        public final Integer g() {
            return this.f46746m;
        }

        @Nullable
        public final Integer h() {
            return this.f46747n;
        }

        @Nullable
        public final Integer j() {
            return this.f46744k;
        }

        @Nullable
        public final Integer k() {
            return this.f46743j;
        }

        @Nullable
        public final PorterDuff.Mode l() {
            return this.f46745l;
        }

        public final boolean m() {
            return this.f46753t;
        }

        @Nullable
        public final Snackbar.a n() {
            return this.f46756w;
        }

        @NotNull
        public final CharSequence o() {
            return this.f46735b;
        }

        @Nullable
        public final Integer p() {
            return this.f46736c;
        }

        @Nullable
        public final Integer q() {
            return this.f46737d;
        }

        @Nullable
        public final Integer r() {
            return this.f46738e;
        }

        public final int s() {
            return this.f46748o;
        }

        public final boolean u() {
            return this.f46757x;
        }

        @Nullable
        public final Integer v() {
            return this.f46749p;
        }

        @Nullable
        public final gm.a<d1> w() {
            return this.f46755v;
        }

        @NotNull
        public final View x() {
            return this.f46734a;
        }

        public final boolean y() {
            return this.f46751r;
        }

        public final int z() {
            return this.f46752s;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0017¨\u0006\u0006"}, d2 = {"com/tplink/design/snackbar/TPSnackBar$b", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;", "Lcom/google/android/material/snackbar/Snackbar;", "transientBottomBar", "Lkotlin/d1;", "c", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class b extends BaseTransientBottomBar.BaseCallback<Snackbar> {
        b() {
        }

        @SuppressLint({"RestrictedApi"})
        /* renamed from: c */
        public void b(@Nullable Snackbar snackbar) {
            View M;
            TextView textView;
            super.b(snackbar);
            if (snackbar != null && (M = snackbar.M()) != null && (textView = (TextView) M.findViewById(b.h.snackbar_text)) != null) {
                g.b(textView);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\b"}, d2 = {"com/tplink/design/snackbar/TPSnackBar$c", "Lcom/google/android/material/snackbar/BaseTransientBottomBar$BaseCallback;", "Lcom/google/android/material/snackbar/Snackbar;", "transientBottomBar", "", "event", "Lkotlin/d1;", "c", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class c extends BaseTransientBottomBar.BaseCallback<Snackbar> {
        c() {
        }

        /* renamed from: c */
        public void a(@Nullable Snackbar snackbar, int i10) {
            Companion companion = TPSnackBar.f46707y;
            TPSnackBar.f46708z = false;
        }
    }

    private TPSnackBar(View view, CharSequence charSequence) {
        this.f46709a = view;
        this.f46710b = charSequence;
        this.f46723o = -1;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    private TPSnackBar(View view, CharSequence charSequence, @ColorInt Integer num, @DrawableRes Integer num2, @ColorInt Integer num3, CharSequence charSequence2, @DrawableRes Integer num4, @StringRes Integer num5, boolean z10, @ColorInt Integer num6, @DrawableRes Integer num7, @ColorInt Integer num8, PorterDuff.Mode mode, @IdRes Integer num9, Integer num10, int i10, Integer num11, boolean z11, int i11, boolean z12, boolean z13, gm.a<d1> aVar, Snackbar.a aVar2) {
        this(view, charSequence);
        this.f46711c = num;
        this.f46712d = num2;
        this.f46713e = num3;
        this.f46714f = charSequence2;
        this.f46715g = num4;
        this.f46716h = num5;
        this.f46725q = z10;
        this.f46717i = num6;
        this.f46718j = num7;
        this.f46719k = num8;
        this.f46720l = mode;
        this.f46721m = num9;
        this.f46722n = num10;
        this.f46723o = i10;
        this.f46724p = num11;
        this.f46726r = z11;
        this.f46727s = i11;
        this.f46728t = z12;
        this.f46729u = z13;
        this.f46730v = aVar;
        this.f46731w = aVar2;
        k();
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    /* synthetic */ TPSnackBar(android.view.View r28, java.lang.CharSequence r29, java.lang.Integer r30, java.lang.Integer r31, java.lang.Integer r32, java.lang.CharSequence r33, java.lang.Integer r34, java.lang.Integer r35, boolean r36, java.lang.Integer r37, java.lang.Integer r38, java.lang.Integer r39, android.graphics.PorterDuff.Mode r40, java.lang.Integer r41, java.lang.Integer r42, int r43, java.lang.Integer r44, boolean r45, int r46, boolean r47, boolean r48, gm.a r49, com.google.android.material.snackbar.Snackbar.a r50, int r51, kotlin.jvm.internal.u r52) {
        /*
            r27 = this;
            r0 = r51
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r6 = r2
            goto L_0x000b
        L_0x0009:
            r6 = r30
        L_0x000b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0011
            r7 = r2
            goto L_0x0013
        L_0x0011:
            r7 = r31
        L_0x0013:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0019
            r8 = r2
            goto L_0x001b
        L_0x0019:
            r8 = r32
        L_0x001b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0021
            r9 = r2
            goto L_0x0023
        L_0x0021:
            r9 = r33
        L_0x0023:
            r1 = r0 & 64
            if (r1 == 0) goto L_0x0029
            r10 = r2
            goto L_0x002b
        L_0x0029:
            r10 = r34
        L_0x002b:
            r1 = r0 & 128(0x80, float:1.794E-43)
            if (r1 == 0) goto L_0x0031
            r11 = r2
            goto L_0x0033
        L_0x0031:
            r11 = r35
        L_0x0033:
            r1 = r0 & 256(0x100, float:3.59E-43)
            r3 = 0
            if (r1 == 0) goto L_0x003a
            r12 = r3
            goto L_0x003c
        L_0x003a:
            r12 = r36
        L_0x003c:
            r1 = r0 & 512(0x200, float:7.175E-43)
            if (r1 == 0) goto L_0x0042
            r13 = r2
            goto L_0x0044
        L_0x0042:
            r13 = r37
        L_0x0044:
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L_0x004a
            r14 = r2
            goto L_0x004c
        L_0x004a:
            r14 = r38
        L_0x004c:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0052
            r15 = r2
            goto L_0x0054
        L_0x0052:
            r15 = r39
        L_0x0054:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x005b
            r16 = r2
            goto L_0x005d
        L_0x005b:
            r16 = r40
        L_0x005d:
            r1 = r0 & 8192(0x2000, float:1.14794E-41)
            if (r1 == 0) goto L_0x0064
            r17 = r2
            goto L_0x0066
        L_0x0064:
            r17 = r41
        L_0x0066:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x006d
            r18 = r2
            goto L_0x006f
        L_0x006d:
            r18 = r42
        L_0x006f:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0079
            r1 = -1
            r19 = r1
            goto L_0x007b
        L_0x0079:
            r19 = r43
        L_0x007b:
            r1 = 65536(0x10000, float:9.18355E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0083
            r20 = r2
            goto L_0x0085
        L_0x0083:
            r20 = r44
        L_0x0085:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x008d
            r21 = r3
            goto L_0x008f
        L_0x008d:
            r21 = r45
        L_0x008f:
            r1 = 262144(0x40000, float:3.67342E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0097
            r22 = r3
            goto L_0x0099
        L_0x0097:
            r22 = r46
        L_0x0099:
            r1 = 524288(0x80000, float:7.34684E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00a1
            r23 = r3
            goto L_0x00a3
        L_0x00a1:
            r23 = r47
        L_0x00a3:
            r1 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00ab
            r24 = r3
            goto L_0x00ad
        L_0x00ab:
            r24 = r48
        L_0x00ad:
            r1 = 2097152(0x200000, float:2.938736E-39)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x00b5
            r25 = r2
            goto L_0x00b7
        L_0x00b5:
            r25 = r49
        L_0x00b7:
            r1 = 4194304(0x400000, float:5.877472E-39)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x00bf
            r26 = r2
            goto L_0x00c1
        L_0x00bf:
            r26 = r50
        L_0x00c1:
            r3 = r27
            r4 = r28
            r5 = r29
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.snackbar.TPSnackBar.<init>(android.view.View, java.lang.CharSequence, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.CharSequence, java.lang.Integer, java.lang.Integer, boolean, java.lang.Integer, java.lang.Integer, java.lang.Integer, android.graphics.PorterDuff$Mode, java.lang.Integer, java.lang.Integer, int, java.lang.Integer, boolean, int, boolean, boolean, gm.a, com.google.android.material.snackbar.Snackbar$a, int, kotlin.jvm.internal.u):void");
    }

    private TPSnackBar(a aVar) {
        this(aVar.x(), aVar.o(), aVar.p(), aVar.q(), aVar.r(), aVar.f(), aVar.d(), aVar.c(), aVar.e(), aVar.b(), aVar.k(), aVar.j(), aVar.l(), aVar.g(), aVar.h(), aVar.s(), aVar.v(), aVar.y(), aVar.z(), aVar.m(), aVar.A(), aVar.w(), aVar.n());
    }

    public /* synthetic */ TPSnackBar(a aVar, u uVar) {
        this(aVar);
    }

    private static /* synthetic */ void i() {
    }

    private static /* synthetic */ void j() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0041, code lost:
        if (r6 == null) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x014b, code lost:
        if (r9 != null) goto L_0x0160;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01d6  */
    /* JADX WARNING: Removed duplicated region for block: B:114:0x01f7  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x020d  */
    /* JADX WARNING: Removed duplicated region for block: B:126:0x0223  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x0292  */
    /* JADX WARNING: Removed duplicated region for block: B:156:0x029a  */
    /* JADX WARNING: Removed duplicated region for block: B:159:0x02b3  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x02ce  */
    /* JADX WARNING: Removed duplicated region for block: B:168:0x02f0  */
    /* JADX WARNING: Removed duplicated region for block: B:169:0x02f4  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x007a  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00d1  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x00f9  */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0190  */
    /* JADX WARNING: Removed duplicated region for block: B:92:0x01ab  */
    /* JADX WARNING: Removed duplicated region for block: B:95:0x01b7  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x01c5  */
    @android.annotation.SuppressLint({"RestrictedApi"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void k() {
        /*
            r14 = this;
            android.view.View r0 = r14.f46709a
            java.lang.CharSequence r1 = r14.f46710b
            int r2 = r14.f46723o
            com.google.android.material.snackbar.Snackbar r0 = com.google.android.material.snackbar.Snackbar.E0(r0, r1, r2)
            java.lang.String r1 = "make(parent, content, duration)"
            kotlin.jvm.internal.f0.o(r0, r1)
            r14.f46732x = r0
            java.lang.String r1 = "snackBar"
            r2 = 0
            if (r0 != 0) goto L_0x001a
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x001a:
            android.view.View r0 = r0.M()
            java.lang.String r3 = "null cannot be cast to non-null type android.view.ViewGroup"
            kotlin.jvm.internal.f0.n(r0, r3)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            r4 = 0
            android.view.View r0 = r0.getChildAt(r4)
            java.lang.String r5 = "null cannot be cast to non-null type com.google.android.material.snackbar.SnackbarContentLayout"
            kotlin.jvm.internal.f0.n(r0, r5)
            com.google.android.material.snackbar.SnackbarContentLayout r0 = (com.google.android.material.snackbar.SnackbarContentLayout) r0
            int r6 = pb.b.h.snackbar_text
            android.view.View r6 = r0.findViewById(r6)
            android.widget.TextView r6 = (android.widget.TextView) r6
            java.lang.Integer r7 = r14.f46724p
            if (r7 == 0) goto L_0x0044
            int r7 = r7.intValue()
            if (r6 != 0) goto L_0x0049
            goto L_0x004c
        L_0x0044:
            if (r6 == 0) goto L_0x004c
            r7 = 2147483647(0x7fffffff, float:NaN)
        L_0x0049:
            r6.setMaxLines(r7)
        L_0x004c:
            java.lang.Integer r7 = r14.f46718j
            if (r7 == 0) goto L_0x0063
            int r7 = r7.intValue()
            com.google.android.material.snackbar.Snackbar r8 = r14.f46732x
            if (r8 != 0) goto L_0x005c
            kotlin.jvm.internal.f0.S(r1)
            r8 = r2
        L_0x005c:
            android.view.View r8 = r8.M()
            r8.setBackgroundResource(r7)
        L_0x0063:
            java.lang.Integer r7 = r14.f46719k
            if (r7 == 0) goto L_0x0076
            int r7 = r7.intValue()
            com.google.android.material.snackbar.Snackbar r8 = r14.f46732x
            if (r8 != 0) goto L_0x0073
            kotlin.jvm.internal.f0.S(r1)
            r8 = r2
        L_0x0073:
            r8.K0(r7)
        L_0x0076:
            android.graphics.PorterDuff$Mode r7 = r14.f46720l
            if (r7 == 0) goto L_0x0085
            com.google.android.material.snackbar.Snackbar r8 = r14.f46732x
            if (r8 != 0) goto L_0x0082
            kotlin.jvm.internal.f0.S(r1)
            r8 = r2
        L_0x0082:
            r8.M0(r7)
        L_0x0085:
            java.lang.Integer r7 = r14.f46711c
            if (r7 == 0) goto L_0x0098
            int r7 = r7.intValue()
            com.google.android.material.snackbar.Snackbar r8 = r14.f46732x
            if (r8 != 0) goto L_0x0095
            kotlin.jvm.internal.f0.S(r1)
            r8 = r2
        L_0x0095:
            r8.R0(r7)
        L_0x0098:
            java.lang.Integer r7 = r14.f46712d
            if (r7 == 0) goto L_0x00cd
            int r7 = r7.intValue()
            if (r6 == 0) goto L_0x00cd
            r6.setCompoundDrawablesRelativeWithIntrinsicBounds(r7, r4, r4, r4)
            java.lang.Integer r7 = r14.f46713e
            if (r7 == 0) goto L_0x00b4
            int r7 = r7.intValue()
            android.content.res.ColorStateList r7 = android.content.res.ColorStateList.valueOf(r7)
            androidx.core.widget.TextViewCompat.u(r6, r7)
        L_0x00b4:
            com.google.android.material.snackbar.Snackbar r7 = r14.f46732x
            if (r7 != 0) goto L_0x00bc
            kotlin.jvm.internal.f0.S(r1)
            r7 = r2
        L_0x00bc:
            android.content.Context r7 = r7.G()
            android.content.res.Resources r7 = r7.getResources()
            int r8 = pb.b.f.tpds_snackbar_padding_horizontal
            int r7 = r7.getDimensionPixelSize(r8)
            r6.setCompoundDrawablePadding(r7)
        L_0x00cd:
            java.lang.CharSequence r7 = r14.f46714f
            if (r7 == 0) goto L_0x00e1
            com.google.android.material.snackbar.Snackbar r8 = r14.f46732x
            if (r8 != 0) goto L_0x00d9
            kotlin.jvm.internal.f0.S(r1)
            r8 = r2
        L_0x00d9:
            com.tplink.design.snackbar.a r9 = new com.tplink.design.snackbar.a
            r9.<init>(r14)
            r8.H0(r7, r9)
        L_0x00e1:
            java.lang.Integer r7 = r14.f46717i
            if (r7 == 0) goto L_0x00f4
            int r7 = r7.intValue()
            com.google.android.material.snackbar.Snackbar r8 = r14.f46732x
            if (r8 != 0) goto L_0x00f1
            kotlin.jvm.internal.f0.S(r1)
            r8 = r2
        L_0x00f1:
            r8.I0(r7)
        L_0x00f4:
            java.lang.Integer r7 = r14.f46715g
            r8 = 1
            if (r7 == 0) goto L_0x017d
            int r7 = r7.intValue()
            android.text.SpannableString r9 = new android.text.SpannableString
            java.lang.String r10 = " "
            r9.<init>(r10)
            android.text.style.ImageSpan r10 = new android.text.style.ImageSpan
            android.view.View r11 = r14.f46709a
            android.content.Context r11 = r11.getContext()
            r10.<init>(r11, r7)
            r7 = 17
            r9.setSpan(r10, r4, r8, r7)
            com.google.android.material.snackbar.Snackbar r7 = r14.f46732x
            if (r7 != 0) goto L_0x011c
            kotlin.jvm.internal.f0.S(r1)
            r7 = r2
        L_0x011c:
            com.tplink.design.snackbar.b r10 = new com.tplink.design.snackbar.b
            r10.<init>(r14)
            r7.H0(r9, r10)
            int r7 = pb.b.h.snackbar_action
            android.view.View r7 = r0.findViewById(r7)
            android.widget.Button r7 = (android.widget.Button) r7
            if (r7 == 0) goto L_0x0164
            java.lang.String r9 = "findViewById<Button?>(R.id.snackbar_action)"
            kotlin.jvm.internal.f0.o(r7, r9)
            java.lang.Integer r9 = r14.f46716h
            if (r9 == 0) goto L_0x014e
            int r9 = r9.intValue()
            com.google.android.material.snackbar.Snackbar r10 = r14.f46732x
            if (r10 != 0) goto L_0x0143
            kotlin.jvm.internal.f0.S(r1)
            r10 = r2
        L_0x0143:
            android.content.Context r10 = r10.G()
            java.lang.String r9 = r10.getString(r9)
            if (r9 == 0) goto L_0x014e
            goto L_0x0160
        L_0x014e:
            com.google.android.material.snackbar.Snackbar r9 = r14.f46732x
            if (r9 != 0) goto L_0x0156
            kotlin.jvm.internal.f0.S(r1)
            r9 = r2
        L_0x0156:
            android.content.Context r9 = r9.G()
            int r10 = pb.b.o.tpds_dismiss
            java.lang.String r9 = r9.getString(r10)
        L_0x0160:
            r7.setContentDescription(r9)
            goto L_0x0165
        L_0x0164:
            r7 = r2
        L_0x0165:
            boolean r9 = r14.f46725q
            if (r9 == 0) goto L_0x017d
            if (r7 == 0) goto L_0x017d
            android.view.ViewGroup$LayoutParams r9 = r7.getLayoutParams()
            java.lang.String r10 = "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams"
            kotlin.jvm.internal.f0.n(r9, r10)
            android.widget.LinearLayout$LayoutParams r9 = (android.widget.LinearLayout.LayoutParams) r9
            r10 = 48
            r9.gravity = r10
            r7.setLayoutParams(r9)
        L_0x017d:
            java.lang.CharSequence r7 = r14.f46714f
            if (r7 != 0) goto L_0x0185
            java.lang.Integer r7 = r14.f46715g
            if (r7 == 0) goto L_0x01d2
        L_0x0185:
            int r7 = pb.b.h.snackbar_action
            android.view.View r0 = r0.findViewById(r7)
            android.widget.Button r0 = (android.widget.Button) r0
            if (r0 != 0) goto L_0x0190
            goto L_0x01a9
        L_0x0190:
            com.google.android.material.snackbar.Snackbar r7 = r14.f46732x
            if (r7 != 0) goto L_0x0198
            kotlin.jvm.internal.f0.S(r1)
            r7 = r2
        L_0x0198:
            android.content.Context r7 = r7.G()
            android.content.res.Resources r7 = r7.getResources()
            int r9 = pb.b.f.tpds_all_dp_40
            int r7 = r7.getDimensionPixelSize(r9)
            r0.setMinHeight(r7)
        L_0x01a9:
            if (r6 == 0) goto L_0x01b3
            com.tplink.design.snackbar.c r0 = new com.tplink.design.snackbar.c
            r0.<init>(r6, r14)
            r6.post(r0)
        L_0x01b3:
            gm.a<kotlin.d1> r0 = r14.f46730v
            if (r0 == 0) goto L_0x01c5
            com.google.android.material.snackbar.Snackbar r0 = r14.f46732x
            if (r0 != 0) goto L_0x01bf
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x01bf:
            com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback<com.google.android.material.snackbar.Snackbar> r7 = B
            r0.u(r7)
            goto L_0x01d2
        L_0x01c5:
            com.google.android.material.snackbar.Snackbar r0 = r14.f46732x
            if (r0 != 0) goto L_0x01cd
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x01cd:
            com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback<com.google.android.material.snackbar.Snackbar> r7 = B
            r0.b0(r7)
        L_0x01d2:
            java.lang.Integer r0 = r14.f46721m
            if (r0 == 0) goto L_0x01f3
            int r0 = r0.intValue()
            com.google.android.material.snackbar.Snackbar r7 = r14.f46732x
            if (r7 != 0) goto L_0x01e2
            kotlin.jvm.internal.f0.S(r1)
            r7 = r2
        L_0x01e2:
            r7.f0(r8)
            com.google.android.material.snackbar.Snackbar r7 = r14.f46732x
            if (r7 != 0) goto L_0x01ed
            kotlin.jvm.internal.f0.S(r1)
            r7 = r2
        L_0x01ed:
            com.google.android.material.snackbar.BaseTransientBottomBar r0 = r7.c0(r0)
            com.google.android.material.snackbar.Snackbar r0 = (com.google.android.material.snackbar.Snackbar) r0
        L_0x01f3:
            java.lang.Integer r0 = r14.f46722n
            if (r0 == 0) goto L_0x0209
            int r0 = r0.intValue()
            com.google.android.material.snackbar.Snackbar r7 = r14.f46732x
            if (r7 != 0) goto L_0x0203
            kotlin.jvm.internal.f0.S(r1)
            r7 = r2
        L_0x0203:
            com.google.android.material.snackbar.BaseTransientBottomBar r0 = r7.f0(r0)
            com.google.android.material.snackbar.Snackbar r0 = (com.google.android.material.snackbar.Snackbar) r0
        L_0x0209:
            com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback<com.google.android.material.snackbar.Snackbar> r0 = r14.f46731w
            if (r0 == 0) goto L_0x021d
            com.google.android.material.snackbar.Snackbar r0 = r14.f46732x
            if (r0 != 0) goto L_0x0215
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x0215:
            com.google.android.material.snackbar.BaseTransientBottomBar$BaseCallback<com.google.android.material.snackbar.Snackbar> r7 = r14.f46731w
            com.google.android.material.snackbar.BaseTransientBottomBar r0 = r0.u(r7)
            com.google.android.material.snackbar.Snackbar r0 = (com.google.android.material.snackbar.Snackbar) r0
        L_0x021d:
            boolean r0 = r14.f46726r
            java.lang.String r7 = "snackBar.view"
            if (r0 == 0) goto L_0x0286
            com.google.android.material.snackbar.Snackbar r0 = r14.f46732x
            if (r0 != 0) goto L_0x022b
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x022b:
            android.view.View r0 = r0.M()
            kotlin.jvm.internal.f0.o(r0, r7)
            android.view.ViewGroup$LayoutParams r9 = r0.getLayoutParams()
            boolean r10 = r9 instanceof android.widget.FrameLayout.LayoutParams
            r11 = 49
            if (r10 == 0) goto L_0x0242
            r10 = r9
            android.widget.FrameLayout$LayoutParams r10 = (android.widget.FrameLayout.LayoutParams) r10
            r10.gravity = r11
            goto L_0x0255
        L_0x0242:
            boolean r10 = r9 instanceof android.widget.LinearLayout.LayoutParams
            if (r10 == 0) goto L_0x024c
            r10 = r9
            android.widget.LinearLayout$LayoutParams r10 = (android.widget.LinearLayout.LayoutParams) r10
            r10.gravity = r11
            goto L_0x0255
        L_0x024c:
            boolean r10 = r9 instanceof androidx.coordinatorlayout.widget.CoordinatorLayout.e
            if (r10 == 0) goto L_0x0255
            r10 = r9
            androidx.coordinatorlayout.widget.CoordinatorLayout$e r10 = (androidx.coordinatorlayout.widget.CoordinatorLayout.e) r10
            r10.f8051c = r11
        L_0x0255:
            boolean r10 = r9 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r10 == 0) goto L_0x0278
            r10 = r9
            android.view.ViewGroup$MarginLayoutParams r10 = (android.view.ViewGroup.MarginLayoutParams) r10
            int r11 = r14.f46727s
            r10.topMargin = r11
            boolean r12 = r14.f46728t
            if (r12 == 0) goto L_0x0278
            android.content.Context r12 = r0.getContext()
            android.content.res.Resources$Theme r12 = r12.getTheme()
            java.lang.String r13 = "view.context.theme"
            kotlin.jvm.internal.f0.o(r12, r13)
            int r12 = com.tplink.design.extentions.f.b(r12)
            int r11 = r11 + r12
            r10.topMargin = r11
        L_0x0278:
            r0.setLayoutParams(r9)
            com.google.android.material.snackbar.Snackbar r0 = r14.f46732x
            if (r0 != 0) goto L_0x0283
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x0283:
            r0.f0(r8)
        L_0x0286:
            boolean r0 = r14.f46729u
            if (r0 == 0) goto L_0x02ec
            java.lang.CharSequence r0 = r14.f46714f
            if (r0 == 0) goto L_0x02ec
            com.google.android.material.snackbar.Snackbar r0 = r14.f46732x
            if (r0 != 0) goto L_0x0296
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x0296:
            com.google.android.material.snackbar.Snackbar r9 = r14.f46732x
            if (r9 != 0) goto L_0x029e
            kotlin.jvm.internal.f0.S(r1)
            r9 = r2
        L_0x029e:
            android.content.Context r9 = r9.G()
            android.content.res.Resources r9 = r9.getResources()
            int r10 = pb.b.f.design_snackbar_action_inline_max_width
            int r9 = r9.getDimensionPixelSize(r10)
            r0.O0(r9)
            com.google.android.material.snackbar.Snackbar r0 = r14.f46732x
            if (r0 != 0) goto L_0x02b7
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x02b7:
            android.view.View r0 = r0.M()
            kotlin.jvm.internal.f0.n(r0, r3)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            android.view.View r0 = r0.getChildAt(r4)
            kotlin.jvm.internal.f0.n(r0, r5)
            com.google.android.material.snackbar.SnackbarContentLayout r0 = (com.google.android.material.snackbar.SnackbarContentLayout) r0
            r0.setOrientation(r8)
            if (r6 == 0) goto L_0x02ec
            com.google.android.material.snackbar.Snackbar r0 = r14.f46732x
            if (r0 != 0) goto L_0x02d6
            kotlin.jvm.internal.f0.S(r1)
            r0 = r2
        L_0x02d6:
            android.content.Context r0 = r0.G()
            android.content.res.Resources r0 = r0.getResources()
            int r3 = pb.b.f.tpds_all_dp_44
            int r0 = r0.getDimensionPixelSize(r3)
            r6.setMinHeight(r0)
            r0 = 16
            r6.setGravity(r0)
        L_0x02ec:
            com.google.android.material.snackbar.Snackbar r0 = r14.f46732x
            if (r0 != 0) goto L_0x02f4
            kotlin.jvm.internal.f0.S(r1)
            goto L_0x02f5
        L_0x02f4:
            r2 = r0
        L_0x02f5:
            android.view.View r0 = r2.M()
            kotlin.jvm.internal.f0.o(r0, r7)
            com.tplink.design.util.accessibility.d r0 = com.tplink.design.util.accessibility.g.g(r0)
            com.tplink.design.snackbar.TPSnackBar$init$16 r1 = new com.tplink.design.snackbar.TPSnackBar$init$16
            r1.<init>(r14)
            r0.r(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.snackbar.TPSnackBar.k():void");
    }

    /* access modifiers changed from: private */
    public static final void l(TPSnackBar tPSnackBar, View view) {
        if (C == null) {
            C = new sb.c();
        }
        if (!C.b(d.b("com/tplink/design/snackbar/TPSnackBar", "init$lambda$10$lambda$9", new Object[]{view}))) {
            f0.p(tPSnackBar, "this$0");
            gm.a<d1> aVar = tPSnackBar.f46730v;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void m(TPSnackBar tPSnackBar, View view) {
        if (C == null) {
            C = new sb.c();
        }
        if (!C.b(d.b("com/tplink/design/snackbar/TPSnackBar", "init$lambda$16$lambda$12", new Object[]{view}))) {
            f0.p(tPSnackBar, "this$0");
            gm.a<d1> aVar = tPSnackBar.f46730v;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void n(TextView textView, TPSnackBar tPSnackBar) {
        f0.p(tPSnackBar, "this$0");
        if (textView.getLineCount() == 1) {
            Snackbar snackbar = tPSnackBar.f46732x;
            Snackbar snackbar2 = null;
            if (snackbar == null) {
                f0.S("snackBar");
                snackbar = null;
            }
            View M = snackbar.M();
            Snackbar snackbar3 = tPSnackBar.f46732x;
            if (snackbar3 == null) {
                f0.S("snackBar");
                snackbar3 = null;
            }
            int paddingStart = snackbar3.M().getPaddingStart();
            Snackbar snackbar4 = tPSnackBar.f46732x;
            if (snackbar4 == null) {
                f0.S("snackBar");
            } else {
                snackbar2 = snackbar4;
            }
            M.setPaddingRelative(paddingStart, 0, snackbar2.M().getPaddingEnd(), 0);
        }
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final Snackbar o(@NotNull View view, @NotNull CharSequence charSequence) {
        return f46707y.a(view, charSequence);
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final Snackbar p(@NotNull View view, @NotNull CharSequence charSequence, @Nullable l<? super a, d1> lVar) {
        return f46707y.b(view, charSequence, lVar);
    }

    @JvmStatic
    @JvmOverloads
    public static final void r(@Nullable Dialog dialog, @NotNull String str) {
        f46707y.e(dialog, str);
    }

    @JvmStatic
    public static final void s(@Nullable Dialog dialog, @NotNull String str, @IdRes int i10) {
        f46707y.f(dialog, str, i10);
    }

    @JvmStatic
    @JvmOverloads
    public static final void t(@Nullable Dialog dialog, @NotNull String str, @Nullable View view) {
        f46707y.g(dialog, str, view);
    }

    @JvmStatic
    public static final void u(@NotNull CharSequence charSequence, @NotNull View view) {
        f46707y.h(charSequence, view);
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final Snackbar v(@NotNull View view, @NotNull CharSequence charSequence) {
        return f46707y.j(view, charSequence);
    }

    @JvmStatic
    @NotNull
    @JvmOverloads
    public static final Snackbar w(@NotNull View view, @NotNull CharSequence charSequence, @Nullable l<? super a, d1> lVar) {
        return f46707y.k(view, charSequence, lVar);
    }

    public final void q() {
        Snackbar snackbar = this.f46732x;
        if (snackbar == null) {
            f0.S("snackBar");
            snackbar = null;
        }
        snackbar.m0();
    }
}
