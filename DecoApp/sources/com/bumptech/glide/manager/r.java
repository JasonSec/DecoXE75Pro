package com.bumptech.glide.manager;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.f0;
import com.bumptech.glide.c;
import com.bumptech.glide.d;
import com.bumptech.glide.f;
import com.bumptech.glide.l;
import com.bumptech.glide.load.resource.bitmap.a0;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.n;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class r implements Handler.Callback {
    @VisibleForTesting

    /* renamed from: k  reason: collision with root package name */
    static final String f19564k = "com.bumptech.glide.manager";

    /* renamed from: l  reason: collision with root package name */
    private static final String f19565l = "RMRetriever";

    /* renamed from: m  reason: collision with root package name */
    private static final int f19566m = 1;

    /* renamed from: n  reason: collision with root package name */
    private static final int f19567n = 1;

    /* renamed from: o  reason: collision with root package name */
    private static final int f19568o = 2;

    /* renamed from: p  reason: collision with root package name */
    private static final String f19569p = "key";

    /* renamed from: q  reason: collision with root package name */
    private static final b f19570q = new a();

    /* renamed from: a  reason: collision with root package name */
    private volatile l f19571a;
    @VisibleForTesting

    /* renamed from: b  reason: collision with root package name */
    final Map<FragmentManager, p> f19572b = new HashMap();
    @VisibleForTesting

    /* renamed from: c  reason: collision with root package name */
    final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> f19573c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private final Handler f19574d;

    /* renamed from: e  reason: collision with root package name */
    private final b f19575e;

    /* renamed from: f  reason: collision with root package name */
    private final androidx.collection.a<View, Fragment> f19576f = new androidx.collection.a<>();

    /* renamed from: g  reason: collision with root package name */
    private final androidx.collection.a<View, android.app.Fragment> f19577g = new androidx.collection.a<>();

    /* renamed from: h  reason: collision with root package name */
    private final Bundle f19578h = new Bundle();

    /* renamed from: i  reason: collision with root package name */
    private final k f19579i;

    /* renamed from: j  reason: collision with root package name */
    private final n f19580j;

    class a implements b {
        a() {
        }

        @NonNull
        public l a(@NonNull c cVar, @NonNull l lVar, @NonNull s sVar, @NonNull Context context) {
            return new l(cVar, lVar, sVar, context);
        }
    }

    public interface b {
        @NonNull
        l a(@NonNull c cVar, @NonNull l lVar, @NonNull s sVar, @NonNull Context context);
    }

    public r(@Nullable b bVar, f fVar) {
        bVar = bVar == null ? f19570q : bVar;
        this.f19575e = bVar;
        this.f19574d = new Handler(Looper.getMainLooper(), this);
        this.f19580j = new n(bVar);
        this.f19579i = b(fVar);
    }

    @TargetApi(17)
    private static void a(@NonNull Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static k b(f fVar) {
        return (!a0.f19314i || !a0.f19313h) ? new g() : fVar.b(d.g.class) ? new i() : new j();
    }

    @Nullable
    private static Activity c(@NonNull Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return c(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @TargetApi(26)
    @Deprecated
    private void d(@NonNull FragmentManager fragmentManager, @NonNull androidx.collection.a<View, android.app.Fragment> aVar) {
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment : fragmentManager.getFragments()) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    d(fragment.getChildFragmentManager(), aVar);
                }
            }
            return;
        }
        e(fragmentManager, aVar);
    }

    @Deprecated
    private void e(@NonNull FragmentManager fragmentManager, @NonNull androidx.collection.a<View, android.app.Fragment> aVar) {
        android.app.Fragment fragment;
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            this.f19578h.putInt(f19569p, i10);
            try {
                fragment = fragmentManager.getFragment(this.f19578h, f19569p);
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment != null) {
                if (fragment.getView() != null) {
                    aVar.put(fragment.getView(), fragment);
                    d(fragment.getChildFragmentManager(), aVar);
                }
                i10 = i11;
            } else {
                return;
            }
        }
    }

    private static void f(@Nullable Collection<Fragment> collection, @NonNull Map<View, Fragment> map) {
        if (collection != null) {
            for (Fragment next : collection) {
                if (!(next == null || next.getView() == null)) {
                    map.put(next.getView(), next);
                    f(next.getChildFragmentManager().I0(), map);
                }
            }
        }
    }

    @Deprecated
    @Nullable
    private android.app.Fragment g(@NonNull View view, @NonNull Activity activity) {
        this.f19577g.clear();
        d(activity.getFragmentManager(), this.f19577g);
        View findViewById = activity.findViewById(16908290);
        android.app.Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f19577g.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f19577g.clear();
        return fragment;
    }

    @Nullable
    private Fragment h(@NonNull View view, @NonNull FragmentActivity fragmentActivity) {
        this.f19576f.clear();
        f(fragmentActivity.B0().I0(), this.f19576f);
        View findViewById = fragmentActivity.findViewById(16908290);
        Fragment fragment = null;
        while (!view.equals(findViewById) && (fragment = this.f19576f.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f19576f.clear();
        return fragment;
    }

    @NonNull
    @Deprecated
    private l i(@NonNull Context context, @NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment, boolean z10) {
        p r10 = r(fragmentManager, fragment);
        l e10 = r10.e();
        if (e10 == null) {
            e10 = this.f19575e.a(c.e(context), r10.c(), r10.f(), context);
            if (z10) {
                e10.onStart();
            }
            r10.k(e10);
        }
        return e10;
    }

    @NonNull
    private l p(@NonNull Context context) {
        if (this.f19571a == null) {
            synchronized (this) {
                if (this.f19571a == null) {
                    this.f19571a = this.f19575e.a(c.e(context.getApplicationContext()), new b(), new h(), context.getApplicationContext());
                }
            }
        }
        return this.f19571a;
    }

    @NonNull
    private p r(@NonNull FragmentManager fragmentManager, @Nullable android.app.Fragment fragment) {
        p pVar = this.f19572b.get(fragmentManager);
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = (p) fragmentManager.findFragmentByTag(f19564k);
        if (pVar2 == null) {
            pVar2 = new p();
            pVar2.j(fragment);
            this.f19572b.put(fragmentManager, pVar2);
            fragmentManager.beginTransaction().add(pVar2, f19564k).commitAllowingStateLoss();
            this.f19574d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return pVar2;
    }

    @NonNull
    private SupportRequestManagerFragment t(@NonNull androidx.fragment.app.FragmentManager fragmentManager, @Nullable Fragment fragment) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f19573c.get(fragmentManager);
        if (supportRequestManagerFragment != null) {
            return supportRequestManagerFragment;
        }
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) fragmentManager.s0(f19564k);
        if (supportRequestManagerFragment2 == null) {
            supportRequestManagerFragment2 = new SupportRequestManagerFragment();
            supportRequestManagerFragment2.y0(fragment);
            this.f19573c.put(fragmentManager, supportRequestManagerFragment2);
            fragmentManager.u().k(supportRequestManagerFragment2, f19564k).r();
            this.f19574d.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return supportRequestManagerFragment2;
    }

    private static boolean u(Context context) {
        Activity c10 = c(context);
        return c10 == null || !c10.isFinishing();
    }

    private boolean v(FragmentManager fragmentManager, boolean z10) {
        p pVar = this.f19572b.get(fragmentManager);
        p pVar2 = (p) fragmentManager.findFragmentByTag(f19564k);
        if (pVar2 == pVar) {
            return true;
        }
        if (pVar2 != null && pVar2.e() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + pVar2 + " New: " + pVar);
        } else if (z10 || fragmentManager.isDestroyed()) {
            if (Log.isLoggable(f19565l, 5)) {
                Log.w(f19565l, fragmentManager.isDestroyed() ? "Parent was destroyed before our Fragment could be added" : "Tried adding Fragment twice and failed twice, giving up!");
            }
            pVar.c().a();
            return true;
        } else {
            FragmentTransaction add = fragmentManager.beginTransaction().add(pVar, f19564k);
            if (pVar2 != null) {
                add.remove(pVar2);
            }
            add.commitAllowingStateLoss();
            this.f19574d.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
            if (Log.isLoggable(f19565l, 3)) {
                Log.d(f19565l, "We failed to add our Fragment the first time around, trying again...");
            }
            return false;
        }
    }

    private boolean w(androidx.fragment.app.FragmentManager fragmentManager, boolean z10) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f19573c.get(fragmentManager);
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) fragmentManager.s0(f19564k);
        if (supportRequestManagerFragment2 == supportRequestManagerFragment) {
            return true;
        }
        if (supportRequestManagerFragment2 != null && supportRequestManagerFragment2.s0() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + supportRequestManagerFragment2 + " New: " + supportRequestManagerFragment);
        } else if (z10 || fragmentManager.V0()) {
            if (fragmentManager.V0()) {
                if (Log.isLoggable(f19565l, 5)) {
                    Log.w(f19565l, "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                }
            } else if (Log.isLoggable(f19565l, 6)) {
                Log.e(f19565l, "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
            }
            supportRequestManagerFragment.q0().a();
            return true;
        } else {
            f0 k10 = fragmentManager.u().k(supportRequestManagerFragment, f19564k);
            if (supportRequestManagerFragment2 != null) {
                k10.B(supportRequestManagerFragment2);
            }
            k10.t();
            this.f19574d.obtainMessage(2, 1, 0, fragmentManager).sendToTarget();
            if (Log.isLoggable(f19565l, 3)) {
                Log.d(f19565l, "We failed to add our Fragment the first time around, trying again...");
            }
            return false;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: android.app.FragmentManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v8, resolved type: androidx.fragment.app.FragmentManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v10, resolved type: android.app.FragmentManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v11, resolved type: android.app.FragmentManager} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v12, resolved type: android.app.FragmentManager} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean handleMessage(android.os.Message r8) {
        /*
            r7 = this;
            int r0 = r8.arg1
            r1 = 1
            r2 = 0
            if (r0 != r1) goto L_0x0008
            r0 = r1
            goto L_0x0009
        L_0x0008:
            r0 = r2
        L_0x0009:
            int r3 = r8.what
            r4 = 0
            if (r3 == r1) goto L_0x0021
            r5 = 2
            if (r3 == r5) goto L_0x0014
            r1 = r2
            r8 = r4
            goto L_0x0037
        L_0x0014:
            java.lang.Object r8 = r8.obj
            androidx.fragment.app.FragmentManager r8 = (androidx.fragment.app.FragmentManager) r8
            boolean r0 = r7.w(r8, r0)
            if (r0 == 0) goto L_0x0033
            java.util.Map<androidx.fragment.app.FragmentManager, com.bumptech.glide.manager.SupportRequestManagerFragment> r0 = r7.f19573c
            goto L_0x002d
        L_0x0021:
            java.lang.Object r8 = r8.obj
            android.app.FragmentManager r8 = (android.app.FragmentManager) r8
            boolean r0 = r7.v(r8, r0)
            if (r0 == 0) goto L_0x0033
            java.util.Map<android.app.FragmentManager, com.bumptech.glide.manager.p> r0 = r7.f19572b
        L_0x002d:
            java.lang.Object r4 = r0.remove(r8)
            r2 = r1
            goto L_0x0037
        L_0x0033:
            r8 = r4
            r6 = r2
            r2 = r1
            r1 = r6
        L_0x0037:
            r0 = 5
            java.lang.String r3 = "RMRetriever"
            boolean r0 = android.util.Log.isLoggable(r3, r0)
            if (r0 == 0) goto L_0x0058
            if (r1 == 0) goto L_0x0058
            if (r4 != 0) goto L_0x0058
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Failed to remove expected request manager fragment, manager: "
            r0.append(r1)
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            android.util.Log.w(r3, r8)
        L_0x0058:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.manager.r.handleMessage(android.os.Message):boolean");
    }

    @NonNull
    @Deprecated
    public l j(@NonNull Activity activity) {
        if (n.t()) {
            return l(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return o((FragmentActivity) activity);
        }
        a(activity);
        this.f19579i.a(activity);
        return i(activity, activity.getFragmentManager(), (android.app.Fragment) null, u(activity));
    }

    @TargetApi(17)
    @NonNull
    @Deprecated
    public l k(@NonNull android.app.Fragment fragment) {
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        } else if (n.t()) {
            return l(fragment.getActivity().getApplicationContext());
        } else {
            if (fragment.getActivity() != null) {
                this.f19579i.a(fragment.getActivity());
            }
            return i(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
        }
    }

    @NonNull
    public l l(@NonNull Context context) {
        if (context != null) {
            if (n.u() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    return o((FragmentActivity) context);
                }
                if (context instanceof Activity) {
                    return j((Activity) context);
                }
                if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return l(contextWrapper.getBaseContext());
                    }
                }
            }
            return p(context);
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    @NonNull
    public l m(@NonNull View view) {
        if (!n.t()) {
            m.d(view);
            m.e(view.getContext(), "Unable to obtain a request manager for a view without a Context");
            Activity c10 = c(view.getContext());
            if (c10 != null) {
                if (c10 instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) c10;
                    Fragment h10 = h(view, fragmentActivity);
                    return h10 != null ? n(h10) : o(fragmentActivity);
                }
                android.app.Fragment g10 = g(view, c10);
                return g10 == null ? j(c10) : k(g10);
            }
        }
        return l(view.getContext().getApplicationContext());
    }

    @NonNull
    public l n(@NonNull Fragment fragment) {
        m.e(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (n.t()) {
            return l(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.f19579i.a(fragment.getActivity());
        }
        androidx.fragment.app.FragmentManager childFragmentManager = fragment.getChildFragmentManager();
        Context context = fragment.getContext();
        return this.f19580j.b(context, c.e(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    @NonNull
    public l o(@NonNull FragmentActivity fragmentActivity) {
        if (n.t()) {
            return l(fragmentActivity.getApplicationContext());
        }
        a(fragmentActivity);
        this.f19579i.a(fragmentActivity);
        boolean u10 = u(fragmentActivity);
        return this.f19580j.b(fragmentActivity, c.e(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.B0(), u10);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    @Deprecated
    public p q(Activity activity) {
        return r(activity.getFragmentManager(), (android.app.Fragment) null);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public SupportRequestManagerFragment s(androidx.fragment.app.FragmentManager fragmentManager) {
        return t(fragmentManager, (Fragment) null);
    }
}
