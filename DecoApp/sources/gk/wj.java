package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import m8.k;
import t1.c;
import t1.d;

public final class wj implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86188a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86189b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f86190c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final MaterialDivider f86191d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final k f86192e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f86193f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final k f86194g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f86195h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f86196i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final RecyclerView f86197j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f86198k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f86199l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f86200m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f86201n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f86202o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final ConstraintLayout f86203p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f86204q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TextView f86205r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f86206s;

    private wj(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull MaterialDivider materialDivider, @NonNull k kVar, @NonNull TextView textView2, @NonNull k kVar2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull RecyclerView recyclerView2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull ConstraintLayout constraintLayout3, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9) {
        this.f86188a = constraintLayout;
        this.f86189b = textView;
        this.f86190c = recyclerView;
        this.f86191d = materialDivider;
        this.f86192e = kVar;
        this.f86193f = textView2;
        this.f86194g = kVar2;
        this.f86195h = textView3;
        this.f86196i = textView4;
        this.f86197j = recyclerView2;
        this.f86198k = tPConstraintCardView;
        this.f86199l = tPConstraintCardView2;
        this.f86200m = constraintLayout2;
        this.f86201n = textView5;
        this.f86202o = textView6;
        this.f86203p = constraintLayout3;
        this.f86204q = textView7;
        this.f86205r = textView8;
        this.f86206s = textView9;
    }

    @NonNull
    public static wj a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.automation_item_title;
        TextView textView = (TextView) d.a(view2, R.id.automation_item_title);
        if (textView != null) {
            i10 = R.id.automation_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.automation_rv);
            if (recyclerView != null) {
                i10 = R.id.divider;
                MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.divider);
                if (materialDivider != null) {
                    i10 = R.id.most_automation_content;
                    View a10 = d.a(view2, R.id.most_automation_content);
                    if (a10 != null) {
                        k a11 = k.a(a10);
                        i10 = R.id.most_automation_title;
                        TextView textView2 = (TextView) d.a(view2, R.id.most_automation_title);
                        if (textView2 != null) {
                            i10 = R.id.most_shortcut_content;
                            View a12 = d.a(view2, R.id.most_shortcut_content);
                            if (a12 != null) {
                                k a13 = k.a(a12);
                                i10 = R.id.most_shortcut_title;
                                TextView textView3 = (TextView) d.a(view2, R.id.most_shortcut_title);
                                if (textView3 != null) {
                                    i10 = R.id.shortcut_item_title;
                                    TextView textView4 = (TextView) d.a(view2, R.id.shortcut_item_title);
                                    if (textView4 != null) {
                                        i10 = R.id.shortcut_rv;
                                        RecyclerView recyclerView2 = (RecyclerView) d.a(view2, R.id.shortcut_rv);
                                        if (recyclerView2 != null) {
                                            i10 = R.id.smart_action_detail_card;
                                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.smart_action_detail_card);
                                            if (tPConstraintCardView != null) {
                                                i10 = R.id.smart_action_overview_card;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.smart_action_overview_card);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.smart_automation_card;
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.smart_automation_card);
                                                    if (constraintLayout != null) {
                                                        i10 = R.id.smart_automation_times_title;
                                                        TextView textView5 = (TextView) d.a(view2, R.id.smart_automation_times_title);
                                                        if (textView5 != null) {
                                                            i10 = R.id.smart_automation_times_tv;
                                                            TextView textView6 = (TextView) d.a(view2, R.id.smart_automation_times_tv);
                                                            if (textView6 != null) {
                                                                i10 = R.id.smart_shortcut_card;
                                                                ConstraintLayout constraintLayout2 = (ConstraintLayout) d.a(view2, R.id.smart_shortcut_card);
                                                                if (constraintLayout2 != null) {
                                                                    i10 = R.id.smart_shortcut_times_title;
                                                                    TextView textView7 = (TextView) d.a(view2, R.id.smart_shortcut_times_title);
                                                                    if (textView7 != null) {
                                                                        i10 = R.id.smart_shortcut_times_tv;
                                                                        TextView textView8 = (TextView) d.a(view2, R.id.smart_shortcut_times_tv);
                                                                        if (textView8 != null) {
                                                                            i10 = R.id.tv_title_smart_statistics;
                                                                            TextView textView9 = (TextView) d.a(view2, R.id.tv_title_smart_statistics);
                                                                            if (textView9 != null) {
                                                                                return new wj((ConstraintLayout) view2, textView, recyclerView, materialDivider, a11, textView2, a13, textView3, textView4, recyclerView2, tPConstraintCardView, tPConstraintCardView2, constraintLayout, textView5, textView6, constraintLayout2, textView7, textView8, textView9);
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
    public static wj c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static wj d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_home_care_avira_report_smart, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86188a;
    }
}
