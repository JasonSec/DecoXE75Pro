package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.widget.seekbar.TPRatingBar;
import t1.c;
import t1.d;

public final class cj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81068a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f81069b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPRatingBar f81070c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81071d;

    private cj(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull TPRatingBar tPRatingBar, @NonNull TextView textView) {
        this.f81068a = linearLayout;
        this.f81069b = imageView;
        this.f81070c = tPRatingBar;
        this.f81071d = textView;
    }

    @NonNull
    public static cj a(@NonNull View view) {
        int i10 = R.id.dlg_rating_close;
        ImageView imageView = (ImageView) d.a(view, R.id.dlg_rating_close);
        if (imageView != null) {
            i10 = R.id.dlg_rating_rating_bar;
            TPRatingBar tPRatingBar = (TPRatingBar) d.a(view, R.id.dlg_rating_rating_bar);
            if (tPRatingBar != null) {
                i10 = R.id.dlg_rating_title;
                TextView textView = (TextView) d.a(view, R.id.dlg_rating_title);
                if (textView != null) {
                    return new cj((LinearLayout) view, imageView, tPRatingBar, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static cj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_dashboard_rating_dialog, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81068a;
    }
}
