package com.tplink.apps.architecture;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.annotation.ColorRes;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.architecture.lifecycle.a;
import com.tplink.apps.extensions.talkback.e;
import com.tplink.lib.networktoolsbox.common.utils.h;
import g7.b;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t1.c;

@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001b\b&\u0018\u0000 }*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\u00020\u0004:\u0001~B\u0007¢\u0006\u0004\b{\u0010|J\u0012\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0003J\b\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\n\u001a\u00020\u0007H\u0002J\b\u0010\f\u001a\u00020\u000bH\u0002J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0015J\u001b\u0010\u0010\u001a\u0004\u0018\u00018\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rH$¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\u000bH\u0014J\u0012\u0010\u0013\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH$J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u0015\u001a\u00020\u000bH\u0014J\b\u0010\u0016\u001a\u00020\u0007H\u0014J\b\u0010\u0017\u001a\u00020\u000bH\u0014J\b\u0010\u0018\u001a\u00020\u000bH\u0014J\b\u0010\u0019\u001a\u00020\u000bH\u0014J\u0012\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001f\u001a\u00020\u000bH\u0014J$\u0010#\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001dH\u0015J\u0010\u0010&\u001a\u00020$2\u0006\u0010%\u001a\u00020$H\u0004J\u0012\u0010(\u001a\u00020$2\b\b\u0001\u0010'\u001a\u00020$H\u0004J\u0014\u0010*\u001a\u0004\u0018\u00010)2\b\b\u0001\u0010'\u001a\u00020$H\u0004J\u0012\u0010+\u001a\u00020\u001d2\b\b\u0001\u0010'\u001a\u00020$H\u0004J\u001a\u0010.\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u001a2\b\u0010-\u001a\u0004\u0018\u00010\u001dH\u0004J\u0016\u00101\u001a\u00020\u000b2\f\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010/H\u0004J\u0016\u00102\u001a\u00020\u000b2\f\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010/H\u0004J/\u00106\u001a\u00020\u000b2\u0006\u00103\u001a\u00020\u001d2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00105\u001a\u0004\u0018\u00010$H\u0005¢\u0006\u0004\b6\u00107J/\u00109\u001a\u0002082\u0006\u00103\u001a\u00020\u001d2\n\b\u0002\u00104\u001a\u0004\u0018\u00010\r2\n\b\u0002\u00105\u001a\u0004\u0018\u00010$H\u0004¢\u0006\u0004\b9\u0010:J\b\u0010;\u001a\u00020\u0007H\u0014J\b\u0010=\u001a\u00020<H\u0016J\u0010\u0010@\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020>H\u0014J\b\u0010B\u001a\u00020AH\u0016J\b\u0010C\u001a\u00020\u000bH\u0016J\b\u0010D\u001a\u00020\u000bH\u0016J\u0010\u0010G\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020EH\u0016J\u0012\u0010H\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0014J\u0011\u0010I\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bI\u0010JJ\b\u0010K\u001a\u00020\u000bH\u0014J\b\u0010L\u001a\u00020\u000bH\u0014J\u0012\u0010N\u001a\u00020\u000b2\b\u0010M\u001a\u0004\u0018\u000108H\u0014J\u0010\u0010Q\u001a\u00020\u00072\u0006\u0010P\u001a\u00020OH\u0016J\b\u0010R\u001a\u00020\u000bH\u0016J\u0012\u0010U\u001a\u00020\u000b2\b\u0010T\u001a\u0004\u0018\u00010SH\u0016J\u0010\u0010V\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020\u001aH\u0014R\u0018\u0010Y\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020[0Z8\u0002X\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u001d\u0010c\u001a\u0004\u0018\u00010_8BX\u0002¢\u0006\f\n\u0004\b`\u0010]\u001a\u0004\ba\u0010bR\u001d\u0010h\u001a\u0004\u0018\u00010d8DX\u0002¢\u0006\f\n\u0004\be\u0010]\u001a\u0004\bf\u0010gR\u001b\u0010l\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\bi\u0010]\u001a\u0004\bj\u0010kR\u0018\u0010o\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\"\u0010u\u001a\u00028\u00008\u0004@\u0004X.¢\u0006\u0012\n\u0004\bp\u0010n\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u001b\u0010z\u001a\u00020[8DX\u0002¢\u0006\f\u001a\u0004\bv\u0010w*\u0004\bx\u0010y¨\u0006"}, d2 = {"Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Lt1/c;", "T", "Landroidx/appcompat/app/AppCompatActivity;", "Lg7/b$a;", "Landroid/view/WindowInsets;", "windowInsets", "", "M1", "P1", "N1", "Lkotlin/d1;", "y1", "Landroid/os/Bundle;", "savedInstanceState", "u1", "t1", "(Landroid/os/Bundle;)Lt1/c;", "f2", "e2", "b2", "U1", "O1", "a2", "Z1", "q1", "Landroid/view/View;", "rootBindView", "s1", "", "B1", "Y1", "category", "action", "label", "W1", "", "attrResId", "C1", "resId", "D1", "Landroid/graphics/drawable/Drawable;", "E1", "G1", "view", "tag", "d2", "Ljava/lang/Class;", "activity", "K1", "L1", "dstUriString", "extras", "flags", "S1", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Integer;)V", "Landroid/content/Intent;", "v1", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/Integer;)Landroid/content/Intent;", "p1", "Landroidx/appcompat/app/AppCompatDelegate;", "V0", "Landroid/content/Context;", "newBase", "attachBaseContext", "Landroid/content/res/Resources;", "getResources", "onAttachedToWindow", "onContentChanged", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "onCreate", "x1", "()Ljava/lang/Boolean;", "onResume", "onDestroy", "intent", "onNewIntent", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "onBackPressed", "Landroid/os/Message;", "msg", "handleMessage", "onPageReadOnly", "D", "Landroidx/appcompat/app/AppCompatDelegate;", "customAppCompatDelegate", "Lkotlin/p;", "Lg7/b;", "E", "Lkotlin/p;", "_activityHandlerDelegate", "Lcom/tplink/apps/architecture/lifecycle/a$d;", "F", "H1", "()Lcom/tplink/apps/architecture/lifecycle/a$d;", "defaultPageListener", "Lcom/tplink/apps/architecture/lifecycle/a$e;", "G", "F1", "()Lcom/tplink/apps/architecture/lifecycle/a$e;", "customResourcesDelegate", "H", "I1", "()Ljava/lang/String;", "navigationAction", "I", "Lt1/c;", "_viewBinding", "J", "J1", "()Lt1/c;", "c2", "(Lt1/c;)V", "viewBinding", "z1", "()Lg7/b;", "getActivityHandler$delegate", "(Lcom/tplink/apps/architecture/BaseMvvmActivity;)Ljava/lang/Object;", "activityHandler", "<init>", "()V", "K", "a", "architecture_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseMvvmActivity<T extends c> extends AppCompatActivity implements b.a {
    @NotNull
    public static final a K = new a((u) null);
    @NotNull
    public static final String L = "com.tplink.apps.intent.action.VIEW";
    @Nullable
    private AppCompatDelegate D;
    @NotNull
    private final p<b> E = r.a(new BaseMvvmActivity$_activityHandlerDelegate$1(this));
    @NotNull
    private final p F = r.a(BaseMvvmActivity$defaultPageListener$2.f28064a);
    @NotNull
    private final p G = r.a(BaseMvvmActivity$customResourcesDelegate$2.f28063a);
    @NotNull
    private final p H = r.a(new BaseMvvmActivity$navigationAction$2(this));
    @Nullable
    private T I;
    protected T J;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/tplink/apps/architecture/BaseMvvmActivity$a;", "", "", "MP_ACTION_VIEW", "Ljava/lang/String;", "<init>", "()V", "architecture_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    private static Object A1(BaseMvvmActivity<c> baseMvvmActivity) {
        return baseMvvmActivity.E;
    }

    private final a.d H1() {
        return (a.d) this.F.getValue();
    }

    private final String I1() {
        return (String) this.H.getValue();
    }

    @RequiresApi(api = 28)
    private final boolean M1(WindowInsets windowInsets) {
        DisplayCutout a10;
        List a11;
        if (windowInsets == null || (a10 = windowInsets.getDisplayCutout()) == null || (a11 = a10.getBoundingRects()) == null) {
            return false;
        }
        return !a11.isEmpty();
    }

    private final boolean N1() {
        return Build.VERSION.SDK_INT == 26 && P1();
    }

    private final boolean P1() {
        boolean z10;
        Exception e10;
        try {
            Object obj = Class.forName("com.android.internal.R$styleable").getField("Window").get((Object) null);
            f0.n(obj, "null cannot be cast to non-null type kotlin.IntArray");
            TypedArray obtainStyledAttributes = obtainStyledAttributes((int[]) obj);
            f0.o(obtainStyledAttributes, "obtainStyledAttributes(styleableRes)");
            Method method = ActivityInfo.class.getMethod("isTranslucentOrFloating", new Class[]{TypedArray.class});
            f0.o(method, "ActivityInfo::class.java…, TypedArray::class.java)");
            method.setAccessible(true);
            Object invoke = method.invoke((Object) null, new Object[]{obtainStyledAttributes});
            f0.n(invoke, "null cannot be cast to non-null type kotlin.Boolean");
            z10 = ((Boolean) invoke).booleanValue();
            try {
                method.setAccessible(false);
            } catch (Exception e11) {
                e10 = e11;
            }
        } catch (Exception e12) {
            Exception exc = e12;
            z10 = false;
            e10 = exc;
            td.a.e("isTranslucentOrFloating", "exception is: " + e10);
            return z10;
        }
        return z10;
    }

    public static /* synthetic */ void T1(BaseMvvmActivity baseMvvmActivity, String str, Bundle bundle, Integer num, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                bundle = null;
            }
            if ((i10 & 4) != 0) {
                num = null;
            }
            baseMvvmActivity.S1(str, bundle, num);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateModularActivity");
    }

    public static /* synthetic */ void X1(BaseMvvmActivity baseMvvmActivity, String str, String str2, String str3, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                str3 = null;
            }
            baseMvvmActivity.W1(str, str2, str3);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDataTrackEvent");
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0011, code lost:
        r0 = r0.g(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void r1(com.tplink.apps.architecture.BaseMvvmActivity r2) {
        /*
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.f0.p(r2, r0)
            androidx.appcompat.app.ActionBar r0 = r2.W0()
            if (r0 != 0) goto L_0x002a
            com.tplink.apps.architecture.lifecycle.a$d r0 = r2.H1()
            if (r0 == 0) goto L_0x001c
            java.lang.Integer r0 = r0.g(r2)
            if (r0 == 0) goto L_0x001c
            int r0 = r0.intValue()
            goto L_0x001d
        L_0x001c:
            r0 = 0
        L_0x001d:
            android.view.View r0 = r2.findViewById(r0)
            boolean r1 = r0 instanceof androidx.appcompat.widget.Toolbar
            if (r1 == 0) goto L_0x002a
            androidx.appcompat.widget.Toolbar r0 = (androidx.appcompat.widget.Toolbar) r0
            r2.f1(r0)
        L_0x002a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.architecture.BaseMvvmActivity.r1(com.tplink.apps.architecture.BaseMvvmActivity):void");
    }

    public static /* synthetic */ Intent w1(BaseMvvmActivity baseMvvmActivity, String str, Bundle bundle, Integer num, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                bundle = null;
            }
            if ((i10 & 4) != 0) {
                num = null;
            }
            return baseMvvmActivity.v1(str, bundle, num);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildModularNavigateIntent");
    }

    private final void y1() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mActivityInfo");
            f0.o(declaredField, "activityClass.getDeclaredField(\"mActivityInfo\")");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            f0.n(obj, "null cannot be cast to non-null type android.content.pm.ActivityInfo");
            ((ActivityInfo) obj).screenOrientation = -1;
        } catch (Exception e10) {
            td.a.e("fixOrientation", "exception is: " + e10);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public String B1() {
        return null;
    }

    /* access modifiers changed from: protected */
    public final int C1(int i10) {
        TypedValue typedValue = new TypedValue();
        getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId;
    }

    /* access modifiers changed from: protected */
    public final int D1(@ColorRes int i10) {
        a.e F1 = F1();
        return F1 != null ? F1.b(this, i10) : ContextCompat.getColor(this, i10);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r0.a(r1, r2);
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.drawable.Drawable E1(@androidx.annotation.DrawableRes int r2) {
        /*
            r1 = this;
            com.tplink.apps.architecture.lifecycle.a$e r0 = r1.F1()
            if (r0 == 0) goto L_0x000c
            android.graphics.drawable.Drawable r0 = r0.a(r1, r2)
            if (r0 != 0) goto L_0x0010
        L_0x000c:
            android.graphics.drawable.Drawable r0 = e.a.b(r1, r2)
        L_0x0010:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.architecture.BaseMvvmActivity.E1(int):android.graphics.drawable.Drawable");
    }

    /* access modifiers changed from: protected */
    @Nullable
    public final a.e F1() {
        return (a.e) this.G.getValue();
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final String G1(@StringRes int i10) {
        String g10;
        a.e F1 = F1();
        if (F1 != null && (g10 = F1.g(this, i10)) != null) {
            return g10;
        }
        String string = getString(i10);
        f0.o(string, "getString(resId)");
        return string;
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final T J1() {
        T t10 = this.J;
        if (t10 != null) {
            return t10;
        }
        f0.S("viewBinding");
        return null;
    }

    /* access modifiers changed from: protected */
    public final void K1(@Nullable Class<?> cls) {
        startActivity(new Intent(this, cls));
    }

    /* access modifiers changed from: protected */
    public final void L1(@Nullable Class<?> cls) {
        startActivity(new Intent(this, cls));
        overridePendingTransition(0, 0);
    }

    /* access modifiers changed from: protected */
    public boolean O1() {
        return false;
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void Q1(@NotNull String str) {
        f0.p(str, "dstUriString");
        T1(this, str, (Bundle) null, (Integer) null, 6, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void R1(@NotNull String str, @Nullable Bundle bundle) {
        f0.p(str, "dstUriString");
        T1(this, str, bundle, (Integer) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void S1(@NotNull String str, @Nullable Bundle bundle, @Nullable Integer num) {
        f0.p(str, "dstUriString");
        try {
            Intent intent = new Intent(I1(), Uri.parse(str));
            intent.setPackage(getPackageName());
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (num != null) {
                num.intValue();
                intent.addFlags(num.intValue());
            }
            startActivity(intent);
        } catch (ActivityNotFoundException e10) {
            td.a.i(e10, str, new Object[0]);
        }
    }

    /* access modifiers changed from: protected */
    public void U1() {
        Intent launchIntentForPackage = getPackageManager().getLaunchIntentForPackage(getPackageName());
        f0.m(launchIntentForPackage);
        launchIntentForPackage.addFlags(335577088);
        startActivity(launchIntentForPackage);
        finish();
    }

    @NotNull
    public AppCompatDelegate V0() {
        if (H1() == null) {
            AppCompatDelegate V0 = super.V0();
            f0.o(V0, "super.getDelegate()");
            return V0;
        }
        a.d H1 = H1();
        f0.m(H1);
        Pair<Boolean, p<AppCompatDelegate>> e10 = H1.e(this);
        if (e10.getFirst().booleanValue()) {
            if (this.D == null) {
                p<AppCompatDelegate> second = e10.getSecond();
                f0.m(second);
                this.D = (AppCompatDelegate) second.getValue();
            }
            AppCompatDelegate appCompatDelegate = this.D;
            f0.m(appCompatDelegate);
            return appCompatDelegate;
        }
        this.D = null;
        AppCompatDelegate V02 = super.V0();
        f0.o(V02, "super.getDelegate()");
        return V02;
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public final void V1(@NotNull String str, @NotNull String str2) {
        f0.p(str, "category");
        f0.p(str2, h.f54092e);
        X1(this, str, str2, (String) null, 4, (Object) null);
    }

    /* access modifiers changed from: protected */
    @JvmOverloads
    public void W1(@NotNull String str, @NotNull String str2, @Nullable String str3) {
        a.c c10;
        f0.p(str, "category");
        f0.p(str2, h.f54092e);
        a.d H1 = H1();
        if (H1 != null && (c10 = H1.c()) != null) {
            c10.c(str, str2, str3);
        }
    }

    /* access modifiers changed from: protected */
    public void Y1() {
        a.d H1;
        a.c c10;
        String B1 = B1();
        if (B1 != null && (H1 = H1()) != null && (c10 = H1.c()) != null) {
            c10.d(this, B1);
        }
    }

    /* access modifiers changed from: protected */
    public void Z1() {
        a.d H1 = H1();
        if (H1 != null) {
            H1.b(this, new BaseMvvmActivity$onPageDataChanged$1(this));
        }
    }

    /* access modifiers changed from: protected */
    public void a2() {
        finish();
    }

    /* access modifiers changed from: protected */
    public void attachBaseContext(@NotNull Context context) {
        Resources resources;
        f0.p(context, "newBase");
        if (p1() && Build.VERSION.SDK_INT > 24 && (resources = context.getResources()) != null) {
            if (!(resources.getConfiguration().fontScale == 1.0f)) {
                Configuration configuration = resources.getConfiguration();
                configuration.fontScale = 1.0f;
                super.attachBaseContext(context.createConfigurationContext(configuration));
                return;
            }
        }
        super.attachBaseContext(context);
    }

    /* access modifiers changed from: protected */
    public void b2(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    public final void c2(@NotNull T t10) {
        f0.p(t10, "<set-?>");
        this.J = t10;
    }

    /* access modifiers changed from: protected */
    public final void d2(@NotNull View view, @Nullable String str) {
        f0.p(view, "view");
        a.d H1 = H1();
        if (H1 != null) {
            H1.a(view, str);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void e2(@Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    public void f2() {
    }

    @NotNull
    public Resources getResources() {
        Resources resources = super.getResources();
        Configuration configuration = resources.getConfiguration();
        float f10 = configuration.fontScale;
        if (p1()) {
            if (!(configuration.fontScale == 1.0f)) {
                configuration.fontScale = 1.0f;
            }
            f0.o(resources, "resources");
            return resources;
        }
        zb.a aVar = zb.a.f53454a;
        if (Float.compare(f10, aVar.b()) != 0) {
            configuration.fontScale = aVar.b();
        }
        f0.o(resources, "resources");
        return resources;
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        f0.o(resources, "resources");
        return resources;
    }

    public void handleMessage(@Nullable Message message) {
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Build.VERSION.SDK_INT >= 28 && M1(getWindow().getDecorView().getRootWindowInsets())) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
    }

    public void onBackPressed() {
        if (f.c(this)) {
            return;
        }
        if (O1()) {
            Z1();
        } else {
            super.onBackPressed();
        }
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
        f0.p(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        if (com.tplink.apps.architecture.lifecycle.a.f() != null && e7.c.p(this)) {
            com.tplink.libtputility.platform.a.m(this);
        }
    }

    public void onContentChanged() {
        super.onContentChanged();
        s1(getWindow().peekDecorView());
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        td.a.f("Activity Action:" + getClass().getSimpleName() + " Created!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
        if (N1()) {
            y1();
        } else {
            setRequestedOrientation(e7.c.p(this) ? -1 : 1);
        }
        super.onCreate(bundle);
        z(com.tplink.apps.architecture.lifecycle.a.f28101a);
        if (isTaskRoot() || !getIntent().hasCategory("android.intent.category.LAUNCHER") || !f0.g("android.intent.action.MAIN", getIntent().getAction())) {
            Boolean x12 = x1();
            if (f0.g(x12, Boolean.FALSE)) {
                U1();
                return;
            }
            if (f0.g(x12, Boolean.TRUE)) {
                T t12 = t1(bundle);
                this.I = t12;
                if (t12 != null) {
                    f0.m(t12);
                    c2(t12);
                    setContentView(J1().getRoot());
                } else {
                    u1(bundle);
                }
            }
            q1();
            e2(bundle);
            return;
        }
        b2(bundle);
        finish();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        if (this.J != null) {
            f2();
        }
        W(com.tplink.apps.architecture.lifecycle.a.f28101a);
        if (this.E.isInitialized()) {
            z1().removeCallbacksAndMessages((Object) null);
        }
        td.a.f("Activity Action:" + getClass().getSimpleName() + " destroyed!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
    }

    /* access modifiers changed from: protected */
    public void onNewIntent(@Nullable Intent intent) {
        int i10;
        FragmentManager B0 = B0();
        f0.o(B0, "this.supportFragmentManager");
        List<Fragment> I0 = B0.I0();
        f0.o(I0, "fragmentManager.fragments");
        if ((!I0.isEmpty()) && I0.size() - 1 >= 0) {
            while (true) {
                int i11 = i10 - 1;
                Fragment fragment = I0.get(i10);
                if (((fragment instanceof BaseMvvmFragment) && ((BaseMvvmFragment) fragment).b1(intent)) || (((fragment instanceof BaseMvvmModalSheet) && ((BaseMvvmModalSheet) fragment).k3(intent)) || i11 < 0)) {
                    break;
                }
                i10 = i11;
            }
        }
        super.onNewIntent(intent);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (super.onOptionsItemSelected(menuItem)) {
            return true;
        }
        if (menuItem.getItemId() != 16908332) {
            return false;
        }
        onBackPressed();
        return true;
    }

    /* access modifiers changed from: protected */
    public void onPageReadOnly(@NotNull View view) {
        f0.p(view, "view");
        a.d H1 = H1();
        if (H1 != null) {
            H1.f(view, (gm.a<d1>) null);
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        Y1();
    }

    /* access modifiers changed from: protected */
    public boolean p1() {
        return false;
    }

    /* access modifiers changed from: protected */
    public void q1() {
        z1().post(new c(this));
    }

    /* access modifiers changed from: protected */
    public void s1(@Nullable View view) {
        a.d H1;
        if (e.c(this) && view != null && (H1 = H1()) != null) {
            H1.d(view);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    public abstract T t1(@Nullable Bundle bundle);

    /* access modifiers changed from: protected */
    @Deprecated(message = "已废弃，不再推荐使用，仅作为已有代码过渡兼容考虑", replaceWith = @ReplaceWith(expression = "bindContentView", imports = {}))
    public void u1(@Nullable Bundle bundle) {
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final Intent v1(@NotNull String str, @Nullable Bundle bundle, @Nullable Integer num) {
        f0.p(str, "dstUriString");
        Intent intent = new Intent(I1(), Uri.parse(str));
        intent.setPackage(getPackageName());
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        if (num != null) {
            num.intValue();
            intent.addFlags(num.intValue());
        }
        return intent;
    }

    @Nullable
    public Boolean x1() {
        return com.tplink.apps.architecture.lifecycle.a.b(this);
    }

    /* access modifiers changed from: protected */
    @NotNull
    public final b z1() {
        return this.E.getValue();
    }
}
