package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class h3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f82286a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f82287b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f82288c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f82289d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f82290e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final ConstraintLayout f82291f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f82292g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final RecyclerView f82293h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPListSectionView f82294i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPBlankView f82295j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPBlankView f82296k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f82297l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f82298m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final ViewStub f82299n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPSingleLineItemView f82300o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final NestedScrollView f82301p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final ek f82302q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f82303r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TextView f82304s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTwoLineItemView f82305t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f82306u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final g f82307v;

    private h3(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ConstraintLayout constraintLayout2, @NonNull TextView textView3, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TPBlankView tPBlankView, @NonNull TPBlankView tPBlankView2, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView4, @NonNull ViewStub viewStub, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull NestedScrollView nestedScrollView, @NonNull ek ekVar, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TextView textView5, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView6, @NonNull g gVar) {
        this.f82286a = constraintLayout;
        this.f82287b = tPConstraintCardView;
        this.f82288c = tPTwoLineItemView;
        this.f82289d = textView;
        this.f82290e = textView2;
        this.f82291f = constraintLayout2;
        this.f82292g = textView3;
        this.f82293h = recyclerView;
        this.f82294i = tPListSectionView;
        this.f82295j = tPBlankView;
        this.f82296k = tPBlankView2;
        this.f82297l = tPConstraintCardView2;
        this.f82298m = textView4;
        this.f82299n = viewStub;
        this.f82300o = tPSingleLineItemView;
        this.f82301p = nestedScrollView;
        this.f82302q = ekVar;
        this.f82303r = tPConstraintCardView3;
        this.f82304s = textView5;
        this.f82305t = tPTwoLineItemView2;
        this.f82306u = textView6;
        this.f82307v = gVar;
    }

    @NonNull
    public static h3 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.access_permission_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.access_permission_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.access_permission_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.access_permission_item);
            if (tPTwoLineItemView != null) {
                i10 = R.id.client_list_description;
                TextView textView = (TextView) d.a(view2, R.id.client_list_description);
                if (textView != null) {
                    i10 = R.id.fixed_wan_port_tip;
                    TextView textView2 = (TextView) d.a(view2, R.id.fixed_wan_port_tip);
                    if (textView2 != null) {
                        i10 = R.id.hotpot_card;
                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.hotpot_card);
                        if (constraintLayout != null) {
                            i10 = R.id.hotpot_description;
                            TextView textView3 = (TextView) d.a(view2, R.id.hotpot_description);
                            if (textView3 != null) {
                                i10 = R.id.hotpot_list_rv;
                                RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.hotpot_list_rv);
                                if (recyclerView != null) {
                                    i10 = R.id.hotpot_list_title;
                                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.hotpot_list_title);
                                    if (tPListSectionView != null) {
                                        i10 = R.id.hotspot_empty_view;
                                        TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.hotspot_empty_view);
                                        if (tPBlankView != null) {
                                            i10 = R.id.internet_backup_bv;
                                            TPBlankView tPBlankView2 = (TPBlankView) d.a(view2, R.id.internet_backup_bv);
                                            if (tPBlankView2 != null) {
                                                i10 = R.id.internet_backup_cv;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.internet_backup_cv);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.internet_backup_description;
                                                    TextView textView4 = (TextView) d.a(view2, R.id.internet_backup_description);
                                                    if (textView4 != null) {
                                                        i10 = R.id.internet_backup_guide;
                                                        ViewStub viewStub = (ViewStub) d.a(view2, R.id.internet_backup_guide);
                                                        if (viewStub != null) {
                                                            i10 = R.id.internet_backup_item;
                                                            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.internet_backup_item);
                                                            if (tPSingleLineItemView != null) {
                                                                i10 = R.id.internet_backup_view;
                                                                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.internet_backup_view);
                                                                if (nestedScrollView != null) {
                                                                    i10 = R.id.manager_tip_layout;
                                                                    View a10 = d.a(view2, R.id.manager_tip_layout);
                                                                    if (a10 != null) {
                                                                        ek a11 = ek.a(a10);
                                                                        i10 = R.id.speed_limit_cv;
                                                                        TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.speed_limit_cv);
                                                                        if (tPConstraintCardView3 != null) {
                                                                            i10 = R.id.speed_limit_description;
                                                                            TextView textView5 = (TextView) d.a(view2, R.id.speed_limit_description);
                                                                            if (textView5 != null) {
                                                                                i10 = R.id.speed_limit_item;
                                                                                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.speed_limit_item);
                                                                                if (tPTwoLineItemView2 != null) {
                                                                                    i10 = R.id.switch_hotpot_btn;
                                                                                    TextView textView6 = (TextView) d.a(view2, R.id.switch_hotpot_btn);
                                                                                    if (textView6 != null) {
                                                                                        i10 = R.id.toolbar;
                                                                                        View a12 = d.a(view2, R.id.toolbar);
                                                                                        if (a12 != null) {
                                                                                            return new h3((ConstraintLayout) view2, tPConstraintCardView, tPTwoLineItemView, textView, textView2, constraintLayout, textView3, recyclerView, tPListSectionView, tPBlankView, tPBlankView2, tPConstraintCardView2, textView4, viewStub, tPSingleLineItemView, nestedScrollView, a11, tPConstraintCardView3, textView5, tPTwoLineItemView2, textView6, g.a(a12));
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
    public static h3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static h3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_internet_backup, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f82286a;
    }
}
