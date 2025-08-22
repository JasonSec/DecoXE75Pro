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
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class t3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85415a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f85416b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f85417c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f85418d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f85419e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f85420f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f85421g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextField f85422h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f85423i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ek f85424j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTwoLineItemView f85425k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final g f85426l;

    private t3(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull Group group, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView2, @NonNull TPTextField tPTextField, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ek ekVar, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull g gVar) {
        this.f85415a = constraintLayout;
        this.f85416b = textView;
        this.f85417c = group;
        this.f85418d = tPTwoLineItemView;
        this.f85419e = tPConstraintCardView;
        this.f85420f = tPTwoLineItemView2;
        this.f85421g = textView2;
        this.f85422h = tPTextField;
        this.f85423i = tPConstraintCardView2;
        this.f85424j = ekVar;
        this.f85425k = tPTwoLineItemView3;
        this.f85426l = gVar;
    }

    @NonNull
    public static t3 a(@NonNull View view) {
        int i10 = R.id.ipv4_title_tv;
        TextView textView = (TextView) d.a(view, R.id.ipv4_title_tv);
        if (textView != null) {
            i10 = R.id.ipv6_group;
            Group group = (Group) d.a(view, R.id.ipv6_group);
            if (group != null) {
                i10 = R.id.ipv6_lan_ip;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.ipv6_lan_ip);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.ipv6_lan_setting_card;
                    TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ipv6_lan_setting_card);
                    if (tPConstraintCardView != null) {
                        i10 = R.id.ipv6_prefix;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.ipv6_prefix);
                        if (tPTwoLineItemView2 != null) {
                            i10 = R.id.ipv6_title_tv;
                            TextView textView2 = (TextView) d.a(view, R.id.ipv6_title_tv);
                            if (textView2 != null) {
                                i10 = R.id.lan_ip;
                                TPTextField tPTextField = (TPTextField) d.a(view, R.id.lan_ip);
                                if (tPTextField != null) {
                                    i10 = R.id.lan_setting_card;
                                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.lan_setting_card);
                                    if (tPConstraintCardView2 != null) {
                                        i10 = R.id.manager_tip_layout;
                                        View a10 = d.a(view, R.id.manager_tip_layout);
                                        if (a10 != null) {
                                            ek a11 = ek.a(a10);
                                            i10 = R.id.subnet_mask_ll;
                                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.subnet_mask_ll);
                                            if (tPTwoLineItemView3 != null) {
                                                i10 = R.id.toolbar;
                                                View a12 = d.a(view, R.id.toolbar);
                                                if (a12 != null) {
                                                    return new t3((ConstraintLayout) view, textView, group, tPTwoLineItemView, tPConstraintCardView, tPTwoLineItemView2, textView2, tPTextField, tPConstraintCardView2, a11, tPTwoLineItemView3, g.a(a12));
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
    public static t3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_lan_ip_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85415a;
    }
}
