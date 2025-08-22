package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class zr implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f86949a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Button f86950b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextView f86951c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f86952d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final RecyclerView f86953e;

    private zr(@NonNull ConstraintLayout constraintLayout, @NonNull Button button, @NonNull TPTextView tPTextView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView) {
        this.f86949a = constraintLayout;
        this.f86950b = button;
        this.f86951c = tPTextView;
        this.f86952d = tPConstraintCardView;
        this.f86953e = recyclerView;
    }

    @NonNull
    public static zr a(@NonNull View view) {
        int i10 = R.id.reboot_btn;
        Button button = (Button) d.a(view, R.id.reboot_btn);
        if (button != null) {
            i10 = R.id.reboot_device_title;
            TPTextView tPTextView = (TPTextView) d.a(view, R.id.reboot_device_title);
            if (tPTextView != null) {
                i10 = R.id.select_deco_card;
                TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.select_deco_card);
                if (tPConstraintCardView != null) {
                    i10 = R.id.select_deco_rv;
                    RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.select_deco_rv);
                    if (recyclerView != null) {
                        return new zr((ConstraintLayout) view, button, tPTextView, tPConstraintCardView, recyclerView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static zr c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static zr d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_reboot_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f86949a;
    }
}
