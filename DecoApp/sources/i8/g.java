package i8;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import androidx.core.widget.NestedScrollView;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.design.text.TPTextViewDrawable;
import org.libpag.PAGView;
import t1.c;
import t1.d;

public final class g implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final NestedScrollView f48025a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final Group f48026b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPTextViewDrawable f48027c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final TPTextViewDrawable f48028d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPTextViewDrawable f48029e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final TPTextViewDrawable f48030f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final Group f48031g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final TPTextViewDrawable f48032h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPTextViewDrawable f48033i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TPTextViewDrawable f48034j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final PAGView f48035k;

    private g(@NonNull NestedScrollView nestedScrollView, @NonNull Group group, @NonNull TPTextViewDrawable tPTextViewDrawable, @NonNull TPTextViewDrawable tPTextViewDrawable2, @NonNull TPTextViewDrawable tPTextViewDrawable3, @NonNull TPTextViewDrawable tPTextViewDrawable4, @NonNull Group group2, @NonNull TPTextViewDrawable tPTextViewDrawable5, @NonNull TPTextViewDrawable tPTextViewDrawable6, @NonNull TPTextViewDrawable tPTextViewDrawable7, @NonNull PAGView pAGView) {
        this.f48025a = nestedScrollView;
        this.f48026b = group;
        this.f48027c = tPTextViewDrawable;
        this.f48028d = tPTextViewDrawable2;
        this.f48029e = tPTextViewDrawable3;
        this.f48030f = tPTextViewDrawable4;
        this.f48031g = group2;
        this.f48032h = tPTextViewDrawable5;
        this.f48033i = tPTextViewDrawable6;
        this.f48034j = tPTextViewDrawable7;
        this.f48035k = pAGView;
    }

    @NonNull
    public static g a(@NonNull View view) {
        int i10 = c.C0331c.android_guide_group;
        Group group = (Group) d.a(view, i10);
        if (group != null) {
            i10 = c.C0331c.android_tip1;
            TPTextViewDrawable tPTextViewDrawable = (TPTextViewDrawable) d.a(view, i10);
            if (tPTextViewDrawable != null) {
                i10 = c.C0331c.android_tip2;
                TPTextViewDrawable tPTextViewDrawable2 = (TPTextViewDrawable) d.a(view, i10);
                if (tPTextViewDrawable2 != null) {
                    i10 = c.C0331c.android_tip3;
                    TPTextViewDrawable tPTextViewDrawable3 = (TPTextViewDrawable) d.a(view, i10);
                    if (tPTextViewDrawable3 != null) {
                        i10 = c.C0331c.android_tip4;
                        TPTextViewDrawable tPTextViewDrawable4 = (TPTextViewDrawable) d.a(view, i10);
                        if (tPTextViewDrawable4 != null) {
                            i10 = c.C0331c.ios_guide_group;
                            Group group2 = (Group) d.a(view, i10);
                            if (group2 != null) {
                                i10 = c.C0331c.ios_tip1;
                                TPTextViewDrawable tPTextViewDrawable5 = (TPTextViewDrawable) d.a(view, i10);
                                if (tPTextViewDrawable5 != null) {
                                    i10 = c.C0331c.ios_tip2;
                                    TPTextViewDrawable tPTextViewDrawable6 = (TPTextViewDrawable) d.a(view, i10);
                                    if (tPTextViewDrawable6 != null) {
                                        i10 = c.C0331c.ios_tip3;
                                        TPTextViewDrawable tPTextViewDrawable7 = (TPTextViewDrawable) d.a(view, i10);
                                        if (tPTextViewDrawable7 != null) {
                                            i10 = c.C0331c.page_view;
                                            PAGView pAGView = (PAGView) d.a(view, i10);
                                            if (pAGView != null) {
                                                return new g((NestedScrollView) view, group, tPTextViewDrawable, tPTextViewDrawable2, tPTextViewDrawable3, tPTextViewDrawable4, group2, tPTextViewDrawable5, tPTextViewDrawable6, tPTextViewDrawable7, pAGView);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static g c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static g d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(c.d.fragment_kid_shield_location_access, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public NestedScrollView getRoot() {
        return this.f48025a;
    }
}
