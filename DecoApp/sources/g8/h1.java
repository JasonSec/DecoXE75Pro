package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import t1.c;
import t1.d;

public final class h1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47296a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f47297b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f47298c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f47299d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f47300e;

    private h1(@NonNull LinearLayout linearLayout, @NonNull Button button, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f47296a = linearLayout;
        this.f47297b = button;
        this.f47298c = tPConstraintCardView;
        this.f47299d = textView;
        this.f47300e = tPSingleLineItemView;
    }

    @NonNull
    public static h1 a(@NonNull View view) {
        int i10 = c.d.start_free_trail_btn;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.d.upgrade_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.d.upgrade_card_detail_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.d.upgrade_card_title_item;
                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, i10);
                    if (tPSingleLineItemView != null) {
                        return new h1((LinearLayout) view, button, tPConstraintCardView, textView, tPSingleLineItemView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.mp_hs_item_homecare_upgrade_guide_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47296a;
    }
}
