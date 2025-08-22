package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.topbar.TPTopBar;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class l0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66535a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f66536b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f66537c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f66538d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialDivider f66539e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTopBar f66540f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f66541g;

    private l0(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull RecyclerView recyclerView, @NonNull ConstraintLayout constraintLayout2, @NonNull MaterialDivider materialDivider2, @NonNull TPTopBar tPTopBar, @NonNull TextView textView) {
        this.f66535a = constraintLayout;
        this.f66536b = materialDivider;
        this.f66537c = recyclerView;
        this.f66538d = constraintLayout2;
        this.f66539e = materialDivider2;
        this.f66540f = tPTopBar;
        this.f66541g = textView;
    }

    @NonNull
    public static l0 a(@NonNull View view) {
        int i10 = c.i.header_divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.i.recyclerview_detail;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = c.i.second_divider;
                MaterialDivider materialDivider2 = (MaterialDivider) d.a(view, i10);
                if (materialDivider2 != null) {
                    i10 = c.i.tp_top_bar;
                    TPTopBar tPTopBar = (TPTopBar) d.a(view, i10);
                    if (tPTopBar != null) {
                        i10 = c.i.tv_summary;
                        TextView textView = (TextView) d.a(view, i10);
                        if (textView != null) {
                            return new l0(constraintLayout, materialDivider, recyclerView, constraintLayout, materialDivider2, tPTopBar, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static l0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static l0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_port_check_history_detail, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66535a;
    }
}
