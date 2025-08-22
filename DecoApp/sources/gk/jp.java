package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class jp implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f83036a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTwoLineItemView f83037b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f83038c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f83039d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f83040e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f83041f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTwoLineItemView f83042g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f83043h;

    private jp(@NonNull NestedScrollView nestedScrollView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTwoLineItemView tPTwoLineItemView4, @NonNull TPTwoLineItemView tPTwoLineItemView5, @NonNull TPTwoLineItemView tPTwoLineItemView6, @NonNull TPTwoLineItemView tPTwoLineItemView7) {
        this.f83036a = nestedScrollView;
        this.f83037b = tPTwoLineItemView;
        this.f83038c = tPTwoLineItemView2;
        this.f83039d = tPTwoLineItemView3;
        this.f83040e = tPTwoLineItemView4;
        this.f83041f = tPTwoLineItemView5;
        this.f83042g = tPTwoLineItemView6;
        this.f83043h = tPTwoLineItemView7;
    }

    @NonNull
    public static jp a(@NonNull View view) {
        int i10 = R.id.profile_apn;
        TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.profile_apn);
        if (tPTwoLineItemView != null) {
            i10 = R.id.profile_apn_type;
            TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.profile_apn_type);
            if (tPTwoLineItemView2 != null) {
                i10 = R.id.profile_authentication_type;
                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.profile_authentication_type);
                if (tPTwoLineItemView3 != null) {
                    i10 = R.id.profile_name;
                    TPTwoLineItemView tPTwoLineItemView4 = (TPTwoLineItemView) d.a(view, R.id.profile_name);
                    if (tPTwoLineItemView4 != null) {
                        i10 = R.id.profile_password;
                        TPTwoLineItemView tPTwoLineItemView5 = (TPTwoLineItemView) d.a(view, R.id.profile_password);
                        if (tPTwoLineItemView5 != null) {
                            i10 = R.id.profile_pdp_type;
                            TPTwoLineItemView tPTwoLineItemView6 = (TPTwoLineItemView) d.a(view, R.id.profile_pdp_type);
                            if (tPTwoLineItemView6 != null) {
                                i10 = R.id.profile_username;
                                TPTwoLineItemView tPTwoLineItemView7 = (TPTwoLineItemView) d.a(view, R.id.profile_username);
                                if (tPTwoLineItemView7 != null) {
                                    return new jp((NestedScrollView) view, tPTwoLineItemView, tPTwoLineItemView2, tPTwoLineItemView3, tPTwoLineItemView4, tPTwoLineItemView5, tPTwoLineItemView6, tPTwoLineItemView7);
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
    public static jp c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static jp d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_isp_cpe_profile, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f83036a;
    }
}
