package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51815a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f51816b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f51817c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51818d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51819e;

    private y(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f51815a = constraintLayout;
        this.f51816b = materialDivider;
        this.f51817c = constraintLayout2;
        this.f51818d = textView;
        this.f51819e = textView2;
    }

    @NonNull
    public static y a(@NonNull View view) {
        int i10 = c.C0342c.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i10 = c.C0342c.tv_port_desc;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.C0342c.tv_port_name;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    return new y(constraintLayout, materialDivider, constraintLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_tools_item_port_info, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51815a;
    }
}
