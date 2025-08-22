package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class c3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f80912a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80913b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f80914c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPListSectionView f80915d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f80916e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80917f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ek f80918g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f80919h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f80920i;

    private c3(@NonNull LinearLayout linearLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull ek ekVar, @NonNull ImageView imageView, @NonNull TPSingleLineItemView tPSingleLineItemView2) {
        this.f80912a = linearLayout;
        this.f80913b = tPConstraintCardView;
        this.f80914c = tPSingleLineItemView;
        this.f80915d = tPListSectionView;
        this.f80916e = tPConstraintCardView2;
        this.f80917f = textView;
        this.f80918g = ekVar;
        this.f80919h = imageView;
        this.f80920i = tPSingleLineItemView2;
    }

    @NonNull
    public static c3 a(@NonNull View view) {
        int i10 = R.id.change_port_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.change_port_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.change_port_tv;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.change_port_tv);
            if (tPSingleLineItemView != null) {
                i10 = R.id.client_online_title;
                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.client_online_title);
                if (tPListSectionView != null) {
                    i10 = R.id.device_port_illustration_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.device_port_illustration_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.fixed_wan_port_disable_hint;
                        TextView textView = (TextView) d.a(view, R.id.fixed_wan_port_disable_hint);
                        if (textView != null) {
                            i10 = R.id.manager_tip_layout;
                            View a10 = d.a(view, R.id.manager_tip_layout);
                            if (a10 != null) {
                                ek a11 = ek.a(a10);
                                i10 = R.id.port_iv;
                                ImageView imageView = (ImageView) d.a(view, R.id.port_iv);
                                if (imageView != null) {
                                    i10 = R.id.port_tv;
                                    TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.port_tv);
                                    if (tPSingleLineItemView2 != null) {
                                        return new c3((LinearLayout) view, tPConstraintCardView, tPSingleLineItemView, tPListSectionView, tPConstraintCardView2, textView, a11, imageView, tPSingleLineItemView2);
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
    public static c3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_fixed_wan_port, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f80912a;
    }
}
