package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class y1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86556a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86557b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f86558c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86559d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f86560e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86561f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f86562g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f86563h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f86564i;

    private y1(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2) {
        this.f86556a = constraintLayout;
        this.f86557b = tPConstraintCardView;
        this.f86558c = tPTwoLineItemView;
        this.f86559d = tPConstraintCardView2;
        this.f86560e = tPTextField;
        this.f86561f = textView;
        this.f86562g = tPSingleLineItemView;
        this.f86563h = recyclerView;
        this.f86564i = textView2;
    }

    @NonNull
    public static y1 a(@NonNull View view) {
        int i10 = R.id.data_percent_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.data_percent_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.data_percentage;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.data_percentage);
            if (tPTwoLineItemView != null) {
                i10 = R.id.list_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.list_card);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.phone_number_input;
                    TPTextField tPTextField = (TPTextField) d.a(view, R.id.phone_number_input);
                    if (tPTextField != null) {
                        i10 = R.id.phone_number_tip;
                        TextView textView = (TextView) d.a(view, R.id.phone_number_tip);
                        if (textView != null) {
                            i10 = R.id.send_message_btn;
                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.send_message_btn);
                            if (tPSingleLineItemView != null) {
                                i10 = R.id.start_date_list;
                                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.start_date_list);
                                if (recyclerView != null) {
                                    i10 = R.id.usage_alert_tip;
                                    TextView textView2 = (TextView) d.a(view, R.id.usage_alert_tip);
                                    if (textView2 != null) {
                                        return new y1((ConstraintLayout) view, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, tPTextField, textView, tPSingleLineItemView, recyclerView, textView2);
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
    public static y1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_data_setting_alert, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86556a;
    }
}
