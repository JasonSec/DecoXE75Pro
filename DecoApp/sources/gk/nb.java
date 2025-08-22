package gk;

import a7.g;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.text.TPTextView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class nb implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f83887a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final ImageButton f83888b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final MaterialCardView f83889c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f83890d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TextView f83891e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextView f83892f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final g f83893g;

    private nb(@NonNull ConstraintLayout constraintLayout, @NonNull ImageButton imageButton, @NonNull MaterialCardView materialCardView, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull TPTextView tPTextView, @NonNull g gVar) {
        this.f83887a = constraintLayout;
        this.f83888b = imageButton;
        this.f83889c = materialCardView;
        this.f83890d = recyclerView;
        this.f83891e = textView;
        this.f83892f = tPTextView;
        this.f83893g = gVar;
    }

    @NonNull
    public static nb a(@NonNull View view) {
        int i10 = R.id.connect_btn;
        ImageButton imageButton = (ImageButton) d.a(view, R.id.connect_btn);
        if (imageButton != null) {
            i10 = R.id.location_cv;
            MaterialCardView materialCardView = (MaterialCardView) d.a(view, R.id.location_cv);
            if (materialCardView != null) {
                i10 = R.id.location_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.location_rv);
                if (recyclerView != null) {
                    i10 = R.id.tips_tv;
                    TextView textView = (TextView) d.a(view, R.id.tips_tv);
                    if (textView != null) {
                        i10 = R.id.title_tv;
                        TPTextView tPTextView = (TPTextView) d.a(view, R.id.title_tv);
                        if (tPTextView != null) {
                            i10 = R.id.toolbar;
                            View a10 = d.a(view, R.id.toolbar);
                            if (a10 != null) {
                                return new nb((ConstraintLayout) view, imageButton, materialCardView, recyclerView, textView, tPTextView, g.a(a10));
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static nb c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static nb d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.fragment_mesh_onboarding_device_setting, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f83887a;
    }
}
