package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.report.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import t1.c;
import t1.d;

public final class u implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f48826a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48827b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f48828c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f48829d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f48830e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f48831f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final ConstraintLayout f48832g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f48833h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f48834i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f48835j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f48836k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f48837l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f48838m;

    private u(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull MaterialDivider materialDivider, @NonNull TextView textView2, @NonNull RecyclerView recyclerView2, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7) {
        this.f48826a = tPConstraintCardView;
        this.f48827b = textView;
        this.f48828c = recyclerView;
        this.f48829d = materialDivider;
        this.f48830e = textView2;
        this.f48831f = recyclerView2;
        this.f48832g = constraintLayout;
        this.f48833h = textView3;
        this.f48834i = textView4;
        this.f48835j = constraintLayout2;
        this.f48836k = textView5;
        this.f48837l = textView6;
        this.f48838m = textView7;
    }

    @NonNull
    public static u a(@NonNull View view) {
        View view2 = view;
        int i10 = c.e.automation_item_title;
        TextView textView = (TextView) d.a(view2, i10);
        if (textView != null) {
            i10 = c.e.automation_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view2, i10);
            if (recyclerView != null) {
                i10 = c.e.divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, i10);
                if (materialDivider != null) {
                    i10 = c.e.shortcut_item_title;
                    TextView textView2 = (TextView) d.a(view2, i10);
                    if (textView2 != null) {
                        i10 = c.e.shortcut_rv;
                        RecyclerView recyclerView2 = (RecyclerView) d.a(view2, i10);
                        if (recyclerView2 != null) {
                            i10 = c.e.smart_automation_card;
                            ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, i10);
                            if (constraintLayout != null) {
                                i10 = c.e.smart_automation_times_title;
                                TextView textView3 = (TextView) d.a(view2, i10);
                                if (textView3 != null) {
                                    i10 = c.e.smart_automation_times_tv;
                                    TextView textView4 = (TextView) d.a(view2, i10);
                                    if (textView4 != null) {
                                        i10 = c.e.smart_shortcut_card;
                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, i10);
                                        if (constraintLayout2 != null) {
                                            i10 = c.e.smart_shortcut_times_title;
                                            TextView textView5 = (TextView) d.a(view2, i10);
                                            if (textView5 != null) {
                                                i10 = c.e.smart_shortcut_times_tv;
                                                TextView textView6 = (TextView) d.a(view2, i10);
                                                if (textView6 != null) {
                                                    i10 = c.e.tv_title_smart_statistics;
                                                    TextView textView7 = (TextView) d.a(view2, i10);
                                                    if (textView7 != null) {
                                                        return new u((TPConstraintCardView) view2, textView, recyclerView, materialDivider, textView2, recyclerView2, constraintLayout, textView3, textView4, constraintLayout2, textView5, textView6, textView7);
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
    public static u c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static u d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_home_care_report_smart, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f48826a;
    }
}
