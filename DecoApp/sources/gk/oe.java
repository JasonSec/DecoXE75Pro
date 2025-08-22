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

public final class oe implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final TPConstraintCardView f84190a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84191b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TextView f84192c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f84193d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f84194e;

    private oe(@NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull RecyclerView recyclerView, @NonNull ImageView imageView) {
        this.f84190a = tPConstraintCardView;
        this.f84191b = textView;
        this.f84192c = textView2;
        this.f84193d = recyclerView;
        this.f84194e = imageView;
    }

    @NonNull
    public static oe a(@NonNull View view) {
        int i10 = R.id.alexa_skill_tv;
        TextView textView = (TextView) d.a(view, R.id.alexa_skill_tv);
        if (textView != null) {
            i10 = R.id.avs_example_note;
            TextView textView2 = (TextView) d.a(view, R.id.avs_example_note);
            if (textView2 != null) {
                i10 = R.id.example_content_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.example_content_rv);
                if (recyclerView != null) {
                    i10 = R.id.icon_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.icon_iv);
                    if (imageView != null) {
                        return new oe((TPConstraintCardView) view, textView, textView2, recyclerView, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static oe c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static oe d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.item_avs_example, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public TPConstraintCardView getRoot() {
        return this.f84190a;
    }
}
