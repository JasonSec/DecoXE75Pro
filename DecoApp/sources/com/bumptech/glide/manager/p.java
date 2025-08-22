package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.c;
import com.bumptech.glide.l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Deprecated
public class p extends Fragment {

    /* renamed from: g  reason: collision with root package name */
    private static final String f19556g = "RMFragment";

    /* renamed from: a  reason: collision with root package name */
    private final a f19557a;

    /* renamed from: b  reason: collision with root package name */
    private final s f19558b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<p> f19559c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private l f19560d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private p f19561e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Fragment f19562f;

    private class a implements s {
        a() {
        }

        @NonNull
        public Set<l> a() {
            Set<p> b10 = p.this.b();
            HashSet hashSet = new HashSet(b10.size());
            for (p next : b10) {
                if (next.e() != null) {
                    hashSet.add(next.e());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + p.this + "}";
        }
    }

    public p() {
        this(new a());
    }

    @VisibleForTesting
    @SuppressLint({"ValidFragment"})
    p(@NonNull a aVar) {
        this.f19558b = new a();
        this.f19559c = new HashSet();
        this.f19557a = aVar;
    }

    private void a(p pVar) {
        this.f19559c.add(pVar);
    }

    @TargetApi(17)
    @Nullable
    private Fragment d() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f19562f;
    }

    @TargetApi(17)
    private boolean g(@NonNull Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void h(@NonNull Activity activity) {
        l();
        p q10 = c.e(activity).o().q(activity);
        this.f19561e = q10;
        if (!equals(q10)) {
            this.f19561e.a(this);
        }
    }

    private void i(p pVar) {
        this.f19559c.remove(pVar);
    }

    private void l() {
        p pVar = this.f19561e;
        if (pVar != null) {
            pVar.i(this);
            this.f19561e = null;
        }
    }

    /* access modifiers changed from: package-private */
    @TargetApi(17)
    @NonNull
    public Set<p> b() {
        if (equals(this.f19561e)) {
            return Collections.unmodifiableSet(this.f19559c);
        }
        if (this.f19561e == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (p next : this.f19561e.b()) {
            if (g(next.getParentFragment())) {
                hashSet.add(next);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a c() {
        return this.f19557a;
    }

    @Nullable
    public l e() {
        return this.f19560d;
    }

    @NonNull
    public s f() {
        return this.f19558b;
    }

    /* access modifiers changed from: package-private */
    public void j(@Nullable Fragment fragment) {
        this.f19562f = fragment;
        if (fragment != null && fragment.getActivity() != null) {
            h(fragment.getActivity());
        }
    }

    public void k(@Nullable l lVar) {
        this.f19560d = lVar;
    }

    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            h(activity);
        } catch (IllegalStateException e10) {
            if (Log.isLoggable(f19556g, 5)) {
                Log.w(f19556g, "Unable to register fragment with root", e10);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.f19557a.a();
        l();
    }

    public void onDetach() {
        super.onDetach();
        l();
    }

    public void onStart() {
        super.onStart();
        this.f19557a.d();
    }

    public void onStop() {
        super.onStop();
        this.f19557a.e();
    }

    public String toString() {
        return super.toString() + "{parent=" + d() + "}";
    }
}
