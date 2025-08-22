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

public final class x implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f51809a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f51810b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f51811c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f51812d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f51813e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Button f51814f;

    private x(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull Button button) {
        this.f51809a = constraintLayout;
        this.f51810b = tPTwoLineItemView;
        this.f51811c = tPConstraintCardView;
        this.f51812d = tPTwoLineItemView2;
        this.f51813e = textView;
        this.f51814f = button;
    }

    @NonNull
    public static x a(@NonNull View view) {
        int i10 = c.C0342c.company_item;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, i10);
        if (tPTwoLineItemView != null) {
            i10 = c.C0342c.location_and_company_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.C0342c.location_item;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, i10);
                if (tPTwoLineItemView2 != null) {
                    i10 = c.C0342c.mac_result_tv;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.C0342c.ok_btn;
                        Button button = (Button) d.a(view, i10);
                        if (button != null) {
                            return new x((ConstraintLayout) view, tPTwoLineItemView, tPConstraintCardView, tPTwoLineItemView2, textView, button);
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
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_sheet_mac_lookup_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f51809a;
    }
}
