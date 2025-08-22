package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class p5 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84353a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f84354b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f84355c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPSingleLineItemView f84356d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPSingleLineItemView f84357e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f84358f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f84359g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPSingleLineItemView f84360h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f84361i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPSingleLineItemView f84362j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPSingleLineItemView f84363k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f84364l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f84365m;

    private p5(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPSingleLineItemView tPSingleLineItemView4, @NonNull TPListSectionView tPListSectionView, @NonNull TPSingleLineItemView tPSingleLineItemView5, @NonNull TPSingleLineItemView tPSingleLineItemView6, @NonNull TPSingleLineItemView tPSingleLineItemView7, @NonNull TPSingleLineItemView tPSingleLineItemView8, @NonNull TPSingleLineItemView tPSingleLineItemView9, @NonNull TPConstraintCardView tPConstraintCardView2) {
        this.f84353a = constraintLayout;
        this.f84354b = tPConstraintCardView;
        this.f84355c = tPSingleLineItemView;
        this.f84356d = tPSingleLineItemView2;
        this.f84357e = tPSingleLineItemView3;
        this.f84358f = tPSingleLineItemView4;
        this.f84359g = tPListSectionView;
        this.f84360h = tPSingleLineItemView5;
        this.f84361i = tPSingleLineItemView6;
        this.f84362j = tPSingleLineItemView7;
        this.f84363k = tPSingleLineItemView8;
        this.f84364l = tPSingleLineItemView9;
        this.f84365m = tPConstraintCardView2;
    }

    @NonNull
    public static p5 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.every_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.every_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.every_day_item_setting;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.every_day_item_setting);
            if (tPSingleLineItemView != null) {
                i10 = R.id.every_week_item_setting;
                TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.every_week_item_setting);
                if (tPSingleLineItemView2 != null) {
                    i10 = R.id.friday;
                    TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.friday);
                    if (tPSingleLineItemView3 != null) {
                        i10 = R.id.monday;
                        TPSingleLineItemView tPSingleLineItemView4 = (TPSingleLineItemView) d.a(view2, R.id.monday);
                        if (tPSingleLineItemView4 != null) {
                            i10 = R.id.reboot_every_subtitle;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.reboot_every_subtitle);
                            if (tPListSectionView != null) {
                                i10 = R.id.saturday;
                                TPSingleLineItemView tPSingleLineItemView5 = (TPSingleLineItemView) d.a(view2, R.id.saturday);
                                if (tPSingleLineItemView5 != null) {
                                    i10 = R.id.sunday;
                                    TPSingleLineItemView tPSingleLineItemView6 = (TPSingleLineItemView) d.a(view2, R.id.sunday);
                                    if (tPSingleLineItemView6 != null) {
                                        i10 = R.id.thursday;
                                        TPSingleLineItemView tPSingleLineItemView7 = (TPSingleLineItemView) d.a(view2, R.id.thursday);
                                        if (tPSingleLineItemView7 != null) {
                                            i10 = R.id.tuesday;
                                            TPSingleLineItemView tPSingleLineItemView8 = (TPSingleLineItemView) d.a(view2, R.id.tuesday);
                                            if (tPSingleLineItemView8 != null) {
                                                i10 = R.id.wednesday;
                                                TPSingleLineItemView tPSingleLineItemView9 = (TPSingleLineItemView) d.a(view2, R.id.wednesday);
                                                if (tPSingleLineItemView9 != null) {
                                                    i10 = R.id.weekday_card;
                                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.weekday_card);
                                                    if (tPConstraintCardView2 != null) {
                                                        return new p5((ConstraintLayout) view2, tPConstraintCardView, tPSingleLineItemView, tPSingleLineItemView2, tPSingleLineItemView3, tPSingleLineItemView4, tPListSectionView, tPSingleLineItemView5, tPSingleLineItemView6, tPSingleLineItemView7, tPSingleLineItemView8, tPSingleLineItemView9, tPConstraintCardView2);
                                                    }
                                                }
                                            }
                                        }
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
    public static p5 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p5 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_reboot_date_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84353a;
    }
}
