package v8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.management.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class n implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52389a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52390b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ImageView f52391c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ConstraintLayout f52392d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52393e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ImageView f52394f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f52395g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f52396h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f52397i;

    private n(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView, @NonNull ImageView imageView2, @NonNull TextView textView2, @NonNull RecyclerView recyclerView, @NonNull TextView textView3) {
        this.f52389a = constraintLayout;
        this.f52390b = tPConstraintCardView;
        this.f52391c = imageView;
        this.f52392d = constraintLayout2;
        this.f52393e = textView;
        this.f52394f = imageView2;
        this.f52395g = textView2;
        this.f52396h = recyclerView;
        this.f52397i = textView3;
    }

    @NonNull
    public static n a(@NonNull View view) {
        int i10 = c.e.add_shortcut_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.e.guide_cross_iv;
            ImageView imageView = (ImageView) d.a(view, i10);
            if (imageView != null) {
                i10 = c.e.guide_layout;
                ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view, i10);
                if (constraintLayout != null) {
                    i10 = c.e.guide_tv;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.e.shortcut_add_iv;
                        ImageView imageView2 = (ImageView) d.a(view, i10);
                        if (imageView2 != null) {
                            i10 = c.e.shortcut_add_tv;
                            TextView textView2 = (TextView) d.a(view, i10);
                            if (textView2 != null) {
                                i10 = c.e.shortcut_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                                if (recyclerView != null) {
                                    i10 = c.e.smart_action_tv;
                                    TextView textView3 = (TextView) d.a(view, i10);
                                    if (textView3 != null) {
                                        return new n((ConstraintLayout) view, tPConstraintCardView, imageView, constraintLayout, textView, imageView2, textView2, recyclerView, textView3);
                                    }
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
    public static n c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_smart_action_main, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52389a;
    }
}
