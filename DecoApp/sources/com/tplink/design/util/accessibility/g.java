package com.tplink.design.util.accessibility;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.alibaba.android.arouter.utils.b;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.nbu.bean.kidshield.AgeGroup;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b!\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0012\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0000\u001a\u0014\u0010\n\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b\u001a\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b\u001a/\u0010\u0012\u001a\u00020\b2\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u000f\"\u00020\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\b2\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u000f\"\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\f\u0010\u0018\u001a\u0004\u0018\u00010\b*\u00020\b\u001a\u001a\u0010\u001b\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002\u001a\u0012\u0010\u001d\u001a\u00020\r2\b\b\u0002\u0010\u001c\u001a\u00020\u0019H\u0007\u001a\u0018\u0010\u001f\u001a\u00020\r*\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u0019H\u0007\u001a\u0012\u0010!\u001a\u00020\u0003*\u00020\u00142\u0006\u0010 \u001a\u00020\u0001\u001a\u000e\u0010\"\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000b\u001a\u000e\u0010#\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b\u001a\u001c\u0010(\u001a\u00020\r2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010'\u001a\u00020%\u001a!\u0010+\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u00002\b\u0010*\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b+\u0010,\u001a\u001a\u0010/\u001a\u00020\u00032\b\u0010-\u001a\u0004\u0018\u00010\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0000\u001a\u000e\u00101\u001a\u00020\u00032\u0006\u00100\u001a\u00020\u0000\u001a\n\u00102\u001a\u00020\r*\u00020\u0014\"\u0014\u00105\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b3\u00104\"\u0014\u00106\u001a\u00020\u00198\u0002XT¢\u0006\u0006\n\u0004\b1\u0010\u001f\"\u0014\u00108\u001a\u00020\u00198\u0002XT¢\u0006\u0006\n\u0004\b7\u0010\u001f\"\u0014\u0010:\u001a\u00020\u00198\u0002XT¢\u0006\u0006\n\u0004\b9\u0010\u001f\"\u0015\u0010<\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b9\u0010;\"(\u0010B\u001a\u00020\r*\u00020\u00002\u0006\u0010=\u001a\u00020\r8F@FX\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A\"(\u0010E\u001a\u00020\r*\u00020\u00002\u0006\u0010=\u001a\u00020\r8F@FX\u000e¢\u0006\f\u001a\u0004\bC\u0010?\"\u0004\bD\u0010A¨\u0006F"}, d2 = {"Landroid/view/View;", "", "id", "Lkotlin/d1;", "C", "B", "Lcom/tplink/design/util/accessibility/d;", "g", "", "contentDescription", "h", "Landroid/content/Context;", "context", "", "q", "", "ts", "isBlank", "t", "([Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/String;", "Landroid/widget/TextView;", "views", "v", "([Landroid/widget/TextView;)Ljava/lang/String;", "f", "", "pxValue", "w", "customScale", "o", "fontScaleThreshold", "F", "maxFontSize", "D", "e", "j", "", "Lcom/tplink/design/util/accessibility/i;", "children", "viewTemp", "m", "targetView", "firstViewId", "z", "(Landroid/view/View;Ljava/lang/Integer;)V", "oldFocus", "newFocus", "x", "view", "b", "r", "a", "Ljava/lang/String;", "ACCESS_DEFAULT_CONTENT_DESCRIPTION", "PX_2_SP_DELTA", "c", "GLOBAL_FONT_SIZE_LIMIT_TO_CHANGE_LAYOUT", "d", "LAYOUT_CHANGE_THRESHOLD", "(Landroid/view/View;)Lcom/tplink/design/util/accessibility/d;", "accessDelegate", "value", "l", "(Landroid/view/View;)Z", "A", "(Landroid/view/View;Z)V", "isAccessSelected", "k", "y", "isAccessChecked", "libtpdesign_release"}, k = 2, mv = {1, 7, 1})
public final class g {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f46992a = "ACCESS_DEFAULT_CONTENT_DESCRIPTION";

    /* renamed from: b  reason: collision with root package name */
    private static final float f46993b = 0.5f;

    /* renamed from: c  reason: collision with root package name */
    private static final float f46994c = 1.4f;

    /* renamed from: d  reason: collision with root package name */
    private static final float f46995d = 1.4f;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, d2 = {"com/tplink/design/util/accessibility/g$a", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Lkotlin/d1;", "onGlobalLayout", "libtpdesign_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f46996a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ View f46997b;

        a(View view, View view2) {
            this.f46996a = view;
            this.f46997b = view2;
        }

        public void onGlobalLayout() {
            this.f46996a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (Build.VERSION.SDK_INT >= 26) {
                this.f46996a.setFocusedByDefault(true);
                boolean unused = this.f46996a.restoreDefaultFocus();
            } else {
                this.f46996a.requestFocus();
            }
            this.f46996a.sendAccessibilityEvent(32768);
            this.f46997b.setFocusable(true);
            this.f46997b.setFocusableInTouchMode(true);
            this.f46997b.setImportantForAccessibility(1);
        }
    }

    public static final void A(@NotNull View view, boolean z10) {
        f0.p(view, "<this>");
        d(view).d(z10);
    }

    public static final void B(@NotNull View view, int i10) {
        f0.p(view, "<this>");
        view.setAccessibilityTraversalAfter(i10);
    }

    public static final void C(@NotNull View view, int i10) {
        f0.p(view, "<this>");
        view.setAccessibilityTraversalBefore(i10);
    }

    public static final void D(@NotNull TextView textView, int i10) {
        f0.p(textView, "<this>");
        float textSize = (float) ((int) ((textView.getTextSize() / e.f46982a.c()) * (((float) i10) / ((float) w(textView.getContext(), textView.getTextSize())))));
        if (textView.getTextSize() >= textSize) {
            textView.setTextSize(0, textSize);
        }
    }

    @JvmOverloads
    public static final boolean E(@Nullable Context context) {
        return G(context, 0.0f, 1, (Object) null);
    }

    @JvmOverloads
    public static final boolean F(@Nullable Context context, float f10) {
        return context != null && Float.compare(f10, context.getResources().getConfiguration().fontScale) < 0;
    }

    public static /* synthetic */ boolean G(Context context, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.4f;
        }
        return F(context, f10);
    }

    public static final void b(@NotNull View view) {
        f0.p(view, "view");
        Context context = view.getContext();
        f0.o(context, "view.context");
        if (q(context)) {
            view.post(new f(view));
        }
    }

    /* access modifiers changed from: private */
    public static final void c(View view) {
        f0.p(view, "$view");
        view.requestFocus();
        view.sendAccessibilityEvent(8);
    }

    @NotNull
    public static final d d(@NotNull View view) {
        f0.p(view, "<this>");
        androidx.core.view.a E = ViewCompat.E(view);
        d dVar = E instanceof d ? (d) E : null;
        if (dVar != null) {
            return dVar;
        }
        CustomAccessibilityDelegateCompat customAccessibilityDelegateCompat = new CustomAccessibilityDelegateCompat();
        ViewCompat.B1(view, customAccessibilityDelegateCompat);
        return customAccessibilityDelegateCompat;
    }

    public static final float e(@NotNull Context context) {
        f0.p(context, "context");
        return zb.a.f53454a.f();
    }

    @Nullable
    public static final String f(@NotNull String str) {
        f0.p(str, "<this>");
        return (String) CollectionsKt___CollectionsKt.q3(StringsKt__StringsKt.T4(str, new String[]{b.f17338h}, false, 0, 6, (Object) null));
    }

    @NotNull
    public static final d g(@NotNull View view) {
        f0.p(view, "<this>");
        return h(view, "ACCESS_DEFAULT_CONTENT_DESCRIPTION");
    }

    @NotNull
    public static final d h(@NotNull View view, @NotNull String str) {
        f0.p(view, "<this>");
        f0.p(str, "contentDescription");
        if (!f0.g(str, "ACCESS_DEFAULT_CONTENT_DESCRIPTION")) {
            view.setContentDescription(str);
        }
        return d(view);
    }

    public static /* synthetic */ d i(View view, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "ACCESS_DEFAULT_CONTENT_DESCRIPTION";
        }
        return h(view, str);
    }

    public static final void j(@NotNull Context context) {
        f0.p(context, "context");
        Object systemService = context.getSystemService("accessibility");
        f0.n(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        ((AccessibilityManager) systemService).interrupt();
    }

    public static final boolean k(@NotNull View view) {
        f0.p(view, "<this>");
        return d(view).isChecked();
    }

    public static final boolean l(@NotNull View view) {
        f0.p(view, "<this>");
        return d(view).isSelected();
    }

    public static final boolean m(@NotNull List<? extends i> list, @NotNull i iVar) {
        f0.p(list, AgeGroup.CHILDREN);
        f0.p(iVar, "viewTemp");
        for (i iVar2 : list) {
            if ((iVar2.d().equals(iVar.d()) || iVar2.d().contains(iVar.d())) && iVar2.h().equals(iVar.h())) {
                return true;
            }
        }
        return false;
    }

    @JvmOverloads
    public static final boolean n() {
        return p(0.0f, 1, (Object) null);
    }

    @JvmOverloads
    public static final boolean o(float f10) {
        return Float.compare(e.f46982a.g(), f10) > 0;
    }

    public static /* synthetic */ boolean p(float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = 1.4f;
        }
        return o(f10);
    }

    public static final boolean q(@NotNull Context context) {
        f0.p(context, "context");
        Object systemService = context.getSystemService("accessibility");
        f0.n(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    public static final boolean r(@NotNull TextView textView) {
        f0.p(textView, "<this>");
        Layout layout = textView.getLayout();
        if (layout == null) {
            return false;
        }
        int maxLines = textView.getMaxLines();
        int lineCount = layout.getLineCount();
        return lineCount > maxLines || layout.getEllipsisCount(lineCount - 1) > 0;
    }

    @NotNull
    @JvmOverloads
    public static final String s(@NotNull String... strArr) {
        f0.p(strArr, "ts");
        return u(strArr, (Boolean) null, 2, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public static final String t(@NotNull String[] strArr, @Nullable Boolean bool) {
        f0.p(strArr, "ts");
        String str = f0.g(bool, Boolean.TRUE) ? MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR : ", ";
        int length = strArr.length;
        String str2 = "";
        for (int i10 = 0; i10 < length; i10++) {
            String str3 = strArr[i10];
            str2 = str2 + "%s";
            boolean z10 = true;
            if (i10 != strArr.length - 1) {
                if (str3.length() != 0) {
                    z10 = false;
                }
                if (!z10) {
                    str2 = str2 + str;
                }
            }
        }
        s0 s0Var = s0.f92571a;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        String format = String.format(str2, Arrays.copyOf(copyOf, copyOf.length));
        f0.o(format, "format(format, *args)");
        return StringsKt__StringsKt.i4(format, str);
    }

    public static /* synthetic */ String u(String[] strArr, Boolean bool, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = Boolean.FALSE;
        }
        return t(strArr, bool);
    }

    @NotNull
    public static final String v(@NotNull TextView... textViewArr) {
        f0.p(textViewArr, "views");
        StringBuilder sb2 = new StringBuilder();
        for (TextView append : textViewArr) {
            sb2.append(append);
            sb2.append(AppInfo.f17638o);
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "msg.toString()");
        return sb3;
    }

    private static final int w(Context context, float f10) {
        if (context == null) {
            return 0;
        }
        return (int) ((f10 / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static final void x(@Nullable View view, @Nullable View view2) {
        if (view != null && view2 != null) {
            Context context = view2.getContext();
            f0.o(context, "newFocus.context");
            if (q(context)) {
                view.setFocusable(false);
                view.setFocusableInTouchMode(false);
                view.setImportantForAccessibility(4);
                view2.setFocusable(true);
                view2.setFocusableInTouchMode(true);
                view2.setImportantForAccessibility(1);
                view2.getViewTreeObserver().addOnGlobalLayoutListener(new a(view2, view));
            }
        }
    }

    public static final void y(@NotNull View view, boolean z10) {
        f0.p(view, "<this>");
        d(view).setCheckable(true);
        d(view).setChecked(z10);
    }

    public static final void z(@Nullable View view, @Nullable Integer num) {
        if (view != null && num != null) {
            num.intValue();
            g(view).a(view, num);
        }
    }
}
