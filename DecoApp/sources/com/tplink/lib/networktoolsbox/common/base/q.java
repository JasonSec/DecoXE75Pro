package com.tplink.lib.networktoolsbox.common.base;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.c;
import bb.e;
import com.google.gson.Gson;
import com.tplink.base.util.z;
import com.tplink.design.dialog.b;
import com.tplink.design.extentions.f;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.utils.tracker.model.GAAllowStatus;
import ec.a;
import kotlin.Metadata;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sb.d;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b'\u0010(J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002Jb\u0010\u0011\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eH\u0007J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\tJ4\u0010\u0013\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eJf\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000e2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eJ\u0012\u0010\u0015\u001a\u00020\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u0016\u001a\u00020\u0004R\u0014\u0010\u0019\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002XT¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\t8\u0002XT¢\u0006\u0006\n\u0004\b\u001e\u0010\u0018R\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0011\u0010&\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/q;", "", "Landroid/content/Context;", "context", "Lkotlin/d1;", "i", "", "allow", "A", "", "title", "message", "negBtnText", "posBtnText", "Lkotlin/Function0;", "positiveBlock", "negativeBlock", "s", "n", "l", "w", "j", "g", "b", "Ljava/lang/String;", "POSITIVE_BTN_TEXT", "", "c", "I", "LOADING_TIME", "d", "NEVER_SHOW_LOCATION_PERMISSION_DIALOG", "Landroidx/appcompat/app/c;", "e", "Landroidx/appcompat/app/c;", "msgDialog", "h", "()Z", "isMessageDialogShowing", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public final class q {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final q f54007a = new q();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f54008b = "OK";

    /* renamed from: c  reason: collision with root package name */
    private static final int f54009c = 3500;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private static final String f54010d = "never show location permission dialog";
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private static c f54011e;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/tplink/lib/networktoolsbox/common/base/q$a", "Lcom/tplink/design/extentions/a;", "Landroidx/appcompat/app/c;", "dialog", "Lkotlin/d1;", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a implements com.tplink.design.extentions.a {

        /* renamed from: d  reason: collision with root package name */
        private static sb.c f54012d;

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ gm.a<d1> f54013a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ gm.a<d1> f54014b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f54015c;

        a(gm.a<d1> aVar, gm.a<d1> aVar2, Context context) {
            this.f54013a = aVar;
            this.f54014b = aVar2;
            this.f54015c = context;
        }

        /* access modifiers changed from: private */
        public static final void e(c cVar, gm.a aVar, View view) {
            if (f54012d == null) {
                f54012d = new sb.c();
            }
            if (!f54012d.b(d.b("com/tplink/lib/networktoolsbox/common/base/DialogUtil$showLocationPermissionDialog$1$1", "onShow$lambda$0", new Object[]{view}))) {
                f0.p(cVar, "$dialog");
                cVar.dismiss();
                q.f54007a.A(true);
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }

        /* access modifiers changed from: private */
        public static final void f(c cVar, gm.a aVar, View view) {
            if (f54012d == null) {
                f54012d = new sb.c();
            }
            if (!f54012d.b(d.b("com/tplink/lib/networktoolsbox/common/base/DialogUtil$showLocationPermissionDialog$1$1", "onShow$lambda$1", new Object[]{view}))) {
                f0.p(cVar, "$dialog");
                cVar.dismiss();
                q.f54007a.A(false);
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }

        /* access modifiers changed from: private */
        public static final void g(c cVar, Context context, gm.a aVar, View view) {
            if (f54012d == null) {
                f54012d = new sb.c();
            }
            if (!f54012d.b(d.b("com/tplink/lib/networktoolsbox/common/base/DialogUtil$showLocationPermissionDialog$1$1", "onShow$lambda$2", new Object[]{view}))) {
                f0.p(cVar, "$dialog");
                cVar.dismiss();
                q qVar = q.f54007a;
                qVar.A(false);
                qVar.i(context);
                if (aVar != null) {
                    aVar.invoke();
                }
            }
        }

        public void a(@NotNull c cVar) {
            f0.p(cVar, "dialog");
            TextView textView = (TextView) cVar.findViewById(c.i.btn_enable);
            TextView textView2 = (TextView) cVar.findViewById(c.i.btn_continue);
            TextView textView3 = (TextView) cVar.findViewById(c.i.btn_never_ask);
            if (textView != null) {
                textView.setOnClickListener(new n(cVar, this.f54013a));
            }
            if (textView2 != null) {
                textView2.setOnClickListener(new o(cVar, this.f54014b));
            }
            if (textView3 != null) {
                textView3.setOnClickListener(new p(cVar, this.f54015c, this.f54014b));
            }
        }
    }

    private q() {
    }

    /* access modifiers changed from: private */
    public final void A(boolean z10) {
        if (!NetworkToolsBox.Companion.d()) {
            sk.c.k().v(a.b.f66012r, a.C0487a.f65970m0, new Gson().z(new GAAllowStatus(z10)));
        }
    }

    /* access modifiers changed from: private */
    public final void i(Context context) {
        z.I(new e(context), f54010d, true);
    }

    public static /* synthetic */ void k(q qVar, Context context, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        qVar.j(context);
    }

    public static /* synthetic */ void m(q qVar, Context context, gm.a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = null;
        }
        if ((i10 & 4) != 0) {
            aVar2 = null;
        }
        qVar.l(context, aVar, aVar2);
    }

    public static /* synthetic */ void t(q qVar, Context context, String str, String str2, String str3, String str4, gm.a aVar, gm.a aVar2, int i10, Object obj) {
        qVar.s(context, str, str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? f54008b : str4, (i10 & 32) != 0 ? null : aVar, (i10 & 64) != 0 ? null : aVar2);
    }

    /* access modifiers changed from: private */
    public static final void u(gm.a aVar, DialogInterface dialogInterface, int i10) {
        if (aVar != null) {
            aVar.invoke();
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void v(gm.a aVar, DialogInterface dialogInterface, int i10) {
        if (aVar != null) {
            aVar.invoke();
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public static /* synthetic */ void x(q qVar, Context context, String str, String str2, String str3, String str4, gm.a aVar, gm.a aVar2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            context = null;
        }
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            aVar = null;
        }
        if ((i10 & 64) != 0) {
            aVar2 = null;
        }
        qVar.w(context, str, str2, str3, str4, aVar, aVar2);
    }

    /* access modifiers changed from: private */
    public static final void y(gm.a aVar, DialogInterface dialogInterface, int i10) {
        if (aVar != null) {
            aVar.invoke();
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public static final void z(gm.a aVar, DialogInterface dialogInterface, int i10) {
        if (aVar != null) {
            aVar.invoke();
        }
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    public final void g() {
        b.f46261a.d();
    }

    public final boolean h() {
        androidx.appcompat.app.c cVar = f54011e;
        if (cVar != null) {
            f0.m(cVar);
            if (cVar.isShowing()) {
                return true;
            }
        }
        return false;
    }

    public final void j(@Nullable Context context) {
        if (context != null) {
            b.a.A(b.f46261a, context, (Integer) null, (CharSequence) null, (Integer) null, 8, (Object) null);
        }
    }

    public final void l(@Nullable Context context, @Nullable gm.a<d1> aVar, @Nullable gm.a<d1> aVar2) {
        if (z.x(new e(context), f54010d)) {
            if (aVar2 != null) {
                aVar2.invoke();
            }
        } else if (context != null) {
            x2.b Z = new x2.b(context).L(c.l.tools_dialog_permisstion_request).d(false);
            f0.o(Z, "MaterialAlertDialogBuild…    .setCancelable(false)");
            f54011e = f.o(Z, new a(aVar, aVar2, context));
        }
    }

    public final void n(@Nullable Context context, @Nullable String str) {
        if (context != null) {
            f54011e = new x2.b(context).n(str).B(c.r.tools_common_ok, (DialogInterface.OnClickListener) null).d(false).O();
        }
    }

    @JvmOverloads
    public final void o(@Nullable Context context, @Nullable String str, @Nullable String str2) {
        t(this, context, str, str2, (String) null, (String) null, (gm.a) null, (gm.a) null, 120, (Object) null);
    }

    @JvmOverloads
    public final void p(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        t(this, context, str, str2, str3, (String) null, (gm.a) null, (gm.a) null, 112, (Object) null);
    }

    @JvmOverloads
    public final void q(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        t(this, context, str, str2, str3, str4, (gm.a) null, (gm.a) null, 96, (Object) null);
    }

    @JvmOverloads
    public final void r(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable gm.a<d1> aVar) {
        t(this, context, str, str2, str3, str4, aVar, (gm.a) null, 64, (Object) null);
    }

    @JvmOverloads
    public final void s(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable gm.a<d1> aVar, @Nullable gm.a<d1> aVar2) {
        if (context != null) {
            f54011e = new x2.b(context).K(str).n(str2).C(str4, new j(aVar)).s(str3, new k(aVar2)).O();
        }
    }

    public final void w(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable gm.a<d1> aVar, @Nullable gm.a<d1> aVar2) {
        if (context != null) {
            f54011e = new x2.b(context).K(str).n(str2).C(str3, new l(aVar)).s(str4, new m(aVar2)).O();
        }
    }
}
