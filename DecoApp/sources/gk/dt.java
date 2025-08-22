package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class dt implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f81427a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPTextField f81428b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTwoLineItemView f81429c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTwoLineItemView f81430d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final Button f81431e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextField f81432f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPTextField f81433g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTwoLineItemView f81434h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextField f81435i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final LinearLayout f81436j;

    private dt(@NonNull NestedScrollView nestedScrollView, @NonNull TPTextField tPTextField, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2, @NonNull Button button, @NonNull TPTextField tPTextField2, @NonNull TPTextField tPTextField3, @NonNull TPTwoLineItemView tPTwoLineItemView3, @NonNull TPTextField tPTextField4, @NonNull LinearLayout linearLayout) {
        this.f81427a = nestedScrollView;
        this.f81428b = tPTextField;
        this.f81429c = tPTwoLineItemView;
        this.f81430d = tPTwoLineItemView2;
        this.f81431e = button;
        this.f81432f = tPTextField2;
        this.f81433g = tPTextField3;
        this.f81434h = tPTwoLineItemView3;
        this.f81435i = tPTextField4;
        this.f81436j = linearLayout;
    }

    @NonNull
    public static dt a(@NonNull View view) {
        int i10 = R.id.profile_apn_edt;
        TPTextField tPTextField = (TPTextField) d.a(view, R.id.profile_apn_edt);
        if (tPTextField != null) {
            i10 = R.id.profile_apn_type;
            TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.profile_apn_type);
            if (tPTwoLineItemView != null) {
                i10 = R.id.profile_authentication_type;
                TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.profile_authentication_type);
                if (tPTwoLineItemView2 != null) {
                    i10 = R.id.profile_delete;
                    Button button = (Button) d.a(view, R.id.profile_delete);
                    if (button != null) {
                        i10 = R.id.profile_name_edt;
                        TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.profile_name_edt);
                        if (tPTextField2 != null) {
                            i10 = R.id.profile_password_edt;
                            TPTextField tPTextField3 = (TPTextField) d.a(view, R.id.profile_password_edt);
                            if (tPTextField3 != null) {
                                i10 = R.id.profile_pdp_type;
                                TPTwoLineItemView tPTwoLineItemView3 = (TPTwoLineItemView) d.a(view, R.id.profile_pdp_type);
                                if (tPTwoLineItemView3 != null) {
                                    i10 = R.id.profile_username_edt;
                                    TPTextField tPTextField4 = (TPTextField) d.a(view, R.id.profile_username_edt);
                                    if (tPTextField4 != null) {
                                        i10 = R.id.user_cpe_ll;
                                        LinearLayout linearLayout = (LinearLayout) d.a(view, R.id.user_cpe_ll);
                                        if (linearLayout != null) {
                                            return new dt((NestedScrollView) view, tPTextField, tPTwoLineItemView, tPTwoLineItemView2, button, tPTextField2, tPTextField3, tPTwoLineItemView3, tPTextField4, linearLayout);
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
    public static dt c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static dt d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_user_cpe_profile, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f81427a;
    }
}
