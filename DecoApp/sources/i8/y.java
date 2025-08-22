package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class y implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48196a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48197b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f48198c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f48199d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextView f48200e;

    private y(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull TPTextView tPTextView) {
        this.f48196a = constraintLayout;
        this.f48197b = textView;
        this.f48198c = textView2;
        this.f48199d = imageView;
        this.f48200e = tPTextView;
    }

    @NonNull
    public static y a(@NonNull View view) {
        int i10 = c.C0331c.content_tv_1;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.C0331c.content_tv_2;
            TextView textView2 = (TextView) d.a(view, i10);
            if (textView2 != null) {
                i10 = c.C0331c.image_view;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.C0331c.title_tv;
                    TPTextView tPTextView = (TPTextView) d.a(view, i10);
                    if (tPTextView != null) {
                        return new y((ConstraintLayout) view, textView, textView2, imageView, tPTextView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static y c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static y d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.sheet_location_help, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48196a;
    }
}
