package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.report.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class k implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48728a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f48729b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f48730c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48731d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48732e;

    private k(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f48728a = constraintLayout;
        this.f48729b = materialDivider;
        this.f48730c = constraintLayout2;
        this.f48731d = textView;
        this.f48732e = textView2;
    }

    @NonNull
    public static k a(@NonNull View view) {
        int i10 = c.e.divider_vertical;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = c.e.tv_type_count;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.e.tv_type_name;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new k(constraintLayout, materialDivider, constraintLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static k c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.item_homecare_avira_reprot_smart, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48728a;
    }
}
