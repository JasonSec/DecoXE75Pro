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
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class q implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84571a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84572b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f84573c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84574d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f84575e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final Group f84576f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f84577g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPBlankView f84578h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ek f84579i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final dk f84580j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RecyclerView f84581k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f84582l;

    private q(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull Group group, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPBlankView tPBlankView, @NonNull ek ekVar, @NonNull dk dkVar, @NonNull RecyclerView recyclerView, @NonNull g gVar) {
        this.f84571a = constraintLayout;
        this.f84572b = textView;
        this.f84573c = tPTwoLineItemView;
        this.f84574d = tPConstraintCardView;
        this.f84575e = tPConstraintCardView2;
        this.f84576f = group;
        this.f84577g = tPTwoLineItemView2;
        this.f84578h = tPBlankView;
        this.f84579i = ekVar;
        this.f84580j = dkVar;
        this.f84581k = recyclerView;
        this.f84582l = gVar;
    }

    @NonNull
    public static q a(@NonNull View view) {
        int i10 = R.id.eco_mode_off_tip_tv;
        TextView textView = (TextView) d.a(view, R.id.eco_mode_off_tip_tv);
        if (textView != null) {
            i10 = R.id.led_control_mode;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.led_control_mode);
            if (tPTwoLineItemView != null) {
                i10 = R.id.led_control_mode_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.led_control_mode_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.led_eco_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.led_eco_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.led_eco_group;
                        Group group = (Group) d.a(view, R.id.led_eco_group);
                        if (group != null) {
                            i10 = R.id.led_enable;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.led_enable);
                            if (tPTwoLineItemView2 != null) {
                                i10 = R.id.loading_blank;
                                TPBlankView tPBlankView = (TPBlankView) d.a(view, R.id.loading_blank);
                                if (tPBlankView != null) {
                                    i10 = R.id.manager_tip_layout;
                                    View a10 = d.a(view, R.id.manager_tip_layout);
                                    if (a10 != null) {
                                        ek a11 = ek.a(a10);
                                        i10 = R.id.schedule_detail_ll;
                                        View a12 = d.a(view, R.id.schedule_detail_ll);
                                        if (a12 != null) {
                                            dk a13 = dk.a(a12);
                                            i10 = R.id.schedule_rv;
                                            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.schedule_rv);
                                            if (recyclerView != null) {
                                                i10 = R.id.toolbar;
                                                View a14 = d.a(view, R.id.toolbar);
                                                if (a14 != null) {
                                                    return new q((ConstraintLayout) view, textView, tPTwoLineItemView, tPConstraintCardView, tPConstraintCardView2, group, tPTwoLineItemView2, tPBlankView, a11, a13, recyclerView, g.a(a14));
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
    public static q c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_advanced_led_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84571a;
    }
}
