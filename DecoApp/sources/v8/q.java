package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.smart.management.c;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final MaterialCardView f52431a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f52432b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f52433c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f52434d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f52435e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52436f;

    private q(@NonNull MaterialCardView materialCardView, @NonNull Button button, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull TextView textView2) {
        this.f52431a = materialCardView;
        this.f52432b = button;
        this.f52433c = constraintLayout;
        this.f52434d = textView;
        this.f52435e = imageView;
        this.f52436f = textView2;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i10 = c.e.smart_guide_button;
        Button button = (Button) d.a(view, i10);
        if (button != null) {
            i10 = c.e.smart_guide_cl;
            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
            if (constraintLayout != null) {
                i10 = c.e.smart_guide_content_tv;
                TextView textView = (TextView) d.a(view, i10);
                if (textView != null) {
                    i10 = c.e.smart_guide_iv;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.e.smart_guide_title_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            return new q((MaterialCardView) view, button, constraintLayout, textView, imageView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_smart_guide_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public MaterialCardView getRoot() {
        return this.f52431a;
    }
}
