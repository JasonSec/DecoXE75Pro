package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPTwoLineItemView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class ss implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f85344a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f85345b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f85346c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f85347d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTwoLineItemView f85348e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTwoLineItemView f85349f;

    private ss(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPTwoLineItemView tPTwoLineItemView, @NonNull TPTwoLineItemView tPTwoLineItemView2) {
        this.f85344a = constraintLayout;
        this.f85345b = button;
        this.f85346c = tPTextView;
        this.f85347d = tPConstraintCardView;
        this.f85348e = tPTwoLineItemView;
        this.f85349f = tPTwoLineItemView2;
    }

    @NonNull
    public static ss a(@NonNull View view) {
        int i10 = R.id.sync_btn;
        Button button = (Button) d.a(view, R.id.sync_btn);
        if (button != null) {
            i10 = R.id.sync_title;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.sync_title);
            if (tPTextView != null) {
                i10 = R.id.sync_wifi_cv;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.sync_wifi_cv);
                if (tPConstraintCardView != null) {
                    i10 = R.id.wireless_password;
                    TPTwoLineItemView tPTwoLineItemView = (TPTwoLineItemView) d.a(view, R.id.wireless_password);
                    if (tPTwoLineItemView != null) {
                        i10 = R.id.wireless_ssid;
                        TPTwoLineItemView tPTwoLineItemView2 = (TPTwoLineItemView) d.a(view, R.id.wireless_ssid);
                        if (tPTwoLineItemView2 != null) {
                            return new ss((ConstraintLayout) view, button, tPTextView, tPConstraintCardView, tPTwoLineItemView, tPTwoLineItemView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static ss c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static ss d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_sync_config_from_iot_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f85344a;
    }
}
