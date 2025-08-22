package g8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentContainerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import t1.c;
import t1.d;

public final class b1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f47148a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final FragmentContainerView f47149b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f47150c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f47151d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f47152e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f47153f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f47154g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f47155h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTwoLineItemView f47156i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final MaterialCardView f47157j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f47158k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPTwoLineItemView f47159l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPTwoLineItemView f47160m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final Button f47161n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPTwoLineItemView f47162o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPTwoLineItemView f47163p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final MaterialCardView f47164q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPTwoLineItemView f47165r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPTwoLineItemView f47166s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPTwoLineItemView f47167t;

    private b1(@NonNull LinearLayout linearLayout, @NonNull FragmentContainerView fragmentContainerView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull MaterialCardView materialCardView, @NonNull TPTwoLineItemView tPTwoLineItemView7, @NonNull TPTwoLineItemView tPTwoLineItemView8, @NonNull TPTwoLineItemView tPTwoLineItemView9, @NonNull Button button, @NonNull TPTwoLineItemView tPTwoLineItemView10, @NonNull TPTwoLineItemView tPTwoLineItemView11, @NonNull MaterialCardView materialCardView2, @NonNull TPTwoLineItemView tPTwoLineItemView12, @NonNull TPTwoLineItemView tPTwoLineItemView13, @NonNull TPTwoLineItemView tPTwoLineItemView14) {
        this.f47148a = linearLayout;
        this.f47149b = fragmentContainerView;
        this.f47150c = tPTwoLineItemView;
        this.f47151d = tPTwoLineItemView2;
        this.f47152e = tPTwoLineItemView3;
        this.f47153f = tPConstraintCardView;
        this.f47154g = tPTwoLineItemView4;
        this.f47155h = tPTwoLineItemView5;
        this.f47156i = tPTwoLineItemView6;
        this.f47157j = materialCardView;
        this.f47158k = tPTwoLineItemView7;
        this.f47159l = tPTwoLineItemView8;
        this.f47160m = tPTwoLineItemView9;
        this.f47161n = button;
        this.f47162o = tPTwoLineItemView10;
        this.f47163p = tPTwoLineItemView11;
        this.f47164q = materialCardView2;
        this.f47165r = tPTwoLineItemView12;
        this.f47166s = tPTwoLineItemView13;
        this.f47167t = tPTwoLineItemView14;
    }

    @NonNull
    public static b1 a(@NonNull View view) {
        View view2 = view;
        int i10 = c.d.advanced_ll;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view2, i10);
        if (fragmentContainerView != null) {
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
                                                    i10 = c.d.offtime_item;
                                                    TPTwoLineItemView tPTwoLineItemView9 = (TPTwoLineItemView) d.a(view2, i10);
                                                    if (tPTwoLineItemView9 != null) {
                                                        i10 = c.d.profile_delete_btn;
                                                        Button button = (Button) d.a(view2, i10);
                                                        if (button != null) {
                                                            i10 = c.d.safe_search_item;
                                                            TPTwoLineItemView tPTwoLineItemView10 = (TPTwoLineItemView) d.a(view2, i10);
                                                            if (tPTwoLineItemView10 != null) {
                                                                i10 = c.d.subscription_item;
                                                                TPTwoLineItemView tPTwoLineItemView11 = (TPTwoLineItemView) d.a(view2, i10);
                                                                if (tPTwoLineItemView11 != null) {
                                                                    i10 = c.d.system_manage_cv;
                                                                    MaterialCardView materialCardView2 = (MaterialCardView) d.a(view2, i10);
                                                                    if (materialCardView2 != null) {
                                                                        i10 = c.d.system_manage_item;
                                                                        TPTwoLineItemView tPTwoLineItemView12 = (TPTwoLineItemView) d.a(view2, i10);
                                                                        if (tPTwoLineItemView12 != null) {
                                                                            i10 = c.d.time_limit_item;
                                                                            TPTwoLineItemView tPTwoLineItemView13 = (TPTwoLineItemView) d.a(view2, i10);
                                                                            if (tPTwoLineItemView13 != null) {
                                                                                i10 = c.d.youtube_item;
                                                                                TPTwoLineItemView tPTwoLineItemView14 = (TPTwoLineItemView) d.a(view2, i10);
                                                                                if (tPTwoLineItemView14 != null) {
                                                                                    return new b1((LinearLayout) view2, fragmentContainerView, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPConstraintCardView, tPTwoLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6, materialCardView, tPTwoLineItemView7, tPTwoLineItemView8, tPTwoLineItemView9, button, tPTwoLineItemView10, tPTwoLineItemView11, materialCardView2, tPTwoLineItemView12, tPTwoLineItemView13, tPTwoLineItemView14);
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
    public static b1 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b1 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.e.layout_parent_control_info_pro, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f47148a;
    }
}
