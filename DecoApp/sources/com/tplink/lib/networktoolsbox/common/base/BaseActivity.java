package com.tplink.lib.networktoolsbox.common.base;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.view.DisplayCutout;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowInsets;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.design.dialog.b;
import com.tplink.lib.networktoolsbox.NetworkToolsBox;
import com.tplink.lib.networktoolsbox.c;
import com.tplink.lib.networktoolsbox.common.base.wifi.d;
import com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode;
import com.tplink.lib.networktoolsbox.common.utils.TpToolsErrMsg;
import com.tplink.lib.networktoolsbox.common.utils.extend.ExtensionKt;
import com.tplink.lib.networktoolsbox.common.utils.h;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.d1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t1.c;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 <*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001=B\u0007¢\u0006\u0004\b:\u0010;J\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\n\u001a\u00020\u0006H\u0002J\b\u0010\u000b\u001a\u00020\u0006H\u0002J\b\u0010\f\u001a\u00020\bH\u0002JA\u0010\u0012\u001a\u00020\b\"\b\b\u0001\u0010\u0002*\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0016\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014J\u0010\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0016J\u0010\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0006H\u0004JP\u0010%\u001a\u00020\b2\u0010\b\u0002\u0010!\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0010\b\u0002\u0010#\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0010\b\u0002\u0010$\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH\u0004J,\u0010(\u001a\u00020\b2\u0010\b\u0002\u0010&\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0010\b\u0002\u0010'\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH\u0004J\u001a\u0010*\u001a\u00020\b2\u0010\b\u0002\u0010)\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH\u0004J\b\u0010+\u001a\u00020\bH\u0016J\u0012\u0010.\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010,H\u0014J\u0010\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0014J\u0010\u00103\u001a\u00020\b2\u0006\u00102\u001a\u00020/H\u0014J\u0010\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020/H\u0014J\u0012\u00107\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u000106H\u0014J\u0010\u00108\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0004J?\u00109\u001a\u00020\b\"\b\b\u0001\u0010\u0002*\u00020\r2\u0006\u0010\u000e\u001a\u00028\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000f2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f¢\u0006\u0004\b9\u0010\u0013¨\u0006>"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity;", "Lt1/c;", "T", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "Landroid/view/WindowInsets;", "windowInsets", "", "M1", "Lkotlin/d1;", "D2", "P1", "N1", "y1", "Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;", "viewModel", "Lkotlin/Function0;", "successBlock", "errorBlock", "q2", "(Lcom/tplink/lib/networktoolsbox/common/base/BaseViewModel;Lgm/a;Lgm/a;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "x1", "()Ljava/lang/Boolean;", "Landroid/content/Intent;", "intent", "onNewIntent", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "lightStatusBar", "E2", "wifiEnableBlock", "wifiConnectBlock", "wifiDisConnectBlock", "wifiChangeBlock", "y2", "positiveBlock", "negativeBlock", "s2", "block", "v2", "onBackPressed", "", "toolbarTitle", "J2", "", "titleSrc", "I2", "icon", "F2", "iconDescriptionRes", "H2", "Landroid/graphics/drawable/Drawable;", "G2", "K2", "o2", "<init>", "()V", "M", "a", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
public abstract class BaseActivity<T extends c> extends BaseMvvmActivity<T> {
    @NotNull
    public static final a M = new a((u) null);
    private static final int P = -1;
    private static final int Q = 2;
    private static int S = -1;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0016\u0010\u0006\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\t"}, d2 = {"Lcom/tplink/lib/networktoolsbox/common/base/BaseActivity$a;", "", "", "STATUS_FORCE_KILLED", "I", "STATUS_NORMAL", "appStatus", "<init>", "()V", "libNetworkToolsBox_release"}, k = 1, mv = {1, 7, 1})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f53931a;

        /* JADX WARNING: Can't wrap try/catch for region: R(17:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|17) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0034 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x003d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x002b */
        static {
            /*
                com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode[] r0 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.TYPE_CAST_EXCEPTION_NULL_TO_NONE_NULL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_ASK_LOCATION_PERMISSION     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_NO_NETWORK     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_COMMON_ERROR     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_TARGET_HOST_UNREACHABLE     // Catch:{ NoSuchFieldError -> 0x0034 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0034 }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0034 }
            L_0x0034:
                com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_SHOW_MSG     // Catch:{ NoSuchFieldError -> 0x003d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003d }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003d }
            L_0x003d:
                com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode r1 = com.tplink.lib.networktoolsbox.common.model.TpToolsErrorCode.ERROR_CODE_SHOW_CLEAR_HISTORY_DIALOG     // Catch:{ NoSuchFieldError -> 0x0046 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0046 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0046 }
            L_0x0046:
                f53931a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.lib.networktoolsbox.common.base.BaseActivity.b.<clinit>():void");
        }
    }

    /* access modifiers changed from: private */
    public static final void A2(gm.a aVar, gm.a aVar2, gm.a aVar3, Boolean bool) {
        f0.o(bool, "t");
        if (bool.booleanValue()) {
            if (!f0.g(d.l().m(), d.l().k())) {
                if (aVar != null) {
                    aVar.invoke();
                }
                if (aVar2 != null) {
                    aVar2.invoke();
                }
            }
        } else if (aVar3 != null) {
            aVar3.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void B2(gm.a aVar, gm.a aVar2, gm.a aVar3, Boolean bool) {
        f0.o(bool, "t");
        if (bool.booleanValue()) {
            if (aVar != null) {
                aVar.invoke();
            }
            if (aVar2 != null) {
                aVar2.invoke();
            }
        } else if (aVar3 != null) {
            aVar3.invoke();
        }
    }

    /* access modifiers changed from: private */
    public static final void C2(Void voidR) {
    }

    private final void D2() {
        Intent launchIntentForPackage = getApplication().getPackageManager().getLaunchIntentForPackage(getPackageName());
        f0.m(launchIntentForPackage);
        if (f0.g(getComponentName().toString(), String.valueOf(launchIntentForPackage.getComponent())) || ((getIntent() != null && (f0.g("android.appwidget.action.APPWIDGET_CONFIGURE", getIntent().getAction()) || f0.g(getIntent().getStringExtra("from"), h.f54090c))) || !NetworkToolsBox.Companion.d())) {
            S = 2;
        }
    }

    /* access modifiers changed from: private */
    public static final void L2(BaseActivity baseActivity, com.tplink.lib.networktoolsbox.common.utils.c cVar) {
        Boolean bool;
        f0.p(baseActivity, "this$0");
        if (cVar != null && (bool = (Boolean) cVar.a()) != null) {
            if (bool.booleanValue()) {
                q.f54007a.j(baseActivity);
            } else {
                q.f54007a.g();
            }
        }
    }

    @RequiresApi(api = 28)
    private final boolean M1(WindowInsets windowInsets) {
        DisplayCutout a10;
        if (!(windowInsets == null || (a10 = windowInsets.getDisplayCutout()) == null)) {
            List a11 = a10.getBoundingRects();
            f0.o(a11, "cutout.boundingRects");
            if (!a11.isEmpty()) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: private */
    public static final void M2(BaseActivity baseActivity, com.tplink.lib.networktoolsbox.common.utils.c cVar) {
        TpToolsErrMsg tpToolsErrMsg;
        b.a aVar;
        int i10;
        f0.p(baseActivity, "this$0");
        if (cVar != null && (tpToolsErrMsg = (TpToolsErrMsg) cVar.a()) != null) {
            q qVar = q.f54007a;
            if (!qVar.h()) {
                switch (b.f53931a[tpToolsErrMsg.getCode().ordinal()]) {
                    case 1:
                        return;
                    case 2:
                        qVar.l(baseActivity, tpToolsErrMsg.getPositiveAction(), tpToolsErrMsg.getNegtiveAction());
                        return;
                    case 3:
                        aVar = com.tplink.design.dialog.b.f46261a;
                        i10 = c.r.tools_can_not_connect_to_internet;
                        break;
                    case 4:
                        aVar = com.tplink.design.dialog.b.f46261a;
                        i10 = c.r.tools_common_failed;
                        break;
                    case 5:
                        aVar = com.tplink.design.dialog.b.f46261a;
                        i10 = c.r.tools_target_host_unreachable;
                        break;
                    case 6:
                        qVar.n(baseActivity, tpToolsErrMsg.getErrMsg());
                        return;
                    case 7:
                        qVar.w(baseActivity, (String) null, baseActivity.getString(c.r.tools_common_clear_history_tips), baseActivity.getString(c.r.tools_action_clear), baseActivity.getString(c.r.tools_common_cancel), tpToolsErrMsg.getPositiveAction(), (gm.a<d1>) null);
                        return;
                    default:
                        TpToolsErrMsg.a aVar2 = TpToolsErrMsg.Companion;
                        BaseActivity baseActivity2 = baseActivity;
                        String title = TpToolsErrMsg.a.b(aVar2, baseActivity2, tpToolsErrMsg.getCode(), (gm.a) null, (gm.a) null, 12, (Object) null).getTitle();
                        String errMsg = TpToolsErrMsg.a.b(aVar2, baseActivity2, tpToolsErrMsg.getCode(), (gm.a) null, (gm.a) null, 12, (Object) null).getErrMsg();
                        String negtiveStr = TpToolsErrMsg.a.b(aVar2, baseActivity2, tpToolsErrMsg.getCode(), (gm.a) null, (gm.a) null, 12, (Object) null).getNegtiveStr();
                        TpToolsErrMsg.a aVar3 = aVar2;
                        BaseActivity baseActivity3 = baseActivity;
                        String str = title;
                        String str2 = errMsg;
                        String str3 = negtiveStr;
                        qVar.s(baseActivity3, str, str2, str3, TpToolsErrMsg.a.b(aVar3, baseActivity2, tpToolsErrMsg.getCode(), (gm.a) null, (gm.a) null, 12, (Object) null).getPositiveStr(), tpToolsErrMsg.getPositiveAction(), tpToolsErrMsg.getNegtiveAction());
                        return;
                }
                aVar.u(baseActivity, Integer.valueOf(i10), (CharSequence) null);
            }
        }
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
            f0.o(method, "ActivityInfo::class.java…:class.java\n            )");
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

    public static /* synthetic */ void p2(BaseActivity baseActivity, BaseViewModel baseViewModel, gm.a aVar, gm.a aVar2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                aVar2 = null;
            }
            baseActivity.o2(baseViewModel, aVar, aVar2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: askLocationPermission");
    }

    /* access modifiers changed from: private */
    public final <T extends BaseViewModel> void q2(T t10, gm.a<d1> aVar, gm.a<d1> aVar2) {
        if (!t10.isLocationEnable(this)) {
            try {
                startActivity(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
            } catch (ActivityNotFoundException unused) {
                startActivity(new Intent("android.settings.SETTINGS"));
            }
        } else {
            ExtensionKt.h(this, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, new BaseActivity$doPositiveAction$1(aVar)).b(new BaseActivity$doPositiveAction$2(this, shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION"), aVar2));
        }
    }

    static /* synthetic */ void r2(BaseActivity baseActivity, BaseViewModel baseViewModel, gm.a aVar, gm.a aVar2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 4) != 0) {
                aVar2 = null;
            }
            baseActivity.q2(baseViewModel, aVar, aVar2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doPositiveAction");
    }

    public static /* synthetic */ void t2(BaseActivity baseActivity, gm.a aVar, gm.a aVar2, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                aVar = null;
            }
            if ((i10 & 2) != 0) {
                aVar2 = null;
            }
            baseActivity.s2(aVar, aVar2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observeNetWorkAvailable");
    }

    /* access modifiers changed from: private */
    public static final void u2(gm.a aVar, gm.a aVar2, Boolean bool) {
        if (bool == null || bool.booleanValue()) {
            if (aVar2 != null) {
                aVar2.invoke();
            }
        } else if (aVar != null) {
            aVar.invoke();
        }
    }

    public static /* synthetic */ void w2(BaseActivity baseActivity, gm.a aVar, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                aVar = null;
            }
            baseActivity.v2(aVar);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observeNetWorkStatusChanged");
    }

    /* access modifiers changed from: private */
    public static final void x2(gm.a aVar, Void voidR) {
        if (aVar != null) {
            aVar.invoke();
        }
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

    public static /* synthetic */ void z2(BaseActivity baseActivity, gm.a aVar, gm.a aVar2, gm.a aVar3, gm.a aVar4, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 1) != 0) {
                aVar = null;
            }
            if ((i10 & 2) != 0) {
                aVar2 = null;
            }
            if ((i10 & 4) != 0) {
                aVar3 = null;
            }
            if ((i10 & 8) != 0) {
                aVar4 = null;
            }
            baseActivity.y2(aVar, aVar2, aVar3, aVar4);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: observeWiFiChange");
    }

    /* access modifiers changed from: protected */
    public final void E2(boolean z10) {
        int i10;
        if (getWindow() != null) {
            View decorView = getWindow().getDecorView();
            f0.o(decorView, "window.decorView");
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if (z10) {
                i10 = systemUiVisibility | 8192;
            } else if (!z10) {
                i10 = systemUiVisibility & -8193;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            decorView.setSystemUiVisibility(i10);
        }
    }

    /* access modifiers changed from: protected */
    public void F2(int i10) {
        View findViewById = findViewById(c.i.toolbar);
        if (findViewById instanceof Toolbar) {
            ((Toolbar) findViewById).setNavigationIcon(i10);
        }
    }

    /* access modifiers changed from: protected */
    public void G2(@Nullable Drawable drawable) {
        View findViewById = findViewById(c.i.toolbar);
        if (findViewById instanceof Toolbar) {
            ((Toolbar) findViewById).setNavigationIcon(drawable);
        }
    }

    /* access modifiers changed from: protected */
    public void H2(int i10) {
        View findViewById = findViewById(c.i.toolbar);
        if (findViewById instanceof Toolbar) {
            ((Toolbar) findViewById).setNavigationContentDescription(i10);
        }
    }

    /* access modifiers changed from: protected */
    public void I2(int i10) {
        View findViewById = findViewById(c.i.toolbar_title);
        if (findViewById instanceof TextView) {
            ((TextView) findViewById).setText(i10);
            return;
        }
        View findViewById2 = findViewById(c.i.toolbar);
        if (findViewById2 instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) findViewById2;
            toolbar.setTitle(i10);
            toolbar.setNavigationContentDescription(c.r.tools_talkback_back);
        }
    }

    /* access modifiers changed from: protected */
    public void J2(@Nullable CharSequence charSequence) {
        View findViewById = findViewById(c.i.toolbar_title);
        if (findViewById instanceof TextView) {
            ((TextView) findViewById).setText(charSequence);
            return;
        }
        View findViewById2 = findViewById(c.i.toolbar);
        if (findViewById2 instanceof Toolbar) {
            ((Toolbar) findViewById2).setTitle(charSequence);
        }
    }

    /* access modifiers changed from: protected */
    public final void K2(@NotNull BaseViewModel baseViewModel) {
        f0.p(baseViewModel, "viewModel");
        baseViewModel.getUiEvent().a().j(this, new e(this));
        baseViewModel.getUiEvent().b().j(this, new f(this));
    }

    public final <T extends BaseViewModel> void o2(@NotNull T t10, @NotNull gm.a<d1> aVar, @Nullable gm.a<d1> aVar2) {
        T t11 = t10;
        gm.a<d1> aVar3 = aVar;
        gm.a<d1> aVar4 = aVar2;
        f0.p(t11, "viewModel");
        f0.p(aVar3, "successBlock");
        if (!t11.locationPermissionGranted(this)) {
            androidx.lifecycle.f0<com.tplink.lib.networktoolsbox.common.utils.c<TpToolsErrMsg>> b10 = t10.getUiEvent().b();
            TpToolsErrorCode tpToolsErrorCode = TpToolsErrorCode.ERROR_CODE_ASK_LOCATION_PERMISSION;
            BaseActivity$askLocationPermission$1 baseActivity$askLocationPermission$1 = new BaseActivity$askLocationPermission$1(this, t11, aVar3, aVar4);
            TpToolsErrMsg tpToolsErrMsg = r6;
            TpToolsErrMsg tpToolsErrMsg2 = new TpToolsErrMsg((String) null, (String) null, tpToolsErrorCode, (String) null, (String) null, (Integer) null, (Integer) null, baseActivity$askLocationPermission$1, new BaseActivity$askLocationPermission$2(this, aVar4), 123, (u) null);
            b10.n(new com.tplink.lib.networktoolsbox.common.utils.c(tpToolsErrMsg));
            return;
        }
        aVar.invoke();
    }

    public void onBackPressed() {
        if (r.f54016a.b(this)) {
            return;
        }
        if (O1()) {
            Z1();
            return;
        }
        super.onBackPressed();
        com.tplink.libtputility.platform.a.m(this);
    }

    /* access modifiers changed from: protected */
    public void onCreate(@Nullable Bundle bundle) {
        try {
            super.onCreate(bundle);
        } catch (Exception e10) {
            e10.printStackTrace();
            a.f();
        }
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
                if (((fragment instanceof BaseFragment) && ((BaseFragment) fragment).A0(intent)) || i11 < 0) {
                    break;
                }
                i10 = i11;
            }
        }
        super.onNewIntent(intent);
    }

    public boolean onOptionsItemSelected(@NotNull MenuItem menuItem) {
        f0.p(menuItem, "item");
        if (menuItem.getItemId() == 16908332) {
            if (O1()) {
                Z1();
            } else {
                finish();
            }
        }
        return super.onOptionsItemSelected(menuItem);
    }

    /* access modifiers changed from: protected */
    public final void s2(@Nullable gm.a<d1> aVar, @Nullable gm.a<d1> aVar2) {
        d.l().t(this, new g(aVar2, aVar));
    }

    /* access modifiers changed from: protected */
    public final void v2(@Nullable gm.a<d1> aVar) {
        d.l().s(this, new h(aVar));
    }

    @Nullable
    public Boolean x1() {
        D2();
        int i10 = S;
        if (i10 == -1) {
            return Boolean.FALSE;
        }
        if (i10 != 2) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* access modifiers changed from: protected */
    public final void y2(@Nullable gm.a<d1> aVar, @Nullable gm.a<d1> aVar2, @Nullable gm.a<d1> aVar3, @Nullable gm.a<d1> aVar4) {
        d.l().q(getApplication());
        d.l().p();
        b bVar = new b(aVar4, aVar2, aVar3);
        c cVar = new c(aVar, aVar2, aVar3);
        d dVar = new d();
        d.l().r(this, bVar);
        d.l().t(this, cVar);
        d.l().s(this, dVar);
    }
}
