package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class a1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47110a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPListSectionView f47111b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f47112c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f47113d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f47114e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f47115f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f47116g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f47117h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f47118i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialCardView f47119j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f47120k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f47121l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f47122m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPTwoLineItemView f47123n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f47124o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f47125p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTwoLineItemView f47126q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final Button f47127r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTwoLineItemView f47128s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTwoLineItemView f47129t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPTwoLineItemView f47130u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPTwoLineItemView f47131v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPTwoLineItemView f47132w;

    private a1(@NonNull LinearLayout linearLayout, @NonNull TPListSectionView tPListSectionView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TPTwoLineItemView tPTwoLineItemView9, @NonNull TPTwoLineItemView tPTwoLineItemView10, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView11, @NonNull TPTwoLineItemView tPTwoLineItemView12, @NonNull Button button, @NonNull TPTwoLineItemView tPTwoLineItemView13, @NonNull TPTwoLineItemView tPTwoLineItemView14, @NonNull TPTwoLineItemView tPTwoLineItemView15, @NonNull TPTwoLineItemView tPTwoLineItemView16, @NonNull TPTwoLineItemView tPTwoLineItemView17) {
        this.f47110a = linearLayout;
        this.f47111b = tPListSectionView;
        this.f47112c = tPTwoLineItemView;
        this.f47113d = tPTwoLineItemView2;
        this.f47114e = tPTwoLineItemView3;
        this.f47115f = tPConstraintCardView;
        this.f47116g = tPTwoLineItemView4;
        this.f47117h = tPTwoLineItemView5;
        this.f47118i = tPTwoLineItemView6;
        this.f47119j = materialCardView;
        this.f47120k = tPTwoLineItemView7;
        this.f47121l = tPTwoLineItemView8;
        this.f47122m = tPTwoLineItemView9;
        this.f47123n = tPTwoLineItemView10;
        this.f47124o = tPConstraintCardView2;
        this.f47125p = tPTwoLineItemView11;
        this.f47126q = tPTwoLineItemView12;
        this.f47127r = button;
        this.f47128s = tPTwoLineItemView13;
        this.f47129t = tPTwoLineItemView14;
        this.f47130u = tPTwoLineItemView15;
        this.f47131v = tPTwoLineItemView16;
        this.f47132w = tPTwoLineItemView17;
    }

    @NonNull
    public static a1 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.advanced_section;
        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, i10);
        if (tPListSectionView != null) {
            i10 = c.d.always_allowed_item;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, i10);
            if (tPTwoLineItemView != null) {
                i10 = c.d.app_block_item;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, i10);
                if (tPTwoLineItemView2 != null) {
                    i10 = c.d.app_limit_item;
                    TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view2, i10);
                    if (tPTwoLineItemView3 != null) {
                        i10 = c.d.app_manage_cv;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, i10);
                        if (tPConstraintCardView != null) {
                            i10 = c.d.bedtime_item;
                            TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view2, i10);
                            if (tPTwoLineItemView4 != null) {
                                i10 = c.d.blocked_apps_item;
                                TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view2, i10);
                                if (tPTwoLineItemView5 != null) {
                                    i10 = c.d.blocked_item;
                                    TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view2, i10);
                                    if (tPTwoLineItemView6 != null) {
                                        i10 = c.d.devices_cv;
                                        MaterialCardView materialCardView = (MaterialCardView) d.a(view2, i10);
                                        if (materialCardView != null) {
                                            i10 = c.d.devices_item;
                                            TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view2, i10);
                                            if (tPTwoLineItemView7 != null) {
                                                i10 = c.d.filter_item;
                                                TPTwoLineItemView tPTwoLineItemView8 = (TPTwoLineItemView) d.a(view2, i10);
                                                if (tPTwoLineItemView8 != null) {
                                                    i10 = c.d.homecare_bedtime_item;
                                                    TPTwoLineItemView tPTwoLineItemView9 = (TPTwoLineItemView) d.a(view2, i10);
                                                    if (tPTwoLineItemView9 != null) {
                                                        i10 = c.d.homecare_block_app_item;
                                                        TPTwoLineItemView tPTwoLineItemView10 = (TPTwoLineItemView) d.a(view2, i10);
                                                        if (tPTwoLineItemView10 != null) {
                                                            i10 = c.d.homecare_free_time_control;
                                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, i10);
                                                            if (tPConstraintCardView2 != null) {
                                                                i10 = c.d.homecare_time_limit_item;
                                                                TPTwoLineItemView tPTwoLineItemView11 = (TPTwoLineItemView) d.a(view2, i10);
                                                                if (tPTwoLineItemView11 != null) {
                                                                    i10 = c.d.offtime_item;
                                                                    TPTwoLineItemView tPTwoLineItemView12 = (TPTwoLineItemView) d.a(view2, i10);
                                                                    if (tPTwoLineItemView12 != null) {
                                                                        i10 = c.d.profile_delete_btn;
                                                                        Button button = (Button) d.a(view2, i10);
                                                                        if (button != null) {
                                                                            i10 = c.d.safe_search_item;
                                                                            TPTwoLineItemView tPTwoLineItemView13 = (TPTwoLineItemView) d.a(view2, i10);
                                                                            if (tPTwoLineItemView13 != null) {
                                                                                i10 = c.d.subscription_item;
                                                                                TPTwoLineItemView tPTwoLineItemView14 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                if (tPTwoLineItemView14 != null) {
                                                                                    i10 = c.d.time_limit_item;
                                                                                    TPTwoLineItemView tPTwoLineItemView15 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                    if (tPTwoLineItemView15 != null) {
                                                                                        i10 = c.d.time_limit_item_no_lock;
                                                                                        TPTwoLineItemView tPTwoLineItemView16 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                        if (tPTwoLineItemView16 != null) {
                                                                                            i10 = c.d.youtube_item;
                                                                                            TPTwoLineItemView tPTwoLineItemView17 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                            if (tPTwoLineItemView17 != null) {
                                                                                                return new a1((LinearLayout) view2, tPListSectionView, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPConstraintCardView, tPTwoLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6, materialCardView, tPTwoLineItemView7, tPTwoLineItemView8, tPTwoLineItemView9, tPTwoLineItemView10, tPConstraintCardView2, tPTwoLineItemView11, tPTwoLineItemView12, button, tPTwoLineItemView13, tPTwoLineItemView14, tPTwoLineItemView15, tPTwoLineItemView16, tPTwoLineItemView17);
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
    public static a1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static a1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_info_free, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47110a;
    }
}
