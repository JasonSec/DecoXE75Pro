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
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class oa implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84159a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f84160b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84161c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f84162d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final kk f84163e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final nk f84164f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f84165g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextView f84166h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final g f84167i;

    private oa(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull Button button, @NonNull kk kkVar, @NonNull nk nkVar, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f84159a = constraintLayout;
        this.f84160b = materialCardView;
        this.f84161c = tPTwoLineItemView;
        this.f84162d = button;
        this.f84163e = kkVar;
        this.f84164f = nkVar;
        this.f84165g = textView;
        this.f84166h = tPTextView;
        this.f84167i = gVar;
    }

    @NonNull
    public static oa a(@NonNull View view) {
        int i10 = R.id.connection_type_cv;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.connection_type_cv);
        if (materialCardView != null) {
            i10 = R.id.connection_type_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.connection_type_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.next_btn;
                Button button = (Button) d.a(view, R.id.next_btn);
                if (button != null) {
                    i10 = R.id.pppoe_content_layout;
                    View a10 = d.a(view, R.id.pppoe_content_layout);
                    if (a10 != null) {
                        kk a11 = kk.a(a10);
                        i10 = R.id.static_content_layout;
                        View a12 = d.a(view, R.id.static_content_layout);
                        if (a12 != null) {
                            nk a13 = nk.a(a12);
                            i10 = R.id.tips_tv;
                            TextView textView = (TextView) d.a(view, R.id.tips_tv);
                            if (textView != null) {
                                i10 = R.id.title_tv;
                                TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                                if (tPTextView != null) {
                                    i10 = R.id.toolbar;
                                    View a14 = d.a(view, R.id.toolbar);
                                    if (a14 != null) {
                                        return new oa((ConstraintLayout) view, materialCardView, tPTwoLineItemView, button, a11, a13, textView, tPTextView, g.a(a14));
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
    public static oa c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static oa d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_ap_onboarding_wan_v1_setting_router, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84159a;
    }
}
