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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class eg implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81656a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialCardView f81657b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f81658c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81659d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final View f81660e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f81661f;

    private eg(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialCardView materialCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull View view, @NonNull TextView textView2) {
        this.f81656a = constraintLayout;
        this.f81657b = materialCardView;
        this.f81658c = imageView;
        this.f81659d = textView;
        this.f81660e = view;
        this.f81661f = textView2;
    }

    @NonNull
    public static eg a(@NonNull View view) {
        int i10 = R.id.tools_card;
        MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.tools_card);
        if (materialCardView != null) {
            i10 = R.id.tools_card_icon_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.tools_card_icon_iv);
            if (imageView != null) {
                i10 = R.id.tools_card_name_tv;
                TextView textView = (TextView) d.a(view, R.id.tools_card_name_tv);
                if (textView != null) {
                    i10 = R.id.tools_card_shape;
                    View a10 = d.a(view, R.id.tools_card_shape);
                    if (a10 != null) {
                        i10 = R.id.tools_card_tag_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.tools_card_tag_tv);
                        if (textView2 != null) {
                            return new eg((ConstraintLayout) view, materialCardView, imageView, textView, a10, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static eg c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static eg d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_more_tools, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81656a;
    }
}
