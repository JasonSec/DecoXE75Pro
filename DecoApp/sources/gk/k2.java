package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.indicator.TPWaveBallProgressIndicator;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class k2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83083a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f83084b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f83085c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final NestedScrollView f83086d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83087e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f83088f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f83089g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f83090h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ConstraintLayout f83091i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPBlankView f83092j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Group f83093k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final Group f83094l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TextView f83095m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPWaveBallProgressIndicator f83096n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TextView f83097o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final g f83098p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPUnderlineButton f83099q;

    private k2(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ConstraintLayout constraintLayout2, @NonNull TPBlankView tPBlankView, @NonNull Group group, @NonNull Group group2, @NonNull TextView textView5, @NonNull TPWaveBallProgressIndicator tPWaveBallProgressIndicator, @NonNull TextView textView6, @NonNull g gVar, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f83083a = constraintLayout;
        this.f83084b = tPConstraintCardView;
        this.f83085c = recyclerView;
        this.f83086d = nestedScrollView;
        this.f83087e = textView;
        this.f83088f = textView2;
        this.f83089g = textView3;
        this.f83090h = textView4;
        this.f83091i = constraintLayout2;
        this.f83092j = tPBlankView;
        this.f83093k = group;
        this.f83094l = group2;
        this.f83095m = textView5;
        this.f83096n = tPWaveBallProgressIndicator;
        this.f83097o = textView6;
        this.f83098p = gVar;
        this.f83099q = tPUnderlineButton;
    }

    @NonNull
    public static k2 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.device_list_cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.device_list_cv);
        if (tPConstraintCardView != null) {
            i10 = R.id.device_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.device_list_rv);
            if (recyclerView != null) {
                i10 = R.id.device_select_container;
                NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.device_select_container);
                if (nestedScrollView != null) {
                    i10 = R.id.easy_mesh_not_support_fap_tip1;
                    TextView textView = (TextView) d.a(view2, R.id.easy_mesh_not_support_fap_tip1);
                    if (textView != null) {
                        i10 = R.id.easy_mesh_not_support_fap_tip2;
                        TextView textView2 = (TextView) d.a(view2, R.id.easy_mesh_not_support_fap_tip2);
                        if (textView2 != null) {
                            i10 = R.id.m6_device_home_care_tip;
                            TextView textView3 = (TextView) d.a(view2, R.id.m6_device_home_care_tip);
                            if (textView3 != null) {
                                i10 = R.id.m6_device_status;
                                TextView textView4 = (TextView) d.a(view2, R.id.m6_device_status);
                                if (textView4 != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) view2;
                                    i10 = R.id.select_list_empty;
                                    TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.select_list_empty);
                                    if (tPBlankView != null) {
                                        i10 = R.id.set_gateway_group;
                                        Group group = (Group) d.a(view2, R.id.set_gateway_group);
                                        if (group != null) {
                                            i10 = R.id.set_gateway_reboot_group;
                                            Group group2 = (Group) d.a(view2, R.id.set_gateway_reboot_group);
                                            if (group2 != null) {
                                                i10 = R.id.set_gateway_reboot_note;
                                                TextView textView5 = (TextView) d.a(view2, R.id.set_gateway_reboot_note);
                                                if (textView5 != null) {
                                                    i10 = R.id.set_gateway_reboot_progress;
                                                    TPWaveBallProgressIndicator tPWaveBallProgressIndicator = (TPWaveBallProgressIndicator) d.a(view2, R.id.set_gateway_reboot_progress);
                                                    if (tPWaveBallProgressIndicator != null) {
                                                        i10 = R.id.set_gateway_reboot_time;
                                                        TextView textView6 = (TextView) d.a(view2, R.id.set_gateway_reboot_time);
                                                        if (textView6 != null) {
                                                            i10 = R.id.toolbar;
                                                            View a10 = d.a(view2, R.id.toolbar);
                                                            if (a10 != null) {
                                                                g a11 = g.a(a10);
                                                                i10 = R.id.tv_more_deco;
                                                                TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view2, R.id.tv_more_deco);
                                                                if (tPUnderlineButton != null) {
                                                                    return new k2(constraintLayout, tPConstraintCardView, recyclerView, nestedScrollView, textView, textView2, textView3, textView4, constraintLayout, tPBlankView, group, group2, textView5, tPWaveBallProgressIndicator, textView6, a11, tPUnderlineButton);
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
    public static k2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static k2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_device_set_gateway, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83083a;
    }
}
