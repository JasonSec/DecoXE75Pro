package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Guideline;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class lh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83497a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f83498b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f83499c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f83500d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Guideline f83501e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f83502f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83503g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83504h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f83505i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f83506j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f83507k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Barrier f83508l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83509m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f83510n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f83511o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f83512p;

    private lh(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Guideline guideline, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull Barrier barrier, @NonNull TextView textView7, @NonNull ImageView imageView2, @NonNull TextView textView8, @NonNull TextView textView9) {
        this.f83497a = tPConstraintCardView;
        this.f83498b = imageView;
        this.f83499c = textView;
        this.f83500d = textView2;
        this.f83501e = guideline;
        this.f83502f = tPConstraintCardView2;
        this.f83503g = textView3;
        this.f83504h = textView4;
        this.f83505i = tPConstraintCardView3;
        this.f83506j = textView5;
        this.f83507k = textView6;
        this.f83508l = barrier;
        this.f83509m = textView7;
        this.f83510n = imageView2;
        this.f83511o = textView8;
        this.f83512p = textView9;
    }

    @NonNull
    public static lh a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.download_icon;
        ImageView imageView = (ImageView) d.a(view2, R.id.download_icon);
        if (imageView != null) {
            i10 = R.id.download_speed_tv;
            TextView textView = (TextView) d.a(view2, R.id.download_speed_tv);
            if (textView != null) {
                i10 = R.id.download_speed_unit;
                TextView textView2 = (TextView) d.a(view2, R.id.download_speed_unit);
                if (textView2 != null) {
                    i10 = R.id.guide_line_center;
                    Guideline guideline = (Guideline) d.a(view2, R.id.guide_line_center);
                    if (guideline != null) {
                        i10 = R.id.jitter_card;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.jitter_card);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.jitter_title_tv;
                            TextView textView3 = (TextView) d.a(view2, R.id.jitter_title_tv);
                            if (textView3 != null) {
                                i10 = R.id.jitter_tv;
                                TextView textView4 = (TextView) d.a(view2, R.id.jitter_tv);
                                if (textView4 != null) {
                                    i10 = R.id.ping_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.ping_card);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = R.id.ping_title_tv;
                                        TextView textView5 = (TextView) d.a(view2, R.id.ping_title_tv);
                                        if (textView5 != null) {
                                            i10 = R.id.ping_tv;
                                            TextView textView6 = (TextView) d.a(view2, R.id.ping_tv);
                                            if (textView6 != null) {
                                                i10 = R.id.speed_barrier;
                                                Barrier barrier = (Barrier) d.a(view2, R.id.speed_barrier);
                                                if (barrier != null) {
                                                    i10 = R.id.test_time_tv;
                                                    TextView textView7 = (TextView) d.a(view2, R.id.test_time_tv);
                                                    if (textView7 != null) {
                                                        i10 = R.id.upload_icon;
                                                        ImageView imageView2 = (ImageView) d.a(view2, R.id.upload_icon);
                                                        if (imageView2 != null) {
                                                            i10 = R.id.upload_speed_tv;
                                                            TextView textView8 = (TextView) d.a(view2, R.id.upload_speed_tv);
                                                            if (textView8 != null) {
                                                                i10 = R.id.upload_speed_unit;
                                                                TextView textView9 = (TextView) d.a(view2, R.id.upload_speed_unit);
                                                                if (textView9 != null) {
                                                                    return new lh((TPConstraintCardView) view2, imageView, textView, textView2, guideline, tPConstraintCardView, textView3, textView4, tPConstraintCardView2, textView5, textView6, barrier, textView7, imageView2, textView8, textView9);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static lh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static lh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_speed_test_result, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83497a;
    }
}
