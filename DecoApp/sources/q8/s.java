package q8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.feature.security.norton.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class s implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f51782a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f51783b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ProgressBar f51784c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f51785d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f51786e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f51787f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f51788g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f51789h;

    private s(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull ProgressBar progressBar, @NonNull TextView textView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull TextView textView3, @NonNull ImageView imageView2) {
        this.f51782a = tPConstraintCardView;
        this.f51783b = textView;
        this.f51784c = progressBar;
        this.f51785d = textView2;
        this.f51786e = tPConstraintCardView2;
        this.f51787f = imageView;
        this.f51788g = textView3;
        this.f51789h = imageView2;
    }

    @NonNull
    public static s a(@NonNull View view) {
        int i10 = c.C0342c.go_to_btn;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0342c.indicator_progress_bar;
            ProgressBar progressBar = (ProgressBar) d.a(view, i10);
            if (progressBar != null) {
                i10 = c.C0342c.psw_indicator_content_tv;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                    i10 = c.C0342c.risks_iv;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.C0342c.risks_tv;
                        TextView textView3 = (TextView) d.a(view, i10);
                        if (textView3 != null) {
                            i10 = c.C0342c.risks_type_iv;
                            ImageView imageView2 = (ImageView) d.a(view, i10);
                            if (imageView2 != null) {
                                return new s(tPConstraintCardView, textView, progressBar, textView2, tPConstraintCardView, imageView, textView3, imageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static s c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static s d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.mp_hs_security_norton_item_norton_security_risks, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f51782a;
    }
}
