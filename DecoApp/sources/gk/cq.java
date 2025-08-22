package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class cq implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final LinearLayout f81113a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f81114b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final RecyclerView f81115c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f81116d;

    private cq(@NonNull LinearLayout linearLayout, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull TextView textView) {
        this.f81113a = linearLayout;
        this.f81114b = imageView;
        this.f81115c = recyclerView;
        this.f81116d = textView;
    }

    @NonNull
    public static cq a(@NonNull View view) {
        int i10 = R.id.port_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.port_iv);
        if (imageView != null) {
            i10 = R.id.port_select_rv;
            RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.port_select_rv);
            if (recyclerView != null) {
                i10 = R.id.port_select_tips_tv;
                TextView textView = (TextView) d.a(view, R.id.port_select_tips_tv);
                if (textView != null) {
                    return new cq((LinearLayout) view, imageView, recyclerView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static cq c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static cq d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.sheet_mesh_ap_onboarding_iptv_port, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public LinearLayout getRoot() {
        return this.f81113a;
    }
}
