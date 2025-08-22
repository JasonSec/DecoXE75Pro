package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51803a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51804b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f51805c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f51806d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f51807e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f51808f;

    private w(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull Button button) {
        this.f51803a = constraintLayout;
        this.f51804b = textView;
        this.f51805c = tPTwoLineItemView;
        this.f51806d = tPConstraintCardView;
        this.f51807e = tPTwoLineItemView2;
        this.f51808f = button;
    }

    @NonNull
    public static w a(@NonNull View view) {
        int i10 = c.C0342c.ip_result_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0342c.isp_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.C0342c.location_and_isp_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView != null) {
                    i10 = c.C0342c.location_item;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                    if (tPTwoLineItemView2 != null) {
                        i10 = c.C0342c.ok_btn;
                        Button button = (Button) d.a(view, i10);
                        if (button != null) {
                            return new w((ConstraintLayout) view, textView, tPTwoLineItemView, tPConstraintCardView, tPTwoLineItemView2, button);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_sheet_ip_lookup_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51803a;
    }
}
