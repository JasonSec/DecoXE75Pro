package gk;

import a7.h;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class w implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f86064a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f86065b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f86066c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f86067d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f86068e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final h f86069f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPSingleLineItemView f86070g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f86071h;

    private w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull h hVar, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f86064a = coordinatorLayout;
        this.f86065b = tPConstraintCardView;
        this.f86066c = tPSingleLineItemView;
        this.f86067d = tPSingleLineItemView2;
        this.f86068e = tPSingleLineItemView3;
        this.f86069f = hVar;
        this.f86070g = tPSingleLineItemView4;
        this.f86071h = tPConstraintCardView2;
    }

    @NonNull
    public static w a(@NonNull View view) {
        int i10 = R.id.about_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.about_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.about_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.about_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.accessibility_item;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view, R.id.accessibility_item);
                if (tPSingleLineItemView2 != null) {
                    i10 = R.id.appearance_item;
                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view, R.id.appearance_item);
                    if (tPSingleLineItemView3 != null) {
                        i10 = R.id.collapsing_toolbar;
                        View a10 = d.a(view, R.id.collapsing_toolbar);
                        if (a10 != null) {
                            h a11 = h.a(a10);
                            i10 = R.id.notification_item;
                            TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view, R.id.notification_item);
                            if (tPSingleLineItemView4 != null) {
                                i10 = R.id.setting_card;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.setting_card);
                                if (tPConstraintCardView2 != null) {
                                    return new w((CoordinatorLayout) view, tPConstraintCardView, tPSingleLineItemView, tPSingleLineItemView2, tPSingleLineItemView3, a11, tPSingleLineItemView4, tPConstraintCardView2);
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
    public static w c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_app_settings, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f86064a;
    }
}
