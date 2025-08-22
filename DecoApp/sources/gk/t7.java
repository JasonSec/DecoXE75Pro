package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentContainerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextViewDrawable;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class t7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85441a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f85442b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f85443c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f85444d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f85445e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85446f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f85447g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TextView f85448h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f85449i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final FragmentContainerView f85450j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final Group f85451k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPConstraintCardView f85452l;

    private t7(@NonNull ConstraintLayout constraintLayout, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull FragmentContainerView fragmentContainerView, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView) {
        this.f85441a = constraintLayout;
        this.f85442b = tPTwoLineItemView;
        this.f85443c = tPTextViewDrawable;
        this.f85444d = tPTextViewDrawable2;
        this.f85445e = tPTwoLineItemView2;
        this.f85446f = textView;
        this.f85447g = tPTwoLineItemView3;
        this.f85448h = textView2;
        this.f85449i = textView3;
        this.f85450j = fragmentContainerView;
        this.f85451k = group;
        this.f85452l = tPConstraintCardView;
    }

    @NonNull
    public static t7 a(@NonNull View view) {
        int i10 = R.id.bandwidth_160_select;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.bandwidth_160_select);
        if (tPTwoLineItemView != null) {
            i10 = R.id.bandwidth_240_content1;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, R.id.bandwidth_240_content1);
            if (tPTextViewDrawable != null) {
                i10 = R.id.bandwidth_240_content2;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, R.id.bandwidth_240_content2);
                if (tPTextViewDrawable2 != null) {
                    i10 = R.id.bandwidth_240_select;
                    TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.bandwidth_240_select);
                    if (tPTwoLineItemView2 != null) {
                        i10 = R.id.bandwidth_240_title_tv;
                        TextView textView = (TextView) d.a(view, R.id.bandwidth_240_title_tv);
                        if (textView != null) {
                            i10 = R.id.bandwidth_80_select;
                            TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.bandwidth_80_select);
                            if (tPTwoLineItemView3 != null) {
                                i10 = R.id.bandwidth_auto_tips_tv;
                                TextView textView2 = (TextView) d.a(view, R.id.bandwidth_auto_tips_tv);
                                if (textView2 != null) {
                                    i10 = R.id.bandwidth_ca_tv;
                                    TextView textView3 = (TextView) d.a(view, R.id.bandwidth_ca_tv);
                                    if (textView3 != null) {
                                        i10 = R.id.status_fcv;
                                        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view, R.id.status_fcv);
                                        if (fragmentContainerView != null) {
                                            i10 = R.id.width_240_tip_group;
                                            Group group = (Group) d.a(view, R.id.width_240_tip_group);
                                            if (group != null) {
                                                i10 = R.id.wireless_detail_channel_width_card;
                                                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.wireless_detail_channel_width_card);
                                                if (tPConstraintCardView != null) {
                                                    return new t7((ConstraintLayout) view, tPTwoLineItemView, tPTextViewDrawable, tPTextViewDrawable2, tPTwoLineItemView2, textView, tPTwoLineItemView3, textView2, textView3, fragmentContainerView, group, tPConstraintCardView);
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
    public static t7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static t7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_bandwidth_switch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85441a;
    }
}
