package androidx.fragment.app.strictmode;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001:\u000323'B\t\b\u0002¢\u0006\u0004\b0\u00101J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0007J\u001a\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH\u0007J \u0010\u0016\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0007J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0007J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0007J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J0\u0010!\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u00042\u000e\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u001e2\u000e\u0010 \u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001a0\u001eH\u0002J\u0018\u0010\"\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0018\u0010%\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0002J\u0010\u0010&\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0007R\u0014\u0010)\u001a\u00020\u00068\u0002XT¢\u0006\u0006\n\u0004\b'\u0010(R\"\u0010/\u001a\u00020\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,\"\u0004\b-\u0010.¨\u00064"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode;", "", "Landroidx/fragment/app/Fragment;", "fragment", "Landroidx/fragment/app/strictmode/FragmentStrictMode$b;", "d", "", "previousFragmentId", "Lkotlin/d1;", "i", "Landroid/view/ViewGroup;", "container", "j", "o", "k", "", "isVisibleToUser", "q", "violatingFragment", "targetFragment", "", "requestCode", "p", "m", "l", "r", "Landroidx/fragment/app/strictmode/Violation;", "violation", "h", "policy", "Ljava/lang/Class;", "fragmentClass", "violationClass", "u", "e", "Ljava/lang/Runnable;", "runnable", "s", "n", "b", "Ljava/lang/String;", "TAG", "c", "Landroidx/fragment/app/strictmode/FragmentStrictMode$b;", "()Landroidx/fragment/app/strictmode/FragmentStrictMode$b;", "t", "(Landroidx/fragment/app/strictmode/FragmentStrictMode$b;)V", "defaultPolicy", "<init>", "()V", "Flag", "a", "fragment_release"}, k = 1, mv = {1, 6, 0})
public final class FragmentStrictMode {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public static final FragmentStrictMode f11800a = new FragmentStrictMode();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final String f11801b = "FragmentStrictMode";
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    private static b f11802c = b.f11804e;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "", "(Ljava/lang/String;I)V", "PENALTY_LOG", "PENALTY_DEATH", "DETECT_FRAGMENT_REUSE", "DETECT_FRAGMENT_TAG_USAGE", "DETECT_RETAIN_INSTANCE_USAGE", "DETECT_SET_USER_VISIBLE_HINT", "DETECT_TARGET_FRAGMENT_USAGE", "DETECT_WRONG_FRAGMENT_CONTAINER", "fragment_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public enum Flag {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bæ\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¨\u0006\u0006"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$a;", "", "Landroidx/fragment/app/strictmode/Violation;", "violation", "Lkotlin/d1;", "a", "fragment_release"}, k = 1, mv = {1, 6, 0})
    public interface a {
        void a(@NotNull Violation violation);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0005\u0018\u0000 \u00192\u00020\u0001:\u0002\u0004\tBC\b\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012 \u0010\u0016\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f0\u00150\r¢\u0006\u0004\b\u0017\u0010\u0018R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0000X\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR4\u0010\u0014\u001a\u001c\u0012\u0004\u0012\u00020\u000e\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u000f0\u00020\r8\u0000X\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u001a"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$b;", "", "", "Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "a", "Ljava/util/Set;", "()Ljava/util/Set;", "flags", "Landroidx/fragment/app/strictmode/FragmentStrictMode$a;", "b", "Landroidx/fragment/app/strictmode/FragmentStrictMode$a;", "()Landroidx/fragment/app/strictmode/FragmentStrictMode$a;", "listener", "", "", "Ljava/lang/Class;", "Landroidx/fragment/app/strictmode/Violation;", "c", "Ljava/util/Map;", "()Ljava/util/Map;", "mAllowedViolations", "", "allowedViolations", "<init>", "(Ljava/util/Set;Landroidx/fragment/app/strictmode/FragmentStrictMode$a;Ljava/util/Map;)V", "d", "fragment_release"}, k = 1, mv = {1, 6, 0})
    public static final class b {
        @NotNull

        /* renamed from: d  reason: collision with root package name */
        public static final C0101b f11803d = new C0101b((u) null);
        @NotNull
        @JvmField

        /* renamed from: e  reason: collision with root package name */
        public static final b f11804e = new b(f1.k(), (a) null, u0.z());
        @NotNull

        /* renamed from: a  reason: collision with root package name */
        private final Set<Flag> f11805a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final a f11806b;
        @NotNull

        /* renamed from: c  reason: collision with root package name */
        private final Map<String, Set<Class<? extends Violation>>> f11807c;

        @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u001f\u0010 J\b\u0010\u0002\u001a\u00020\u0000H\u0007J\b\u0010\u0003\u001a\u00020\u0000H\u0007J\u0010\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\b\u0010\u0007\u001a\u00020\u0000H\u0007J\b\u0010\b\u001a\u00020\u0000H\u0007J\b\u0010\t\u001a\u00020\u0000H\u0007J\b\u0010\n\u001a\u00020\u0000H\u0007J\b\u0010\u000b\u001a\u00020\u0000H\u0007J\b\u0010\f\u001a\u00020\u0000H\u0007J(\u0010\u0012\u001a\u00020\u00002\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r2\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\rH\u0007J \u0010\u0014\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00132\u000e\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\rH\u0007J\u0006\u0010\u0016\u001a\u00020\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0019R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001bR.\u0010\u001e\u001a\u001c\u0012\u0004\u0012\u00020\u0013\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00100\r0\u00170\u001c8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001d¨\u0006!"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$b$a;", "", "l", "j", "Landroidx/fragment/app/strictmode/FragmentStrictMode$a;", "listener", "k", "d", "e", "f", "g", "h", "i", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "fragmentClass", "Landroidx/fragment/app/strictmode/Violation;", "violationClass", "a", "", "b", "Landroidx/fragment/app/strictmode/FragmentStrictMode$b;", "c", "", "Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "Ljava/util/Set;", "flags", "Landroidx/fragment/app/strictmode/FragmentStrictMode$a;", "", "Ljava/util/Map;", "mAllowedViolations", "<init>", "()V", "fragment_release"}, k = 1, mv = {1, 6, 0})
        public static final class a {
            @NotNull

            /* renamed from: a  reason: collision with root package name */
            private final Set<Flag> f11808a = new LinkedHashSet();
            @Nullable

            /* renamed from: b  reason: collision with root package name */
            private a f11809b;
            @NotNull

            /* renamed from: c  reason: collision with root package name */
            private final Map<String, Set<Class<? extends Violation>>> f11810c = new LinkedHashMap();

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a a(@NotNull Class<? extends Fragment> cls, @NotNull Class<? extends Violation> cls2) {
                f0.p(cls, "fragmentClass");
                f0.p(cls2, "violationClass");
                String name = cls.getName();
                f0.o(name, "fragmentClassString");
                return b(name, cls2);
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a b(@NotNull String str, @NotNull Class<? extends Violation> cls) {
                f0.p(str, "fragmentClass");
                f0.p(cls, "violationClass");
                Set set = this.f11810c.get(str);
                if (set == null) {
                    set = new LinkedHashSet();
                }
                set.add(cls);
                this.f11810c.put(str, set);
                return this;
            }

            @NotNull
            public final b c() {
                if (this.f11809b == null && !this.f11808a.contains(Flag.PENALTY_DEATH)) {
                    l();
                }
                return new b(this.f11808a, this.f11809b, this.f11810c);
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a d() {
                this.f11808a.add(Flag.DETECT_FRAGMENT_REUSE);
                return this;
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a e() {
                this.f11808a.add(Flag.DETECT_FRAGMENT_TAG_USAGE);
                return this;
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a f() {
                this.f11808a.add(Flag.DETECT_RETAIN_INSTANCE_USAGE);
                return this;
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a g() {
                this.f11808a.add(Flag.DETECT_SET_USER_VISIBLE_HINT);
                return this;
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a h() {
                this.f11808a.add(Flag.DETECT_TARGET_FRAGMENT_USAGE);
                return this;
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a i() {
                this.f11808a.add(Flag.DETECT_WRONG_FRAGMENT_CONTAINER);
                return this;
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a j() {
                this.f11808a.add(Flag.PENALTY_DEATH);
                return this;
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a k(@NotNull a aVar) {
                f0.p(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                this.f11809b = aVar;
                return this;
            }

            @NotNull
            @SuppressLint({"BuilderSetStyle"})
            public final a l() {
                this.f11808a.add(Flag.PENALTY_LOG);
                return this;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$b$b;", "", "Landroidx/fragment/app/strictmode/FragmentStrictMode$b;", "LAX", "Landroidx/fragment/app/strictmode/FragmentStrictMode$b;", "<init>", "()V", "fragment_release"}, k = 1, mv = {1, 6, 0})
        /* renamed from: androidx.fragment.app.strictmode.FragmentStrictMode$b$b  reason: collision with other inner class name */
        public static final class C0101b {
            private C0101b() {
            }

            public /* synthetic */ C0101b(u uVar) {
                this();
            }
        }

        public b(@NotNull Set<? extends Flag> set, @Nullable a aVar, @NotNull Map<String, ? extends Set<Class<? extends Violation>>> map) {
            f0.p(set, "flags");
            f0.p(map, "allowedViolations");
            this.f11805a = set;
            this.f11806b = aVar;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry next : map.entrySet()) {
                linkedHashMap.put((String) next.getKey(), (Set) next.getValue());
            }
            this.f11807c = linkedHashMap;
        }

        @NotNull
        public final Set<Flag> a() {
            return this.f11805a;
        }

        @Nullable
        public final a b() {
            return this.f11806b;
        }

        @NotNull
        public final Map<String, Set<Class<? extends Violation>>> c() {
            return this.f11807c;
        }
    }

    private FragmentStrictMode() {
    }

    private final b d(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                FragmentManager parentFragmentManager = fragment.getParentFragmentManager();
                f0.o(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.P0() != null) {
                    b P0 = parentFragmentManager.P0();
                    f0.m(P0);
                    return P0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f11802c;
    }

    private final void e(b bVar, Violation violation) {
        Fragment fragment = violation.getFragment();
        String name = fragment.getClass().getName();
        if (bVar.a().contains(Flag.PENALTY_LOG)) {
            Log.d(f11801b, "Policy violation in " + name, violation);
        }
        if (bVar.b() != null) {
            s(fragment, new j0.a(bVar, violation));
        }
        if (bVar.a().contains(Flag.PENALTY_DEATH)) {
            s(fragment, new j0.b(name, violation));
        }
    }

    /* access modifiers changed from: private */
    public static final void f(b bVar, Violation violation) {
        f0.p(bVar, "$policy");
        f0.p(violation, "$violation");
        bVar.b().a(violation);
    }

    /* access modifiers changed from: private */
    public static final void g(String str, Violation violation) {
        f0.p(violation, "$violation");
        Log.e(f11801b, "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    private final void h(Violation violation) {
        if (FragmentManager.W0(3)) {
            Log.d(FragmentManager.Y, "StrictMode violation in " + violation.getFragment().getClass().getName(), violation);
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final void i(@NotNull Fragment fragment, @NotNull String str) {
        f0.p(fragment, "fragment");
        f0.p(str, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, str);
        FragmentStrictMode fragmentStrictMode = f11800a;
        fragmentStrictMode.h(fragmentReuseViolation);
        b d10 = fragmentStrictMode.d(fragment);
        if (d10.a().contains(Flag.DETECT_FRAGMENT_REUSE) && fragmentStrictMode.u(d10, fragment.getClass(), fragmentReuseViolation.getClass())) {
            fragmentStrictMode.e(d10, fragmentReuseViolation);
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final void j(@NotNull Fragment fragment, @Nullable ViewGroup viewGroup) {
        f0.p(fragment, "fragment");
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, viewGroup);
        FragmentStrictMode fragmentStrictMode = f11800a;
        fragmentStrictMode.h(fragmentTagUsageViolation);
        b d10 = fragmentStrictMode.d(fragment);
        if (d10.a().contains(Flag.DETECT_FRAGMENT_TAG_USAGE) && fragmentStrictMode.u(d10, fragment.getClass(), fragmentTagUsageViolation.getClass())) {
            fragmentStrictMode.e(d10, fragmentTagUsageViolation);
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final void k(@NotNull Fragment fragment) {
        f0.p(fragment, "fragment");
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f11800a;
        fragmentStrictMode.h(getRetainInstanceUsageViolation);
        b d10 = fragmentStrictMode.d(fragment);
        if (d10.a().contains(Flag.DETECT_RETAIN_INSTANCE_USAGE) && fragmentStrictMode.u(d10, fragment.getClass(), getRetainInstanceUsageViolation.getClass())) {
            fragmentStrictMode.e(d10, getRetainInstanceUsageViolation);
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final void l(@NotNull Fragment fragment) {
        f0.p(fragment, "fragment");
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f11800a;
        fragmentStrictMode.h(getTargetFragmentRequestCodeUsageViolation);
        b d10 = fragmentStrictMode.d(fragment);
        if (d10.a().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.u(d10, fragment.getClass(), getTargetFragmentRequestCodeUsageViolation.getClass())) {
            fragmentStrictMode.e(d10, getTargetFragmentRequestCodeUsageViolation);
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final void m(@NotNull Fragment fragment) {
        f0.p(fragment, "fragment");
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f11800a;
        fragmentStrictMode.h(getTargetFragmentUsageViolation);
        b d10 = fragmentStrictMode.d(fragment);
        if (d10.a().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.u(d10, fragment.getClass(), getTargetFragmentUsageViolation.getClass())) {
            fragmentStrictMode.e(d10, getTargetFragmentUsageViolation);
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final void o(@NotNull Fragment fragment) {
        f0.p(fragment, "fragment");
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f11800a;
        fragmentStrictMode.h(setRetainInstanceUsageViolation);
        b d10 = fragmentStrictMode.d(fragment);
        if (d10.a().contains(Flag.DETECT_RETAIN_INSTANCE_USAGE) && fragmentStrictMode.u(d10, fragment.getClass(), setRetainInstanceUsageViolation.getClass())) {
            fragmentStrictMode.e(d10, setRetainInstanceUsageViolation);
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final void p(@NotNull Fragment fragment, @NotNull Fragment fragment2, int i10) {
        f0.p(fragment, "violatingFragment");
        f0.p(fragment2, "targetFragment");
        SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(fragment, fragment2, i10);
        FragmentStrictMode fragmentStrictMode = f11800a;
        fragmentStrictMode.h(setTargetFragmentUsageViolation);
        b d10 = fragmentStrictMode.d(fragment);
        if (d10.a().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.u(d10, fragment.getClass(), setTargetFragmentUsageViolation.getClass())) {
            fragmentStrictMode.e(d10, setTargetFragmentUsageViolation);
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final void q(@NotNull Fragment fragment, boolean z10) {
        f0.p(fragment, "fragment");
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(fragment, z10);
        FragmentStrictMode fragmentStrictMode = f11800a;
        fragmentStrictMode.h(setUserVisibleHintViolation);
        b d10 = fragmentStrictMode.d(fragment);
        if (d10.a().contains(Flag.DETECT_SET_USER_VISIBLE_HINT) && fragmentStrictMode.u(d10, fragment.getClass(), setUserVisibleHintViolation.getClass())) {
            fragmentStrictMode.e(d10, setUserVisibleHintViolation);
        }
    }

    @JvmStatic
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final void r(@NotNull Fragment fragment, @NotNull ViewGroup viewGroup) {
        f0.p(fragment, "fragment");
        f0.p(viewGroup, "container");
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, viewGroup);
        FragmentStrictMode fragmentStrictMode = f11800a;
        fragmentStrictMode.h(wrongFragmentContainerViolation);
        b d10 = fragmentStrictMode.d(fragment);
        if (d10.a().contains(Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && fragmentStrictMode.u(d10, fragment.getClass(), wrongFragmentContainerViolation.getClass())) {
            fragmentStrictMode.e(d10, wrongFragmentContainerViolation);
        }
    }

    private final void s(Fragment fragment, Runnable runnable) {
        if (fragment.isAdded()) {
            Handler j10 = fragment.getParentFragmentManager().J0().j();
            f0.o(j10, "fragment.parentFragmentManager.host.handler");
            if (!f0.g(j10.getLooper(), Looper.myLooper())) {
                j10.post(runnable);
                return;
            }
        }
        runnable.run();
    }

    private final boolean u(b bVar, Class<? extends Fragment> cls, Class<? extends Violation> cls2) {
        Set set = bVar.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (f0.g(cls2.getSuperclass(), Violation.class) || !CollectionsKt___CollectionsKt.R1(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }

    @NotNull
    public final b c() {
        return f11802c;
    }

    @VisibleForTesting
    public final void n(@NotNull Violation violation) {
        f0.p(violation, "violation");
        h(violation);
        Fragment fragment = violation.getFragment();
        b d10 = d(fragment);
        if (u(d10, fragment.getClass(), violation.getClass())) {
            e(d10, violation);
        }
    }

    public final void t(@NotNull b bVar) {
        f0.p(bVar, "<set-?>");
        f11802c = bVar;
    }
}
