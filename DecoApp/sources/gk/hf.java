package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class hf implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f82435a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageView f82436b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f82437c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f82438d;

    private hf(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull RecyclerView recyclerView) {
        this.f82435a = tPConstraintCardView;
        this.f82436b = imageView;
        this.f82437c = textView;
        this.f82438d = recyclerView;
    }

    @NonNull
    public static hf a(@NonNull View view) {
        int i10 = R.id.device_port_card_iv;
        ImageView imageView = (ImageView) d.a(view, R.id.device_port_card_iv);
        if (imageView != null) {
            i10 = R.id.device_port_card_title;
            TextView textView = (TextView) d.a(view, R.id.device_port_card_title);
            if (textView != null) {
                i10 = R.id.device_port_info_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.device_port_info_rv);
                if (recyclerView != null) {
                    return new hf((TPConstraintCardView) view, imageView, textView, recyclerView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static hf c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static hf d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_device_port_card, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f82435a;
    }
}
