package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.apps.feature.report.c;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class h implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f48711a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f48712b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Barrier f48713c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f48714d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48715e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f48716f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextView f48717g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48718h;

    private h(@NonNull ConstraintLayout constraintLayout, @NonNull MaterialDivider materialDivider, @NonNull Barrier barrier, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TPTextView tPTextView, @NonNull TextView textView3) {
        this.f48711a = constraintLayout;
        this.f48712b = materialDivider;
        this.f48713c = barrier;
        this.f48714d = imageView;
        this.f48715e = textView;
        this.f48716f = textView2;
        this.f48717g = tPTextView;
        this.f48718h = textView3;
    }

    @NonNull
    public static h a(@NonNull View view) {
        int i10 = c.e.divider;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
        if (materialDivider != null) {
            i10 = c.e.end_barrier;
            Barrier barrier = (Barrier) d.a(view, i10);
            if (barrier != null) {
                i10 = c.e.end_icon;
                ImageView imageView = (ImageView) d.a(view, i10);
                if (imageView != null) {
                    i10 = c.e.end_text;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.e.visit_count_tv;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            i10 = c.e.web_index_tv;
                            TPTextView tPTextView = (TPTextView) d.a(view, i10);
                            if (tPTextView != null) {
                                i10 = c.e.web_url_tv;
                                TextView textView3 = (TextView) d.a(view, i10);
                                if (textView3 != null) {
                                    return new h((ConstraintLayout) view, materialDivider, barrier, imageView, textView, textView2, tPTextView, textView3);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.item_family_care_insight_website, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f48711a;
    }
}
