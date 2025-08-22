package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class c0 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f80868a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final RecyclerView f80869b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f80870c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TextView f80871d;

    private c0(@NonNull ConstraintLayout constraintLayout, @NonNull RecyclerView recyclerView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TextView textView) {
        this.f80868a = constraintLayout;
        this.f80869b = recyclerView;
        this.f80870c = tPConstraintCardView;
        this.f80871d = textView;
    }

    @NonNull
    public static c0 a(@NonNull View view) {
        int i10 = R.id.avs_voice_lang_rv;
        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.avs_voice_lang_rv);
        if (recyclerView != null) {
            i10 = R.id.avs_voice_lang_rv_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.avs_voice_lang_rv_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.avs_voice_lang_tip_tv;
                TextView textView = (TextView) d.a(view, R.id.avs_voice_lang_tip_tv);
                if (textView != null) {
                    return new c0((ConstraintLayout) view, recyclerView, tPConstraintCardView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static c0 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_avs_device_voice_lang, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f80868a;
    }
}
