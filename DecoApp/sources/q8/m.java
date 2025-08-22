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

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51744a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f51745b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f51746c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f51747d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51748e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f51749f;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull MaterialDivider materialDivider, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f51744a = constraintLayout;
        this.f51745b = constraintLayout2;
        this.f51746c = textView;
        this.f51747d = materialDivider;
        this.f51748e = textView2;
        this.f51749f = textView3;
    }

    @NonNull
    public static m a(@NonNull View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i10 = c.C0342c.company_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0342c.item_divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
            if (materialDivider != null) {
                i10 = c.C0342c.location_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.C0342c.mac_result_tv;
                    TextView textView3 = (TextView) d.a(view, i10);
                    if (textView3 != null) {
                        return new m(constraintLayout, constraintLayout, textView, materialDivider, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_mac_lookup_history, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51744a;
    }
}
