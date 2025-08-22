package androidx.transition;

import android.content.Context;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.transition.d0;

public class f0 {

    /* renamed from: a  reason: collision with root package name */
    private Context f14521a;

    /* renamed from: b  reason: collision with root package name */
    private int f14522b;

    /* renamed from: c  reason: collision with root package name */
    private ViewGroup f14523c;

    /* renamed from: d  reason: collision with root package name */
    private View f14524d;

    /* renamed from: e  reason: collision with root package name */
    private Runnable f14525e;

    /* renamed from: f  reason: collision with root package name */
    private Runnable f14526f;

    public f0(@NonNull ViewGroup viewGroup) {
        this.f14522b = -1;
        this.f14523c = viewGroup;
    }

    private f0(ViewGroup viewGroup, int i10, Context context) {
        this.f14521a = context;
        this.f14523c = viewGroup;
        this.f14522b = i10;
    }

    public f0(@NonNull ViewGroup viewGroup, @NonNull View view) {
        this.f14522b = -1;
        this.f14523c = viewGroup;
        this.f14524d = view;
    }

    @Nullable
    public static f0 c(@NonNull ViewGroup viewGroup) {
        return (f0) viewGroup.getTag(d0.g.transition_current_scene);
    }

    @NonNull
    public static f0 d(@NonNull ViewGroup viewGroup, @LayoutRes int i10, @NonNull Context context) {
        int i11 = d0.g.transition_scene_layoutid_cache;
        SparseArray sparseArray = (SparseArray) viewGroup.getTag(i11);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            viewGroup.setTag(i11, sparseArray);
        }
        f0 f0Var = (f0) sparseArray.get(i10);
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0(viewGroup, i10, context);
        sparseArray.put(i10, f0Var2);
        return f0Var2;
    }

    static void g(@NonNull ViewGroup viewGroup, @Nullable f0 f0Var) {
        viewGroup.setTag(d0.g.transition_current_scene, f0Var);
    }

    public void a() {
        if (this.f14522b > 0 || this.f14524d != null) {
            e().removeAllViews();
            if (this.f14522b > 0) {
                LayoutInflater.from(this.f14521a).inflate(this.f14522b, this.f14523c);
            } else {
                this.f14523c.addView(this.f14524d);
            }
        }
        Runnable runnable = this.f14525e;
        if (runnable != null) {
            runnable.run();
        }
        g(this.f14523c, this);
    }

    public void b() {
        Runnable runnable;
        if (c(this.f14523c) == this && (runnable = this.f14526f) != null) {
            runnable.run();
        }
    }

    @NonNull
    public ViewGroup e() {
        return this.f14523c;
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return this.f14522b > 0;
    }

    public void h(@Nullable Runnable runnable) {
        this.f14525e = runnable;
    }

    public void i(@Nullable Runnable runnable) {
        this.f14526f = runnable;
    }
}
