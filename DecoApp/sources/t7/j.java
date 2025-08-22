package t7;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.apps.feature.iptv.c;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.list.TPListSectionView;
import t1.c;
import t1.d;

public final class j implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f35041a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final TextView f35042b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f35043c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPConstraintCardView f35044d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final ImageView f35045e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final RecyclerView f35046f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TPListSectionView f35047g;

    private j(@NonNull NestedScrollView nestedScrollView, @NonNull TextView textView, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull TPConstraintCardView tPConstraintCardView2, @NonNull ImageView imageView, @NonNull RecyclerView recyclerView, @NonNull TPListSectionView tPListSectionView) {
        this.f35041a = nestedScrollView;
        this.f35042b = textView;
        this.f35043c = tPConstraintCardView;
        this.f35044d = tPConstraintCardView2;
        this.f35045e = imageView;
        this.f35046f = recyclerView;
        this.f35047g = tPListSectionView;
    }

    @NonNull
    public static j a(@NonNull View view) {
        int i10 = c.a.device_iptv_combo_tv;
        TextView textView = (TextView) d.a(view, i10);
        if (textView != null) {
            i10 = c.a.device_port_card;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view, i10);
            if (tPConstraintCardView != null) {
                i10 = c.a.device_port_illustration_card;
                TPConstraintCardView tPConstraintCardView2 = (TPConstraintCardView) d.a(view, i10);
                if (tPConstraintCardView2 != null) {
                    i10 = c.a.device_port_iv;
                    ImageView imageView = (ImageView) d.a(view, i10);
                    if (imageView != null) {
                        i10 = c.a.device_port_rv;
                        RecyclerView recyclerView = (RecyclerView) d.a(view, i10);
                        if (recyclerView != null) {
                            i10 = c.a.device_port_sv;
                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view, i10);
                            if (tPListSectionView != null) {
                                return new j((NestedScrollView) view, textView, tPConstraintCardView, tPConstraintCardView2, imageView, recyclerView, tPListSectionView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static j c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static j d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.b.mp_wl_fragment_iptv_port_select, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f35041a;
    }
}
