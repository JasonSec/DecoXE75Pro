package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.Guideline;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class mh implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f83717a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f83718b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Layer f83719c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final ImageView f83720d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83721e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83722f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Guideline f83723g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f83724h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f83725i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f83726j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f83727k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f83728l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83729m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f83730n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final ImageView f83731o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final MaterialDivider f83732p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final Barrier f83733q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f83734r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f83735s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f83736t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f83737u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TextView f83738v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final Layer f83739w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final ImageView f83740x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TextView f83741y;
    @NonNull

    /* renamed from: z  reason: collision with root package name */
    public final TextView f83742z;

    private mh(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull Layer layer, @NonNull ImageView imageView2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Guideline guideline, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull ImageView imageView3, @NonNull MaterialDivider materialDivider, @NonNull Barrier barrier, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView8, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull Layer layer2, @NonNull ImageView imageView4, @NonNull TextView textView11, @NonNull TextView textView12) {
        this.f83717a = tPConstraintCardView;
        this.f83718b = imageView;
        this.f83719c = layer;
        this.f83720d = imageView2;
        this.f83721e = textView;
        this.f83722f = textView2;
        this.f83723g = guideline;
        this.f83724h = tPConstraintCardView2;
        this.f83725i = textView3;
        this.f83726j = textView4;
        this.f83727k = textView5;
        this.f83728l = tPConstraintCardView3;
        this.f83729m = textView6;
        this.f83730n = textView7;
        this.f83731o = imageView3;
        this.f83732p = materialDivider;
        this.f83733q = barrier;
        this.f83734r = tPConstraintCardView4;
        this.f83735s = textView8;
        this.f83736t = tPConstraintCardView5;
        this.f83737u = textView9;
        this.f83738v = textView10;
        this.f83739w = layer2;
        this.f83740x = imageView4;
        this.f83741y = textView11;
        this.f83742z = textView12;
    }

    @NonNull
    public static mh a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.deco_logo_iv;
        ImageView imageView = (ImageView) d.a(view2, R.id.deco_logo_iv);
        if (imageView != null) {
            i10 = R.id.download_cl;
            Layer layer = (Layer) d.a(view2, R.id.download_cl);
            if (layer != null) {
                i10 = R.id.download_icon;
                ImageView imageView2 = (ImageView) d.a(view2, R.id.download_icon);
                if (imageView2 != null) {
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
                                    i10 = R.id.jitter_tv;
                                    TextView textView3 = (TextView) d.a(view2, R.id.jitter_tv);
                                    if (textView3 != null) {
                                        i10 = R.id.jitterr_title_tv;
                                        TextView textView4 = (TextView) d.a(view2, R.id.jitterr_title_tv);
                                        if (textView4 != null) {
                                            i10 = R.id.network_name_tv;
                                            TextView textView5 = (TextView) d.a(view2, R.id.network_name_tv);
                                            if (textView5 != null) {
                                                i10 = R.id.ping_card;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.ping_card);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.ping_title_tv;
                                                    TextView textView6 = (TextView) d.a(view2, R.id.ping_title_tv);
                                                    if (textView6 != null) {
                                                        i10 = R.id.ping_tv;
                                                        TextView textView7 = (TextView) d.a(view2, R.id.ping_tv);
                                                        if (textView7 != null) {
                                                            i10 = R.id.qrc_iv;
                                                            ImageView imageView3 = (ImageView) d.a(view2, R.id.qrc_iv);
                                                            if (imageView3 != null) {
                                                                i10 = R.id.qrcode_divider;
                                                                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.qrcode_divider);
                                                                if (materialDivider != null) {
                                                                    i10 = R.id.speed_barrier;
                                                                    Barrier barrier = (Barrier) d.a(view2, R.id.speed_barrier);
                                                                    if (barrier != null) {
                                                                        i10 = R.id.speed_card;
                                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.speed_card);
                                                                        if (tPConstraintCardView3 != null) {
                                                                            i10 = R.id.speed_result_tv;
                                                                            TextView textView8 = (TextView) d.a(view2, R.id.speed_result_tv);
                                                                            if (textView8 != null) {
                                                                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) view2;
                                                                                i10 = R.id.str_welcome_tv;
                                                                                TextView textView9 = (TextView) d.a(view2, R.id.str_welcome_tv);
                                                                                if (textView9 != null) {
                                                                                    i10 = R.id.test_time_tv;
                                                                                    TextView textView10 = (TextView) d.a(view2, R.id.test_time_tv);
                                                                                    if (textView10 != null) {
                                                                                        i10 = R.id.upload_cl;
                                                                                        Layer layer2 = (Layer) d.a(view2, R.id.upload_cl);
                                                                                        if (layer2 != null) {
                                                                                            i10 = R.id.upload_icon;
                                                                                            ImageView imageView4 = (ImageView) d.a(view2, R.id.upload_icon);
                                                                                            if (imageView4 != null) {
                                                                                                i10 = R.id.upload_speed_tv;
                                                                                                TextView textView11 = (TextView) d.a(view2, R.id.upload_speed_tv);
                                                                                                if (textView11 != null) {
                                                                                                    i10 = R.id.upload_speed_unit;
                                                                                                    TextView textView12 = (TextView) d.a(view2, R.id.upload_speed_unit);
                                                                                                    if (textView12 != null) {
                                                                                                        return new mh(tPConstraintCardView4, imageView, layer, imageView2, textView, textView2, guideline, tPConstraintCardView, textView3, textView4, textView5, tPConstraintCardView2, textView6, textView7, imageView3, materialDivider, barrier, tPConstraintCardView3, textView8, tPConstraintCardView4, textView9, textView10, layer2, imageView4, textView11, textView12);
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
    public static mh c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static mh d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_speed_test_share, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f83717a;
    }
}
