package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class g7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82035a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final g f82036b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f82037c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f82038d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f82039e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82040f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82041g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f82042h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f82043i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f82044j;

    private g7(@NonNull ConstraintLayout constraintLayout, @NonNull g gVar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f82035a = constraintLayout;
        this.f82036b = gVar;
        this.f82037c = tPConstraintCardView;
        this.f82038d = button;
        this.f82039e = tPConstraintCardView2;
        this.f82040f = textView;
        this.f82041g = textView2;
        this.f82042h = tPTwoLineItemView;
        this.f82043i = tPConstraintCardView3;
        this.f82044j = tPTwoLineItemView2;
    }

    @NonNull
    public static g7 a(@NonNull View view) {
        int i10 = R.id.toolbar;
        View a10 = d.a(view, R.id.toolbar);
        if (a10 != null) {
            g a11 = g.a(a10);
            i10 = R.id.vpn_client_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.vpn_client_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.vpn_client_guide_btn;
                Button button = (Button) d.a(view, R.id.vpn_client_guide_btn);
                if (button != null) {
                    i10 = R.id.vpn_client_guide_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.vpn_client_guide_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.vpn_client_guide_tip_tv;
                        TextView textView = (TextView) d.a(view, R.id.vpn_client_guide_tip_tv);
                        if (textView != null) {
                            i10 = R.id.vpn_client_guide_title_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.vpn_client_guide_title_tv);
                            if (textView2 != null) {
                                i10 = R.id.vpn_client_item;
                                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.vpn_client_item);
                                if (tPTwoLineItemView != null) {
                                    i10 = R.id.vpn_server_cv;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.vpn_server_cv);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = R.id.vpn_server_item;
                                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.vpn_server_item);
                                        if (tPTwoLineItemView2 != null) {
                                            return new g7((ConstraintLayout) view, a11, tPConstraintCardView, button, tPConstraintCardView2, textView, textView2, tPTwoLineItemView, tPConstraintCardView3, tPTwoLineItemView2);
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
    public static g7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_vpn_function, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82035a;
    }
}
