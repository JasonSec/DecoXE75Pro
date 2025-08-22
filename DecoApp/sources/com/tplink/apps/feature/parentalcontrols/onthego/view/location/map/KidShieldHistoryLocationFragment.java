package com.tplink.apps.feature.parentalcontrols.onthego.view.location.map;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.w0;
import b7.b;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.tplink.apps.data.parentalcontrols.onthego.model.ProfileSummaryBean;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.snackbar.TPSnackBar;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import dagger.hilt.android.AndroidEntryPoint;
import i8.r;
import kotlin.d1;

@AndroidEntryPoint
public class KidShieldHistoryLocationFragment extends a<r> implements OnMapReadyCallback {
    private GoogleMap O2;
    private LatLng V2;

    /* renamed from: w3  reason: collision with root package name */
    private Marker f37879w3;

    /* renamed from: x2  reason: collision with root package name */
    protected ProfileSummaryBean f37880x2;

    /* renamed from: y2  reason: collision with root package name */
    protected OnTheGoProfileDetailViewModel f37881y2;

    private void A3() {
        SupportMapFragment newInstance = SupportMapFragment.newInstance(new GoogleMapOptions().compassEnabled(false).mapToolbarEnabled(false));
        getChildFragmentManager().u().C(c.C0331c.map_fragment, newInstance).r();
        newInstance.getMapAsync(this);
    }

    private void B3() {
        Y1(TPModalBottomSheet.ScreenType.HALF_SCREEN);
        u2(Integer.valueOf(c.b.svg_location));
        Boolean bool = Boolean.FALSE;
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.d.sheet_history_location));
        U1(bool);
    }

    private void C3() {
        A3();
        ((r) this.Y).f48121d.setText(this.f37880x2.getProfileName());
        I3(this.f37881y2.V4() == null ? null : this.f37881y2.V4(), false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void D3(String str) {
        if (!TextUtils.isEmpty(str)) {
            ((r) this.Y).f48119b.setText(str);
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ d1 E3(TPSnackBar.a aVar) {
        aVar.U(true);
        aVar.L(true);
        aVar.Q(0);
        aVar.D(Integer.valueOf(c.f.mp_svg_nav_cross_surface));
        return null;
    }

    public static KidShieldHistoryLocationFragment F3(String str) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        KidShieldHistoryLocationFragment kidShieldHistoryLocationFragment = new KidShieldHistoryLocationFragment();
        kidShieldHistoryLocationFragment.setArguments(bundle);
        return kidShieldHistoryLocationFragment;
    }

    private void G3(TerminalLocationBean terminalLocationBean, boolean z10) {
        String str;
        int a10 = n0.a(terminalLocationBean.getTimestamp(), System.currentTimeMillis());
        if (a10 >= 10 && z10) {
            J3(getString(c.f.kid_shield_location_failed_to_get_real_time, this.f37880x2.getProfileName()));
        } else if (a10 >= 10) {
            ((r) this.Y).f48123f.setActivated(true);
            ((r) this.Y).f48123f.setText(getString(c.f.kid_shield_location_latest, b.i(requireContext(), terminalLocationBean.getTimestamp())));
        } else {
            ((r) this.Y).f48123f.setActivated(false);
            TextView textView = ((r) this.Y).f48123f;
            if (a10 >= 1) {
                if (a10 == 1) {
                    str = getString(c.f.kid_shield_location_min);
                } else {
                    str = getString(c.f.kid_shield_location_mins, Integer.valueOf(a10));
                }
                textView.setText(str);
                return;
            }
            textView.setText(c.f.kid_shield_location_just_now);
        }
    }

    private void H3() {
        this.f37881y2.D4().j(getViewLifecycleOwner(), new d(this));
    }

    private void J3(CharSequence charSequence) {
        TPSnackBar.p(((r) this.Y).getRoot(), charSequence, new c());
    }

    public void I3(TerminalLocationBean terminalLocationBean, boolean z10) {
        if (terminalLocationBean != null) {
            G3(terminalLocationBean, z10);
            this.V2 = new LatLng(terminalLocationBean.getLatitude(), terminalLocationBean.getLongitude());
            GoogleMap googleMap = this.O2;
            if (googleMap != null) {
                onMapReady(googleMap);
            }
        } else if (z10) {
            J3(getString(c.f.kid_shield_location_failed_to_get_real_time, this.f37880x2.getProfileName()));
        }
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        B3();
    }

    public void onMapReady(@NonNull GoogleMap googleMap) {
        this.O2 = googleMap;
        googleMap.setMapType(1);
        View inflate = ((LayoutInflater) requireActivity().getSystemService("layout_inflater")).inflate(c.d.layout_map_marker, (ViewGroup) null);
        ((ImageView) inflate.findViewById(c.C0331c.avatar_iv)).setImageResource(n0.e(this.f37880x2.getAvatarId()));
        if (this.V2 != null) {
            Marker marker = this.f37879w3;
            if (marker != null) {
                marker.remove();
            }
            this.f37879w3 = this.O2.addMarker(new MarkerOptions().position(this.V2).icon(BitmapDescriptorFactory.fromBitmap(n0.b(requireActivity(), inflate))));
            this.O2.moveCamera(CameraUpdateFactory.newLatLngZoom(this.V2, 17.0f));
            this.f37881y2.A4(requireContext(), this.V2);
        }
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        this.f37881y2 = (OnTheGoProfileDetailViewModel) new w0(this).a(OnTheGoProfileDetailViewModel.class);
        z3();
        H3();
        C3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: y3 */
    public r G2(@NonNull View view, @Nullable Bundle bundle) {
        return r.a(view);
    }

    /* access modifiers changed from: protected */
    public void z3() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString(OnTheGoProfileCreateFragment.M3);
            ProfileSummaryBean P4 = this.f37881y2.P4(string);
            this.f37880x2 = P4;
            this.f37881y2.e5(P4.getTerminalId());
            this.f37881y2.c5(string);
            return;
        }
        dismiss();
    }
}
