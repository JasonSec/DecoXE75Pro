package com.google.android.material.internal;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.UiThread;
import com.google.android.material.internal.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@UiThread
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class a<T extends l<T>> {

    /* renamed from: a  reason: collision with root package name */
    private final Map<Integer, T> f24020a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final Set<Integer> f24021b = new HashSet();

    /* renamed from: c  reason: collision with root package name */
    private b f24022c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f24023d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public boolean f24024e;

    /* renamed from: com.google.android.material.internal.a$a  reason: collision with other inner class name */
    class C0262a implements l.a<T> {
        C0262a() {
        }

        /* renamed from: b */
        public void a(T t10, boolean z10) {
            if (!z10) {
                a aVar = a.this;
                if (!aVar.t(t10, aVar.f24024e)) {
                    return;
                }
            } else if (!a.this.g(t10)) {
                return;
            }
            a.this.n();
        }
    }

    public interface b {
        void a(@NonNull Set<Integer> set);
    }

    /* access modifiers changed from: private */
    public boolean g(@NonNull l<T> lVar) {
        int id2 = lVar.getId();
        if (this.f24021b.contains(Integer.valueOf(id2))) {
            return false;
        }
        l lVar2 = (l) this.f24020a.get(Integer.valueOf(k()));
        if (lVar2 != null) {
            t(lVar2, false);
        }
        boolean add = this.f24021b.add(Integer.valueOf(id2));
        if (!lVar.isChecked()) {
            lVar.setChecked(true);
        }
        return add;
    }

    /* access modifiers changed from: private */
    public void n() {
        b bVar = this.f24022c;
        if (bVar != null) {
            bVar.a(i());
        }
    }

    /* access modifiers changed from: private */
    public boolean t(@NonNull l<T> lVar, boolean z10) {
        int id2 = lVar.getId();
        if (!this.f24021b.contains(Integer.valueOf(id2))) {
            return false;
        }
        if (!z10 || this.f24021b.size() != 1 || !this.f24021b.contains(Integer.valueOf(id2))) {
            boolean remove = this.f24021b.remove(Integer.valueOf(id2));
            if (lVar.isChecked()) {
                lVar.setChecked(false);
            }
            return remove;
        }
        lVar.setChecked(true);
        return false;
    }

    public void e(T t10) {
        this.f24020a.put(Integer.valueOf(t10.getId()), t10);
        if (t10.isChecked()) {
            g(t10);
        }
        t10.setInternalOnCheckedChangeListener(new C0262a());
    }

    public void f(@IdRes int i10) {
        l lVar = (l) this.f24020a.get(Integer.valueOf(i10));
        if (lVar != null && g(lVar)) {
            n();
        }
    }

    public void h() {
        boolean z10 = !this.f24021b.isEmpty();
        for (T t10 : this.f24020a.values()) {
            t(t10, false);
        }
        if (z10) {
            n();
        }
    }

    @NonNull
    public Set<Integer> i() {
        return new HashSet(this.f24021b);
    }

    @NonNull
    public List<Integer> j(@NonNull ViewGroup viewGroup) {
        Set<Integer> i10 = i();
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof l) && i10.contains(Integer.valueOf(childAt.getId()))) {
                arrayList.add(Integer.valueOf(childAt.getId()));
            }
        }
        return arrayList;
    }

    @IdRes
    public int k() {
        if (!this.f24023d || this.f24021b.isEmpty()) {
            return -1;
        }
        return this.f24021b.iterator().next().intValue();
    }

    public boolean l() {
        return this.f24024e;
    }

    public boolean m() {
        return this.f24023d;
    }

    public void o(T t10) {
        t10.setInternalOnCheckedChangeListener((l.a) null);
        this.f24020a.remove(Integer.valueOf(t10.getId()));
        this.f24021b.remove(Integer.valueOf(t10.getId()));
    }

    public void p(@Nullable b bVar) {
        this.f24022c = bVar;
    }

    public void q(boolean z10) {
        this.f24024e = z10;
    }

    public void r(boolean z10) {
        if (this.f24023d != z10) {
            this.f24023d = z10;
            h();
        }
    }

    public void s(@IdRes int i10) {
        l lVar = (l) this.f24020a.get(Integer.valueOf(i10));
        if (lVar != null && t(lVar, this.f24024e)) {
            n();
        }
    }
}
