package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class v0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f85822a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f85823b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f85824c;

    private v0(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f85822a = linearLayout;
        this.f85823b = recyclerView;
        this.f85824c = textView;
    }

    @NonNull
    public static v0 a(@NonNull View view) {
        int i10 = R.id.cell_lock_setting_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.cell_lock_setting_rv);
        if (recyclerView != null) {
            i10 = R.id.cell_lock_setting_tip_tv;
            TextView textView = (TextView) d.a(view, R.id.cell_lock_setting_tip_tv);
            if (textView != null) {
                return new v0((LinearLayout) view, recyclerView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static v0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static v0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_cell_lock_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f85822a;
    }
}
