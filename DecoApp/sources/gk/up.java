package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class up implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85768a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f85769b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85770c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f85771d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPConstraintCardView f85772e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f85773f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f85774g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f85775h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPConstraintCardView f85776i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPListSectionView f85777j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPConstraintCardView f85778k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final TPSingleLineItemView f85779l;

    private up(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TextView textView2, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPConstraintCardView tPConstraintCardView3, @NonNull TPListSectionView tPListSectionView, @NonNull TPConstraintCardView tPConstraintCardView4, @NonNull TPSingleLineItemView tPSingleLineItemView) {
        this.f85768a = constraintLayout;
        this.f85769b = tPConstraintCardView;
        this.f85770c = textView;
        this.f85771d = tPTwoLineItemView;
        this.f85772e = tPConstraintCardView2;
        this.f85773f = textView2;
        this.f85774g = tPTwoLineItemView2;
        this.f85775h = tPTwoLineItemView3;
        this.f85776i = tPConstraintCardView3;
        this.f85777j = tPListSectionView;
        this.f85778k = tPConstraintCardView4;
        this.f85779l = tPSingleLineItemView;
    }

    @NonNull
    public static up a(@NonNull View view) {
        int i10 = R.id.device_settings_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.device_settings_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.device_settings_tip_tv;
            TextView textView = (TextView) d.a(view, R.id.device_settings_tip_tv);
            if (textView != null) {
                i10 = R.id.device_settings_tw;
                TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.device_settings_tw);
                if (tPTwoLineItemView != null) {
                    i10 = R.id.homeshield_features_card;
                    TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.homeshield_features_card);
                    if (tPConstraintCardView2 != null) {
                        i10 = R.id.homeshield_features_tip_tv;
                        TextView textView2 = (TextView) d.a(view, R.id.homeshield_features_tip_tv);
                        if (textView2 != null) {
                            i10 = R.id.homeshield_features_tw;
                            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.homeshield_features_tw);
                            if (tPTwoLineItemView2 != null) {
                                i10 = R.id.manager_info_owner;
                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.manager_info_owner);
                                if (tPTwoLineItemView3 != null) {
                                    i10 = R.id.manager_info_owner_card;
                                    TPConstraintCardView tPConstraintCardView3 = (TPConstraintCardView) d.a(view, R.id.manager_info_owner_card);
                                    if (tPConstraintCardView3 != null) {
                                        i10 = R.id.permission_info_tv;
                                        TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.permission_info_tv);
                                        if (tPListSectionView != null) {
                                            i10 = R.id.remove_manager_card;
                                            TPConstraintCardView tPConstraintCardView4 = (TPConstraintCardView) d.a(view, R.id.remove_manager_card);
                                            if (tPConstraintCardView4 != null) {
                                                i10 = R.id.remove_manager_tw;
                                                TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view, R.id.remove_manager_tw);
                                                if (tPSingleLineItemView != null) {
                                                    return new up((ConstraintLayout) view, tPConstraintCardView, textView, tPTwoLineItemView, tPConstraintCardView2, textView2, tPTwoLineItemView2, tPTwoLineItemView3, tPConstraintCardView3, tPListSectionView, tPConstraintCardView4, tPSingleLineItemView);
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
    public static up c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static up d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_manager_settings, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85768a;
    }
}
