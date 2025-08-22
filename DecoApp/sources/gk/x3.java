package gk;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.card.MaterialCardView;
import com.tplink.design.card.TPConstraintCardView;
import com.tplink.design.layout.TPCollapsingToolbarLayout;
import com.tplink.design.list.TPListSectionView;
import com.tplink.design.list.TPSingleLineItemView;
import com.tplink.design.topbar.TPMaterialToolBar;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.more.camerasecurity.view.CameraTopologyView;
import com.tplink.tpm5.widget.ImmersiveCoordinatorLayout;
import t1.c;
import t1.d;

public final class x3 implements c {
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final ImmersiveCoordinatorLayout f86332a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    public final AppBarLayout f86333b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    public final TPConstraintCardView f86334c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    public final RecyclerView f86335d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    public final TPCollapsingToolbarLayout f86336e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    public final CameraTopologyView f86337f;
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final TextView f86338g;
    @NonNull

    /* renamed from: h  reason: collision with root package name */
    public final MaterialCardView f86339h;
    @NonNull

    /* renamed from: i  reason: collision with root package name */
    public final TPSingleLineItemView f86340i;
    @NonNull

    /* renamed from: j  reason: collision with root package name */
    public final TextView f86341j;
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final TPListSectionView f86342k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    public final View f86343l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    public final ConstraintLayout f86344m;
    @NonNull

    /* renamed from: n  reason: collision with root package name */
    public final TPMaterialToolBar f86345n;

    private x3(@NonNull ImmersiveCoordinatorLayout immersiveCoordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull TPConstraintCardView tPConstraintCardView, @NonNull RecyclerView recyclerView, @NonNull TPCollapsingToolbarLayout tPCollapsingToolbarLayout, @NonNull CameraTopologyView cameraTopologyView, @NonNull TextView textView, @NonNull MaterialCardView materialCardView, @NonNull TPSingleLineItemView tPSingleLineItemView, @NonNull TextView textView2, @NonNull TPListSectionView tPListSectionView, @NonNull View view, @NonNull ConstraintLayout constraintLayout, @NonNull TPMaterialToolBar tPMaterialToolBar) {
        this.f86332a = immersiveCoordinatorLayout;
        this.f86333b = appBarLayout;
        this.f86334c = tPConstraintCardView;
        this.f86335d = recyclerView;
        this.f86336e = tPCollapsingToolbarLayout;
        this.f86337f = cameraTopologyView;
        this.f86338g = textView;
        this.f86339h = materialCardView;
        this.f86340i = tPSingleLineItemView;
        this.f86341j = textView2;
        this.f86342k = tPListSectionView;
        this.f86343l = view;
        this.f86344m = constraintLayout;
        this.f86345n = tPMaterialToolBar;
    }

    @NonNull
    public static x3 a(@NonNull View view) {
        View view2 = view;
        int i10 = R.id.appbar;
        AppBarLayout appBarLayout = (AppBarLayout) d.a(view2, R.id.appbar);
        if (appBarLayout != null) {
            i10 = R.id.camera_added_cv;
            TPConstraintCardView tPConstraintCardView = (TPConstraintCardView) d.a(view2, R.id.camera_added_cv);
            if (tPConstraintCardView != null) {
                i10 = R.id.camera_added_list_rv;
                RecyclerView recyclerView = (RecyclerView) d.a(view2, R.id.camera_added_list_rv);
                if (recyclerView != null) {
                    i10 = R.id.collapsing_toolbar;
                    TPCollapsingToolbarLayout tPCollapsingToolbarLayout = (TPCollapsingToolbarLayout) d.a(view2, R.id.collapsing_toolbar);
                    if (tPCollapsingToolbarLayout != null) {
                        i10 = R.id.local_only_camera_topo;
                        CameraTopologyView cameraTopologyView = (CameraTopologyView) d.a(view2, R.id.local_only_camera_topo);
                        if (cameraTopologyView != null) {
                            i10 = R.id.local_only_mode_status_tv;
                            TextView textView = (TextView) d.a(view2, R.id.local_only_mode_status_tv);
                            if (textView != null) {
                                i10 = R.id.local_only_mode_switch_cv;
                                MaterialCardView materialCardView = (MaterialCardView) d.a(view2, R.id.local_only_mode_switch_cv);
                                if (materialCardView != null) {
                                    i10 = R.id.local_only_mode_switch_item;
                                    TPSingleLineItemView tPSingleLineItemView = (TPSingleLineItemView) d.a(view2, R.id.local_only_mode_switch_item);
                                    if (tPSingleLineItemView != null) {
                                        i10 = R.id.local_only_title;
                                        TextView textView2 = (TextView) d.a(view2, R.id.local_only_title);
                                        if (textView2 != null) {
                                            i10 = R.id.sv_added_cameras;
                                            TPListSectionView tPListSectionView = (TPListSectionView) d.a(view2, R.id.sv_added_cameras);
                                            if (tPListSectionView != null) {
                                                i10 = R.id.title_bg;
                                                View a10 = d.a(view2, R.id.title_bg);
                                                if (a10 != null) {
                                                    i10 = R.id.title_cv;
                                                    ConstraintLayout constraintLayout = (ConstraintLayout) d.a(view2, R.id.title_cv);
                                                    if (constraintLayout != null) {
                                                        i10 = R.id.toolbar;
                                                        TPMaterialToolBar tPMaterialToolBar = (TPMaterialToolBar) d.a(view2, R.id.toolbar);
                                                        if (tPMaterialToolBar != null) {
                                                            return new x3((ImmersiveCoordinatorLayout) view2, appBarLayout, tPConstraintCardView, recyclerView, tPCollapsingToolbarLayout, cameraTopologyView, textView, materialCardView, tPSingleLineItemView, textView2, tPListSectionView, a10, constraintLayout, tPMaterialToolBar);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i10)));
    }

    @NonNull
    public static x3 c(@NonNull LayoutInflater layoutInflater) {
        return d(layoutInflater, (ViewGroup) null, false);
    }

    @NonNull
    public static x3 d(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z10) {
        View inflate = layoutInflater.inflate(R.layout.activity_local_mode_only, viewGroup, false);
        if (z10) {
            viewGroup.addView(inflate);
        }
        return a(inflate);
    }

    @NonNull
    /* renamed from: b */
    public ImmersiveCoordinatorLayout getRoot() {
        return this.f86332a;
    }
}
