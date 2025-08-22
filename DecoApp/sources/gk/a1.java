package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class a1 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80391a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ConstraintLayout f80392b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final Group f80393c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f80394d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f80395e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f80396f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f80397g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final ImageView f80398h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final ImageView f80399i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f80400j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TextView f80401k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final ImageView f80402l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPConstraintCardView f80403m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPConstraintCardView f80404n;
    @NonNull

    /* renamed from: o  reason: collision with root package name */
    public final TPSingleLineItemView f80405o;
    @NonNull

    /* renamed from: p  reason: collision with root package name */
    public final TextView f80406p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    public final TextView f80407q;
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    public final TPConstraintCardView f80408r;
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    public final TPSingleLineItemView f80409s;
    @NonNull

    /* renamed from: t  reason: collision with root package name */
    public final g f80410t;
    @NonNull

    /* renamed from: u  reason: collision with root package name */
    public final TPListSectionView f80411u;

    private a1(@NonNull ConstraintLayout constraintLayout, @NonNull ConstraintLayout constraintLayout2, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ImageView imageView4, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView2, @NonNull g gVar, @NonNull TPListSectionView tPListSectionView) {
        this.f80391a = constraintLayout;
        this.f80392b = constraintLayout2;
        this.f80393c = group;
        this.f80394d = tPConstraintCardView;
        this.f80395e = imageView;
        this.f80396f = textView;
        this.f80397g = textView2;
        this.f80398h = imageView2;
        this.f80399i = imageView3;
        this.f80400j = textView3;
        this.f80401k = textView4;
        this.f80402l = imageView4;
        this.f80403m = tPConstraintCardView2;
        this.f80404n = tPConstraintCardView3;
        this.f80405o = tPSingleLineItemView;
        this.f80406p = textView5;
        this.f80407q = textView6;
        this.f80408r = tPConstraintCardView4;
        this.f80409s = tPSingleLineItemView2;
        this.f80410t = gVar;
        this.f80411u = tPListSectionView;
    }

    @NonNull
    public static a1 a(@NonNull View view) {
        View view2 = view;
        ConstraintLayout constraintLayout = (ConstraintLayout) view2;
        int i10 = R.id.allow_list_group;
        Group group = (Group) d.a(view2, R.id.allow_list_group);
        if (group != null) {
            i10 = R.id.allow_list_mode_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.allow_list_mode_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.allow_list_mode_iv;
                ImageView imageView = (ImageView) d.a(view2, R.id.allow_list_mode_iv);
                if (imageView != null) {
                    i10 = R.id.allow_list_mode_tip_tv;
                    TextView textView = (TextView) d.a(view2, R.id.allow_list_mode_tip_tv);
                    if (textView != null) {
                        i10 = R.id.allow_list_mode_tv;
                        TextView textView2 = (TextView) d.a(view2, R.id.allow_list_mode_tv);
                        if (textView2 != null) {
                            i10 = R.id.allow_mode_checkbox;
                            ImageView imageView2 = (ImageView) d.a(view2, R.id.allow_mode_checkbox);
                            if (imageView2 != null) {
                                i10 = R.id.block_list_mode_iv;
                                ImageView imageView3 = (ImageView) d.a(view2, R.id.block_list_mode_iv);
                                if (imageView3 != null) {
                                    i10 = R.id.block_list_mode_tip_tv;
                                    TextView textView3 = (TextView) d.a(view2, R.id.block_list_mode_tip_tv);
                                    if (textView3 != null) {
                                        i10 = R.id.block_list_mode_tv;
                                        TextView textView4 = (TextView) d.a(view2, R.id.block_list_mode_tv);
                                        if (textView4 != null) {
                                            i10 = R.id.block_mode_checkbox;
                                            ImageView imageView4 = (ImageView) d.a(view2, R.id.block_mode_checkbox);
                                            if (imageView4 != null) {
                                                i10 = R.id.blocked_list_mode_card;
                                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.blocked_list_mode_card);
                                                if (tPConstraintCardView2 != null) {
                                                    i10 = R.id.guest_network_switch_ccv;
                                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view2, R.id.guest_network_switch_ccv);
                                                    if (tPConstraintCardView3 != null) {
                                                        i10 = R.id.guest_network_switch_lv;
                                                        TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.guest_network_switch_lv);
                                                        if (tPSingleLineItemView != null) {
                                                            i10 = R.id.guest_network_tip_tv;
                                                            TextView textView5 = (TextView) d.a(view2, R.id.guest_network_tip_tv);
                                                            if (textView5 != null) {
                                                                i10 = R.id.new_device_notify_enable_tip_tv;
                                                                TextView textView6 = (TextView) d.a(view2, R.id.new_device_notify_enable_tip_tv);
                                                                if (textView6 != null) {
                                                                    i10 = R.id.new_device_notify_switch_ccv;
                                                                    TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view2, R.id.new_device_notify_switch_ccv);
                                                                    if (tPConstraintCardView4 != null) {
                                                                        i10 = R.id.new_device_notify_switch_lv;
                                                                        TPSingleLineItemView tPSingleLineItemView2 = (TPSingleLineItemView) d.a(view2, R.id.new_device_notify_switch_lv);
                                                                        if (tPSingleLineItemView2 != null) {
                                                                            i10 = R.id.toolbar;
                                                                            View a10 = d.a(view2, R.id.toolbar);
                                                                            if (a10 != null) {
                                                                                g a11 = g.a(a10);
                                                                                i10 = R.id.white_list_sv;
                                                                                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.white_list_sv);
                                                                                if (tPListSectionView != null) {
                                                                                    return new a1(constraintLayout, constraintLayout, group, tPConstraintCardView, imageView, textView, textView2, imageView2, imageView3, textView3, textView4, imageView4, tPConstraintCardView2, tPConstraintCardView3, tPSingleLineItemView, textView5, textView6, tPConstraintCardView4, tPSingleLineItemView2, a11, tPListSectionView);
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
        View inflate = layoutInflater.inflate(R.layout.activity_client_access_mode, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80391a;
    }
}
