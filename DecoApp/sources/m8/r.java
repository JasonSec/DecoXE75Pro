package m8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.report.c;
import com.tplink.design.button.TPUnderlineButton;
import com.tplink.design.card.TPConstraintCardView;
import t1.c;
import t1.d;

public final class r implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f48783a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f48784b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f48785c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f48786d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPUnderlineButton f48787e;

    private r(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull RecyclerView recyclerView, @NonNull TextView textView2, @NonNull TPUnderlineButton tPUnderlineButton) {
        this.f48783a = tPConstraintCardView;
        this.f48784b = textView;
        this.f48785c = recyclerView;
        this.f48786d = textView2;
        this.f48787e = tPUnderlineButton;
    }

    @NonNull
    public static r a(@NonNull View view) {
        int i10 = c.e.network_new_device_title;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.e.new_device_list_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
            if (recyclerView != null) {
                i10 = c.e.new_device_tip;
                TextView textView2 = (TextView) d.a(view, i10);
                if (textView2 != null) {
                    i10 = c.e.show_all_device_btn;
                    TPUnderlineButton tPUnderlineButton = (TPUnderlineButton) d.a(view, i10);
                    if (tPUnderlineButton != null) {
                        return new r((TPConstraintCardView) view, textView, recyclerView, textView2, tPUnderlineButton);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static r d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.f.layout_home_care_avira_report_new_device, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f48783a;
    }
}
