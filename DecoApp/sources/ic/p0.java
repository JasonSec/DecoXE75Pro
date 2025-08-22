package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class p0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66652a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final View f66653b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f66654c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f66655d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTopBar f66656e;

    private p0(@NonNull ConstraintLayout constraintLayout, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull TPTopBar tPTopBar) {
        this.f66652a = constraintLayout;
        this.f66653b = view;
        this.f66654c = recyclerView;
        this.f66655d = constraintLayout2;
        this.f66656e = tPTopBar;
    }

    @NonNull
    public static p0 a(@NonNull View view) {
        int i10 = c.i.header_divider;
        View a10 = d.a(view, i10);
        if (a10 != null) {
            i10 = c.i.recyclerview;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = c.i.tp_top_bar;
                TPTopBar tPTopBar = (TPTopBar) d.a(view, i10);
                if (tPTopBar != null) {
                    return new p0(constraintLayout, a10, recyclerView, constraintLayout, tPTopBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_speed_test_select_server, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66652a;
    }
}
