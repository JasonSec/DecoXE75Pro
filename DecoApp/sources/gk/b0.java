package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class b0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80614a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f80615b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f80616c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f80617d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f80618e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPSingleLineItemView f80619f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPConstraintCardView f80620g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f80621h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final Group f80622i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTwoLineItemView f80623j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f80624k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TextView f80625l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPListSectionView f80626m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TextView f80627n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPConstraintCardView f80628o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TPListSectionView f80629p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TPTwoLineItemView f80630q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final NestedScrollView f80631r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPSingleLineItemView f80632s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final TPConstraintCardView f80633t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TextView f80634u;
    @NonNull

    /* renamed from: v  reason: collision with root package name */
    public final TPSingleLineItemView f80635v;
    @NonNull

    /* renamed from: w  reason: collision with root package name */
    public final TPConstraintCardView f80636w;
    @NonNull

    /* renamed from: x  reason: collision with root package name */
    public final TextView f80637x;
    @NonNull

    /* renamed from: y  reason: collision with root package name */
    public final TPListSectionView f80638y;

    private b0(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull Button button, @NonNull Group group, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView3, @NonNull Group group2, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView4, @NonNull TPListSectionView tPListSectionView, @NonNull TextView textView5, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPListSectionView tPListSectionView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull NestedScrollView nestedScrollView, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TextView textView6, @NonNull TPSingleLineItemView tPSingleLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView5, @NonNull TextView textView7, @NonNull TPListSectionView tPListSectionView3) {
        this.f80614a = constraintLayout;
        this.f80615b = textView;
        this.f80616c = textView2;
        this.f80617d = button;
        this.f80618e = group;
        this.f80619f = tPSingleLineItemView;
        this.f80620g = tPConstraintCardView;
        this.f80621h = textView3;
        this.f80622i = group2;
        this.f80623j = tPTwoLineItemView;
        this.f80624k = tPConstraintCardView2;
        this.f80625l = textView4;
        this.f80626m = tPListSectionView;
        this.f80627n = textView5;
        this.f80628o = tPConstraintCardView3;
        this.f80629p = tPListSectionView2;
        this.f80630q = tPTwoLineItemView2;
        this.f80631r = nestedScrollView;
        this.f80632s = tPSingleLineItemView2;
        this.f80633t = tPConstraintCardView4;
        this.f80634u = textView6;
        this.f80635v = tPSingleLineItemView3;
        this.f80636w = tPConstraintCardView5;
        this.f80637x = textView7;
        this.f80638y = tPListSectionView3;
    }

    @NonNull
    public static b0 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.avs_device_mac_address;
        TextView textView = (TextView) d.a(view2, R.id.avs_device_mac_address);
        if (textView != null) {
            i10 = R.id.avs_device_name;
            TextView textView2 = (TextView) d.a(view2, R.id.avs_device_name);
            if (textView2 != null) {
                i10 = R.id.avs_disable_btn;
                Button button = (Button) d.a(view2, R.id.avs_disable_btn);
                if (button != null) {
                    i10 = R.id.avs_disable_layout;
                    Group group = (Group) d.a(view2, R.id.avs_disable_layout);
                    if (group != null) {
                        i10 = R.id.avs_enable_btn;
                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.avs_enable_btn);
                        if (tPSingleLineItemView != null) {
                            i10 = R.id.avs_enable_btn_card;
                            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.avs_enable_btn_card);
                            if (tPConstraintCardView != null) {
                                i10 = R.id.avs_enable_btn_tip;
                                TextView textView3 = (TextView) d.a(view2, R.id.avs_enable_btn_tip);
                                if (textView3 != null) {
                                    i10 = R.id.avs_enable_layout;
                                    Group group2 = (Group) d.a(view2, R.id.avs_enable_layout);
                                    if (group2 != null) {
                                        i10 = R.id.bluetooth;
                                        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.bluetooth);
                                        if (tPTwoLineItemView != null) {
                                            i10 = R.id.bluetooth_card;
                                            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.bluetooth_card);
                                            if (tPConstraintCardView2 != null) {
                                                i10 = R.id.bluetooth_tip_tv;
                                                TextView textView4 = (TextView) d.a(view2, R.id.bluetooth_tip_tv);
                                                if (textView4 != null) {
                                                    i10 = R.id.bluetooth_title_tv;
                                                    TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.bluetooth_title_tv);
                                                    if (tPListSectionView != null) {
                                                        i10 = R.id.device_master_device_tag;
                                                        TextView textView5 = (TextView) d.a(view2, R.id.device_master_device_tag);
                                                        if (textView5 != null) {
                                                            i10 = R.id.lang_card;
                                                            TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.lang_card);
                                                            if (tPConstraintCardView3 != null) {
                                                                i10 = R.id.lang_title_tv;
                                                                TPListSectionView tPListSectionView2 = (TPListSectionView) d.a(view2, R.id.lang_title_tv);
                                                                if (tPListSectionView2 != null) {
                                                                    i10 = R.id.lang_tv;
                                                                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view2, R.id.lang_tv);
                                                                    if (tPTwoLineItemView2 != null) {
                                                                        i10 = R.id.nested_scroll_view;
                                                                        NestedScrollView nestedScrollView = (NestedScrollView) d.a(view2, R.id.nested_scroll_view);
                                                                        if (nestedScrollView != null) {
                                                                            i10 = R.id.sounds_ding;
                                                                            TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.sounds_ding);
                                                                            if (tPSingleLineItemView2 != null) {
                                                                                i10 = R.id.sounds_ding_card;
                                                                                TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.sounds_ding_card);
                                                                                if (tPConstraintCardView4 != null) {
                                                                                    i10 = R.id.sounds_ding_tip;
                                                                                    TextView textView6 = (TextView) d.a(view2, R.id.sounds_ding_tip);
                                                                                    if (textView6 != null) {
                                                                                        i10 = R.id.sounds_dong;
                                                                                        TPSingleLineItemView tPSingleLineItemView3 = (TPSingleLineItemView) d.a(view2, R.id.sounds_dong);
                                                                                        if (tPSingleLineItemView3 != null) {
                                                                                            i10 = R.id.sounds_dong_card;
                                                                                            TPConstraintCardView tPConstraintCardView5 = (TPConstraintCardView) d.a(view2, R.id.sounds_dong_card);
                                                                                            if (tPConstraintCardView5 != null) {
                                                                                                i10 = R.id.sounds_dong_tip;
                                                                                                TextView textView7 = (TextView) d.a(view2, R.id.sounds_dong_tip);
                                                                                                if (textView7 != null) {
                                                                                                    i10 = R.id.sounds_title_tv;
                                                                                                    TPListSectionView tPListSectionView3 = (TPListSectionView) d.a(view2, R.id.sounds_title_tv);
                                                                                                    if (tPListSectionView3 != null) {
                                                                                                        return new b0((ConstraintLayout) view2, textView, textView2, button, group, tPSingleLineItemView, tPConstraintCardView, textView3, group2, tPTwoLineItemView, tPConstraintCardView2, textView4, tPListSectionView, textView5, tPConstraintCardView3, tPListSectionView2, tPTwoLineItemView2, nestedScrollView, tPSingleLineItemView2, tPConstraintCardView4, textView6, tPSingleLineItemView3, tPConstraintCardView5, textView7, tPListSectionView3);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static b0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_avs_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80614a;
    }
}
