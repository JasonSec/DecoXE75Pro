package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.annotation.RestrictTo;
import androidx.core.app.i;
import androidx.core.content.ContextCompat;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.s0;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u001c\u001d\u0010B\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J0\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016R\u0017\u0010\u0014\u001a\u00020\u000f8\u0007¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u0004\u0018\u00010\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001e"}, d2 = {"Landroidx/navigation/ActivityNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/ActivityNavigator$b;", "m", "", "k", "destination", "Landroid/os/Bundle;", "args", "Landroidx/navigation/h0;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "Landroidx/navigation/NavDestination;", "o", "Landroid/content/Context;", "c", "Landroid/content/Context;", "n", "()Landroid/content/Context;", "context", "Landroid/app/Activity;", "d", "Landroid/app/Activity;", "hostActivity", "<init>", "(Landroid/content/Context;)V", "e", "a", "b", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
@Navigator.Name("activity")
public class ActivityNavigator extends Navigator<b> {
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    public static final a f12454e = new a((u) null);
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private static final String f12455f = "android-support-navigation:ActivityNavigator:source";
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final String f12456g = "android-support-navigation:ActivityNavigator:current";
    @NotNull

    /* renamed from: h  reason: collision with root package name */
    private static final String f12457h = "android-support-navigation:ActivityNavigator:popEnterAnim";
    @NotNull

    /* renamed from: i  reason: collision with root package name */
    private static final String f12458i = "android-support-navigation:ActivityNavigator:popExitAnim";
    @NotNull

    /* renamed from: j  reason: collision with root package name */
    private static final String f12459j = "ActivityNavigator";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Context f12460c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final Activity f12461d;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007R\u0014\u0010\u0007\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\t\u0010\bR\u0014\u0010\n\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b\f\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/navigation/ActivityNavigator$a;", "", "Landroid/app/Activity;", "activity", "Lkotlin/d1;", "a", "", "EXTRA_NAV_CURRENT", "Ljava/lang/String;", "EXTRA_NAV_SOURCE", "EXTRA_POP_ENTER_ANIM", "EXTRA_POP_EXIT_ANIM", "LOG_TAG", "<init>", "()V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }

        @JvmStatic
        public final void a(@NotNull Activity activity) {
            f0.p(activity, "activity");
            Intent intent = activity.getIntent();
            if (intent != null) {
                int intExtra = intent.getIntExtra(ActivityNavigator.f12457h, -1);
                int intExtra2 = intent.getIntExtra(ActivityNavigator.f12458i, -1);
                if (intExtra != -1 || intExtra2 != -1) {
                    if (intExtra == -1) {
                        intExtra = 0;
                    }
                    if (intExtra2 == -1) {
                        intExtra2 = 0;
                    }
                    activity.overridePendingTransition(intExtra, intExtra2);
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u00108\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000007¢\u0006\u0004\b9\u0010:B\u0011\b\u0016\u0012\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b9\u0010=J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0017J\u0010\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010J\u0010\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0017\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015J\b\u0010\u0019\u001a\u00020\u0018H\u0017J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\u0013\u0010\u001d\u001a\u00020\u00182\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0016R(\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010 \u001a\u0004\u0018\u00010\u00028\u0006@BX\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00058\u0006@BX\u000e¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R(\u0010+\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00058F@BX\u000e¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R(\u00100\u001a\u0004\u0018\u00010\u00102\b\u0010 \u001a\u0004\u0018\u00010\u00108F@BX\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R(\u0010\u0013\u001a\u0004\u0018\u00010\u00052\b\u0010 \u001a\u0004\u0018\u00010\u00058F@BX\u000e¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b2\u0010(R(\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010 \u001a\u0004\u0018\u00010\u00158F@BX\u000e¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006>"}, d2 = {"Landroidx/navigation/ActivityNavigator$b;", "Landroidx/navigation/NavDestination;", "Landroid/content/Intent;", "intent", "p0", "", "dataPattern", "o0", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "S", "packageName", "q0", "Landroid/content/ComponentName;", "name", "m0", "action", "l0", "Landroid/net/Uri;", "data", "n0", "", "e0", "toString", "", "other", "equals", "", "hashCode", "<set-?>", "l", "Landroid/content/Intent;", "j0", "()Landroid/content/Intent;", "m", "Ljava/lang/String;", "i0", "()Ljava/lang/String;", "n", "k0", "targetPackage", "o", "Landroid/content/ComponentName;", "g0", "()Landroid/content/ComponentName;", "component", "p", "f0", "q", "Landroid/net/Uri;", "h0", "()Landroid/net/Uri;", "Landroidx/navigation/Navigator;", "activityNavigator", "<init>", "(Landroidx/navigation/Navigator;)V", "Landroidx/navigation/n0;", "navigatorProvider", "(Landroidx/navigation/n0;)V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    @NavDestination.ClassType(Activity.class)
    public static class b extends NavDestination {
        @Nullable

        /* renamed from: l  reason: collision with root package name */
        private Intent f12462l;
        @Nullable

        /* renamed from: m  reason: collision with root package name */
        private String f12463m;
        @Nullable

        /* renamed from: n  reason: collision with root package name */
        private String f12464n;
        @Nullable

        /* renamed from: o  reason: collision with root package name */
        private ComponentName f12465o;
        @Nullable

        /* renamed from: p  reason: collision with root package name */
        private String f12466p;
        @Nullable

        /* renamed from: q  reason: collision with root package name */
        private Uri f12467q;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull Navigator<? extends b> navigator) {
            super((Navigator<? extends NavDestination>) navigator);
            f0.p(navigator, "activityNavigator");
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public b(@NotNull n0 n0Var) {
            this((Navigator<? extends b>) n0Var.e(ActivityNavigator.class));
            f0.p(n0Var, "navigatorProvider");
        }

        @CallSuper
        public void S(@NotNull Context context, @NotNull AttributeSet attributeSet) {
            f0.p(context, "context");
            f0.p(attributeSet, "attrs");
            super.S(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, s0.c.ActivityNavigator);
            f0.o(obtainAttributes, "context.resources.obtain…tyNavigator\n            )");
            String string = obtainAttributes.getString(s0.c.ActivityNavigator_targetPackage);
            if (string != null) {
                String packageName = context.getPackageName();
                f0.o(packageName, "context.packageName");
                string = u.k2(string, g0.f12648h, packageName, false, 4, (Object) null);
            }
            q0(string);
            String string2 = obtainAttributes.getString(s0.c.ActivityNavigator_android_name);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = context.getPackageName() + string2;
                }
                m0(new ComponentName(context, string2));
            }
            l0(obtainAttributes.getString(s0.c.ActivityNavigator_action));
            String string3 = obtainAttributes.getString(s0.c.ActivityNavigator_data);
            if (string3 != null) {
                n0(Uri.parse(string3));
            }
            o0(obtainAttributes.getString(s0.c.ActivityNavigator_dataPattern));
            obtainAttributes.recycle();
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public boolean e0() {
            return false;
        }

        public boolean equals(@Nullable Object obj) {
            if (obj == null || !(obj instanceof b) || !super.equals(obj)) {
                return false;
            }
            Intent intent = this.f12462l;
            return (intent != null ? intent.filterEquals(((b) obj).f12462l) : ((b) obj).f12462l == null) && f0.g(this.f12463m, ((b) obj).f12463m);
        }

        @Nullable
        public final String f0() {
            Intent intent = this.f12462l;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        @Nullable
        public final ComponentName g0() {
            Intent intent = this.f12462l;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        @Nullable
        public final Uri h0() {
            Intent intent = this.f12462l;
            if (intent != null) {
                return intent.getData();
            }
            return null;
        }

        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            Intent intent = this.f12462l;
            int i10 = 0;
            int filterHashCode = (hashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.f12463m;
            if (str != null) {
                i10 = str.hashCode();
            }
            return filterHashCode + i10;
        }

        @Nullable
        public final String i0() {
            return this.f12463m;
        }

        @Nullable
        public final Intent j0() {
            return this.f12462l;
        }

        @Nullable
        public final String k0() {
            Intent intent = this.f12462l;
            if (intent != null) {
                return intent.getPackage();
            }
            return null;
        }

        @NotNull
        public final b l0(@Nullable String str) {
            if (this.f12462l == null) {
                this.f12462l = new Intent();
            }
            Intent intent = this.f12462l;
            f0.m(intent);
            intent.setAction(str);
            return this;
        }

        @NotNull
        public final b m0(@Nullable ComponentName componentName) {
            if (this.f12462l == null) {
                this.f12462l = new Intent();
            }
            Intent intent = this.f12462l;
            f0.m(intent);
            intent.setComponent(componentName);
            return this;
        }

        @NotNull
        public final b n0(@Nullable Uri uri) {
            if (this.f12462l == null) {
                this.f12462l = new Intent();
            }
            Intent intent = this.f12462l;
            f0.m(intent);
            intent.setData(uri);
            return this;
        }

        @NotNull
        public final b o0(@Nullable String str) {
            this.f12463m = str;
            return this;
        }

        @NotNull
        public final b p0(@Nullable Intent intent) {
            this.f12462l = intent;
            return this;
        }

        @NotNull
        public final b q0(@Nullable String str) {
            if (this.f12462l == null) {
                this.f12462l = new Intent();
            }
            Intent intent = this.f12462l;
            f0.m(intent);
            intent.setPackage(str);
            return this;
        }

        @NotNull
        public String toString() {
            String f02;
            ComponentName g02 = g0();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            if (g02 != null) {
                sb2.append(" class=");
                f02 = g02.getClassName();
            } else {
                f02 = f0();
                if (f02 != null) {
                    sb2.append(" action=");
                }
                String sb3 = sb2.toString();
                f0.o(sb3, "sb.toString()");
                return sb3;
            }
            sb2.append(f02);
            String sb32 = sb2.toString();
            f0.o(sb32, "sb.toString()");
            return sb32;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0003B\u001b\b\u0000\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0005\u0010\t\u001a\u0004\b\u0003\u0010\n¨\u0006\u000e"}, d2 = {"Landroidx/navigation/ActivityNavigator$c;", "Landroidx/navigation/Navigator$a;", "", "a", "I", "b", "()I", "flags", "Landroidx/core/app/i;", "Landroidx/core/app/i;", "()Landroidx/core/app/i;", "activityOptions", "<init>", "(ILandroidx/core/app/i;)V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
    public static final class c implements Navigator.a {

        /* renamed from: a  reason: collision with root package name */
        private final int f12468a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final i f12469b;

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u000e\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\t\u001a\u00020\bR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010\nR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000b¨\u0006\u000e"}, d2 = {"Landroidx/navigation/ActivityNavigator$c$a;", "", "", "flags", "a", "Landroidx/core/app/i;", "activityOptions", "c", "Landroidx/navigation/ActivityNavigator$c;", "b", "I", "Landroidx/core/app/i;", "<init>", "()V", "navigation-runtime_release"}, k = 1, mv = {1, 6, 0})
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            private int f12470a;
            @Nullable

            /* renamed from: b  reason: collision with root package name */
            private i f12471b;

            @NotNull
            public final a a(int i10) {
                this.f12470a = i10 | this.f12470a;
                return this;
            }

            @NotNull
            public final c b() {
                return new c(this.f12470a, this.f12471b);
            }

            @NotNull
            public final a c(@NotNull i iVar) {
                f0.p(iVar, "activityOptions");
                this.f12471b = iVar;
                return this;
            }
        }

        public c(int i10, @Nullable i iVar) {
            this.f12468a = i10;
            this.f12469b = iVar;
        }

        @Nullable
        public final i a() {
            return this.f12469b;
        }

        public final int b() {
            return this.f12468a;
        }
    }

    public ActivityNavigator(@NotNull Context context) {
        Object obj;
        f0.p(context, "context");
        this.f12460c = context;
        Iterator it2 = SequencesKt__SequencesKt.n(context, ActivityNavigator$hostActivity$1.f12472a).iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (((Context) obj) instanceof Activity) {
                break;
            }
        }
        this.f12461d = (Activity) obj;
    }

    @JvmStatic
    public static final void l(@NotNull Activity activity) {
        f12454e.a(activity);
    }

    public boolean k() {
        Activity activity = this.f12461d;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @NotNull
    /* renamed from: m */
    public b a() {
        return new b((Navigator<? extends b>) this);
    }

    @NotNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public final Context n() {
        return this.f12460c;
    }

    @Nullable
    /* renamed from: o */
    public NavDestination d(@NotNull b bVar, @Nullable Bundle bundle, @Nullable h0 h0Var, @Nullable Navigator.a aVar) {
        i a10;
        Intent intent;
        int intExtra;
        f0.p(bVar, RtspHeaders.Values.DESTINATION);
        if (bVar.j0() != null) {
            Intent intent2 = new Intent(bVar.j0());
            if (bundle != null) {
                intent2.putExtras(bundle);
                String i02 = bVar.i0();
                if (!(i02 == null || i02.length() == 0)) {
                    StringBuffer stringBuffer = new StringBuffer();
                    Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(i02);
                    while (matcher.find()) {
                        String group = matcher.group(1);
                        if (bundle.containsKey(group)) {
                            matcher.appendReplacement(stringBuffer, "");
                            stringBuffer.append(Uri.encode(String.valueOf(bundle.get(group))));
                        } else {
                            throw new IllegalArgumentException("Could not find " + group + " in " + bundle + " to fill data pattern " + i02);
                        }
                    }
                    matcher.appendTail(stringBuffer);
                    intent2.setData(Uri.parse(stringBuffer.toString()));
                }
            }
            boolean z10 = aVar instanceof c;
            if (z10) {
                intent2.addFlags(((c) aVar).b());
            }
            if (this.f12461d == null) {
                intent2.addFlags(268435456);
            }
            if (h0Var != null && h0Var.i()) {
                intent2.addFlags(536870912);
            }
            Activity activity = this.f12461d;
            if (!(activity == null || (intent = activity.getIntent()) == null || (intExtra = intent.getIntExtra(f12456g, 0)) == 0)) {
                intent2.putExtra(f12455f, intExtra);
            }
            intent2.putExtra(f12456g, bVar.w());
            Resources resources = this.f12460c.getResources();
            if (h0Var != null) {
                int c10 = h0Var.c();
                int d10 = h0Var.d();
                if ((c10 <= 0 || !f0.g(resources.getResourceTypeName(c10), "animator")) && (d10 <= 0 || !f0.g(resources.getResourceTypeName(d10), "animator"))) {
                    intent2.putExtra(f12457h, c10);
                    intent2.putExtra(f12458i, d10);
                } else {
                    Log.w(f12459j, "Activity destinations do not support Animator resource. Ignoring popEnter resource " + resources.getResourceName(c10) + " and popExit resource " + resources.getResourceName(d10) + " when launching " + bVar);
                }
            }
            if (!z10 || (a10 = ((c) aVar).a()) == null) {
                this.f12460c.startActivity(intent2);
            } else {
                ContextCompat.startActivity(this.f12460c, intent2, a10.l());
            }
            if (h0Var == null || this.f12461d == null) {
                return null;
            }
            int a11 = h0Var.a();
            int b10 = h0Var.b();
            if ((a11 > 0 && f0.g(resources.getResourceTypeName(a11), "animator")) || (b10 > 0 && f0.g(resources.getResourceTypeName(b10), "animator"))) {
                Log.w(f12459j, "Activity destinations do not support Animator resource. Ignoring enter resource " + resources.getResourceName(a11) + " and exit resource " + resources.getResourceName(b10) + "when launching " + bVar);
                return null;
            } else if (a11 < 0 && b10 < 0) {
                return null;
            } else {
                this.f12461d.overridePendingTransition(u.u(a11, 0), u.u(b10, 0));
                return null;
            }
        } else {
            throw new IllegalStateException(("Destination " + bVar.w() + " does not have an Intent set.").toString());
        }
    }
}
