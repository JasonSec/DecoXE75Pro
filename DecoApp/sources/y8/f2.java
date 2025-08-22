package y8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.smart.onboarding.c;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class f2 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f52874a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TPConstraintCardView f52875b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f52876c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final Button f52877d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f52878e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TextView f52879f;

    private f2(@NonNull ConstraintLayout constraintLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull Button button, @NonNull TextView textView, @NonNull TextView textView2) {
        this.f52874a = constraintLayout;
        this.f52875b = tPConstraintCardView;
        this.f52876c = recyclerView;
        this.f52877d = button;
        this.f52878e = textView;
        this.f52879f = textView2;
    }

    @NonNull
    public static f2 a(@NonNull View view) {
        int i10 = c.d.multi_device_Cv;
        TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
        if (tPConstraintCardView != null) {
            i10 = c.d.multi_device_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.d.setup_btn;
                Button button = (Button) d.a(view, i10);
                if (button != null) {
                    i10 = c.d.tss_content;
                    TextView textView = (TextView) d.a(view, i10);
                    if (textView != null) {
                        i10 = c.d.tss_title;
                        TextView textView2 = (TextView) d.a(view, i10);
                        if (textView2 != null) {
                            return new f2((ConstraintLayout) view, tPConstraintCardView, recyclerView, button, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static f2 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static f2 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.mp_iot_sheet_iot_multi_tss_devices, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f52874a;
    }
}
