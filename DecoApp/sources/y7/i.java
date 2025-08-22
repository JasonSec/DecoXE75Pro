package y7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.nat.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class i implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f35380a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f35381b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f35382c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f35383d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f35384e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f35385f;

    private i(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f35380a = linearLayout;
        this.f35381b = tPConstraintCardView;
        this.f35382c = tPTwoLineItemView;
        this.f35383d = textView;
        this.f35384e = textView2;
        this.f35385f = tPTwoLineItemView2;
    }

    @NonNull
    public static i a(@NonNull View view) {
        int i10 = c.b.port_map_table_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.b.port_map_table_entry;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.b.tv_nat_tips1;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.b.tv_nat_tips2;
                    TextView textView2 = (TextView) d.a(view, i10);
                    if (textView2 != null) {
                        i10 = c.b.upnp_switch;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                        if (tPTwoLineItemView2 != null) {
                            return new i((LinearLayout) view, tPConstraintCardView, tPTwoLineItemView, textView, textView2, tPTwoLineItemView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static i d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.C0303c.mp_wl_activity_upnp, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f35380a;
    }
}
