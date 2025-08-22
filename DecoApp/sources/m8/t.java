package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.helper.widget.Layer;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.report.c;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.design.text.TPTextView;
import t1.c;
import t1.d;

public final class t implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f48814a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Layer f48815b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f48816c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextView f48817d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f48818e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPBlankView f48819f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f48820g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48821h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48822i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f48823j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f48824k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f48825l;

    private t(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull Layer layer, @NonNull MaterialDivider materialDivider, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPBlankView tPBlankView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5) {
        this.f48814a = tPConstraintCardView;
        this.f48815b = layer;
        this.f48816c = materialDivider;
        this.f48817d = tPTextView;
        this.f48818e = tPConstraintCardView2;
        this.f48819f = tPBlankView;
        this.f48820g = recyclerView;
        this.f48821h = textView;
        this.f48822i = textView2;
        this.f48823j = textView3;
        this.f48824k = textView4;
        this.f48825l = textView5;
    }

    @NonNull
    public static t a(@NonNull View view) {
        int i10 = c.e.cl_longest_time;
        Layer layer = (Layer) d.a(view, i10);
        if (layer != null) {
            i10 = c.e.divider;
            MaterialDivider materialDivider = (MaterialDivider) d.a(view, i10);
            if (materialDivider != null) {
                i10 = c.e.internet_usage_title;
                TPTextView tPTextView = (TPTextView) d.a(view, i10);
                if (tPTextView != null) {
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) view;
                    i10 = c.e.parental_control_blank;
                    TPBlankView tPBlankView = (TPBlankView) d.a(view, i10);
                    if (tPBlankView != null) {
                        i10 = c.e.rv_online_time;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                        if (recyclerView != null) {
                            i10 = c.e.tv_longest_time;
                            TextView textView = (TextView) d.a(view, i10);
                            if (textView != null) {
                                i10 = c.e.tv_most_traffic;
                                TextView textView2 = (TextView) d.a(view, i10);
                                if (textView2 != null) {
                                    i10 = c.e.tv_rank_flow;
                                    TextView textView3 = (TextView) d.a(view, i10);
                                    if (textView3 != null) {
                                        i10 = c.e.tv_rank_time;
                                        TextView textView4 = (TextView) d.a(view, i10);
                                        if (textView4 != null) {
                                            i10 = c.e.tv_title_online_time_ranking;
                                            TextView textView5 = (TextView) d.a(view, i10);
                                            if (textView5 != null) {
                                                return new t(tPConstraintCardView, layer, materialDivider, tPTextView, tPConstraintCardView, tPBlankView, recyclerView, textView, textView2, textView3, textView4, textView5);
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
    public static t c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_home_care_avira_report_rank, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f48814a;
    }
}
