package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ak implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f80556a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f80557b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80558c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80559d;

    private ak(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f80556a = tPConstraintCardView;
        this.f80557b = imageView;
        this.f80558c = textView;
        this.f80559d = textView2;
    }

    @NonNull
    public static ak a(@NonNull View view) {
        int i10 = R.id.onboarding_mode_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.onboarding_mode_iv);
        if (imageView != null) {
            i10 = R.id.onboarding_mode_subtitle;
            TextView textView = (TextView) d.a(view, R.id.onboarding_mode_subtitle);
            if (textView != null) {
                i10 = R.id.onboarding_mode_tip;
                TextView textView2 = (TextView) d.a(view, R.id.onboarding_mode_tip);
                if (textView2 != null) {
                    return new ak((TPConstraintCardView) view, imageView, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ak c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ak d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_item_onboarding_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f80556a;
    }
}
