package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import com.tplink.tpm5.R;
import t1.c;
import t1.d;

public final class p3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ConstraintLayout f84338a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f84339b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f84340c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f84341d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f84342e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f84343f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f84344g;

    private p3(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView) {
        this.f84338a = constraintLayout;
        this.f84339b = textView;
        this.f84340c = tPConstraintCardView;
        this.f84341d = tPConstraintCardView2;
        this.f84342e = imageView;
        this.f84343f = recyclerView;
        this.f84344g = tPListSectionView;
    }

    @NonNull
    public static p3 a(@NonNull View view) {
        int i10 = R.id.device_iptv_combo_tv;
        TextView textView = (TextView) d.a(view, R.id.device_iptv_combo_tv);
        if (textView != null) {
            i10 = R.id.device_port_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, R.id.device_port_card);
            if (tPConstraintCardView != null) {
                i10 = R.id.device_port_illustration_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, R.id.device_port_illustration_card);
                if (tPConstraintCardView2 != null) {
                    i10 = R.id.device_port_iv;
                    ImageView imageView = (ImageView) d.a(view, R.id.device_port_iv);
                    if (imageView != null) {
                        i10 = R.id.device_port_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, R.id.device_port_rv);
                        if (recyclerView != null) {
                            i10 = R.id.device_port_sv;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, R.id.device_port_sv);
                            if (tPListSectionView != null) {
                                return new p3((ConstraintLayout) view, textView, tPConstraintCardView, tPConstraintCardView2, imageView, recyclerView, tPListSectionView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static p3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static p3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_iptv_port, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ConstraintLayout getRoot() {
        return this.f84338a;
    }
}
