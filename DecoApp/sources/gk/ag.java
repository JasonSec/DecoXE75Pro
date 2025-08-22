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
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ag implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80541a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f80542b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f80543c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80544d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f80545e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80546f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80547g;

    private ag(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4) {
        this.f80541a = constraintLayout;
        this.f80542b = tPConstraintCardView;
        this.f80543c = imageView;
        this.f80544d = textView;
        this.f80545e = textView2;
        this.f80546f = textView3;
        this.f80547g = textView4;
    }

    @NonNull
    public static ag a(@NonNull View view) {
        int i10 = R.id.guide_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.guide_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.guide_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.guide_iv);
            if (imageView != null) {
                i10 = R.id.guide_tv;
                TextView textView = (TextView) d.a(view, R.id.guide_tv);
                if (textView != null) {
                    i10 = R.id.new_tv_1;
                    TextView textView2 = (TextView) d.a(view, R.id.new_tv_1);
                    if (textView2 != null) {
                        i10 = R.id.new_tv_4;
                        TextView textView3 = (TextView) d.a(view, R.id.new_tv_4);
                        if (textView3 != null) {
                            i10 = R.id.old_tv;
                            TextView textView4 = (TextView) d.a(view, R.id.old_tv);
                            if (textView4 != null) {
                                return new ag((ConstraintLayout) view, tPConstraintCardView, imageView, textView, textView2, textView3, textView4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ag c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ag d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_mesh_set_fap_guide, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80541a;
    }
}
