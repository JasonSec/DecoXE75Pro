package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84601a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f84602b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84603c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f84604d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f84605e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f84606f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f84607g;

    private q1(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f84601a = constraintLayout;
        this.f84602b = tPTwoLineItemView;
        this.f84603c = tPConstraintCardView;
        this.f84604d = imageView;
        this.f84605e = textView;
        this.f84606f = textView2;
        this.f84607g = tPTwoLineItemView2;
    }

    @NonNull
    public static q1 a(@NonNull View view) {
        int i10 = R.id.ethernet_port;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.ethernet_port);
        if (tPTwoLineItemView != null) {
            i10 = R.id.port_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.port_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.port_iv;
                ImageView imageView = (ImageView) d.a(view, R.id.port_iv);
                if (imageView != null) {
                    i10 = R.id.port_note;
                    TextView textView = (TextView) d.a(view, R.id.port_note);
                    if (textView != null) {
                        i10 = R.id.select_port_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.select_port_tv);
                        if (textView2 != null) {
                            i10 = R.id.spf_port;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.spf_port);
                            if (tPTwoLineItemView2 != null) {
                                return new q1((ConstraintLayout) view, tPTwoLineItemView, tPConstraintCardView, imageView, textView, textView2, tPTwoLineItemView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_combo_port_switch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84601a;
    }
}
