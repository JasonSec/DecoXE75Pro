package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.core.app.i4;
import androidx.core.app.r3;
import androidx.core.app.t3;
import androidx.core.app.x;
import androidx.core.content.k0;
import androidx.core.content.l0;
import androidx.core.view.e1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.f0;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.a1;
import androidx.lifecycle.u;
import androidx.lifecycle.z0;
import b.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import i0.a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class FragmentManager implements b0 {
    static final String S = "android:support:fragments";
    static final String T = "state";
    static final String U = "result_";
    static final String V = "state";
    static final String W = "fragment_";
    private static boolean X = false;
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String Y = "FragmentManager";
    public static final int Z = 1;

    /* renamed from: a0  reason: collision with root package name */
    private static final String f11500a0 = "androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE";
    private j A = new d();
    private m0 B = null;
    private m0 C = new e();
    private androidx.activity.result.g<Intent> D;
    private androidx.activity.result.g<IntentSenderRequest> E;
    private androidx.activity.result.g<String[]> F;
    ArrayDeque<LaunchedFragmentInfo> G = new ArrayDeque<>();
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private ArrayList<a> M;
    private ArrayList<Boolean> N;
    private ArrayList<Fragment> O;
    private x P;
    private FragmentStrictMode.b Q;
    private Runnable R = new f();

    /* renamed from: a  reason: collision with root package name */
    private final ArrayList<p> f11501a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private boolean f11502b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final e0 f11503c = new e0();

    /* renamed from: d  reason: collision with root package name */
    ArrayList<a> f11504d;

    /* renamed from: e  reason: collision with root package name */
    private ArrayList<Fragment> f11505e;

    /* renamed from: f  reason: collision with root package name */
    private final n f11506f = new n(this);

    /* renamed from: g  reason: collision with root package name */
    private OnBackPressedDispatcher f11507g;

    /* renamed from: h  reason: collision with root package name */
    private final androidx.activity.l f11508h = new b(false);

    /* renamed from: i  reason: collision with root package name */
    private final AtomicInteger f11509i = new AtomicInteger();

    /* renamed from: j  reason: collision with root package name */
    private final Map<String, BackStackState> f11510j = Collections.synchronizedMap(new HashMap());
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public final Map<String, Bundle> f11511k = Collections.synchronizedMap(new HashMap());
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public final Map<String, n> f11512l = Collections.synchronizedMap(new HashMap());

    /* renamed from: m  reason: collision with root package name */
    private ArrayList<o> f11513m;

    /* renamed from: n  reason: collision with root package name */
    private final o f11514n = new o(this);

    /* renamed from: o  reason: collision with root package name */
    private final CopyOnWriteArrayList<y> f11515o = new CopyOnWriteArrayList<>();

    /* renamed from: p  reason: collision with root package name */
    private final androidx.core.util.d<Configuration> f11516p = new p(this);

    /* renamed from: q  reason: collision with root package name */
    private final androidx.core.util.d<Integer> f11517q = new q(this);

    /* renamed from: r  reason: collision with root package name */
    private final androidx.core.util.d<x> f11518r = new r(this);

    /* renamed from: s  reason: collision with root package name */
    private final androidx.core.util.d<i4> f11519s = new s(this);

    /* renamed from: t  reason: collision with root package name */
    private final e1 f11520t = new c();

    /* renamed from: u  reason: collision with root package name */
    int f11521u = -1;

    /* renamed from: v  reason: collision with root package name */
    private k<?> f11522v;

    /* renamed from: w  reason: collision with root package name */
    private h f11523w;

    /* renamed from: x  reason: collision with root package name */
    private Fragment f11524x;
    @Nullable

    /* renamed from: y  reason: collision with root package name */
    Fragment f11525y;

    /* renamed from: z  reason: collision with root package name */
    private j f11526z = null;

    @SuppressLint({"BanParcelableUsage"})
    static class LaunchedFragmentInfo implements Parcelable {
        public static final Parcelable.Creator<LaunchedFragmentInfo> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        String f11531a;

        /* renamed from: b  reason: collision with root package name */
        int f11532b;

        class a implements Parcelable.Creator<LaunchedFragmentInfo> {
            a() {
            }

            /* renamed from: a */
            public LaunchedFragmentInfo createFromParcel(Parcel parcel) {
                return new LaunchedFragmentInfo(parcel);
            }

            /* renamed from: b */
            public LaunchedFragmentInfo[] newArray(int i10) {
                return new LaunchedFragmentInfo[i10];
            }
        }

        LaunchedFragmentInfo(@NonNull Parcel parcel) {
            this.f11531a = parcel.readString();
            this.f11532b = parcel.readInt();
        }

        LaunchedFragmentInfo(@NonNull String str, int i10) {
            this.f11531a = str;
            this.f11532b = i10;
        }

        public int describeContents() {
            return 0;
        }

        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeString(this.f11531a);
            parcel.writeInt(this.f11532b);
        }
    }

    class a implements androidx.activity.result.a<Map<String, Boolean>> {
        a() {
        }

        @SuppressLint({"SyntheticAccessor"})
        /* renamed from: b */
        public void a(Map<String, Boolean> map) {
            StringBuilder sb2;
            String[] strArr = (String[]) map.keySet().toArray(new String[0]);
            ArrayList arrayList = new ArrayList(map.values());
            int[] iArr = new int[arrayList.size()];
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                iArr[i10] = ((Boolean) arrayList.get(i10)).booleanValue() ? 0 : -1;
            }
            LaunchedFragmentInfo pollFirst = FragmentManager.this.G.pollFirst();
            if (pollFirst == null) {
                sb2 = new StringBuilder();
                sb2.append("No permissions were requested for ");
                sb2.append(this);
            } else {
                String str = pollFirst.f11531a;
                int i11 = pollFirst.f11532b;
                Fragment i12 = FragmentManager.this.f11503c.i(str);
                if (i12 == null) {
                    sb2 = new StringBuilder();
                    sb2.append("Permission request result delivered for unknown Fragment ");
                    sb2.append(str);
                } else {
                    i12.onRequestPermissionsResult(i11, strArr, iArr);
                    return;
                }
            }
            Log.w(FragmentManager.Y, sb2.toString());
        }
    }

    class b extends androidx.activity.l {
        b(boolean z10) {
            super(z10);
        }

        public void e() {
            FragmentManager.this.S0();
        }
    }

    class c implements e1 {
        c() {
        }

        public void a(@NonNull Menu menu) {
            FragmentManager.this.S(menu);
        }

        public void b(@NonNull Menu menu) {
            FragmentManager.this.W(menu);
        }

        public boolean c(@NonNull MenuItem menuItem) {
            return FragmentManager.this.R(menuItem);
        }

        public void d(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
            FragmentManager.this.K(menu, menuInflater);
        }
    }

    class d extends j {
        d() {
        }

        @NonNull
        public Fragment a(@NonNull ClassLoader classLoader, @NonNull String str) {
            return FragmentManager.this.J0().b(FragmentManager.this.J0().i(), str, (Bundle) null);
        }
    }

    class e implements m0 {
        e() {
        }

        @NonNull
        public SpecialEffectsController a(@NonNull ViewGroup viewGroup) {
            return new b(viewGroup);
        }
    }

    class f implements Runnable {
        f() {
        }

        public void run() {
            FragmentManager.this.j0(true);
        }
    }

    class g implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Fragment f11539a;

        g(Fragment fragment) {
            this.f11539a = fragment;
        }

        public void a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
            this.f11539a.onAttachFragment(fragment);
        }
    }

    class h implements androidx.activity.result.a<ActivityResult> {
        h() {
        }

        /* renamed from: b */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo pollFirst = FragmentManager.this.G.pollFirst();
            if (pollFirst == null) {
                Log.w(FragmentManager.Y, "No Activities were started for result for " + this);
                return;
            }
            String str = pollFirst.f11531a;
            int i10 = pollFirst.f11532b;
            Fragment i11 = FragmentManager.this.f11503c.i(str);
            if (i11 == null) {
                Log.w(FragmentManager.Y, "Activity result delivered for unknown Fragment " + str);
                return;
            }
            i11.onActivityResult(i10, activityResult.c(), activityResult.b());
        }
    }

    class i implements androidx.activity.result.a<ActivityResult> {
        i() {
        }

        /* renamed from: b */
        public void a(ActivityResult activityResult) {
            LaunchedFragmentInfo pollFirst = FragmentManager.this.G.pollFirst();
            if (pollFirst == null) {
                Log.w(FragmentManager.Y, "No IntentSenders were started for " + this);
                return;
            }
            String str = pollFirst.f11531a;
            int i10 = pollFirst.f11532b;
            Fragment i11 = FragmentManager.this.f11503c.i(str);
            if (i11 == null) {
                Log.w(FragmentManager.Y, "Intent Sender result delivered for unknown Fragment " + str);
                return;
            }
            i11.onActivityResult(i10, activityResult.c(), activityResult.b());
        }
    }

    public interface j {
        @Deprecated
        @Nullable
        CharSequence b();

        @StringRes
        @Deprecated
        int c();

        @StringRes
        @Deprecated
        int d();

        @Deprecated
        @Nullable
        CharSequence e();

        int getId();

        @Nullable
        String getName();
    }

    private class k implements p {

        /* renamed from: a  reason: collision with root package name */
        private final String f11543a;

        k(@NonNull String str) {
            this.f11543a = str;
        }

        public boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.z(arrayList, arrayList2, this.f11543a);
        }
    }

    static class l extends b.a<IntentSenderRequest, ActivityResult> {
        l() {
        }

        @NonNull
        /* renamed from: d */
        public Intent a(@NonNull Context context, IntentSenderRequest intentSenderRequest) {
            Bundle bundleExtra;
            Intent intent = new Intent(b.o.f15487b);
            Intent b10 = intentSenderRequest.b();
            if (!(b10 == null || (bundleExtra = b10.getBundleExtra(b.n.f15485b)) == null)) {
                intent.putExtra(b.n.f15485b, bundleExtra);
                b10.removeExtra(b.n.f15485b);
                if (b10.getBooleanExtra(FragmentManager.f11500a0, false)) {
                    intentSenderRequest = new IntentSenderRequest.b(intentSenderRequest.f()).b((Intent) null).c(intentSenderRequest.d(), intentSenderRequest.c()).a();
                }
            }
            intent.putExtra(b.o.f15488c, intentSenderRequest);
            if (FragmentManager.W0(2)) {
                Log.v(FragmentManager.Y, "CreateIntent created the following intent: " + intent);
            }
            return intent;
        }

        @NonNull
        /* renamed from: e */
        public ActivityResult c(int i10, @Nullable Intent intent) {
            return new ActivityResult(i10, intent);
        }
    }

    public static abstract class m {
        @Deprecated
        public void a(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void b(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void c(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void d(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void e(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void f(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void g(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Context context) {
        }

        public void h(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @Nullable Bundle bundle) {
        }

        public void i(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void j(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull Bundle bundle) {
        }

        public void k(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void l(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }

        public void m(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment, @NonNull View view, @Nullable Bundle bundle) {
        }

        public void n(@NonNull FragmentManager fragmentManager, @NonNull Fragment fragment) {
        }
    }

    private static class n implements a0 {

        /* renamed from: a  reason: collision with root package name */
        private final Lifecycle f11545a;

        /* renamed from: b  reason: collision with root package name */
        private final a0 f11546b;

        /* renamed from: c  reason: collision with root package name */
        private final u f11547c;

        n(@NonNull Lifecycle lifecycle, @NonNull a0 a0Var, @NonNull u uVar) {
            this.f11545a = lifecycle;
            this.f11546b = a0Var;
            this.f11547c = uVar;
        }

        public void a(@NonNull String str, @NonNull Bundle bundle) {
            this.f11546b.a(str, bundle);
        }

        public boolean b(Lifecycle.State state) {
            return this.f11545a.b().isAtLeast(state);
        }

        public void c() {
            this.f11545a.c(this.f11547c);
        }
    }

    public interface o {
        @MainThread
        void a();
    }

    interface p {
        boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2);
    }

    private class q implements p {

        /* renamed from: a  reason: collision with root package name */
        final String f11548a;

        /* renamed from: b  reason: collision with root package name */
        final int f11549b;

        /* renamed from: c  reason: collision with root package name */
        final int f11550c;

        q(@Nullable String str, int i10, int i11) {
            this.f11548a = str;
            this.f11549b = i10;
            this.f11550c = i11;
        }

        public boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            Fragment fragment = FragmentManager.this.f11525y;
            if (fragment != null && this.f11549b < 0 && this.f11548a == null && fragment.getChildFragmentManager().v1()) {
                return false;
            }
            return FragmentManager.this.z1(arrayList, arrayList2, this.f11548a, this.f11549b, this.f11550c);
        }
    }

    private class r implements p {

        /* renamed from: a  reason: collision with root package name */
        private final String f11552a;

        r(@NonNull String str) {
            this.f11552a = str;
        }

        public boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.K1(arrayList, arrayList2, this.f11552a);
        }
    }

    private class s implements p {

        /* renamed from: a  reason: collision with root package name */
        private final String f11554a;

        s(@NonNull String str) {
            this.f11554a = str;
        }

        public boolean a(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
            return FragmentManager.this.S1(arrayList, arrayList2, this.f11554a);
        }
    }

    private void A() {
        k<?> kVar = this.f11522v;
        if (kVar instanceof a1 ? this.f11503c.q().l() : kVar.i() instanceof Activity ? !((Activity) this.f11522v.i()).isChangingConfigurations() : true) {
            for (BackStackState backStackState : this.f11510j.values()) {
                for (String d10 : backStackState.f11439a) {
                    this.f11503c.q().d(d10);
                }
            }
        }
    }

    private Set<SpecialEffectsController> B() {
        HashSet hashSet = new HashSet();
        for (c0 k10 : this.f11503c.l()) {
            ViewGroup viewGroup = k10.k().mContainer;
            if (viewGroup != null) {
                hashSet.add(SpecialEffectsController.o(viewGroup, O0()));
            }
        }
        return hashSet;
    }

    private Set<SpecialEffectsController> C(@NonNull ArrayList<a> arrayList, int i10, int i11) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i10 < i11) {
            Iterator<f0.a> it2 = arrayList.get(i10).f11716c.iterator();
            while (it2.hasNext()) {
                Fragment fragment = it2.next().f11734b;
                if (!(fragment == null || (viewGroup = fragment.mContainer) == null)) {
                    hashSet.add(SpecialEffectsController.n(viewGroup, this));
                }
            }
            i10++;
        }
        return hashSet;
    }

    @NonNull
    private x C0(@NonNull Fragment fragment) {
        return this.P.g(fragment);
    }

    private ViewGroup F0(@NonNull Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId > 0 && this.f11523w.e()) {
            View d10 = this.f11523w.d(fragment.mContainerId);
            if (d10 instanceof ViewGroup) {
                return (ViewGroup) d10;
            }
        }
        return null;
    }

    private void F1(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        if (!arrayList.isEmpty()) {
            if (arrayList.size() == arrayList2.size()) {
                int size = arrayList.size();
                int i10 = 0;
                int i11 = 0;
                while (i10 < size) {
                    if (!arrayList.get(i10).f11731r) {
                        if (i11 != i10) {
                            m0(arrayList, arrayList2, i11, i10);
                        }
                        i11 = i10 + 1;
                        if (arrayList2.get(i10).booleanValue()) {
                            while (i11 < size && arrayList2.get(i11).booleanValue() && !arrayList.get(i11).f11731r) {
                                i11++;
                            }
                        }
                        m0(arrayList, arrayList2, i10, i11);
                        i10 = i11 - 1;
                    }
                    i10++;
                }
                if (i11 != size) {
                    m0(arrayList, arrayList2, i11, size);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error with the back stack records");
        }
    }

    private void H1() {
        if (this.f11513m != null) {
            for (int i10 = 0; i10 < this.f11513m.size(); i10++) {
                this.f11513m.get(i10).a();
            }
        }
    }

    static int O1(int i10) {
        int i11 = 4097;
        if (i10 == 4097) {
            return 8194;
        }
        if (i10 != 8194) {
            i11 = f0.M;
            if (i10 == 8197) {
                return f0.L;
            }
            if (i10 == 4099) {
                return f0.K;
            }
            if (i10 != 4100) {
                return 0;
            }
        }
        return i11;
    }

    @Nullable
    static Fragment Q0(@NonNull View view) {
        Object tag = view.getTag(a.c.fragment_container_view_tag);
        if (tag instanceof Fragment) {
            return (Fragment) tag;
        }
        return null;
    }

    private void T(@Nullable Fragment fragment) {
        if (fragment != null && fragment.equals(o0(fragment.mWho))) {
            fragment.performPrimaryNavigationFragmentChanged();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static boolean W0(int i10) {
        return X || Log.isLoggable(Y, i10);
    }

    private boolean X0(@NonNull Fragment fragment) {
        return (fragment.mHasMenu && fragment.mMenuVisible) || fragment.mChildFragmentManager.v();
    }

    private boolean Y0() {
        Fragment fragment = this.f11524x;
        if (fragment == null) {
            return true;
        }
        return fragment.isAdded() && this.f11524x.getParentFragmentManager().Y0();
    }

    /* JADX INFO: finally extract failed */
    private void a0(int i10) {
        try {
            this.f11502b = true;
            this.f11503c.d(i10);
            m1(i10, false);
            for (SpecialEffectsController j10 : B()) {
                j10.j();
            }
            this.f11502b = false;
            j0(true);
        } catch (Throwable th2) {
            this.f11502b = false;
            throw th2;
        }
    }

    private void b2(@NonNull Fragment fragment) {
        ViewGroup F0 = F0(fragment);
        if (F0 != null && fragment.getEnterAnim() + fragment.getExitAnim() + fragment.getPopEnterAnim() + fragment.getPopExitAnim() > 0) {
            int i10 = a.c.visible_removing_fragment_view_tag;
            if (F0.getTag(i10) == null) {
                F0.setTag(i10, fragment);
            }
            ((Fragment) F0.getTag(i10)).setPopDirection(fragment.getPopDirection());
        }
    }

    private void d0() {
        if (this.L) {
            this.L = false;
            d2();
        }
    }

    private void d2() {
        for (c0 q12 : this.f11503c.l()) {
            q1(q12);
        }
    }

    private void e2(RuntimeException runtimeException) {
        Log.e(Y, runtimeException.getMessage());
        Log.e(Y, "Activity state:");
        PrintWriter printWriter = new PrintWriter(new l0(Y));
        k<?> kVar = this.f11522v;
        if (kVar != null) {
            try {
                kVar.k("  ", (FileDescriptor) null, printWriter, new String[0]);
            } catch (Exception e10) {
                Log.e(Y, "Failed dumping state", e10);
            }
        } else {
            e0("  ", (FileDescriptor) null, printWriter, new String[0]);
        }
        throw runtimeException;
    }

    @Deprecated
    public static void f0(boolean z10) {
        X = z10;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f1(Configuration configuration) {
        if (Y0()) {
            H(configuration, false);
        }
    }

    private void g0() {
        for (SpecialEffectsController j10 : B()) {
            j10.j();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g1(Integer num) {
        if (Y0() && num.intValue() == 80) {
            N(false);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001a, code lost:
        if (B0() <= 0) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        if (b1(r3.f11524x) == false) goto L_0x0025;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0025, code lost:
        r2 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0026, code lost:
        r0.i(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0029, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        r0 = r3.f11508h;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void g2() {
        /*
            r3 = this;
            java.util.ArrayList<androidx.fragment.app.FragmentManager$p> r0 = r3.f11501a
            monitor-enter(r0)
            java.util.ArrayList<androidx.fragment.app.FragmentManager$p> r1 = r3.f11501a     // Catch:{ all -> 0x002a }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x002a }
            r2 = 1
            if (r1 != 0) goto L_0x0013
            androidx.activity.l r1 = r3.f11508h     // Catch:{ all -> 0x002a }
            r1.i(r2)     // Catch:{ all -> 0x002a }
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            return
        L_0x0013:
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            androidx.activity.l r0 = r3.f11508h
            int r1 = r3.B0()
            if (r1 <= 0) goto L_0x0025
            androidx.fragment.app.Fragment r1 = r3.f11524x
            boolean r1 = r3.b1(r1)
            if (r1 == 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r2 = 0
        L_0x0026:
            r0.i(r2)
            return
        L_0x002a:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x002a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.g2():void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void h1(x xVar) {
        if (Y0()) {
            O(xVar.b(), false);
        }
    }

    private void i0(boolean z10) {
        if (this.f11502b) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        } else if (this.f11522v == null) {
            if (this.K) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        } else if (Looper.myLooper() == this.f11522v.j().getLooper()) {
            if (!z10) {
                w();
            }
            if (this.M == null) {
                this.M = new ArrayList<>();
                this.N = new ArrayList<>();
            }
        } else {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i1(i4 i4Var) {
        if (Y0()) {
            V(i4Var.b(), false);
        }
    }

    private static void l0(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i10, int i11) {
        while (i10 < i11) {
            a aVar = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue()) {
                aVar.U(-1);
                aVar.a0();
            } else {
                aVar.U(1);
                aVar.Z();
            }
            i10++;
        }
    }

    private void m0(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, int i10, int i11) {
        boolean z10 = arrayList.get(i10).f11731r;
        ArrayList<Fragment> arrayList3 = this.O;
        if (arrayList3 == null) {
            this.O = new ArrayList<>();
        } else {
            arrayList3.clear();
        }
        this.O.addAll(this.f11503c.p());
        Fragment N0 = N0();
        boolean z11 = false;
        for (int i12 = i10; i12 < i11; i12++) {
            a aVar = arrayList.get(i12);
            N0 = !arrayList2.get(i12).booleanValue() ? aVar.b0(this.O, N0) : aVar.d0(this.O, N0);
            z11 = z11 || aVar.f11722i;
        }
        this.O.clear();
        if (!z10 && this.f11521u >= 1) {
            for (int i13 = i10; i13 < i11; i13++) {
                Iterator<f0.a> it2 = arrayList.get(i13).f11716c.iterator();
                while (it2.hasNext()) {
                    Fragment fragment = it2.next().f11734b;
                    if (!(fragment == null || fragment.mFragmentManager == null)) {
                        this.f11503c.s(D(fragment));
                    }
                }
            }
        }
        l0(arrayList, arrayList2, i10, i11);
        boolean booleanValue = arrayList2.get(i11 - 1).booleanValue();
        for (int i14 = i10; i14 < i11; i14++) {
            a aVar2 = arrayList.get(i14);
            if (booleanValue) {
                for (int size = aVar2.f11716c.size() - 1; size >= 0; size--) {
                    Fragment fragment2 = aVar2.f11716c.get(size).f11734b;
                    if (fragment2 != null) {
                        D(fragment2).m();
                    }
                }
            } else {
                Iterator<f0.a> it3 = aVar2.f11716c.iterator();
                while (it3.hasNext()) {
                    Fragment fragment3 = it3.next().f11734b;
                    if (fragment3 != null) {
                        D(fragment3).m();
                    }
                }
            }
        }
        m1(this.f11521u, true);
        for (SpecialEffectsController next : C(arrayList, i10, i11)) {
            next.r(booleanValue);
            next.p();
            next.g();
        }
        while (i10 < i11) {
            a aVar3 = arrayList.get(i10);
            if (arrayList2.get(i10).booleanValue() && aVar3.P >= 0) {
                aVar3.P = -1;
            }
            aVar3.c0();
            i10++;
        }
        if (z11) {
            H1();
        }
    }

    private int p0(@Nullable String str, int i10, boolean z10) {
        ArrayList<a> arrayList = this.f11504d;
        if (arrayList == null || arrayList.isEmpty()) {
            return -1;
        }
        if (str != null || i10 >= 0) {
            int size = this.f11504d.size() - 1;
            while (size >= 0) {
                a aVar = this.f11504d.get(size);
                if ((str != null && str.equals(aVar.getName())) || (i10 >= 0 && i10 == aVar.P)) {
                    break;
                }
                size--;
            }
            if (size < 0) {
                return size;
            }
            if (z10) {
                while (size > 0) {
                    a aVar2 = this.f11504d.get(size - 1);
                    if ((str == null || !str.equals(aVar2.getName())) && (i10 < 0 || i10 != aVar2.P)) {
                        return size;
                    }
                    size--;
                }
                return size;
            } else if (size == this.f11504d.size() - 1) {
                return -1;
            } else {
                return size + 1;
            }
        } else if (z10) {
            return 0;
        } else {
            return this.f11504d.size() - 1;
        }
    }

    @NonNull
    public static <F extends Fragment> F q0(@NonNull View view) {
        F v02 = v0(view);
        if (v02 != null) {
            return v02;
        }
        throw new IllegalStateException("View " + view + " does not have a Fragment set");
    }

    @NonNull
    static FragmentManager u0(@NonNull View view) {
        FragmentActivity fragmentActivity;
        Fragment v02 = v0(view);
        if (v02 == null) {
            Context context = view.getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    fragmentActivity = null;
                    break;
                } else if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                    break;
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            if (fragmentActivity != null) {
                return fragmentActivity.B0();
            }
            throw new IllegalStateException("View " + view + " is not within a subclass of FragmentActivity.");
        } else if (v02.isAdded()) {
            return v02.getChildFragmentManager();
        } else {
            throw new IllegalStateException("The Fragment " + v02 + " that owns View " + view + " has already been destroyed. Nested fragments should always use the child FragmentManager.");
        }
    }

    @Nullable
    private static Fragment v0(@NonNull View view) {
        while (view != null) {
            Fragment Q0 = Q0(view);
            if (Q0 != null) {
                return Q0;
            }
            ViewParent parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return null;
    }

    private void w() {
        if (d1()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    private void w0() {
        for (SpecialEffectsController k10 : B()) {
            k10.k();
        }
    }

    private void x() {
        this.f11502b = false;
        this.N.clear();
        this.M.clear();
    }

    private boolean x0(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2) {
        synchronized (this.f11501a) {
            if (this.f11501a.isEmpty()) {
                return false;
            }
            try {
                int size = this.f11501a.size();
                boolean z10 = false;
                for (int i10 = 0; i10 < size; i10++) {
                    z10 |= this.f11501a.get(i10).a(arrayList, arrayList2);
                }
                return z10;
            } finally {
                this.f11501a.clear();
                this.f11522v.j().removeCallbacks(this.R);
            }
        }
    }

    private boolean y1(@Nullable String str, int i10, int i11) {
        j0(false);
        i0(true);
        Fragment fragment = this.f11525y;
        if (fragment != null && i10 < 0 && str == null && fragment.getChildFragmentManager().v1()) {
            return true;
        }
        boolean z12 = z1(this.M, this.N, str, i10, i11);
        if (z12) {
            this.f11502b = true;
            try {
                F1(this.M, this.N);
            } finally {
                x();
            }
        }
        g2();
        d0();
        this.f11503c.b();
        return z12;
    }

    @NonNull
    public j A0(int i10) {
        return this.f11504d.get(i10);
    }

    public void A1(@NonNull Bundle bundle, @NonNull String str, @NonNull Fragment fragment) {
        if (fragment.mFragmentManager != this) {
            e2(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, fragment.mWho);
    }

    public int B0() {
        ArrayList<a> arrayList = this.f11504d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public void B1(@NonNull m mVar, boolean z10) {
        this.f11514n.o(mVar, z10);
    }

    /* access modifiers changed from: package-private */
    public void C1(@NonNull Fragment fragment) {
        if (W0(2)) {
            Log.v(Y, "remove: " + fragment + " nesting=" + fragment.mBackStackNesting);
        }
        boolean z10 = !fragment.isInBackStack();
        if (!fragment.mDetached || z10) {
            this.f11503c.v(fragment);
            if (X0(fragment)) {
                this.H = true;
            }
            fragment.mRemoving = true;
            b2(fragment);
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public c0 D(@NonNull Fragment fragment) {
        c0 o10 = this.f11503c.o(fragment.mWho);
        if (o10 != null) {
            return o10;
        }
        c0 c0Var = new c0(this.f11514n, this.f11503c, fragment);
        c0Var.o(this.f11522v.i().getClassLoader());
        c0Var.u(this.f11521u);
        return c0Var;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public h D0() {
        return this.f11523w;
    }

    public void D1(@NonNull y yVar) {
        this.f11515o.remove(yVar);
    }

    /* access modifiers changed from: package-private */
    public void E(@NonNull Fragment fragment) {
        if (W0(2)) {
            Log.v(Y, "detach: " + fragment);
        }
        if (!fragment.mDetached) {
            fragment.mDetached = true;
            if (fragment.mAdded) {
                if (W0(2)) {
                    Log.v(Y, "remove from detach: " + fragment);
                }
                this.f11503c.v(fragment);
                if (X0(fragment)) {
                    this.H = true;
                }
                b2(fragment);
            }
        }
    }

    @Nullable
    public Fragment E0(@NonNull Bundle bundle, @NonNull String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        Fragment o02 = o0(string);
        if (o02 == null) {
            e2(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return o02;
    }

    public void E1(@NonNull o oVar) {
        ArrayList<o> arrayList = this.f11513m;
        if (arrayList != null) {
            arrayList.remove(oVar);
        }
    }

    /* access modifiers changed from: package-private */
    public void F() {
        this.I = false;
        this.J = false;
        this.P.o(false);
        a0(4);
    }

    /* access modifiers changed from: package-private */
    public void G() {
        this.I = false;
        this.J = false;
        this.P.o(false);
        a0(0);
    }

    @NonNull
    public j G0() {
        j jVar = this.f11526z;
        if (jVar != null) {
            return jVar;
        }
        Fragment fragment = this.f11524x;
        return fragment != null ? fragment.mFragmentManager.G0() : this.A;
    }

    /* access modifiers changed from: package-private */
    public void G1(@NonNull Fragment fragment) {
        this.P.m(fragment);
    }

    /* access modifiers changed from: package-private */
    public void H(@NonNull Configuration configuration, boolean z10) {
        if (z10 && (this.f11522v instanceof k0)) {
            e2(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
        }
        for (Fragment next : this.f11503c.p()) {
            if (next != null) {
                next.performConfigurationChanged(configuration);
                if (z10) {
                    next.mChildFragmentManager.H(configuration, true);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public e0 H0() {
        return this.f11503c;
    }

    /* access modifiers changed from: package-private */
    public boolean I(@NonNull MenuItem menuItem) {
        if (this.f11521u < 1) {
            return false;
        }
        for (Fragment next : this.f11503c.p()) {
            if (next != null && next.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    @NonNull
    public List<Fragment> I0() {
        return this.f11503c.p();
    }

    /* access modifiers changed from: package-private */
    public void I1(@Nullable Parcelable parcelable, @Nullable w wVar) {
        if (this.f11522v instanceof a1) {
            e2(new IllegalStateException("You must use restoreSaveState when your FragmentHostCallback implements ViewModelStoreOwner"));
        }
        this.P.n(wVar);
        M1(parcelable);
    }

    /* access modifiers changed from: package-private */
    public void J() {
        this.I = false;
        this.J = false;
        this.P.o(false);
        a0(1);
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public k<?> J0() {
        return this.f11522v;
    }

    public void J1(@NonNull String str) {
        h0(new r(str), false);
    }

    /* access modifiers changed from: package-private */
    public boolean K(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        if (this.f11521u < 1) {
            return false;
        }
        ArrayList<Fragment> arrayList = null;
        boolean z10 = false;
        for (Fragment next : this.f11503c.p()) {
            if (next != null && a1(next) && next.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(next);
                z10 = true;
            }
        }
        if (this.f11505e != null) {
            for (int i10 = 0; i10 < this.f11505e.size(); i10++) {
                Fragment fragment = this.f11505e.get(i10);
                if (arrayList == null || !arrayList.contains(fragment)) {
                    fragment.onDestroyOptionsMenu();
                }
            }
        }
        this.f11505e = arrayList;
        return z10;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public LayoutInflater.Factory2 K0() {
        return this.f11506f;
    }

    /* access modifiers changed from: package-private */
    public boolean K1(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        BackStackState remove = this.f11510j.remove(str);
        if (remove == null) {
            return false;
        }
        HashMap hashMap = new HashMap();
        Iterator<a> it2 = arrayList.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (next.Q) {
                Iterator<f0.a> it3 = next.f11716c.iterator();
                while (it3.hasNext()) {
                    Fragment fragment = it3.next().f11734b;
                    if (fragment != null) {
                        hashMap.put(fragment.mWho, fragment);
                    }
                }
            }
        }
        Iterator<a> it4 = remove.b(this, hashMap).iterator();
        while (true) {
            boolean z10 = false;
            while (true) {
                if (!it4.hasNext()) {
                    return z10;
                }
                if (it4.next().a(arrayList, arrayList2) || z10) {
                    z10 = true;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void L() {
        this.K = true;
        j0(true);
        g0();
        A();
        a0(-1);
        k<?> kVar = this.f11522v;
        if (kVar instanceof l0) {
            ((l0) kVar).h(this.f11517q);
        }
        k<?> kVar2 = this.f11522v;
        if (kVar2 instanceof k0) {
            ((k0) kVar2).a0(this.f11516p);
        }
        k<?> kVar3 = this.f11522v;
        if (kVar3 instanceof r3) {
            ((r3) kVar3).E(this.f11518r);
        }
        k<?> kVar4 = this.f11522v;
        if (kVar4 instanceof t3) {
            ((t3) kVar4).f(this.f11519s);
        }
        k<?> kVar5 = this.f11522v;
        if (kVar5 instanceof androidx.core.view.l0) {
            ((androidx.core.view.l0) kVar5).J(this.f11520t);
        }
        this.f11522v = null;
        this.f11523w = null;
        this.f11524x = null;
        if (this.f11507g != null) {
            this.f11508h.g();
            this.f11507g = null;
        }
        androidx.activity.result.g<Intent> gVar = this.D;
        if (gVar != null) {
            gVar.d();
            this.E.d();
            this.F.d();
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public o L0() {
        return this.f11514n;
    }

    /* access modifiers changed from: package-private */
    public void L1(@Nullable Parcelable parcelable) {
        if (this.f11522v instanceof androidx.savedstate.e) {
            e2(new IllegalStateException("You cannot use restoreSaveState when your FragmentHostCallback implements SavedStateRegistryOwner."));
        }
        M1(parcelable);
    }

    /* access modifiers changed from: package-private */
    public void M() {
        a0(1);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment M0() {
        return this.f11524x;
    }

    /* access modifiers changed from: package-private */
    public void M1(@Nullable Parcelable parcelable) {
        c0 c0Var;
        Bundle bundle;
        Bundle bundle2;
        if (parcelable != null) {
            Bundle bundle3 = (Bundle) parcelable;
            for (String next : bundle3.keySet()) {
                if (next.startsWith(U) && (bundle2 = bundle3.getBundle(next)) != null) {
                    bundle2.setClassLoader(this.f11522v.i().getClassLoader());
                    this.f11511k.put(next.substring(7), bundle2);
                }
            }
            ArrayList arrayList = new ArrayList();
            for (String next2 : bundle3.keySet()) {
                if (next2.startsWith(W) && (bundle = bundle3.getBundle(next2)) != null) {
                    bundle.setClassLoader(this.f11522v.i().getClassLoader());
                    arrayList.add((FragmentState) bundle.getParcelable("state"));
                }
            }
            this.f11503c.y(arrayList);
            FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable("state");
            if (fragmentManagerState != null) {
                this.f11503c.w();
                Iterator<String> it2 = fragmentManagerState.f11556a.iterator();
                while (it2.hasNext()) {
                    FragmentState C2 = this.f11503c.C(it2.next(), (FragmentState) null);
                    if (C2 != null) {
                        Fragment f10 = this.P.f(C2.f11565b);
                        if (f10 != null) {
                            if (W0(2)) {
                                Log.v(Y, "restoreSaveState: re-attaching retained " + f10);
                            }
                            c0Var = new c0(this.f11514n, this.f11503c, f10, C2);
                        } else {
                            c0Var = new c0(this.f11514n, this.f11503c, this.f11522v.i().getClassLoader(), G0(), C2);
                        }
                        Fragment k10 = c0Var.k();
                        k10.mFragmentManager = this;
                        if (W0(2)) {
                            Log.v(Y, "restoreSaveState: active (" + k10.mWho + "): " + k10);
                        }
                        c0Var.o(this.f11522v.i().getClassLoader());
                        this.f11503c.s(c0Var);
                        c0Var.u(this.f11521u);
                    }
                }
                for (Fragment next3 : this.P.i()) {
                    if (!this.f11503c.c(next3.mWho)) {
                        if (W0(2)) {
                            Log.v(Y, "Discarding retained Fragment " + next3 + " that was not found in the set of active Fragments " + fragmentManagerState.f11556a);
                        }
                        this.P.m(next3);
                        next3.mFragmentManager = this;
                        c0 c0Var2 = new c0(this.f11514n, this.f11503c, next3);
                        c0Var2.u(1);
                        c0Var2.m();
                        next3.mRemoving = true;
                        c0Var2.m();
                    }
                }
                this.f11503c.x(fragmentManagerState.f11557b);
                if (fragmentManagerState.f11558c != null) {
                    this.f11504d = new ArrayList<>(fragmentManagerState.f11558c.length);
                    int i10 = 0;
                    while (true) {
                        BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.f11558c;
                        if (i10 >= backStackRecordStateArr.length) {
                            break;
                        }
                        a c10 = backStackRecordStateArr[i10].c(this);
                        if (W0(2)) {
                            Log.v(Y, "restoreAllState: back stack #" + i10 + " (index " + c10.P + "): " + c10);
                            PrintWriter printWriter = new PrintWriter(new l0(Y));
                            c10.Y("  ", printWriter, false);
                            printWriter.close();
                        }
                        this.f11504d.add(c10);
                        i10++;
                    }
                } else {
                    this.f11504d = null;
                }
                this.f11509i.set(fragmentManagerState.f11559d);
                String str = fragmentManagerState.f11560e;
                if (str != null) {
                    Fragment o02 = o0(str);
                    this.f11525y = o02;
                    T(o02);
                }
                ArrayList<String> arrayList2 = fragmentManagerState.f11561f;
                if (arrayList2 != null) {
                    for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                        this.f11510j.put(arrayList2.get(i11), fragmentManagerState.f11562g.get(i11));
                    }
                }
                this.G = new ArrayDeque<>(fragmentManagerState.f11563h);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void N(boolean z10) {
        if (z10 && (this.f11522v instanceof l0)) {
            e2(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
        }
        for (Fragment next : this.f11503c.p()) {
            if (next != null) {
                next.performLowMemory();
                if (z10) {
                    next.mChildFragmentManager.N(true);
                }
            }
        }
    }

    @Nullable
    public Fragment N0() {
        return this.f11525y;
    }

    /* access modifiers changed from: package-private */
    @Deprecated
    public w N1() {
        if (this.f11522v instanceof a1) {
            e2(new IllegalStateException("You cannot use retainNonConfig when your FragmentHostCallback implements ViewModelStoreOwner."));
        }
        return this.P.j();
    }

    /* access modifiers changed from: package-private */
    public void O(boolean z10, boolean z11) {
        if (z11 && (this.f11522v instanceof r3)) {
            e2(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
        }
        for (Fragment next : this.f11503c.p()) {
            if (next != null) {
                next.performMultiWindowModeChanged(z10);
                if (z11) {
                    next.mChildFragmentManager.O(z10, true);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public m0 O0() {
        m0 m0Var = this.B;
        if (m0Var != null) {
            return m0Var;
        }
        Fragment fragment = this.f11524x;
        return fragment != null ? fragment.mFragmentManager.O0() : this.C;
    }

    /* access modifiers changed from: package-private */
    public void P(@NonNull Fragment fragment) {
        Iterator<y> it2 = this.f11515o.iterator();
        while (it2.hasNext()) {
            it2.next().a(this, fragment);
        }
    }

    @Nullable
    public FragmentStrictMode.b P0() {
        return this.Q;
    }

    /* access modifiers changed from: package-private */
    public Parcelable P1() {
        if (this.f11522v instanceof androidx.savedstate.e) {
            e2(new IllegalStateException("You cannot use saveAllState when your FragmentHostCallback implements SavedStateRegistryOwner."));
        }
        Bundle Q1 = e1();
        if (Q1.isEmpty()) {
            return null;
        }
        return Q1;
    }

    /* access modifiers changed from: package-private */
    public void Q() {
        for (Fragment next : this.f11503c.m()) {
            if (next != null) {
                next.onHiddenChanged(next.isHidden());
                next.mChildFragmentManager.Q();
            }
        }
    }

    /* access modifiers changed from: package-private */
    @NonNull
    /* renamed from: Q1 */
    public Bundle e1() {
        BackStackRecordState[] backStackRecordStateArr;
        int size;
        Bundle bundle = new Bundle();
        w0();
        g0();
        j0(true);
        this.I = true;
        this.P.o(true);
        ArrayList<String> z10 = this.f11503c.z();
        ArrayList<FragmentState> n10 = this.f11503c.n();
        if (!n10.isEmpty()) {
            ArrayList<String> A2 = this.f11503c.A();
            ArrayList<a> arrayList = this.f11504d;
            if (arrayList == null || (size = arrayList.size()) <= 0) {
                backStackRecordStateArr = null;
            } else {
                backStackRecordStateArr = new BackStackRecordState[size];
                for (int i10 = 0; i10 < size; i10++) {
                    backStackRecordStateArr[i10] = new BackStackRecordState(this.f11504d.get(i10));
                    if (W0(2)) {
                        Log.v(Y, "saveAllState: adding back stack #" + i10 + kl.a.f87086c + this.f11504d.get(i10));
                    }
                }
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.f11556a = z10;
            fragmentManagerState.f11557b = A2;
            fragmentManagerState.f11558c = backStackRecordStateArr;
            fragmentManagerState.f11559d = this.f11509i.get();
            Fragment fragment = this.f11525y;
            if (fragment != null) {
                fragmentManagerState.f11560e = fragment.mWho;
            }
            fragmentManagerState.f11561f.addAll(this.f11510j.keySet());
            fragmentManagerState.f11562g.addAll(this.f11510j.values());
            fragmentManagerState.f11563h = new ArrayList<>(this.G);
            bundle.putParcelable("state", fragmentManagerState);
            for (String next : this.f11511k.keySet()) {
                bundle.putBundle(U + next, this.f11511k.get(next));
            }
            Iterator<FragmentState> it2 = n10.iterator();
            while (it2.hasNext()) {
                FragmentState next2 = it2.next();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("state", next2);
                bundle.putBundle(W + next2.f11565b, bundle2);
            }
        } else if (W0(2)) {
            Log.v(Y, "saveAllState: no fragments!");
        }
        return bundle;
    }

    /* access modifiers changed from: package-private */
    public boolean R(@NonNull MenuItem menuItem) {
        if (this.f11521u < 1) {
            return false;
        }
        for (Fragment next : this.f11503c.p()) {
            if (next != null && next.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public z0 R0(@NonNull Fragment fragment) {
        return this.P.k(fragment);
    }

    public void R1(@NonNull String str) {
        h0(new s(str), false);
    }

    /* access modifiers changed from: package-private */
    public void S(@NonNull Menu menu) {
        if (this.f11521u >= 1) {
            for (Fragment next : this.f11503c.p()) {
                if (next != null) {
                    next.performOptionsMenuClosed(menu);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void S0() {
        j0(true);
        if (this.f11508h.f()) {
            v1();
        } else {
            this.f11507g.g();
        }
    }

    /* access modifiers changed from: package-private */
    public boolean S1(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        StringBuilder sb2;
        Object obj;
        int i10;
        String str2 = str;
        int p02 = p0(str2, -1, true);
        if (p02 < 0) {
            return false;
        }
        for (int i11 = p02; i11 < this.f11504d.size(); i11++) {
            a aVar = this.f11504d.get(i11);
            if (!aVar.f11731r) {
                e2(new IllegalArgumentException("saveBackStack(\"" + str2 + "\") included FragmentTransactions must use setReorderingAllowed(true) to ensure that the back stack can be restored as an atomic operation. Found " + aVar + " that did not use setReorderingAllowed(true)."));
            }
        }
        HashSet hashSet = new HashSet();
        for (int i12 = p02; i12 < this.f11504d.size(); i12++) {
            a aVar2 = this.f11504d.get(i12);
            HashSet hashSet2 = new HashSet();
            HashSet hashSet3 = new HashSet();
            Iterator<f0.a> it2 = aVar2.f11716c.iterator();
            while (it2.hasNext()) {
                f0.a next = it2.next();
                Fragment fragment = next.f11734b;
                if (fragment != null) {
                    if (!next.f11735c || (i10 = next.f11733a) == 1 || i10 == 2 || i10 == 8) {
                        hashSet.add(fragment);
                        hashSet2.add(fragment);
                    }
                    int i13 = next.f11733a;
                    if (i13 == 1 || i13 == 2) {
                        hashSet3.add(fragment);
                    }
                }
            }
            hashSet2.removeAll(hashSet3);
            if (!hashSet2.isEmpty()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("saveBackStack(\"");
                sb3.append(str2);
                sb3.append("\") must be self contained and not reference fragments from non-saved FragmentTransactions. Found reference to fragment");
                if (hashSet2.size() == 1) {
                    sb2 = new StringBuilder();
                    sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                    obj = hashSet2.iterator().next();
                } else {
                    sb2 = new StringBuilder();
                    sb2.append("s ");
                    obj = hashSet2;
                }
                sb2.append(obj);
                sb3.append(sb2.toString());
                sb3.append(" in ");
                sb3.append(aVar2);
                sb3.append(" that were previously added to the FragmentManager through a separate FragmentTransaction.");
                e2(new IllegalArgumentException(sb3.toString()));
            }
        }
        ArrayDeque arrayDeque = new ArrayDeque(hashSet);
        while (!arrayDeque.isEmpty()) {
            Fragment fragment2 = (Fragment) arrayDeque.removeFirst();
            if (fragment2.mRetainInstance) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("saveBackStack(\"");
                sb4.append(str2);
                sb4.append("\") must not contain retained fragments. Found ");
                sb4.append(hashSet.contains(fragment2) ? "direct reference to retained " : "retained child ");
                sb4.append("fragment ");
                sb4.append(fragment2);
                e2(new IllegalArgumentException(sb4.toString()));
            }
            for (Fragment next2 : fragment2.mChildFragmentManager.z0()) {
                if (next2 != null) {
                    arrayDeque.addLast(next2);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = hashSet.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((Fragment) it3.next()).mWho);
        }
        ArrayList arrayList4 = new ArrayList(this.f11504d.size() - p02);
        for (int i14 = p02; i14 < this.f11504d.size(); i14++) {
            arrayList4.add((Object) null);
        }
        BackStackState backStackState = new BackStackState(arrayList3, arrayList4);
        for (int size = this.f11504d.size() - 1; size >= p02; size--) {
            a remove = this.f11504d.remove(size);
            a aVar3 = new a(remove);
            aVar3.V();
            arrayList4.set(size - p02, new BackStackRecordState(aVar3));
            remove.Q = true;
            arrayList.add(remove);
            arrayList2.add(Boolean.TRUE);
        }
        this.f11510j.put(str2, backStackState);
        return true;
    }

    /* access modifiers changed from: package-private */
    public void T0(@NonNull Fragment fragment) {
        if (W0(2)) {
            Log.v(Y, "hide: " + fragment);
        }
        if (!fragment.mHidden) {
            fragment.mHidden = true;
            fragment.mHiddenChanged = true ^ fragment.mHiddenChanged;
            b2(fragment);
        }
    }

    @Nullable
    public Fragment.SavedState T1(@NonNull Fragment fragment) {
        c0 o10 = this.f11503c.o(fragment.mWho);
        if (o10 == null || !o10.k().equals(fragment)) {
            e2(new IllegalStateException("Fragment " + fragment + " is not currently in the FragmentManager"));
        }
        return o10.r();
    }

    /* access modifiers changed from: package-private */
    public void U() {
        a0(5);
    }

    /* access modifiers changed from: package-private */
    public void U0(@NonNull Fragment fragment) {
        if (fragment.mAdded && X0(fragment)) {
            this.H = true;
        }
    }

    /* access modifiers changed from: package-private */
    public void U1() {
        synchronized (this.f11501a) {
            boolean z10 = true;
            if (this.f11501a.size() != 1) {
                z10 = false;
            }
            if (z10) {
                this.f11522v.j().removeCallbacks(this.R);
                this.f11522v.j().post(this.R);
                g2();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void V(boolean z10, boolean z11) {
        if (z11 && (this.f11522v instanceof t3)) {
            e2(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
        }
        for (Fragment next : this.f11503c.p()) {
            if (next != null) {
                next.performPictureInPictureModeChanged(z10);
                if (z11) {
                    next.mChildFragmentManager.V(z10, true);
                }
            }
        }
    }

    public boolean V0() {
        return this.K;
    }

    /* access modifiers changed from: package-private */
    public void V1(@NonNull Fragment fragment, boolean z10) {
        ViewGroup F0 = F0(fragment);
        if (F0 != null && (F0 instanceof FragmentContainerView)) {
            ((FragmentContainerView) F0).setDrawDisappearingViewsLast(!z10);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean W(@NonNull Menu menu) {
        boolean z10 = false;
        if (this.f11521u < 1) {
            return false;
        }
        for (Fragment next : this.f11503c.p()) {
            if (next != null && a1(next) && next.performPrepareOptionsMenu(menu)) {
                z10 = true;
            }
        }
        return z10;
    }

    public void W1(@NonNull j jVar) {
        this.f11526z = jVar;
    }

    /* access modifiers changed from: package-private */
    public void X() {
        g2();
        T(this.f11525y);
    }

    /* access modifiers changed from: package-private */
    public void X1(@NonNull Fragment fragment, @NonNull Lifecycle.State state) {
        if (!fragment.equals(o0(fragment.mWho)) || !(fragment.mHost == null || fragment.mFragmentManager == this)) {
            throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
        }
        fragment.mMaxState = state;
    }

    /* access modifiers changed from: package-private */
    public void Y() {
        this.I = false;
        this.J = false;
        this.P.o(false);
        a0(7);
    }

    /* access modifiers changed from: package-private */
    public void Y1(@Nullable Fragment fragment) {
        if (fragment == null || (fragment.equals(o0(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this))) {
            Fragment fragment2 = this.f11525y;
            this.f11525y = fragment;
            T(fragment2);
            T(this.f11525y);
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    /* access modifiers changed from: package-private */
    public void Z() {
        this.I = false;
        this.J = false;
        this.P.o(false);
        a0(5);
    }

    /* access modifiers changed from: package-private */
    public boolean Z0(@Nullable Fragment fragment) {
        if (fragment == null) {
            return false;
        }
        return fragment.isHidden();
    }

    /* access modifiers changed from: package-private */
    public void Z1(@NonNull m0 m0Var) {
        this.B = m0Var;
    }

    public final void a(@NonNull String str, @NonNull Bundle bundle) {
        n nVar = this.f11512l.get(str);
        if (nVar == null || !nVar.b(Lifecycle.State.STARTED)) {
            this.f11511k.put(str, bundle);
        } else {
            nVar.a(str, bundle);
        }
        if (W0(2)) {
            Log.v(Y, "Setting fragment result with key " + str + " and result " + bundle);
        }
    }

    /* access modifiers changed from: package-private */
    public boolean a1(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        return fragment.isMenuVisible();
    }

    public void a2(@Nullable FragmentStrictMode.b bVar) {
        this.Q = bVar;
    }

    @SuppressLint({"SyntheticAccessor"})
    public final void b(@NonNull final String str, @NonNull androidx.lifecycle.x xVar, @NonNull final a0 a0Var) {
        final Lifecycle lifecycle = xVar.getLifecycle();
        if (lifecycle.b() != Lifecycle.State.DESTROYED) {
            AnonymousClass6 r02 = new u() {
                public void h(@NonNull androidx.lifecycle.x xVar, @NonNull Lifecycle.Event event) {
                    Bundle bundle;
                    if (event == Lifecycle.Event.ON_START && (bundle = (Bundle) FragmentManager.this.f11511k.get(str)) != null) {
                        a0Var.a(str, bundle);
                        FragmentManager.this.d(str);
                    }
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        lifecycle.c(this);
                        FragmentManager.this.f11512l.remove(str);
                    }
                }
            };
            lifecycle.a(r02);
            n put = this.f11512l.put(str, new n(lifecycle, a0Var, r02));
            if (put != null) {
                put.c();
            }
            if (W0(2)) {
                Log.v(Y, "Setting FragmentResultListener with key " + str + " lifecycleOwner " + lifecycle + " and listener " + a0Var);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void b0() {
        this.J = true;
        this.P.o(true);
        a0(4);
    }

    /* access modifiers changed from: package-private */
    public boolean b1(@Nullable Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManager fragmentManager = fragment.mFragmentManager;
        return fragment.equals(fragmentManager.N0()) && b1(fragmentManager.f11524x);
    }

    public final void c(@NonNull String str) {
        n remove = this.f11512l.remove(str);
        if (remove != null) {
            remove.c();
        }
        if (W0(2)) {
            Log.v(Y, "Clearing FragmentResultListener for key " + str);
        }
    }

    /* access modifiers changed from: package-private */
    public void c0() {
        a0(2);
    }

    /* access modifiers changed from: package-private */
    public boolean c1(int i10) {
        return this.f11521u >= i10;
    }

    /* access modifiers changed from: package-private */
    public void c2(@NonNull Fragment fragment) {
        if (W0(2)) {
            Log.v(Y, "show: " + fragment);
        }
        if (fragment.mHidden) {
            fragment.mHidden = false;
            fragment.mHiddenChanged = !fragment.mHiddenChanged;
        }
    }

    public final void d(@NonNull String str) {
        this.f11511k.remove(str);
        if (W0(2)) {
            Log.v(Y, "Clearing fragment result with key " + str);
        }
    }

    public boolean d1() {
        return this.I || this.J;
    }

    public void e0(@NonNull String str, @Nullable FileDescriptor fileDescriptor, @NonNull PrintWriter printWriter, @Nullable String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.f11503c.e(str, fileDescriptor, printWriter, strArr);
        ArrayList<Fragment> arrayList = this.f11505e;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i10 = 0; i10 < size2; i10++) {
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i10);
                printWriter.print(kl.a.f87086c);
                printWriter.println(this.f11505e.get(i10).toString());
            }
        }
        ArrayList<a> arrayList2 = this.f11504d;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = this.f11504d.get(i11);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i11);
                printWriter.print(kl.a.f87086c);
                printWriter.println(aVar.toString());
                aVar.X(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.f11509i.get());
        synchronized (this.f11501a) {
            int size3 = this.f11501a.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i12 = 0; i12 < size3; i12++) {
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i12);
                    printWriter.print(kl.a.f87086c);
                    printWriter.println(this.f11501a.get(i12));
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.f11522v);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.f11523w);
        if (this.f11524x != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.f11524x);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f11521u);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.I);
        printWriter.print(" mStopped=");
        printWriter.print(this.J);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.K);
        if (this.H) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.H);
        }
    }

    public void f2(@NonNull m mVar) {
        this.f11514n.p(mVar);
    }

    /* access modifiers changed from: package-private */
    public void h0(@NonNull p pVar, boolean z10) {
        if (!z10) {
            if (this.f11522v != null) {
                w();
            } else if (this.K) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            } else {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
        }
        synchronized (this.f11501a) {
            if (this.f11522v != null) {
                this.f11501a.add(pVar);
                U1();
            } else if (!z10) {
                throw new IllegalStateException("Activity has been destroyed");
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean j0(boolean z10) {
        i0(z10);
        boolean z11 = false;
        while (x0(this.M, this.N)) {
            z11 = true;
            this.f11502b = true;
            try {
                F1(this.M, this.N);
            } finally {
                x();
            }
        }
        g2();
        d0();
        this.f11503c.b();
        return z11;
    }

    /* access modifiers changed from: package-private */
    public void j1(@NonNull Fragment fragment, @NonNull String[] strArr, int i10) {
        if (this.F != null) {
            this.G.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
            this.F.b(strArr);
            return;
        }
        this.f11522v.r(fragment, strArr, i10);
    }

    /* access modifiers changed from: package-private */
    public void k0(@NonNull p pVar, boolean z10) {
        if (!z10 || (this.f11522v != null && !this.K)) {
            i0(z10);
            if (pVar.a(this.M, this.N)) {
                this.f11502b = true;
                try {
                    F1(this.M, this.N);
                } finally {
                    x();
                }
            }
            g2();
            d0();
            this.f11503c.b();
        }
    }

    /* access modifiers changed from: package-private */
    public void k1(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) Intent intent, int i10, @Nullable Bundle bundle) {
        if (this.D != null) {
            this.G.addLast(new LaunchedFragmentInfo(fragment.mWho, i10));
            if (!(intent == null || bundle == null)) {
                intent.putExtra(b.n.f15485b, bundle);
            }
            this.D.b(intent);
            return;
        }
        this.f11522v.v(fragment, intent, i10, bundle);
    }

    /* access modifiers changed from: package-private */
    public void l1(@NonNull Fragment fragment, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i10, @Nullable Intent intent, int i11, int i12, int i13, @Nullable Bundle bundle) throws IntentSender.SendIntentException {
        Intent intent2;
        Fragment fragment2 = fragment;
        Bundle bundle2 = bundle;
        if (this.E != null) {
            if (bundle2 != null) {
                if (intent == null) {
                    intent2 = new Intent();
                    intent2.putExtra(f11500a0, true);
                } else {
                    intent2 = intent;
                }
                if (W0(2)) {
                    Log.v(Y, "ActivityOptions " + bundle2 + " were added to fillInIntent " + intent2 + " for fragment " + fragment);
                }
                intent2.putExtra(b.n.f15485b, bundle2);
            } else {
                intent2 = intent;
            }
            IntentSender intentSender2 = intentSender;
            IntentSenderRequest a10 = new IntentSenderRequest.b(intentSender).b(intent2).c(i12, i11).a();
            int i14 = i10;
            this.G.addLast(new LaunchedFragmentInfo(fragment2.mWho, i10));
            if (W0(2)) {
                Log.v(Y, "Fragment " + fragment + "is launching an IntentSender for result ");
            }
            this.E.b(a10);
            return;
        }
        IntentSender intentSender3 = intentSender;
        int i15 = i10;
        int i16 = i11;
        int i17 = i12;
        this.f11522v.x(fragment, intentSender, i10, intent, i11, i12, i13, bundle);
    }

    /* access modifiers changed from: package-private */
    public void m(a aVar) {
        if (this.f11504d == null) {
            this.f11504d = new ArrayList<>();
        }
        this.f11504d.add(aVar);
    }

    /* access modifiers changed from: package-private */
    public void m1(int i10, boolean z10) {
        k<?> kVar;
        if (this.f11522v == null && i10 != -1) {
            throw new IllegalStateException("No activity");
        } else if (z10 || i10 != this.f11521u) {
            this.f11521u = i10;
            this.f11503c.u();
            d2();
            if (this.H && (kVar = this.f11522v) != null && this.f11521u == 7) {
                kVar.y();
                this.H = false;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public c0 n(@NonNull Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.i(fragment, str);
        }
        if (W0(2)) {
            Log.v(Y, "add: " + fragment);
        }
        c0 D2 = D(fragment);
        fragment.mFragmentManager = this;
        this.f11503c.s(D2);
        if (!fragment.mDetached) {
            this.f11503c.a(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (X0(fragment)) {
                this.H = true;
            }
        }
        return D2;
    }

    public boolean n0() {
        boolean j02 = j0(true);
        w0();
        return j02;
    }

    /* access modifiers changed from: package-private */
    public void n1() {
        if (this.f11522v != null) {
            this.I = false;
            this.J = false;
            this.P.o(false);
            for (Fragment next : this.f11503c.p()) {
                if (next != null) {
                    next.noteStateNotSaved();
                }
            }
        }
    }

    public void o(@NonNull y yVar) {
        this.f11515o.add(yVar);
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public Fragment o0(@NonNull String str) {
        return this.f11503c.f(str);
    }

    /* access modifiers changed from: package-private */
    public void o1(@NonNull FragmentContainerView fragmentContainerView) {
        View view;
        for (c0 next : this.f11503c.l()) {
            Fragment k10 = next.k();
            if (k10.mContainerId == fragmentContainerView.getId() && (view = k10.mView) != null && view.getParent() == null) {
                k10.mContainer = fragmentContainerView;
                next.b();
            }
        }
    }

    public void p(@NonNull o oVar) {
        if (this.f11513m == null) {
            this.f11513m = new ArrayList<>();
        }
        this.f11513m.add(oVar);
    }

    @NonNull
    @Deprecated
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    public f0 p1() {
        return u();
    }

    /* access modifiers changed from: package-private */
    public void q(@NonNull Fragment fragment) {
        this.P.b(fragment);
    }

    /* access modifiers changed from: package-private */
    public void q1(@NonNull c0 c0Var) {
        Fragment k10 = c0Var.k();
        if (!k10.mDeferStart) {
            return;
        }
        if (this.f11502b) {
            this.L = true;
            return;
        }
        k10.mDeferStart = false;
        c0Var.m();
    }

    /* access modifiers changed from: package-private */
    public int r() {
        return this.f11509i.getAndIncrement();
    }

    @Nullable
    public Fragment r0(@IdRes int i10) {
        return this.f11503c.g(i10);
    }

    public void r1() {
        h0(new q((String) null, -1, 0), false);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v29, resolved type: androidx.activity.q} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v30, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v31, resolved type: androidx.fragment.app.Fragment} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v37, resolved type: androidx.fragment.app.Fragment} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0091  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0129  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0136  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0143  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x0150  */
    @android.annotation.SuppressLint({"SyntheticAccessor"})
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void s(@androidx.annotation.NonNull androidx.fragment.app.k<?> r4, @androidx.annotation.NonNull androidx.fragment.app.h r5, @androidx.annotation.Nullable androidx.fragment.app.Fragment r6) {
        /*
            r3 = this;
            androidx.fragment.app.k<?> r0 = r3.f11522v
            if (r0 != 0) goto L_0x0167
            r3.f11522v = r4
            r3.f11523w = r5
            r3.f11524x = r6
            if (r6 == 0) goto L_0x0015
            androidx.fragment.app.FragmentManager$g r5 = new androidx.fragment.app.FragmentManager$g
            r5.<init>(r6)
        L_0x0011:
            r3.o(r5)
            goto L_0x001d
        L_0x0015:
            boolean r5 = r4 instanceof androidx.fragment.app.y
            if (r5 == 0) goto L_0x001d
            r5 = r4
            androidx.fragment.app.y r5 = (androidx.fragment.app.y) r5
            goto L_0x0011
        L_0x001d:
            androidx.fragment.app.Fragment r5 = r3.f11524x
            if (r5 == 0) goto L_0x0024
            r3.g2()
        L_0x0024:
            boolean r5 = r4 instanceof androidx.activity.q
            if (r5 == 0) goto L_0x0039
            r5 = r4
            androidx.activity.q r5 = (androidx.activity.q) r5
            androidx.activity.OnBackPressedDispatcher r0 = r5.P()
            r3.f11507g = r0
            if (r6 == 0) goto L_0x0034
            r5 = r6
        L_0x0034:
            androidx.activity.l r1 = r3.f11508h
            r0.c(r5, r1)
        L_0x0039:
            if (r6 == 0) goto L_0x0044
            androidx.fragment.app.FragmentManager r4 = r6.mFragmentManager
            androidx.fragment.app.x r4 = r4.C0(r6)
        L_0x0041:
            r3.P = r4
            goto L_0x005a
        L_0x0044:
            boolean r5 = r4 instanceof androidx.lifecycle.a1
            if (r5 == 0) goto L_0x0053
            androidx.lifecycle.a1 r4 = (androidx.lifecycle.a1) r4
            androidx.lifecycle.z0 r4 = r4.getViewModelStore()
            androidx.fragment.app.x r4 = androidx.fragment.app.x.h(r4)
            goto L_0x0041
        L_0x0053:
            androidx.fragment.app.x r4 = new androidx.fragment.app.x
            r5 = 0
            r4.<init>(r5)
            goto L_0x0041
        L_0x005a:
            androidx.fragment.app.x r4 = r3.P
            boolean r5 = r3.d1()
            r4.o(r5)
            androidx.fragment.app.e0 r4 = r3.f11503c
            androidx.fragment.app.x r5 = r3.P
            r4.B(r5)
            androidx.fragment.app.k<?> r4 = r3.f11522v
            boolean r5 = r4 instanceof androidx.savedstate.e
            if (r5 == 0) goto L_0x008b
            if (r6 != 0) goto L_0x008b
            androidx.savedstate.e r4 = (androidx.savedstate.e) r4
            androidx.savedstate.c r4 = r4.getSavedStateRegistry()
            androidx.fragment.app.t r5 = new androidx.fragment.app.t
            r5.<init>(r3)
            java.lang.String r0 = "android:support:fragments"
            r4.j(r0, r5)
            android.os.Bundle r4 = r4.b(r0)
            if (r4 == 0) goto L_0x008b
            r3.M1(r4)
        L_0x008b:
            androidx.fragment.app.k<?> r4 = r3.f11522v
            boolean r5 = r4 instanceof androidx.activity.result.i
            if (r5 == 0) goto L_0x0123
            androidx.activity.result.i r4 = (androidx.activity.result.i) r4
            androidx.activity.result.ActivityResultRegistry r4 = r4.n()
            if (r6 == 0) goto L_0x00ad
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r0 = r6.mWho
            r5.append(r0)
            java.lang.String r0 = ":"
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            goto L_0x00af
        L_0x00ad:
            java.lang.String r5 = ""
        L_0x00af:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "FragmentManager:"
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r1 = "StartActivityForResult"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            b.b$n r1 = new b.b$n
            r1.<init>()
            androidx.fragment.app.FragmentManager$h r2 = new androidx.fragment.app.FragmentManager$h
            r2.<init>()
            androidx.activity.result.g r0 = r4.j(r0, r1, r2)
            r3.D = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r1 = "StartIntentSenderForResult"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            androidx.fragment.app.FragmentManager$l r1 = new androidx.fragment.app.FragmentManager$l
            r1.<init>()
            androidx.fragment.app.FragmentManager$i r2 = new androidx.fragment.app.FragmentManager$i
            r2.<init>()
            androidx.activity.result.g r0 = r4.j(r0, r1, r2)
            r3.E = r0
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r5)
            java.lang.String r5 = "RequestPermissions"
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            b.b$l r0 = new b.b$l
            r0.<init>()
            androidx.fragment.app.FragmentManager$a r1 = new androidx.fragment.app.FragmentManager$a
            r1.<init>()
            androidx.activity.result.g r4 = r4.j(r5, r0, r1)
            r3.F = r4
        L_0x0123:
            androidx.fragment.app.k<?> r4 = r3.f11522v
            boolean r5 = r4 instanceof androidx.core.content.k0
            if (r5 == 0) goto L_0x0130
            androidx.core.content.k0 r4 = (androidx.core.content.k0) r4
            androidx.core.util.d<android.content.res.Configuration> r5 = r3.f11516p
            r4.c(r5)
        L_0x0130:
            androidx.fragment.app.k<?> r4 = r3.f11522v
            boolean r5 = r4 instanceof androidx.core.content.l0
            if (r5 == 0) goto L_0x013d
            androidx.core.content.l0 r4 = (androidx.core.content.l0) r4
            androidx.core.util.d<java.lang.Integer> r5 = r3.f11517q
            r4.w(r5)
        L_0x013d:
            androidx.fragment.app.k<?> r4 = r3.f11522v
            boolean r5 = r4 instanceof androidx.core.app.r3
            if (r5 == 0) goto L_0x014a
            androidx.core.app.r3 r4 = (androidx.core.app.r3) r4
            androidx.core.util.d<androidx.core.app.x> r5 = r3.f11518r
            r4.T(r5)
        L_0x014a:
            androidx.fragment.app.k<?> r4 = r3.f11522v
            boolean r5 = r4 instanceof androidx.core.app.t3
            if (r5 == 0) goto L_0x0157
            androidx.core.app.t3 r4 = (androidx.core.app.t3) r4
            androidx.core.util.d<androidx.core.app.i4> r5 = r3.f11519s
            r4.m(r5)
        L_0x0157:
            androidx.fragment.app.k<?> r4 = r3.f11522v
            boolean r5 = r4 instanceof androidx.core.view.l0
            if (r5 == 0) goto L_0x0166
            if (r6 != 0) goto L_0x0166
            androidx.core.view.l0 r4 = (androidx.core.view.l0) r4
            androidx.core.view.e1 r5 = r3.f11520t
            r4.c0(r5)
        L_0x0166:
            return
        L_0x0167:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "Already attached"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManager.s(androidx.fragment.app.k, androidx.fragment.app.h, androidx.fragment.app.Fragment):void");
    }

    @Nullable
    public Fragment s0(@Nullable String str) {
        return this.f11503c.h(str);
    }

    public void s1(int i10, int i11) {
        t1(i10, i11, false);
    }

    /* access modifiers changed from: package-private */
    public void t(@NonNull Fragment fragment) {
        if (W0(2)) {
            Log.v(Y, "attach: " + fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (!fragment.mAdded) {
                this.f11503c.a(fragment);
                if (W0(2)) {
                    Log.v(Y, "add from attach: " + fragment);
                }
                if (X0(fragment)) {
                    this.H = true;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public Fragment t0(@NonNull String str) {
        return this.f11503c.i(str);
    }

    /* access modifiers changed from: package-private */
    public void t1(int i10, int i11, boolean z10) {
        if (i10 >= 0) {
            h0(new q((String) null, i10, i11), z10);
            return;
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    @NonNull
    public String toString() {
        Object obj;
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("FragmentManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        Fragment fragment = this.f11524x;
        if (fragment != null) {
            sb2.append(fragment.getClass().getSimpleName());
            sb2.append("{");
            obj = this.f11524x;
        } else {
            k<?> kVar = this.f11522v;
            if (kVar != null) {
                sb2.append(kVar.getClass().getSimpleName());
                sb2.append("{");
                obj = this.f11522v;
            } else {
                sb2.append("null");
                sb2.append("}}");
                return sb2.toString();
            }
        }
        sb2.append(Integer.toHexString(System.identityHashCode(obj)));
        sb2.append("}");
        sb2.append("}}");
        return sb2.toString();
    }

    @NonNull
    public f0 u() {
        return new a(this);
    }

    public void u1(@Nullable String str, int i10) {
        h0(new q(str, -1, i10), false);
    }

    /* access modifiers changed from: package-private */
    public boolean v() {
        boolean z10 = false;
        for (Fragment next : this.f11503c.m()) {
            if (next != null) {
                z10 = X0(next);
                continue;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    public boolean v1() {
        return y1((String) null, -1, 0);
    }

    public boolean w1(int i10, int i11) {
        if (i10 >= 0) {
            return y1((String) null, i10, i11);
        }
        throw new IllegalArgumentException("Bad id: " + i10);
    }

    public boolean x1(@Nullable String str, int i10) {
        return y1(str, -1, i10);
    }

    public void y(@NonNull String str) {
        h0(new k(str), false);
    }

    /* access modifiers changed from: package-private */
    public int y0() {
        return this.f11503c.k();
    }

    /* access modifiers changed from: package-private */
    public boolean z(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @NonNull String str) {
        if (!K1(arrayList, arrayList2, str)) {
            return false;
        }
        return z1(arrayList, arrayList2, str, -1, 1);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<Fragment> z0() {
        return this.f11503c.m();
    }

    /* access modifiers changed from: package-private */
    public boolean z1(@NonNull ArrayList<a> arrayList, @NonNull ArrayList<Boolean> arrayList2, @Nullable String str, int i10, int i11) {
        int p02 = p0(str, i10, (i11 & 1) != 0);
        if (p02 < 0) {
            return false;
        }
        for (int size = this.f11504d.size() - 1; size >= p02; size--) {
            arrayList.add(this.f11504d.remove(size));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }
}
