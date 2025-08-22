package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.CallSuper;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.x;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavDestination;
import androidx.navigation.Navigator;
import androidx.navigation.fragment.k;
import androidx.navigation.g;
import androidx.navigation.h0;
import androidx.navigation.n0;
import androidx.navigation.p0;
import com.google.firebase.messaging.Constants;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.t0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002()B\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b%\u0010&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\u000b\u001a\u00020\u0002H\u0016J*\u0010\u0012\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0016R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010#¨\u0006*"}, d2 = {"Landroidx/navigation/fragment/c;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/fragment/c$b;", "Landroidx/navigation/NavBackStackEntry;", "entry", "Lkotlin/d1;", "o", "popUpTo", "", "savedState", "j", "n", "", "entries", "Landroidx/navigation/h0;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "e", "Landroidx/navigation/p0;", "state", "f", "Landroid/content/Context;", "c", "Landroid/content/Context;", "context", "Landroidx/fragment/app/FragmentManager;", "d", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "", "", "Ljava/util/Set;", "restoredTagsAwaitingAttach", "Landroidx/lifecycle/u;", "Landroidx/lifecycle/u;", "observer", "<init>", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;)V", "g", "a", "b", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
@Navigator.Name("dialog")
public final class c extends Navigator<b> {
    @NotNull

    /* renamed from: g  reason: collision with root package name */
    private static final a f12624g = new a((u) null);
    @NotNull
    @Deprecated

    /* renamed from: h  reason: collision with root package name */
    private static final String f12625h = "DialogFragmentNavigator";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private final Context f12626c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final FragmentManager f12627d;
    @NotNull

    /* renamed from: e  reason: collision with root package name */
    private final Set<String> f12628e = new LinkedHashSet();
    @NotNull

    /* renamed from: f  reason: collision with root package name */
    private final androidx.lifecycle.u f12629f = new b(this);

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002XT¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/navigation/fragment/c$a;", "", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
    private static final class a {
        private a() {
        }

        public /* synthetic */ a(u uVar) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u000e\u0010\u0018\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aB\u0011\b\u0016\u0012\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u0019\u0010\u001dJ\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0017J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\tJ\u0013\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0016R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001e"}, d2 = {"Landroidx/navigation/fragment/c$b;", "Landroidx/navigation/NavDestination;", "Landroidx/navigation/g;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "Lkotlin/d1;", "S", "", "className", "g0", "", "other", "", "equals", "", "hashCode", "l", "Ljava/lang/String;", "_className", "f0", "()Ljava/lang/String;", "Landroidx/navigation/Navigator;", "fragmentNavigator", "<init>", "(Landroidx/navigation/Navigator;)V", "Landroidx/navigation/n0;", "navigatorProvider", "(Landroidx/navigation/n0;)V", "navigation-fragment_release"}, k = 1, mv = {1, 6, 0})
    @NavDestination.ClassType(DialogFragment.class)
    public static class b extends NavDestination implements g {
        @Nullable

        /* renamed from: l  reason: collision with root package name */
        private String f12630l;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(@NotNull Navigator<? extends b> navigator) {
            super((Navigator<? extends NavDestination>) navigator);
            f0.p(navigator, "fragmentNavigator");
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public b(@NotNull n0 n0Var) {
            this((Navigator<? extends b>) n0Var.e(c.class));
            f0.p(n0Var, "navigatorProvider");
        }

        @CallSuper
        public void S(@NotNull Context context, @NotNull AttributeSet attributeSet) {
            f0.p(context, "context");
            f0.p(attributeSet, "attrs");
            super.S(context, attributeSet);
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, k.d.DialogFragmentNavigator);
            f0.o(obtainAttributes, "context.resources.obtain…ntNavigator\n            )");
            String string = obtainAttributes.getString(k.d.DialogFragmentNavigator_android_name);
            if (string != null) {
                g0(string);
            }
            obtainAttributes.recycle();
        }

        public boolean equals(@Nullable Object obj) {
            return obj != null && (obj instanceof b) && super.equals(obj) && f0.g(this.f12630l, ((b) obj).f12630l);
        }

        @NotNull
        public final String f0() {
            String str = this.f12630l;
            if (str == null) {
                throw new IllegalStateException("DialogFragment class was not set".toString());
            } else if (str != null) {
                return str;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
            }
        }

        @NotNull
        public final b g0(@NotNull String str) {
            f0.p(str, "className");
            this.f12630l = str;
            return this;
        }

        public int hashCode() {
            int hashCode = super.hashCode() * 31;
            String str = this.f12630l;
            return hashCode + (str != null ? str.hashCode() : 0);
        }
    }

    public c(@NotNull Context context, @NotNull FragmentManager fragmentManager) {
        f0.p(context, "context");
        f0.p(fragmentManager, "fragmentManager");
        this.f12626c = context;
        this.f12627d = fragmentManager;
    }

    private final void o(NavBackStackEntry navBackStackEntry) {
        b bVar = (b) navBackStackEntry.f();
        String f02 = bVar.f0();
        if (f02.charAt(0) == '.') {
            f02 = this.f12626c.getPackageName() + f02;
        }
        Fragment a10 = this.f12627d.G0().a(this.f12626c.getClassLoader(), f02);
        f0.o(a10, "fragmentManager.fragment…ader, className\n        )");
        if (DialogFragment.class.isAssignableFrom(a10.getClass())) {
            DialogFragment dialogFragment = (DialogFragment) a10;
            dialogFragment.setArguments(navBackStackEntry.d());
            dialogFragment.getLifecycle().a(this.f12629f);
            dialogFragment.show(this.f12627d, navBackStackEntry.g());
            b().i(navBackStackEntry);
            return;
        }
        throw new IllegalArgumentException(("Dialog destination " + bVar.f0() + " is not an instance of DialogFragment").toString());
    }

    /* access modifiers changed from: private */
    public static final void p(c cVar, x xVar, Lifecycle.Event event) {
        Object obj;
        f0.p(cVar, "this$0");
        f0.p(xVar, Constants.ScionAnalytics.PARAM_SOURCE);
        f0.p(event, NotificationCompat.f8192u0);
        boolean z10 = false;
        if (event == Lifecycle.Event.ON_CREATE) {
            DialogFragment dialogFragment = (DialogFragment) xVar;
            Iterable value = cVar.b().b().getValue();
            if (!(value instanceof Collection) || !((Collection) value).isEmpty()) {
                Iterator it2 = value.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (f0.g(((NavBackStackEntry) it2.next()).g(), dialogFragment.getTag())) {
                            z10 = true;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            }
            if (!z10) {
                dialogFragment.dismiss();
            }
        } else if (event == Lifecycle.Event.ON_STOP) {
            DialogFragment dialogFragment2 = (DialogFragment) xVar;
            if (!dialogFragment2.requireDialog().isShowing()) {
                List value2 = cVar.b().b().getValue();
                ListIterator listIterator = value2.listIterator(value2.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        obj = null;
                        break;
                    }
                    obj = listIterator.previous();
                    if (f0.g(((NavBackStackEntry) obj).g(), dialogFragment2.getTag())) {
                        break;
                    }
                }
                if (obj != null) {
                    NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                    if (!f0.g(CollectionsKt___CollectionsKt.q3(value2), navBackStackEntry)) {
                        Log.i(f12625h, "Dialog " + dialogFragment2 + " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog");
                    }
                    cVar.j(navBackStackEntry, false);
                    return;
                }
                throw new IllegalStateException(("Dialog " + dialogFragment2 + " has already been popped off of the Navigation back stack").toString());
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void q(c cVar, FragmentManager fragmentManager, Fragment fragment) {
        f0.p(cVar, "this$0");
        f0.p(fragmentManager, "<anonymous parameter 0>");
        f0.p(fragment, "childFragment");
        Set<String> set = cVar.f12628e;
        if (t0.a(set).remove(fragment.getTag())) {
            fragment.getLifecycle().a(cVar.f12629f);
        }
    }

    public void e(@NotNull List<NavBackStackEntry> list, @Nullable h0 h0Var, @Nullable Navigator.a aVar) {
        f0.p(list, "entries");
        if (this.f12627d.d1()) {
            Log.i(f12625h, "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        for (NavBackStackEntry o10 : list) {
            o(o10);
        }
    }

    public void f(@NotNull p0 p0Var) {
        Lifecycle lifecycle;
        f0.p(p0Var, "state");
        super.f(p0Var);
        for (NavBackStackEntry navBackStackEntry : p0Var.b().getValue()) {
            DialogFragment dialogFragment = (DialogFragment) this.f12627d.s0(navBackStackEntry.g());
            if (dialogFragment == null || (lifecycle = dialogFragment.getLifecycle()) == null) {
                this.f12628e.add(navBackStackEntry.g());
            } else {
                lifecycle.a(this.f12629f);
            }
        }
        this.f12627d.o(new a(this));
    }

    public void j(@NotNull NavBackStackEntry navBackStackEntry, boolean z10) {
        f0.p(navBackStackEntry, "popUpTo");
        if (this.f12627d.d1()) {
            Log.i(f12625h, "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List value = b().b().getValue();
        for (NavBackStackEntry g10 : CollectionsKt___CollectionsKt.S4(value.subList(value.indexOf(navBackStackEntry), value.size()))) {
            Fragment s02 = this.f12627d.s0(g10.g());
            if (s02 != null) {
                s02.getLifecycle().c(this.f12629f);
                ((DialogFragment) s02).dismiss();
            }
        }
        b().g(navBackStackEntry, z10);
    }

    @NotNull
    /* renamed from: n */
    public b a() {
        return new b((Navigator<? extends b>) this);
    }
}
