package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class m0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66558a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f66559b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPBlankView f66560c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f66561d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ConstraintLayout f66562e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTopBar f66563f;

    private m0(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTopBar tPTopBar) {
        this.f66558a = constraintLayout;
        this.f66559b = materialDivider;
        this.f66560c = tPBlankView;
        this.f66561d = recyclerView;
        this.f66562e = constraintLayout2;
        this.f66563f = tPTopBar;
    }

    @NonNull
    public static m0 a(@NonNull View view) {
        int i10 = c.i.header_divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.i.no_history_bv;
            TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
            if (tPBlankView != null) {
                i10 = c.i.recyclerview_history;
                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                if (recyclerView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i10 = c.i.tp_top_bar;
                    TPTopBar tPTopBar = (TPTopBar) d.a(view, i10);
                    if (tPTopBar != null) {
                        return new m0(constraintLayout, materialDivider, tPBlankView, recyclerView, constraintLayout, tPTopBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_port_checker_history_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66558a;
    }
}
