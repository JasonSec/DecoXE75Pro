package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextField;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class eu implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f81745a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f81746b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f81747c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextField f81748d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextField f81749e;

    private eu(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull TPTextField tPTextField, @NonNull TPTextField tPTextField2) {
        this.f81745a = constraintLayout;
        this.f81746b = tPConstraintCardView;
        this.f81747c = tPConstraintCardView2;
        this.f81748d = tPTextField;
        this.f81749e = tPTextField2;
    }

    @NonNull
    public static eu a(@NonNull View view) {
        int i10 = R.id.layout_guest_bandwidth_manually_download_card;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.layout_guest_bandwidth_manually_download_card);
        if (tPConstraintCardView != null) {
            i10 = R.id.layout_guest_bandwidth_manually_upload_card;
            TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.layout_guest_bandwidth_manually_upload_card);
            if (tPConstraintCardView2 != null) {
                i10 = R.id.manually_download;
                TPTextField tPTextField = (TPTextField) d.a(view, R.id.manually_download);
                if (tPTextField != null) {
                    i10 = R.id.manually_upload;
                    TPTextField tPTextField2 = (TPTextField) d.a(view, R.id.manually_upload);
                    if (tPTextField2 != null) {
                        return new eu((ConstraintLayout) view, tPConstraintCardView, tPConstraintCardView2, tPTextField, tPTextField2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static eu c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static eu d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_wireless_guest_bandwidth, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f81745a;
    }
}
