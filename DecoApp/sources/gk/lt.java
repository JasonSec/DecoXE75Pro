package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class lt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83597a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83598b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextField f83599c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f83600d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f83601e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f83602f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f83603g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f83604h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f83605i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextField f83606j;

    private lt(@NonNull NestedScrollView nestedScrollView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTextField tPTextField4, @NonNull TPTextField tPTextField5, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField6) {
        this.f83597a = nestedScrollView;
        this.f83598b = tPConstraintCardView;
        this.f83599c = tPTextField;
        this.f83600d = tPTextField2;
        this.f83601e = tPTextField3;
        this.f83602f = tPTextField4;
        this.f83603g = tPTextField5;
        this.f83604h = tPTwoLineItemView;
        this.f83605i = tPConstraintCardView2;
        this.f83606j = tPTextField6;
    }

    @NonNull
    public static lt a(@NonNull View view) {
        int i10 = R.id.contact_number_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.contact_number_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.dial_number_et;
            TPTextField tPTextField = (TPTextField) d.a(view, R.id.dial_number_et);
            if (tPTextField != null) {
                i10 = R.id.first_name_et;
                TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.first_name_et);
                if (tPTextField2 != null) {
                    i10 = R.id.last_name_et;
                    TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.last_name_et);
                    if (tPTextField3 != null) {
                        i10 = R.id.mobile_number_et;
                        TPTextField tPTextField4 = (TPTextField) d.a(view, R.id.mobile_number_et);
                        if (tPTextField4 != null) {
                            i10 = R.id.private_number_et;
                            TPTextField tPTextField5 = (TPTextField) d.a(view, R.id.private_number_et);
                            if (tPTextField5 != null) {
                                i10 = R.id.speed_dial;
                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.speed_dial);
                                if (tPTwoLineItemView != null) {
                                    i10 = R.id.speed_dial_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.speed_dial_card);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = R.id.work_number_et;
                                        TPTextField tPTextField6 = (TPTextField) d.a(view, R.id.work_number_et);
                                        if (tPTextField6 != null) {
                                            return new lt((NestedScrollView) view, tPConstraintCardView, tPTextField, tPTextField2, tPTextField3, tPTextField4, tPTextField5, tPTwoLineItemView, tPConstraintCardView2, tPTextField6);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static lt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_voip_new_contact, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83597a;
    }
}
