package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import com.google.android.material.imageview.ShapeableImageView;
import com.tplink.apps.design.chart.BarChart;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.button.TPIndeterminateProgressButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.indicator.TPLoadingIndicator;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class n0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f47432a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f47433b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final ShapeableImageView f47434c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Barrier f47435d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPIndeterminateProgressButton f47436e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final BarChart f47437f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final MaterialDivider f47438g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPLoadingIndicator f47439h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f47440i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f47441j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Layer f47442k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Layer f47443l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPIndeterminateProgressButton f47444m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ImageView f47445n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f47446o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTextView f47447p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f47448q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f47449r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final ProgressBar f47450s;

    private n0(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull ShapeableImageView shapeableImageView, @NonNull Barrier barrier, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton, @NonNull BarChart barChart, @NonNull MaterialDivider materialDivider, @NonNull TPLoadingIndicator tPLoadingIndicator, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Layer layer, @NonNull Layer layer2, @NonNull TPIndeterminateProgressButton tPIndeterminateProgressButton2, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TPTextView tPTextView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ProgressBar progressBar) {
        this.f47432a = tPConstraintCardView;
        this.f47433b = imageView;
        this.f47434c = shapeableImageView;
        this.f47435d = barrier;
        this.f47436e = tPIndeterminateProgressButton;
        this.f47437f = barChart;
        this.f47438g = materialDivider;
        this.f47439h = tPLoadingIndicator;
        this.f47440i = textView;
        this.f47441j = tPConstraintCardView2;
        this.f47442k = layer;
        this.f47443l = layer2;
        this.f47444m = tPIndeterminateProgressButton2;
        this.f47445n = imageView2;
        this.f47446o = imageView3;
        this.f47447p = tPTextView;
        this.f47448q = textView2;
        this.f47449r = textView3;
        this.f47450s = progressBar;
    }

    @NonNull
    public static n0 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.arrow_iv;
        ImageView imageView = (ImageView) d.a(view2, i10);
        if (imageView != null) {
            i10 = c.d.avatar_iv;
            ShapeableImageView shapeableImageView = (ShapeableImageView) d.a(view2, i10);
            if (shapeableImageView != null) {
                i10 = c.d.barrier;
                Barrier barrier = (Barrier) d.a(view2, i10);
                if (barrier != null) {
                    i10 = c.d.block_btn;
                    TPIndeterminateProgressButton tPIndeterminateProgressButton = (TPIndeterminateProgressButton) d.a(view2, i10);
                    if (tPIndeterminateProgressButton != null) {
                        i10 = c.d.chart_online_time;
                        BarChart barChart = (BarChart) d.a(view2, i10);
                        if (barChart != null) {
                            i10 = c.d.divider;
                            MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
                            if (materialDivider != null) {
                                i10 = c.d.indicator;
                                TPLoadingIndicator tPLoadingIndicator = (TPLoadingIndicator) d.a(view2, i10);
                                if (tPLoadingIndicator != null) {
                                    i10 = c.d.name_tv;
                                    TextView textView = (TextView) d.a(view2, i10);
                                    if (textView != null) {
                                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view2;
                                        i10 = c.d.parent_control_time_info_cl;
                                        Layer layer = (Layer) d.a(view2, i10);
                                        if (layer != null) {
                                            i10 = c.d.parent_control_user_info_cl;
                                            Layer layer2 = (Layer) d.a(view2, i10);
                                            if (layer2 != null) {
                                                i10 = c.d.reward_btn;
                                                TPIndeterminateProgressButton tPIndeterminateProgressButton2 = (TPIndeterminateProgressButton) d.a(view2, i10);
                                                if (tPIndeterminateProgressButton2 != null) {
                                                    i10 = c.d.same_name_iv;
                                                    ImageView imageView2 = (ImageView) d.a(view2, i10);
                                                    if (imageView2 != null) {
                                                        i10 = c.d.status_iv;
                                                        ImageView imageView3 = (ImageView) d.a(view2, i10);
                                                        if (imageView3 != null) {
                                                            i10 = c.d.status_tv;
                                                            TPTextView tPTextView = (TPTextView) d.a(view2, i10);
                                                            if (tPTextView != null) {
                                                                i10 = c.d.time_title_tv;
                                                                TextView textView2 = (TextView) d.a(view2, i10);
                                                                if (textView2 != null) {
                                                                    i10 = c.d.time_tv;
                                                                    TextView textView3 = (TextView) d.a(view2, i10);
                                                                    if (textView3 != null) {
                                                                        i10 = c.d.time_usage_bar;
                                                                        ProgressBar progressBar = (ProgressBar) d.a(view2, i10);
                                                                        if (progressBar != null) {
                                                                            return new n0(tPConstraintCardView, imageView, shapeableImageView, barrier, tPIndeterminateProgressButton, barChart, materialDivider, tPLoadingIndicator, textView, tPConstraintCardView, layer, layer2, tPIndeterminateProgressButton2, imageView2, imageView3, tPTextView, textView2, textView3, progressBar);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static n0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static n0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.item_parental_control, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f47432a;
    }
}
