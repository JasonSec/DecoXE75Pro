package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class rl implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85037a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85038b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPSingleLineItemView f85039c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f85040d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Group f85041e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPConstraintCardView f85042f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f85043g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPConstraintCardView f85044h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f85045i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPConstraintCardView f85046j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPTextField f85047k;

    private rl(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TPTextField tPTextField, @NonNull Group group, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField2, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPTextField tPTextField3, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPTextField tPTextField4) {
        this.f85037a = constraintLayout;
        this.f85038b = tPConstraintCardView;
        this.f85039c = tPSingleLineItemView;
        this.f85040d = tPTextField;
        this.f85041e = group;
        this.f85042f = tPConstraintCardView2;
        this.f85043g = tPTextField2;
        this.f85044h = tPConstraintCardView3;
        this.f85045i = tPTextField3;
        this.f85046j = tPConstraintCardView4;
        this.f85047k = tPTextField4;
    }

    @NonNull
    public static rl a(@NonNull View view) {
        int i10 = R.id.ipv6_6rd_auto_config_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.ipv6_6rd_auto_config_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.ipv6_6rd_auto_config_item;
            TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.ipv6_6rd_auto_config_item);
            if (tPSingleLineItemView != null) {
                i10 = R.id.ipv6_6rd_ipv4_mask_length_input;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.ipv6_6rd_ipv4_mask_length_input);
                if (tPTextField != null) {
                    i10 = R.id.ipv6_6rd_manual_group;
                    Group group = (Group) d.a(view, R.id.ipv6_6rd_manual_group);
                    if (group != null) {
                        i10 = R.id.ipv6_6rd_prefix_card;
                        TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.ipv6_6rd_prefix_card);
                        if (tPConstraintCardView2 != null) {
                            i10 = R.id.ipv6_6rd_prefix_input;
                            TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.ipv6_6rd_prefix_input);
                            if (tPTextField2 != null) {
                                i10 = R.id.ipv6_6rd_prefix_length_card;
                                TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.ipv6_6rd_prefix_length_card);
                                if (tPConstraintCardView3 != null) {
                                    i10 = R.id.ipv6_6rd_prefix_length_input;
                                    TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.ipv6_6rd_prefix_length_input);
                                    if (tPTextField3 != null) {
                                        i10 = R.id.ipv6_6rd_relay_ipv4_card;
                                        TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view, R.id.ipv6_6rd_relay_ipv4_card);
                                        if (tPConstraintCardView4 != null) {
                                            i10 = R.id.ipv6_6rd_relay_ipv4_input;
                                            TPTextField tPTextField4 = (TPTextField) d.a(view, R.id.ipv6_6rd_relay_ipv4_input);
                                            if (tPTextField4 != null) {
                                                return new rl((ConstraintLayout) view, tPConstraintCardView, tPSingleLineItemView, tPTextField, group, tPConstraintCardView2, tPTextField2, tPConstraintCardView3, tPTextField3, tPConstraintCardView4, tPTextField4);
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
    public static rl c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static rl d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.layout_wan_setting_ipv6_6rd, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85037a;
    }
}
