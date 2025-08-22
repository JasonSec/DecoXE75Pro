package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.blank.TPBlankView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class w7 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86103a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f86104b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f86105c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f86106d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f86107e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f86108f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f86109g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f86110h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TextView f86111i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final ConstraintLayout f86112j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final RecyclerView f86113k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPListSectionView f86114l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final TPBlankView f86115m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final FragmentContainerView f86116n;

    private w7(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView5, @NonNull ConstraintLayout constraintLayout2, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView, @NonNull TPBlankView tPBlankView, @NonNull FragmentContainerView fragmentContainerView) {
        this.f86103a = constraintLayout;
        this.f86104b = textView;
        this.f86105c = textView2;
        this.f86106d = textView3;
        this.f86107e = textView4;
        this.f86108f = tPConstraintCardView;
        this.f86109g = tPTwoLineItemView;
        this.f86110h = tPConstraintCardView2;
        this.f86111i = textView5;
        this.f86112j = constraintLayout2;
        this.f86113k = recyclerView;
        this.f86114l = tPListSectionView;
        this.f86115m = tPBlankView;
        this.f86116n = fragmentContainerView;
    }

    @NonNull
    public static w7 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.bandwidth_afc_tv;
        TextView textView = (TextView) d.a(view2, R.id.bandwidth_afc_tv);
        if (textView != null) {
            i10 = R.id.bandwidth_ca_tv;
            TextView textView2 = (TextView) d.a(view2, R.id.bandwidth_ca_tv);
            if (textView2 != null) {
                i10 = R.id.channel_adjust_content;
                TextView textView3 = (TextView) d.a(view2, R.id.channel_adjust_content);
                if (textView3 != null) {
                    i10 = R.id.channel_auto_content;
                    TextView textView4 = (TextView) d.a(view2, R.id.channel_auto_content);
                    if (textView4 != null) {
                        i10 = R.id.channel_ccv;
                        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.channel_ccv);
                        if (tPConstraintCardView != null) {
                            i10 = R.id.channel_item;
                            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view2, R.id.channel_item);
                            if (tPTwoLineItemView != null) {
                                i10 = R.id.channel_width_ccv;
                                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view2, R.id.channel_width_ccv);
                                if (tPConstraintCardView2 != null) {
                                    i10 = R.id.channel_width_down_content;
                                    TextView textView5 = (TextView) d.a(view2, R.id.channel_width_down_content);
                                    if (textView5 != null) {
                                        i10 = R.id.channel_width_group;
                                        ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.channel_width_group);
                                        if (constraintLayout != null) {
                                            i10 = R.id.channel_width_rv;
                                            RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.channel_width_rv);
                                            if (recyclerView != null) {
                                                i10 = R.id.channel_width_subtitle;
                                                TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.channel_width_subtitle);
                                                if (tPListSectionView != null) {
                                                    i10 = R.id.loading_view;
                                                    TPBlankView tPBlankView = (TPBlankView) d.a(view2, R.id.loading_view);
                                                    if (tPBlankView != null) {
                                                        i10 = R.id.status_fcv;
                                                        FragmentContainerView fragmentContainerView = (FragmentContainerView) d.a(view2, R.id.status_fcv);
                                                        if (fragmentContainerView != null) {
                                                            return new w7((ConstraintLayout) view2, textView, textView2, textView3, textView4, tPConstraintCardView, tPTwoLineItemView, tPConstraintCardView2, textView5, constraintLayout, recyclerView, tPListSectionView, tPBlankView, fragmentContainerView);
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
    public static w7 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static w7 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_wireless_channelwidth_switch, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86103a;
    }
}
