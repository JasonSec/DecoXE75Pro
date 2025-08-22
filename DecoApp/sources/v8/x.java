package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f52545a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final l0 f52546b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final n0 f52547c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final p0 f52548d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final r0 f52549e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f52550f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final t0 f52551g;

    private x(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull l0 l0Var, @NonNull n0 n0Var, @NonNull p0 p0Var, @NonNull r0 r0Var, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull t0 t0Var) {
        this.f52545a = tPConstraintCardView;
        this.f52546b = l0Var;
        this.f52547c = n0Var;
        this.f52548d = p0Var;
        this.f52549e = r0Var;
        this.f52550f = tPConstraintCardView2;
        this.f52551g = t0Var;
    }

    @NonNull
    public static x a(@NonNull View view) {
        int i10 = c.e.light_layout;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            l0 a11 = l0.a(a10);
            i10 = c.e.lock_layout;
            View a12 = d.a(view, i10);
            if (a12 != null) {
                n0 a13 = n0.a(a12);
                i10 = c.e.occupancy_tag_layout;
                View a14 = d.a(view, i10);
                if (a14 != null) {
                    p0 a15 = p0.a(a14);
                    i10 = c.e.sensor_layout;
                    View a16 = d.a(view, i10);
                    if (a16 != null) {
                        r0 a17 = r0.a(a16);
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                        i10 = c.e.switch_layout;
                        View a18 = d.a(view, i10);
                        if (a18 != null) {
                            return new x(tPConstraintCardView, a11, a13, a15, a17, tPConstraintCardView, t0.a(a18));
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_item_smart_client, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f52545a;
    }
}
