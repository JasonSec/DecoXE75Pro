package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class c8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80959a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ek f80960b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final g f80961c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f80962d;

    private c8(@NonNull ConstraintLayout constraintLayout, @NonNull ek ekVar, @NonNull g gVar, @NonNull RecyclerView recyclerView) {
        this.f80959a = constraintLayout;
        this.f80960b = ekVar;
        this.f80961c = gVar;
        this.f80962d = recyclerView;
    }

    @NonNull
    public static c8 a(@NonNull View view) {
        int i10 = R.id.manager_tip_layout;
        View a10 = d.a(view, R.id.manager_tip_layout);
        if (a10 != null) {
            ek a11 = ek.a(a10);
            View a12 = d.a(view, R.id.toolbar);
            if (a12 != null) {
                g a13 = g.a(a12);
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.working_mode_list);
                if (recyclerView != null) {
                    return new c8((ConstraintLayout) view, a11, a13, recyclerView);
                }
                i10 = R.id.working_mode_list;
            } else {
                i10 = R.id.toolbar;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_working_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80959a;
    }
}
