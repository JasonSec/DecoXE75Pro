package com.tplink.apps.architecture.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.ColorRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.apps.architecture.BaseMvvmActivity;
import com.tplink.apps.extensions.spannable.a;
import com.tplink.lib.networktoolsbox.common.utils.h;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.d1;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0017\bÆ\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0005)\n\b03B\t\b\u0002¢\u0006\u0004\bW\u0010KJ\b\u0010\u0005\u001a\u00020\u0004H\u0007J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007J\u0019\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007J\u0010\u0010\u0014\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0007J\u0012\u0010\u0017\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007J\u0012\u0010\u0018\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0007J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0007H\u0002J\b\u0010\u001a\u001a\u00020\u0012H\u0002J\u0010\u0010\u001b\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0007H\u0002J\u0010\u0010\u001c\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0007H\u0003J\u001a\u0010\u001f\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010!\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\"\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010#\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010$\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0010\u0010%\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0018\u0010&\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010 \u001a\u00020\u001dH\u0016J\u0010\u0010'\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\u0007H\u0016J\u0012\u0010)\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u0003H\u0016R\u0014\u0010,\u001a\u00020*8\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010+R\u0014\u0010-\u001a\u00020*8\u0002XT¢\u0006\u0006\n\u0004\b\b\u0010+R\u001c\u00102\u001a\n /*\u0004\u0018\u00010.0.8\u0002X\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00104\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b3\u0010+R\u0016\u00106\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u0010+R\u0016\u00108\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u0010+R\u0016\u0010:\u001a\u00020*8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u0010+R\u0016\u0010=\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010>8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010?R \u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070>0A8\u0002X\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00150A8\u0002X\u0004¢\u0006\u0006\n\u0004\bE\u0010CR.\u0010L\u001a\u0004\u0018\u00010\u000e2\b\u0010G\u001a\u0004\u0018\u00010\u000e8\u0006@BX\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010H\u0012\u0004\bJ\u0010K\u001a\u0004\b0\u0010IR.\u0010P\u001a\u0004\u0018\u00010\u00102\b\u0010G\u001a\u0004\u0018\u00010\u00108\u0006@BX\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010M\u0012\u0004\bO\u0010K\u001a\u0004\b9\u0010NR\u001a\u0010S\u001a\u00020\u00048FX\u0004¢\u0006\f\u0012\u0004\bR\u0010K\u001a\u0004\bB\u0010QR\u001c\u0010V\u001a\u0004\u0018\u00010\u00078FX\u0004¢\u0006\f\u0012\u0004\bU\u0010K\u001a\u0004\b5\u0010T¨\u0006X"}, d2 = {"Lcom/tplink/apps/architecture/lifecycle/a;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Landroidx/core/util/d;", "Landroid/content/Intent;", "", "j", "", "Landroid/app/Activity;", "c", "activity", "b", "(Landroid/app/Activity;)Ljava/lang/Boolean;", "Landroid/app/Application;", "application", "Lcom/tplink/apps/architecture/lifecycle/a$d;", "globalEventListener", "Lcom/tplink/apps/architecture/lifecycle/a$e;", "resourcesDelegate", "Lkotlin/d1;", "s", "w", "Lcom/tplink/apps/architecture/lifecycle/a$b;", "observer", "p", "v", "n", "m", "o", "u", "Landroid/os/Bundle;", "savedInstanceState", "onActivityPreCreated", "bundle", "onActivityCreated", "onActivityStarted", "onActivityResumed", "onActivityPaused", "onActivityStopped", "onActivitySaveInstanceState", "onActivityDestroyed", "t", "a", "", "I", "STATUS_FORCE_KILLED", "STATUS_NORMAL", "", "kotlin.jvm.PlatformType", "d", "Ljava/lang/String;", "TAG", "e", "appStatus", "f", "mForegroundCount", "g", "bufferCount", "h", "activityCount", "i", "Z", "isApplicationForeground", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "activityReference", "", "k", "Ljava/util/List;", "activityList", "l", "stateObservers", "<set-?>", "Lcom/tplink/apps/architecture/lifecycle/a$d;", "()Lcom/tplink/apps/architecture/lifecycle/a$d;", "getDefaultUiComponentGlobalEventHandler$annotations", "()V", "defaultUiComponentGlobalEventHandler", "Lcom/tplink/apps/architecture/lifecycle/a$e;", "()Lcom/tplink/apps/architecture/lifecycle/a$e;", "getGlobalUiComponentResourcesDelegate$annotations", "globalUiComponentResourcesDelegate", "()Z", "isApplicationOnline$annotations", "isApplicationOnline", "()Landroid/app/Activity;", "getForegroundActivity$annotations", "foregroundActivity", "<init>", "architecture_release"}, k = 1, mv = {1, 7, 1})
public final class a implements Application.ActivityLifecycleCallbacks, androidx.core.util.d<Intent> {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final a f28101a = new a();

    /* renamed from: b  reason: collision with root package name */
    private static final int f28102b = -1;

    /* renamed from: c  reason: collision with root package name */
    private static final int f28103c = 2;

    /* renamed from: d  reason: collision with root package name */
    private static final String f28104d = a.class.getSimpleName();

    /* renamed from: e  reason: collision with root package name */
    private static int f28105e = -1;

    /* renamed from: f  reason: collision with root package name */
    private static int f28106f;

    /* renamed from: g  reason: collision with root package name */
    private static int f28107g;

    /* renamed from: h  reason: collision with root package name */
    private static int f28108h;

    /* renamed from: i  reason: collision with root package name */
    private static boolean f28109i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private static WeakReference<Activity> f28110j;
    @NotNull

    /* renamed from: k  reason: collision with root package name */
    private static final List<WeakReference<Activity>> f28111k = new ArrayList();
    @NotNull

    /* renamed from: l  reason: collision with root package name */
    private static final List<b> f28112l = new ArrayList();
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private static d f28113m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private static e f28114n;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u001e\u0010\b\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u001e\u0010\t\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0014\u0010\n\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016J\u0014\u0010\u000b\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0016J\u001e\u0010\u000e\u001a\u00020\u00022\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016J\b\u0010\u000f\u001a\u00020\u0002H\u0016¨\u0006\u0010À\u0006\u0001"}, d2 = {"Lcom/tplink/apps/architecture/lifecycle/a$a;", "Lcom/tplink/apps/architecture/lifecycle/a$b;", "Lkotlin/d1;", "e", "Lcom/tplink/apps/architecture/BaseMvvmActivity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "h", "b", "f", "g", "Landroid/content/Intent;", "intent", "l", "j", "architecture_release"}, k = 1, mv = {1, 7, 1})
    /* renamed from: com.tplink.apps.architecture.lifecycle.a$a  reason: collision with other inner class name */
    public interface C0285a extends b {
        void b(@NotNull BaseMvvmActivity<?> baseMvvmActivity, @Nullable Bundle bundle) {
            f0.p(baseMvvmActivity, "activity");
        }

        void e() {
        }

        void f(@NotNull BaseMvvmActivity<?> baseMvvmActivity) {
            f0.p(baseMvvmActivity, "activity");
        }

        void g(@NotNull BaseMvvmActivity<?> baseMvvmActivity) {
            f0.p(baseMvvmActivity, "activity");
        }

        void h(@NotNull BaseMvvmActivity<?> baseMvvmActivity, @Nullable Bundle bundle) {
            f0.p(baseMvvmActivity, "activity");
        }

        void j() {
        }

        void l(@NotNull BaseMvvmActivity<?> baseMvvmActivity, @Nullable Intent intent) {
            f0.p(baseMvvmActivity, "activity");
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/tplink/apps/architecture/lifecycle/a$b;", "", "Landroid/app/Activity;", "activity", "Lkotlin/d1;", "i", "a", "architecture_release"}, k = 1, mv = {1, 7, 1})
    public interface b {
        void a() {
        }

        void i(@NotNull Activity activity) {
            f0.p(activity, "activity");
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J$\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Lcom/tplink/apps/architecture/lifecycle/a$c;", "", "Landroid/app/Activity;", "activity", "", "screenName", "Lkotlin/d1;", "d", "Landroidx/fragment/app/Fragment;", "fragment", "m", "category", "action", "label", "c", "architecture_release"}, k = 1, mv = {1, 7, 1})
    public interface c {
        static /* synthetic */ void k(c cVar, String str, String str2, String str3, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 4) != 0) {
                    str3 = null;
                }
                cVar.c(str, str2, str3);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onDateTrackEvent");
        }

        void c(@NotNull String str, @NotNull String str2, @Nullable String str3) {
            f0.p(str, "category");
            f0.p(str2, h.f54092e);
        }

        void d(@NotNull Activity activity, @NotNull String str) {
            f0.p(activity, "activity");
            f0.p(str, "screenName");
        }

        void m(@NotNull Fragment fragment, @NotNull String str) {
            f0.p(fragment, "fragment");
            f0.p(str, "screenName");
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J&\u0010\b\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J \u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J \u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016J\u0010\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001c\u0010\u001b\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\u0018H\u0016J \u0010\u001e\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0016¨\u0006\u001fÀ\u0006\u0001"}, d2 = {"Lcom/tplink/apps/architecture/lifecycle/a$d;", "", "Landroid/app/Activity;", "activity", "Lkotlin/Pair;", "", "Lkotlin/p;", "Landroidx/appcompat/app/AppCompatDelegate;", "e", "Lcom/tplink/apps/architecture/lifecycle/a$c;", "c", "Lkotlin/Function0;", "Lkotlin/d1;", "defaultAction", "b", "Landroidx/fragment/app/Fragment;", "fragment", "h", "Landroid/view/View;", "view", "d", "", "g", "(Landroid/app/Activity;)Ljava/lang/Integer;", "", "mac", "ip", "i", "tag", "a", "f", "architecture_release"}, k = 1, mv = {1, 7, 1})
    public interface d {
        void a(@NotNull View view, @Nullable String str) {
            f0.p(view, "view");
        }

        void b(@NotNull Activity activity, @Nullable gm.a<d1> aVar) {
            f0.p(activity, "activity");
        }

        @Nullable
        c c() {
            return null;
        }

        void d(@NotNull View view) {
            f0.p(view, "view");
        }

        @NotNull
        Pair<Boolean, p<AppCompatDelegate>> e(@NotNull Activity activity) {
            f0.p(activity, "activity");
            return new Pair<>(Boolean.FALSE, null);
        }

        void f(@NotNull View view, @Nullable gm.a<d1> aVar) {
            f0.p(view, "view");
        }

        @Nullable
        Integer g(@NotNull Activity activity) {
            f0.p(activity, "activity");
            return null;
        }

        void h(@NotNull Fragment fragment, @Nullable gm.a<d1> aVar) {
            f0.p(fragment, "fragment");
        }

        boolean i(@Nullable String str, @Nullable String str2) {
            return false;
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0016J\u001c\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0016J\u001a\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u001c\u0010\u0014\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H'J\u001b\u0010\u0015\u001a\u0004\u0018\u00010\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0017\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H'J9\u0010\u001c\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u00122\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001eÀ\u0006\u0001"}, d2 = {"Lcom/tplink/apps/architecture/lifecycle/a$e;", "", "Landroid/content/Context;", "context", "", "resId", "b", "Landroid/graphics/drawable/Drawable;", "a", "", "g", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "Landroidx/fragment/app/Fragment;", "fragment", "Lkotlin/d1;", "i", "clientType", "", "online", "d", "h", "(Ljava/lang/String;)Ljava/lang/Integer;", "j", "block", "cameraBlock", "priority", "speedLimit", "e", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)Ljava/lang/Integer;", "architecture_release"}, k = 1, mv = {1, 7, 1})
    public interface e {
        static /* synthetic */ int c(e eVar, String str, boolean z10, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 2) != 0) {
                    z10 = true;
                }
                return eVar.j(str, z10);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getIoTClientTypeIconResource");
        }

        static /* synthetic */ int f(e eVar, String str, boolean z10, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 2) != 0) {
                    z10 = true;
                }
                return eVar.d(str, z10);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getClientTypeIconResource");
        }

        @Nullable
        Drawable a(@NotNull Context context, @DrawableRes int i10) {
            f0.p(context, "context");
            return e.a.b(context, i10);
        }

        int b(@NotNull Context context, @ColorRes int i10) {
            f0.p(context, "context");
            return ContextCompat.getColor(context, i10);
        }

        @DrawableRes
        int d(@Nullable String str, boolean z10);

        @Nullable
        @DrawableRes
        Integer e(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4) {
            return null;
        }

        @NotNull
        String g(@NotNull Context context, @StringRes int i10) {
            f0.p(context, "context");
            String string = context.getString(i10);
            f0.o(string, "context.getString(resId)");
            return string;
        }

        @Nullable
        @StringRes
        Integer h(@Nullable String str) {
            return null;
        }

        void i(@NotNull FragmentManager fragmentManager, @NotNull Fragment fragment) {
            f0.p(fragmentManager, "fragmentManager");
            f0.p(fragment, "fragment");
        }

        @DrawableRes
        int j(@Nullable String str, boolean z10);
    }

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0004H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/apps/architecture/lifecycle/a$f", "Lcom/tplink/apps/extensions/spannable/a$a;", "Landroid/content/Context;", "context", "", "colorResId", "b", "(Landroid/content/Context;I)Ljava/lang/Integer;", "resId", "Landroid/graphics/drawable/Drawable;", "a", "architecture_release"}, k = 1, mv = {1, 7, 1})
    public static final class f implements a.C0288a {
        f() {
        }

        @Nullable
        public Drawable a(@NotNull Context context, int i10) {
            f0.p(context, "context");
            e h10 = a.h();
            if (h10 != null) {
                return h10.a(context, i10);
            }
            return null;
        }

        @Nullable
        public Integer b(@NotNull Context context, int i10) {
            f0.p(context, "context");
            e h10 = a.h();
            if (h10 != null) {
                return Integer.valueOf(h10.b(context, i10));
            }
            return null;
        }
    }

    private a() {
    }

    @JvmStatic
    @Nullable
    public static final Boolean b(@NotNull Activity activity) {
        f0.p(activity, "activity");
        u(activity);
        int i10 = f28105e;
        if (i10 == -1) {
            return Boolean.FALSE;
        }
        if (i10 != 2) {
            return null;
        }
        return Boolean.TRUE;
    }

    @JvmStatic
    @NotNull
    public static final List<Activity> c() {
        ArrayList<WeakReference> arrayList = new ArrayList<>();
        for (Object next : f28111k) {
            if (((WeakReference) next).get() != null) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(v.Z(arrayList, 10));
        for (WeakReference weakReference : arrayList) {
            Object obj = weakReference.get();
            f0.m(obj);
            arrayList2.add((Activity) obj);
        }
        return arrayList2;
    }

    @Nullable
    public static final d d() {
        return f28113m;
    }

    @JvmStatic
    public static /* synthetic */ void e() {
    }

    @Nullable
    public static final Activity f() {
        WeakReference<Activity> weakReference = f28110j;
        if (weakReference == null) {
            return null;
        }
        f0.m(weakReference);
        return weakReference.get();
    }

    @JvmStatic
    public static /* synthetic */ void g() {
    }

    @Nullable
    public static final e h() {
        return f28114n;
    }

    @JvmStatic
    public static /* synthetic */ void i() {
    }

    @JvmStatic
    public static final boolean j() {
        return f28109i;
    }

    public static final boolean k() {
        return f28108h > 0;
    }

    @JvmStatic
    public static /* synthetic */ void l() {
    }

    private final void m() {
        td.a.g(f28104d, "App goto background!");
        f28109i = false;
        for (b a10 : new ArrayList(f28112l)) {
            a10.a();
        }
    }

    private final void n(Activity activity) {
        td.a.B(f28104d, "App goto foreground!");
        for (b i10 : new ArrayList(f28112l)) {
            i10.i(activity);
        }
        e7.c.z();
        f28109i = true;
    }

    private final void o(Activity activity) {
        Iterator<WeakReference<Activity>> it2 = f28111k.iterator();
        while (it2.hasNext()) {
            if (f0.g(activity, it2.next().get())) {
                it2.remove();
            }
        }
    }

    @JvmStatic
    public static final void p(@Nullable b bVar) {
        if (bVar != null) {
            List<b> list = f28112l;
            if (!list.contains(bVar)) {
                list.add(bVar);
                if (bVar instanceof C0285a) {
                    ((C0285a) bVar).e();
                }
            }
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void q(@NotNull Application application) {
        f0.p(application, "application");
        t(application, (d) null, (e) null, 6, (Object) null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void r(@NotNull Application application, @Nullable d dVar) {
        f0.p(application, "application");
        t(application, dVar, (e) null, 4, (Object) null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void s(@NotNull Application application, @Nullable d dVar, @Nullable e eVar) {
        f0.p(application, "application");
        application.registerActivityLifecycleCallbacks(f28101a);
        f28113m = dVar;
        f28114n = eVar;
        com.tplink.apps.extensions.spannable.a.K(new f());
    }

    public static /* synthetic */ void t(Application application, d dVar, e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            dVar = null;
        }
        if ((i10 & 4) != 0) {
            eVar = null;
        }
        s(application, dVar, eVar);
    }

    @JvmStatic
    private static final void u(Activity activity) {
        PackageManager packageManager = activity.getApplication().getPackageManager();
        f0.o(packageManager, "activity.application.packageManager");
        Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(activity.getPackageName());
        f0.m(launchIntentForPackage);
        ComponentName component = launchIntentForPackage.getComponent();
        ComponentName componentName = activity.getComponentName();
        f0.o(componentName, "activity.componentName");
        if (f0.g(componentName.toString(), String.valueOf(component)) || f0.g("android.appwidget.action.APPWIDGET_CONFIGURE", activity.getIntent().getAction())) {
            f28105e = 2;
        }
    }

    @JvmStatic
    public static final void v(@Nullable b bVar) {
        if (bVar != null) {
            f28112l.remove(bVar);
            if (bVar instanceof C0285a) {
                ((C0285a) bVar).j();
            }
        }
    }

    @JvmStatic
    public static final void w(@NotNull Application application) {
        f0.p(application, "application");
        application.unregisterActivityLifecycleCallbacks(f28101a);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0003, code lost:
        r1 = r7.getComponent();
     */
    /* renamed from: a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void accept(@org.jetbrains.annotations.Nullable android.content.Intent r7) {
        /*
            r6 = this;
            r0 = 0
            if (r7 == 0) goto L_0x000e
            android.content.ComponentName r1 = r7.getComponent()
            if (r1 == 0) goto L_0x000e
            java.lang.String r1 = r1.getClassName()
            goto L_0x000f
        L_0x000e:
            r1 = r0
        L_0x000f:
            java.util.List<java.lang.ref.WeakReference<android.app.Activity>> r2 = f28111k
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r3 = r0
        L_0x0018:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L_0x004a
            java.lang.Object r4 = r2.next()
            java.lang.ref.WeakReference r4 = (java.lang.ref.WeakReference) r4
            java.lang.Object r5 = r4.get()
            android.app.Activity r5 = (android.app.Activity) r5
            if (r5 == 0) goto L_0x0037
            android.content.ComponentName r5 = r5.getComponentName()
            if (r5 == 0) goto L_0x0037
            java.lang.String r5 = r5.getClassName()
            goto L_0x0038
        L_0x0037:
            r5 = r0
        L_0x0038:
            boolean r5 = kotlin.jvm.internal.f0.g(r5, r1)
            if (r5 == 0) goto L_0x0018
            java.lang.Object r3 = r4.get()
            java.lang.String r4 = "null cannot be cast to non-null type com.tplink.apps.architecture.BaseMvvmActivity<*>"
            kotlin.jvm.internal.f0.n(r3, r4)
            com.tplink.apps.architecture.BaseMvvmActivity r3 = (com.tplink.apps.architecture.BaseMvvmActivity) r3
            goto L_0x0018
        L_0x004a:
            java.util.List<com.tplink.apps.architecture.lifecycle.a$b> r0 = f28112l
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0052:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x006a
            java.lang.Object r1 = r0.next()
            com.tplink.apps.architecture.lifecycle.a$b r1 = (com.tplink.apps.architecture.lifecycle.a.b) r1
            boolean r2 = r1 instanceof com.tplink.apps.architecture.lifecycle.a.C0285a
            if (r2 == 0) goto L_0x0052
            if (r3 == 0) goto L_0x0052
            com.tplink.apps.architecture.lifecycle.a$a r1 = (com.tplink.apps.architecture.lifecycle.a.C0285a) r1
            r1.l(r3, r7)
            goto L_0x0052
        L_0x006a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.architecture.lifecycle.a.accept(android.content.Intent):void");
    }

    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        f0.p(activity, "activity");
        if (f28108h < 0) {
            f28108h = 0;
        }
        f28108h++;
        f28111k.add(new WeakReference(activity));
        if (activity instanceof BaseMvvmActivity) {
            for (b bVar : new ArrayList(f28112l)) {
                if (bVar instanceof C0285a) {
                    ((C0285a) bVar).b((BaseMvvmActivity) activity, bundle);
                }
            }
        }
    }

    public void onActivityDestroyed(@NotNull Activity activity) {
        f0.p(activity, "activity");
        f28108h--;
        o(activity);
        if (activity instanceof BaseMvvmActivity) {
            for (b bVar : new ArrayList(f28112l)) {
                if (bVar instanceof C0285a) {
                    ((C0285a) bVar).g((BaseMvvmActivity) activity);
                }
            }
        }
    }

    public void onActivityPaused(@NotNull Activity activity) {
        f0.p(activity, "activity");
    }

    public void onActivityPreCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        f0.p(activity, "activity");
        if (activity instanceof BaseMvvmActivity) {
            for (b bVar : new ArrayList(f28112l)) {
                if (bVar instanceof C0285a) {
                    ((C0285a) bVar).h((BaseMvvmActivity) activity, bundle);
                }
            }
        }
        u(activity);
    }

    public void onActivityResumed(@NotNull Activity activity) {
        f0.p(activity, "activity");
        f28110j = new WeakReference<>(activity);
        if (activity instanceof BaseMvvmActivity) {
            for (b bVar : new ArrayList(f28112l)) {
                if (bVar instanceof C0285a) {
                    ((C0285a) bVar).f((BaseMvvmActivity) activity);
                }
            }
        }
    }

    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        f0.p(activity, "activity");
        f0.p(bundle, "bundle");
    }

    public void onActivityStarted(@NotNull Activity activity) {
        f0.p(activity, "activity");
        f28110j = new WeakReference<>(activity);
        if (f28106f <= 0) {
            n(activity);
        }
        int i10 = f28107g;
        if (i10 < 0) {
            f28107g = i10 + 1;
        } else {
            f28106f++;
        }
    }

    public void onActivityStopped(@NotNull Activity activity) {
        f0.p(activity, "activity");
        if (activity.isChangingConfigurations()) {
            f28107g--;
            return;
        }
        int i10 = f28106f - 1;
        f28106f = i10;
        if (i10 <= 0) {
            m();
        }
    }
}
