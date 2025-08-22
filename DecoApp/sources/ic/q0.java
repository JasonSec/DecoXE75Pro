package ic;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.lib.networktoolsbox.c;
import t1.c;
import t1.d;

public final class q0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f66694a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f66695b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f66696c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f66697d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final MaterialCardView f66698e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f66699f;

    private q0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull MaterialCardView materialCardView, @NonNull ImageView imageView, @NonNull MaterialCardView materialCardView2, @NonNull ImageView imageView2) {
        this.f66694a = constraintLayout;
        this.f66695b = textView;
        this.f66696c = materialCardView;
        this.f66697d = imageView;
        this.f66698e = materialCardView2;
        this.f66699f = imageView2;
    }

    @NonNull
    public static q0 a(@NonNull View view) {
        int i10 = c.i.tv_title;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.i.vpn_1_card;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, i10);
            if (materialCardView != null) {
                i10 = c.i.vpn_1_iv;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.i.vpn_2_card;
                    MaterialCardView materialCardView2 = (MaterialCardView) d.a(view, i10);
                    if (materialCardView2 != null) {
                        i10 = c.i.vpn_2_iv;
                        ImageView imageView2 = (ImageView) d.a(view, i10);
                        if (imageView2 != null) {
                            return new q0((ConstraintLayout) view, textView, materialCardView, imageView, materialCardView2, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.l.tools_fragment_vpn_purchase, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f66694a;
    }
}
