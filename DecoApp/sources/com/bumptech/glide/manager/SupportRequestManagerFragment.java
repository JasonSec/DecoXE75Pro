package com.bumptech.glide.manager;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.c;
import com.bumptech.glide.l;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class SupportRequestManagerFragment extends Fragment {

    /* renamed from: g  reason: collision with root package name */
    private static final String f19535g = "SupportRMFragment";

    /* renamed from: a  reason: collision with root package name */
    private final a f19536a;

    /* renamed from: b  reason: collision with root package name */
    private final s f19537b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<SupportRequestManagerFragment> f19538c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private SupportRequestManagerFragment f19539d;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private l f19540e;
    @Nullable

    /* renamed from: f  reason: collision with root package name */
    private Fragment f19541f;

    private class a implements s {
        a() {
        }

        @NonNull
        public Set<l> a() {
            Set<SupportRequestManagerFragment> p02 = SupportRequestManagerFragment.this.p0();
            HashSet hashSet = new HashSet(p02.size());
            for (SupportRequestManagerFragment next : p02) {
                if (next.s0() != null) {
                    hashSet.add(next.s0());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + "}";
        }
    }

    public SupportRequestManagerFragment() {
        this(new a());
    }

    @VisibleForTesting
    @SuppressLint({"ValidFragment"})
    public SupportRequestManagerFragment(@NonNull a aVar) {
        this.f19537b = new a();
        this.f19538c = new HashSet();
        this.f19536a = aVar;
    }

    private void A0() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f19539d;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.x0(this);
            this.f19539d = null;
        }
    }

    private void o0(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f19538c.add(supportRequestManagerFragment);
    }

    @Nullable
    private Fragment r0() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f19541f;
    }

    @Nullable
    private static FragmentManager u0(@NonNull Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    private boolean v0(@NonNull Fragment fragment) {
        Fragment r02 = r0();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(r02)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void w0(@NonNull Context context, @NonNull FragmentManager fragmentManager) {
        A0();
        SupportRequestManagerFragment s10 = c.e(context).o().s(fragmentManager);
        this.f19539d = s10;
        if (!equals(s10)) {
            this.f19539d.o0(this);
        }
    }

    private void x0(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.f19538c.remove(supportRequestManagerFragment);
    }

    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager u02 = u0(this);
        if (u02 != null) {
            try {
                w0(getContext(), u02);
            } catch (IllegalStateException e10) {
                if (Log.isLoggable(f19535g, 5)) {
                    Log.w(f19535g, "Unable to register fragment with root", e10);
                }
            }
        } else if (Log.isLoggable(f19535g, 5)) {
            Log.w(f19535g, "Unable to register fragment with root, ancestor detached");
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.f19536a.a();
        A0();
    }

    public void onDetach() {
        super.onDetach();
        this.f19541f = null;
        A0();
    }

    public void onStart() {
        super.onStart();
        this.f19536a.d();
    }

    public void onStop() {
        super.onStop();
        this.f19536a.e();
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Set<SupportRequestManagerFragment> p0() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.f19539d;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.f19538c);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment next : this.f19539d.p0()) {
            if (v0(next.r0())) {
                hashSet.add(next);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public a q0() {
        return this.f19536a;
    }

    @Nullable
    public l s0() {
        return this.f19540e;
    }

    @NonNull
    public s t0() {
        return this.f19537b;
    }

    public String toString() {
        return super.toString() + "{parent=" + r0() + "}";
    }

    /* access modifiers changed from: package-private */
    public void y0(@Nullable Fragment fragment) {
        FragmentManager u02;
        this.f19541f = fragment;
        if (fragment != null && fragment.getContext() != null && (u02 = u0(fragment)) != null) {
            w0(fragment.getContext(), u02);
        }
    }

    public void z0(@Nullable l lVar) {
        this.f19540e = lVar;
    }
}
