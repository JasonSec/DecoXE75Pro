package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.divider.MaterialDivider;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class h4 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final CoordinatorLayout f82308a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final MaterialDivider f82309b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialDivider f82310c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f82311d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82312e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f82313f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final RecyclerView f82314g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final NestedScrollView f82315h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f82316i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPBlankView f82317j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f82318k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f82319l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f82320m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f82321n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f82322o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f82323p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f82324q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f82325r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPConstraintCardView f82326s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final tk f82327t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final tk f82328u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final tk f82329v;

    private h4(@NonNull CoordinatorLayout coordinatorLayout, @NonNull MaterialDivider materialDivider, @NonNull MaterialDivider materialDivider2, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RecyclerView recyclerView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView3, @NonNull TPBlankView tPBlankView, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull TextView textView10, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull tk tkVar, @NonNull tk tkVar2, @NonNull tk tkVar3) {
        this.f82308a = coordinatorLayout;
        this.f82309b = materialDivider;
        this.f82310c = materialDivider2;
        this.f82311d = tPConstraintCardView;
        this.f82312e = textView;
        this.f82313f = textView2;
        this.f82314g = recyclerView;
        this.f82315h = nestedScrollView;
        this.f82316i = textView3;
        this.f82317j = tPBlankView;
        this.f82318k = textView4;
        this.f82319l = textView5;
        this.f82320m = textView6;
        this.f82321n = textView7;
        this.f82322o = textView8;
        this.f82323p = textView9;
        this.f82324q = textView10;
        this.f82325r = tPConstraintCardView2;
        this.f82326s = tPConstraintCardView3;
        this.f82327t = tkVar;
        this.f82328u = tkVar2;
        this.f82329v = tkVar3;
    }

    @NonNull
    public static h4 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.divider_1;
        MaterialDivider materialDivider = (MaterialDivider) d.a(view2, R.id.divider_1);
        if (materialDivider != null) {
            i10 = R.id.divider_2;
            MaterialDivider materialDivider2 = (MaterialDivider) d.a(view2, R.id.divider_2);
            if (materialDivider2 != null) {
                i10 = R.id.internet_info_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.internet_info_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.monthly_report_block;
                    TextView textView = (TextView) d.a(view2, R.id.monthly_report_block);
                    if (textView != null) {
                        i10 = R.id.monthly_report_block_num;
                        TextView textView2 = (TextView) d.a(view2, R.id.monthly_report_block_num);
                        if (textView2 != null) {
                            i10 = R.id.monthly_report_client_history_listview;
                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.monthly_report_client_history_listview);
                            if (recyclerView != null) {
                                i10 = R.id.monthly_report_content_layout;
                                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.monthly_report_content_layout);
                                if (nestedScrollView != null) {
                                    i10 = R.id.monthly_report_detail_content;
                                    TextView textView3 = (TextView) d.a(view2, R.id.monthly_report_detail_content);
                                    if (textView3 != null) {
                                        i10 = R.id.monthly_report_empty_layout;
                                        TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.monthly_report_empty_layout);
                                        if (tPBlankView != null) {
                                            i10 = R.id.monthly_report_new_connected;
                                            TextView textView4 = (TextView) d.a(view2, R.id.monthly_report_new_connected);
                                            if (textView4 != null) {
                                                i10 = R.id.monthly_report_new_connected_num;
                                                TextView textView5 = (TextView) d.a(view2, R.id.monthly_report_new_connected_num);
                                                if (textView5 != null) {
                                                    i10 = R.id.monthly_report_say_hello;
                                                    TextView textView6 = (TextView) d.a(view2, R.id.monthly_report_say_hello);
                                                    if (textView6 != null) {
                                                        i10 = R.id.monthly_report_time_spent_title;
                                                        TextView textView7 = (TextView) d.a(view2, R.id.monthly_report_time_spent_title);
                                                        if (textView7 != null) {
                                                            i10 = R.id.monthly_report_top_speed;
                                                            TextView textView8 = (TextView) d.a(view2, R.id.monthly_report_top_speed);
                                                            if (textView8 != null) {
                                                                i10 = R.id.monthly_report_top_speed_num;
                                                                TextView textView9 = (TextView) d.a(view2, R.id.monthly_report_top_speed_num);
                                                                if (textView9 != null) {
                                                                    i10 = R.id.monthly_report_top_speed_unit;
                                                                    TextView textView10 = (TextView) d.a(view2, R.id.monthly_report_top_speed_unit);
                                                                    if (textView10 != null) {
                                                                        i10 = R.id.rating_container;
                                                                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.rating_container);
                                                                        if (tPConstraintCardView2 != null) {
                                                                            i10 = R.id.time_spent_card;
                                                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.time_spent_card);
                                                                            if (tPConstraintCardView3 != null) {
                                                                                i10 = R.id.time_spent_layout_first;
                                                                                View a10 = d.a(view2, R.id.time_spent_layout_first);
                                                                                if (a10 != null) {
                                                                                    tk a11 = tk.a(a10);
                                                                                    i10 = R.id.time_spent_layout_second;
                                                                                    View a12 = d.a(view2, R.id.time_spent_layout_second);
                                                                                    if (a12 != null) {
                                                                                        tk a13 = tk.a(a12);
                                                                                        i10 = R.id.time_spent_layout_third;
                                                                                        View a14 = d.a(view2, R.id.time_spent_layout_third);
                                                                                        if (a14 != null) {
                                                                                            return new h4((CoordinatorLayout) view2, materialDivider, materialDivider2, tPConstraintCardView, textView, textView2, recyclerView, nestedScrollView, textView3, tPBlankView, textView4, textView5, textView6, textView7, textView8, textView9, textView10, tPConstraintCardView2, tPConstraintCardView3, a11, a13, tk.a(a14));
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
    public static h4 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h4 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_message_monthly_report, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public CoordinatorLayout getRoot() {
        return this.f82308a;
    }
}
