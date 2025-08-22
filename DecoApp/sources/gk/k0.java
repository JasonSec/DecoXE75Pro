package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class k0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83071a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83072b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f83073c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialCardView f83074d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f83075e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f83076f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ek f83077g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialCardView f83078h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f83079i;

    private k0(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull ek ekVar, @NonNull MaterialCardView materialCardView2, @NonNull TextView textView) {
        this.f83071a = constraintLayout;
        this.f83072b = tPConstraintCardView;
        this.f83073c = imageView;
        this.f83074d = materialCardView;
        this.f83075e = tPSingleLineItemView;
        this.f83076f = tPTwoLineItemView;
        this.f83077g = ekVar;
        this.f83078h = materialCardView2;
        this.f83079i = textView;
    }

    @NonNull
    public static k0 a(@NonNull View view) {
        int i10 = R.id.bridge_port_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.bridge_port_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.bridge_port_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.bridge_port_iv);
            if (imageView != null) {
                i10 = R.id.change_port_cv;
                MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.change_port_cv);
                if (materialCardView != null) {
                    i10 = R.id.change_port_item;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.change_port_item);
                    if (tPSingleLineItemView != null) {
                        i10 = R.id.current_port_item;
                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.current_port_item);
                        if (tPTwoLineItemView != null) {
                            i10 = R.id.manager_tip_layout;
                            View a10 = d.a(view, R.id.manager_tip_layout);
                            if (a10 != null) {
                                ek a11 = ek.a(a10);
                                i10 = R.id.port_img_cv;
                                MaterialCardView materialCardView2 = (MaterialCardView) d.a(view, R.id.port_img_cv);
                                if (materialCardView2 != null) {
                                    i10 = R.id.port_selected_content;
                                    TextView textView = (TextView) d.a(view, R.id.port_selected_content);
                                    if (textView != null) {
                                        return new k0((ConstraintLayout) view, tPConstraintCardView, imageView, materialCardView, tPSingleLineItemView, tPTwoLineItemView, a11, materialCardView2, textView);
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
    public static k0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_bridge_port, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83071a;
    }
}
