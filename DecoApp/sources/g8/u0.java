package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPUnderlineButton;
import t1.c;
import t1.d;

public final class u0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f47639a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f47640b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f47641c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f47642d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f47643e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f47644f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final NestedScrollView f47645g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPUnderlineButton f47646h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f47647i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f47648j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f47649k;

    private u0(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull MaterialCardView materialCardView, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView, @NonNull NestedScrollView nestedScrollView, @NonNull TPUnderlineButton tPUnderlineButton, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.f47639a = constraintLayout;
        this.f47640b = button;
        this.f47641c = materialCardView;
        this.f47642d = constraintLayout2;
        this.f47643e = recyclerView;
        this.f47644f = imageView;
        this.f47645g = nestedScrollView;
        this.f47646h = tPUnderlineButton;
        this.f47647i = textView;
        this.f47648j = textView2;
        this.f47649k = textView3;
    }

    @NonNull
    public static u0 a(@NonNull View view) {
        int i10 = c.d.button_got_it;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.random_mac_address_guide_card;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
            if (materialCardView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i10 = c.d.random_mac_address_guide_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                if (recyclerView != null) {
                    i10 = c.d.random_mac_guide_close_iv;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.d.random_mac_guide_description_cv;
                        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view, i10);
                        if (nestedScrollView != null) {
                            i10 = c.d.tv_random_mac_address_action;
                            TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                            if (tPUnderlineButton != null) {
                                i10 = c.d.tv_random_mac_address_content;
                                TextView textView = (TextView) d.a(view, i10);
                                if (textView != null) {
                                    i10 = c.d.tv_random_mac_address_tip;
                                    TextView textView2 = (TextView) d.a(view, i10);
                                    if (textView2 != null) {
                                        i10 = c.d.tv_random_mac_address_title;
                                        TextView textView3 = (TextView) d.a(view, i10);
                                        if (textView3 != null) {
                                            return new u0(constraintLayout, button, materialCardView, constraintLayout, recyclerView, imageView, nestedScrollView, tPUnderlineButton, textView, textView2, textView3);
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
    public static u0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_blur_helper, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f47639a;
    }
}
