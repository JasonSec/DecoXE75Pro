package com.tplink.libtpinappmessaging.accessibility;

import android.content.Context;
import android.provider.Settings;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.a;
import com.alibaba.android.arouter.utils.b;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.s0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0016\u001a\u0012\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0012\u0010\u0005\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0006*\u00020\u0000\u001a\u0014\u0010\n\u001a\u00020\u0006*\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b\u001a\u000e\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b\u001a/\u0010\u0012\u001a\u00020\b2\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u000f\"\u00020\b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\b2\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00140\u000f\"\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a\f\u0010\u0018\u001a\u0004\u0018\u00010\b*\u00020\b\u001a\u0018\u0010\u001b\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u0019\u001a\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\u000b\u001a%\u0010\u001d\u001a\u00020\u0006*\u00020\u00062\u0012\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u000f\"\u00020\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\f\u0010\u001f\u001a\u00020\u0003*\u0004\u0018\u00010\u0000\u001a\n\u0010 \u001a\u00020\u0006*\u00020\u0006\"\u0014\u0010#\u001a\u00020\b8\u0006XT¢\u0006\u0006\n\u0004\b!\u0010\"\"\u0015\u0010%\u001a\u00020\u0006*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b!\u0010$\"(\u0010+\u001a\u00020\r*\u00020\u00002\u0006\u0010&\u001a\u00020\r8F@FX\u000e¢\u0006\f\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*\"(\u0010.\u001a\u00020\r*\u00020\u00002\u0006\u0010&\u001a\u00020\r8F@FX\u000e¢\u0006\f\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*¨\u0006/"}, d2 = {"Landroid/view/View;", "", "id", "Lkotlin/d1;", "s", "r", "Lcom/tplink/libtpinappmessaging/accessibility/b;", "d", "", "contentDescription", "e", "Landroid/content/Context;", "context", "", "i", "", "ts", "isBlank", "k", "([Ljava/lang/String;Ljava/lang/Boolean;)Ljava/lang/String;", "Landroid/widget/TextView;", "views", "m", "([Landroid/widget/TextView;)Ljava/lang/String;", "c", "", "pxValue", "n", "b", "u", "(Lcom/tplink/libtpinappmessaging/accessibility/b;[Ljava/lang/String;)Lcom/tplink/libtpinappmessaging/accessibility/b;", "o", "t", "a", "Ljava/lang/String;", "ACCESS_DEFAULT_CONTENT_DESCRIPTION", "(Landroid/view/View;)Lcom/tplink/libtpinappmessaging/accessibility/b;", "accessDelegate", "value", "h", "(Landroid/view/View;)Z", "q", "(Landroid/view/View;Z)V", "isAccessSelected", "g", "p", "isAccessChecked", "libtpinappmessaging_release"}, k = 2, mv = {1, 6, 0})
public final class IACAccessibilityUtilsKt {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final String f55334a = "ACCESS_DEFAULT_CONTENT_DESCRIPTION";

    @NotNull
    public static final b a(@NotNull View view) {
        f0.p(view, "<this>");
        a E = ViewCompat.E(view);
        b bVar = E instanceof b ? (b) E : null;
        if (bVar != null) {
            return bVar;
        }
        IACCustomAccessibilityDelegateCompat iACCustomAccessibilityDelegateCompat = new IACCustomAccessibilityDelegateCompat();
        ViewCompat.B1(view, iACCustomAccessibilityDelegateCompat);
        return iACCustomAccessibilityDelegateCompat;
    }

    public static final float b(@NotNull Context context) {
        f0.p(context, "context");
        return Settings.System.getFloat(context.getContentResolver(), "font_scale");
    }

    @Nullable
    public static final String c(@NotNull String str) {
        f0.p(str, "<this>");
        return (String) CollectionsKt___CollectionsKt.q3(StringsKt__StringsKt.T4(str, new String[]{b.f17338h}, false, 0, 6, (Object) null));
    }

    @NotNull
    public static final b d(@NotNull View view) {
        f0.p(view, "<this>");
        return e(view, "ACCESS_DEFAULT_CONTENT_DESCRIPTION");
    }

    @NotNull
    public static final b e(@NotNull View view, @NotNull String str) {
        f0.p(view, "<this>");
        f0.p(str, "contentDescription");
        if (!f0.g(str, "ACCESS_DEFAULT_CONTENT_DESCRIPTION")) {
            view.setContentDescription(str);
        }
        return a(view);
    }

    public static /* synthetic */ b f(View view, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = "ACCESS_DEFAULT_CONTENT_DESCRIPTION";
        }
        return e(view, str);
    }

    public static final boolean g(@NotNull View view) {
        f0.p(view, "<this>");
        return a(view).isChecked();
    }

    public static final boolean h(@NotNull View view) {
        f0.p(view, "<this>");
        return a(view).isSelected();
    }

    public static final boolean i(@NotNull Context context) {
        f0.p(context, "context");
        Object systemService = context.getSystemService("accessibility");
        if (systemService != null) {
            AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
            return accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
    }

    @NotNull
    @JvmOverloads
    public static final String j(@NotNull String... strArr) {
        f0.p(strArr, "ts");
        return l(strArr, (Boolean) null, 2, (Object) null);
    }

    @NotNull
    @JvmOverloads
    public static final String k(@NotNull String[] strArr, @Nullable Boolean bool) {
        f0.p(strArr, "ts");
        String str = f0.g(bool, Boolean.TRUE) ? MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR : ", ";
        int length = strArr.length;
        String str2 = "";
        for (int i10 = 0; i10 < length; i10++) {
            String str3 = strArr[i10];
            str2 = str2 + "%s";
            boolean z10 = true;
            if (i10 != strArr.length - 1) {
                if (str3.length() <= 0) {
                    z10 = false;
                }
                if (z10) {
                    str2 = str2 + str;
                }
            }
        }
        s0 s0Var = s0.f92571a;
        Object[] copyOf = Arrays.copyOf(strArr, strArr.length);
        String format = String.format(str2, Arrays.copyOf(copyOf, copyOf.length));
        f0.o(format, "format(format, *args)");
        return format;
    }

    public static /* synthetic */ String l(String[] strArr, Boolean bool, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bool = Boolean.FALSE;
        }
        return k(strArr, bool);
    }

    @NotNull
    public static final String m(@NotNull TextView... textViewArr) {
        f0.p(textViewArr, "views");
        StringBuilder sb2 = new StringBuilder();
        for (TextView text : textViewArr) {
            sb2.append(text.getText());
            sb2.append(AppInfo.f17638o);
        }
        String sb3 = sb2.toString();
        f0.o(sb3, "msg.toString()");
        return sb3;
    }

    public static final int n(@Nullable Context context, float f10) {
        if (context == null) {
            return 0;
        }
        return (int) ((f10 / context.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static final void o(@Nullable View view) {
        if (view != null) {
            t(a(view));
        }
    }

    public static final void p(@NotNull View view, boolean z10) {
        f0.p(view, "<this>");
        a(view).setCheckable(true);
        a(view).setChecked(z10);
    }

    public static final void q(@NotNull View view, boolean z10) {
        f0.p(view, "<this>");
        a(view).d(z10);
    }

    public static final void r(@NotNull View view, int i10) {
        f0.p(view, "<this>");
        view.setAccessibilityTraversalAfter(i10);
    }

    public static final void s(@NotNull View view, int i10) {
        f0.p(view, "<this>");
        view.setAccessibilityTraversalBefore(i10);
    }

    @NotNull
    public static final b t(@NotNull b bVar) {
        f0.p(bVar, "<this>");
        String name = Button.class.getName();
        f0.o(name, "Button::class.java.name");
        bVar.n(name);
        return bVar;
    }

    @NotNull
    public static final b u(@NotNull b bVar, @NotNull String... strArr) {
        f0.p(bVar, "<this>");
        f0.p(strArr, "ts");
        return bVar.r(new IACAccessibilityUtilsKt$setContentDescriptionByLabelAndValues$1(l((String[]) Arrays.copyOf(strArr, strArr.length), (Boolean) null, 2, (Object) null)));
    }
}
