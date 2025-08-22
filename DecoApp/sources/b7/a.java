package b7;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.design.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.tpm5.component.more.wan.b;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGFile;

@Metadata(d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000e\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0007\u001a\u0016\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007\u001a \u0010\t\u001a\u0004\u0018\u00010\u0000*\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0000\u001a\n\u0010\n\u001a\u00020\u0000*\u00020\u0006\u001a\n\u0010\u000b\u001a\u00020\u0000*\u00020\u0006\u001a\u000e\u0010\f\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0007\u001a\u0016\u0010\r\u001a\u00020\u0001*\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0007\u001a\n\u0010\u000e\u001a\u00020\u0001*\u00020\u0001\u001a$\u0010\u0014\u001a\u00020\u0013*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0012\u001a\u00020\u0001\u001a3\u0010\u001a\u001a\u00020\u0013*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\f\u0010\u001c\u001a\u00020\u0003*\u0004\u0018\u00010\u0000\u001a\u0016\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0000\"\u0014\u0010\"\u001a\u00020\u00008\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010!\"\u0014\u0010#\u001a\u00020\u00008\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010!¨\u0006$"}, d2 = {"", "", "c", "", "online", "d", "Landroid/content/Context;", "name", "clientType", "b", "a", "h", "e", "f", "g", "Landroidx/recyclerview/widget/RecyclerView$a0;", "currentPosition", "count", "firstPosition", "Lkotlin/d1;", "o", "Lcom/tplink/design/bottomsheet/TPModalBottomSheet;", "dstUriString", "Landroid/os/Bundle;", "extras", "flags", "m", "(Lcom/tplink/design/bottomsheet/TPModalBottomSheet;Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Integer;)V", "i", "context", "fileName", "Lorg/libpag/PAGFile;", "j", "Ljava/lang/String;", "WEBSITE_REGEX1", "WEBSITE_REGEX2", "design_release"}, k = 2, mv = {1, 7, 1})
public final class a {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private static final String f22423a = "^(\\S*\\.)?tplinkcloud.com(/\\S*)?$";
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f22424b = "^(\\S*\\.)?tp-link.com(/\\S*)?$";

    @NotNull
    public static final String a(@NotNull Context context) {
        f0.p(context, "<this>");
        String string = context.getString(c.k.account_deny_camera_permission_message, new Object[]{e7.c.b(context)});
        f0.o(string, "getString(R.string.accou…ssage, getAppNameLabel())");
        return string;
    }

    @Nullable
    public static final String b(@NotNull Context context, @Nullable String str, @Nullable String str2) {
        String string;
        f0.p(context, "<this>");
        if (!(str == null || str.length() == 0) || com.tplink.apps.architecture.lifecycle.a.h() == null) {
            return str;
        }
        a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
        f0.m(h10);
        Integer h11 = h10.h(str2);
        return (h11 == null || (string = context.getString(h11.intValue())) == null) ? str : string;
    }

    @DrawableRes
    public static final int c(@Nullable String str) {
        a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
        f0.m(h10);
        return a.e.f(h10, str, false, 2, (Object) null);
    }

    @DrawableRes
    public static final int d(@Nullable String str, boolean z10) {
        a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
        f0.m(h10);
        return h10.d(str, z10);
    }

    @DrawableRes
    public static final int e(@Nullable String str) {
        a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
        f0.m(h10);
        return a.e.c(h10, str, false, 2, (Object) null);
    }

    @DrawableRes
    public static final int f(@Nullable String str, boolean z10) {
        a.e h10 = com.tplink.apps.architecture.lifecycle.a.h();
        f0.m(h10);
        return h10.j(str, z10);
    }

    public static final int g(int i10) {
        return i10 >= 3 ? c.f.mp_svg_network_wifi_strong : i10 == 2 ? c.f.mp_svg_network_wifi_medium : c.f.mp_svg_network_wifi_weak;
    }

    @NotNull
    public static final String h(@NotNull Context context) {
        f0.p(context, "<this>");
        int i10 = Build.VERSION.SDK_INT;
        String string = context.getString(i10 >= 33 ? c.k.login_deny_storage_permission_message_api33 : i10 > 29 ? c.k.login_deny_storage_permission_message_api29 : c.k.login_deny_storage_permission_message, new Object[]{e7.c.b(context)});
        f0.o(string, "getString(tipRes, getAppNameLabel())");
        return string;
    }

    public static final boolean i(@Nullable String str) {
        if (!(str != null ? new Regex(f22423a).matches(str) : false)) {
            return str != null ? new Regex(f22424b).matches(str) : false;
        }
    }

    @NotNull
    public static final PAGFile j(@NotNull Context context, @NotNull String str) {
        String str2;
        PAGFile pAGFile;
        f0.p(context, "context");
        f0.p(str, "fileName");
        AssetManager assets = context.getResources().getAssets();
        int i10 = context.getResources().getConfiguration().uiMode;
        int r32 = StringsKt__StringsKt.r3(str, b.K, 0, false, 6, (Object) null);
        if ((i10 & 48) != 32 || r32 == -1) {
            pAGFile = PAGFile.Load(assets, str);
            str2 = "{\n        PAGFile.Load(a…rtManger, fileName)\n    }";
        } else {
            pAGFile = PAGFile.Load(assets, StringsKt__StringsKt.I4(str, r32, r32 + 1, "-night/").toString());
            if (pAGFile == null) {
                pAGFile = PAGFile.Load(assets, str);
            }
            str2 = "{\n        val nightFileN…rtManger, fileName)\n    }";
        }
        f0.o(pAGFile, str2);
        return pAGFile;
    }

    @JvmOverloads
    public static final void k(@NotNull TPModalBottomSheet tPModalBottomSheet, @NotNull String str) {
        f0.p(tPModalBottomSheet, "<this>");
        f0.p(str, "dstUriString");
        n(tPModalBottomSheet, str, (Bundle) null, (Integer) null, 6, (Object) null);
    }

    @JvmOverloads
    public static final void l(@NotNull TPModalBottomSheet tPModalBottomSheet, @NotNull String str, @Nullable Bundle bundle) {
        f0.p(tPModalBottomSheet, "<this>");
        f0.p(str, "dstUriString");
        n(tPModalBottomSheet, str, bundle, (Integer) null, 4, (Object) null);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0025, code lost:
        if (r0 == null) goto L_0x0027;
     */
    @kotlin.jvm.JvmOverloads
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void m(@org.jetbrains.annotations.NotNull com.tplink.design.bottomsheet.TPModalBottomSheet r3, @org.jetbrains.annotations.NotNull java.lang.String r4, @org.jetbrains.annotations.Nullable android.os.Bundle r5, @org.jetbrains.annotations.Nullable java.lang.Integer r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.f0.p(r3, r0)
            java.lang.String r0 = "dstUriString"
            kotlin.jvm.internal.f0.p(r4, r0)
            android.content.Context r0 = r3.getContext()     // Catch:{ ActivityNotFoundException -> 0x0056 }
            if (r0 == 0) goto L_0x0027
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ ActivityNotFoundException -> 0x0056 }
            r1.<init>()     // Catch:{ ActivityNotFoundException -> 0x0056 }
            java.lang.String r0 = r0.getPackageName()     // Catch:{ ActivityNotFoundException -> 0x0056 }
            r1.append(r0)     // Catch:{ ActivityNotFoundException -> 0x0056 }
            java.lang.String r0 = ".apps.intent.action.VIEW"
            r1.append(r0)     // Catch:{ ActivityNotFoundException -> 0x0056 }
            java.lang.String r0 = r1.toString()     // Catch:{ ActivityNotFoundException -> 0x0056 }
            if (r0 != 0) goto L_0x0029
        L_0x0027:
            java.lang.String r0 = "com.tplink.apps.intent.action.VIEW"
        L_0x0029:
            android.content.Intent r1 = new android.content.Intent     // Catch:{ ActivityNotFoundException -> 0x0056 }
            android.net.Uri r2 = android.net.Uri.parse(r4)     // Catch:{ ActivityNotFoundException -> 0x0056 }
            r1.<init>(r0, r2)     // Catch:{ ActivityNotFoundException -> 0x0056 }
            android.content.Context r0 = r3.getContext()     // Catch:{ ActivityNotFoundException -> 0x0056 }
            if (r0 == 0) goto L_0x003d
            java.lang.String r0 = r0.getPackageName()     // Catch:{ ActivityNotFoundException -> 0x0056 }
            goto L_0x003e
        L_0x003d:
            r0 = 0
        L_0x003e:
            r1.setPackage(r0)     // Catch:{ ActivityNotFoundException -> 0x0056 }
            if (r5 == 0) goto L_0x0046
            r1.putExtras(r5)     // Catch:{ ActivityNotFoundException -> 0x0056 }
        L_0x0046:
            if (r6 == 0) goto L_0x0052
            r6.intValue()     // Catch:{ ActivityNotFoundException -> 0x0056 }
            int r5 = r6.intValue()     // Catch:{ ActivityNotFoundException -> 0x0056 }
            r1.addFlags(r5)     // Catch:{ ActivityNotFoundException -> 0x0056 }
        L_0x0052:
            r3.startActivity(r1)     // Catch:{ ActivityNotFoundException -> 0x0056 }
            goto L_0x005d
        L_0x0056:
            r3 = move-exception
            r5 = 0
            java.lang.Object[] r5 = new java.lang.Object[r5]
            td.a.i(r3, r4, r5)
        L_0x005d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: b7.a.m(com.tplink.design.bottomsheet.TPModalBottomSheet, java.lang.String, android.os.Bundle, java.lang.Integer):void");
    }

    public static /* synthetic */ void n(TPModalBottomSheet tPModalBottomSheet, String str, Bundle bundle, Integer num, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        if ((i10 & 4) != 0) {
            num = null;
        }
        m(tPModalBottomSheet, str, bundle, num);
    }

    public static final void o(@NotNull RecyclerView.a0 a0Var, int i10, int i11, int i12) {
        int i13;
        View view;
        f0.p(a0Var, "<this>");
        if (i10 == i12 && i10 == i11 - 1) {
            view = a0Var.f13134a;
            i13 = c.f.mp_shape_card_background_both_corner;
        } else if (i10 == i12) {
            view = a0Var.f13134a;
            i13 = c.f.mp_shape_card_background_top_corner;
        } else {
            int i14 = i11 - 1;
            view = a0Var.f13134a;
            i13 = i10 == i14 ? c.f.mp_shape_card_background_bottom_corner : c.f.mp_shape_card_background_no_corner;
        }
        view.setBackgroundResource(i13);
    }

    public static /* synthetic */ void p(RecyclerView.a0 a0Var, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 0;
        }
        o(a0Var, i10, i11, i12);
    }
}
