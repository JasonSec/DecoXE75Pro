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
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class j8 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f82875a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82876b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ConstraintLayout f82877c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f82878d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPLoadingIndicator f82879e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f82880f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82881g;

    private j8(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull ImageView imageView2, @NonNull TextView textView) {
        this.f82875a = tPConstraintCardView;
        this.f82876b = tPConstraintCardView2;
        this.f82877c = constraintLayout;
        this.f82878d = imageView;
        this.f82879e = tPLoadingIndicator;
        this.f82880f = imageView2;
        this.f82881g = textView;
    }

    @NonNull
    public static j8 a(@NonNull View view) {
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
        int i10 = R.id.afc_entry_cl;
        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, R.id.afc_entry_cl);
        if (constraintLayout != null) {
            i10 = R.id.afc_entry_iv;
            ImageView imageView = (ImageView) d.a(view, R.id.afc_entry_iv);
            if (imageView != null) {
                i10 = R.id.afc_loading_iv;
                TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view, R.id.afc_loading_iv);
                if (tPLoadingIndicator != null) {
                    i10 = R.id.afc_status_iv;
                    ImageView imageView2 = (ImageView) d.a(view, R.id.afc_status_iv);
                    if (imageView2 != null) {
                        i10 = R.id.afc_status_tv;
                        TextView textView = (TextView) d.a(view, R.id.afc_status_tv);
                        if (textView != null) {
                            return new j8(tPConstraintCardView, tPConstraintCardView, constraintLayout, imageView, tPLoadingIndicator, imageView2, textView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j8 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j8 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_afc_status_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f82875a;
    }
}
