package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.MaterialToolbar;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class m implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f53041a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f53042b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f53043c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialToolbar f53044d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f53045e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f53046f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ImageButton f53047g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f53048h;

    private m(@NonNull ConstraintLayout constraintLayout, @NonNull AppBarLayout appBarLayout, @NonNull TextView textView, @NonNull MaterialToolbar materialToolbar, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull ImageButton imageButton, @NonNull TextView textView2) {
        this.f53041a = constraintLayout;
        this.f53042b = appBarLayout;
        this.f53043c = textView;
        this.f53044d = materialToolbar;
        this.f53045e = tPConstraintCardView;
        this.f53046f = recyclerView;
        this.f53047g = imageButton;
        this.f53048h = textView2;
    }

    @NonNull
    public static m a(@NonNull View view) {
        int i10 = c.d.inner_appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view, i10);
        if (appBarLayout != null) {
            i10 = c.d.inner_title_text_view;
            TextView textView = (TextView) d.a(view, i10);
            if (textView != null) {
                i10 = c.d.inner_toolbar;
                MaterialToolbar materialToolbar = (MaterialToolbar) d.a(view, i10);
                if (materialToolbar != null) {
                    i10 = c.d.network_list_cv;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
                    if (tPConstraintCardView != null) {
                        i10 = c.d.network_list_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                        if (recyclerView != null) {
                            i10 = c.d.next_button;
                            ImageButton imageButton = (ImageButton) d.a(view, i10);
                            if (imageButton != null) {
                                i10 = c.d.tip_tv;
                                TextView textView2 = (TextView) d.a(view, i10);
                                if (textView2 != null) {
                                    return new m((ConstraintLayout) view, appBarLayout, textView, materialToolbar, tPConstraintCardView, recyclerView, imageButton, textView2);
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
    public static m c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static m d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_fragment_iot_deco_network_list, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f53041a;
    }
}
