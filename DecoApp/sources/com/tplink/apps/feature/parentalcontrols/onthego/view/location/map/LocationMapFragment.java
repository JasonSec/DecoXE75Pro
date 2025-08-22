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
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.design.util.accessibility.g;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import dagger.hilt.android.AndroidEntryPoint;
import i8.k;
import sb.c;
import sb.d;

@AndroidEntryPoint
public class LocationMapFragment extends b<k> implements OnMapReadyCallback {

    /* renamed from: u  reason: collision with root package name */
    private GoogleMap f37888u;

    /* renamed from: v  reason: collision with root package name */
    private LatLng f37889v;

    /* renamed from: w  reason: collision with root package name */
    private Marker f37890w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f37891x = true;

    /* renamed from: y  reason: collision with root package name */
    private c f37892y;

    private void T1() {
        SupportMapFragment newInstance = SupportMapFragment.newInstance(new GoogleMapOptions().compassEnabled(false).mapToolbarEnabled(false));
        getChildFragmentManager().u().C(c.C0331c.map_fragment, newInstance).r();
        newInstance.getMapAsync(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void U1(View view) {
        if (this.f37892y == null) {
            this.f37892y = new sb.c();
        }
        if (!this.f37892y.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/map/LocationMapFragment", "lambda$initView$0", new Object[]{view}))) {
            this.f37729m.U4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void V1(View view) {
        if (this.f37892y == null) {
            this.f37892y = new sb.c();
        }
        if (!this.f37892y.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/map/LocationMapFragment", "lambda$initView$1", new Object[]{view}))) {
            d2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String W1() {
        return g.s(this.f37728l.getProfileName(), getString(c.f.on_the_go_locate_getting_location_label));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String X1() {
        return g.s(this.f37728l.getProfileName(), ((k) this.f28066b).f48072b.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(com.tplink.apps.extensions.resource.k kVar) {
        if (kVar == null || !kVar.h()) {
            e2(kVar != null ? (TerminalLocationBean) kVar.c() : null, true);
            ((k) this.f28066b).f48074d.setInProgress(false);
            ((k) this.f28066b).f48074d.setEnabled(true);
            return;
        }
        ((k) this.f28066b).f48074d.setInProgress(true);
        ((k) this.f28066b).f48074d.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            F1(getString(c.f.kid_shield_location_request_freguent));
            ((k) this.f28066b).f48074d.setEnabled(true);
            ((k) this.f28066b).f48074d.O();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(String str) {
        if (!TextUtils.isEmpty(str)) {
            ((k) this.f28066b).f48072b.setText(str);
        }
    }

    public static LocationMapFragment b2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        LocationMapFragment locationMapFragment = new LocationMapFragment();
        locationMapFragment.setArguments(bundle);
        return locationMapFragment;
    }

    private void c2(TerminalLocationBean terminalLocationBean, boolean z10) {
        String str;
        this.f37889v = new LatLng(terminalLocationBean.getLatitude(), terminalLocationBean.getLongitude());
        int a10 = n0.a(terminalLocationBean.getTimestamp(), System.currentTimeMillis());
        if (a10 >= 10) {
            ((k) this.f28066b).f48078h.setActivated(true);
            ((k) this.f28066b).f48077g.setVisibility(0);
            ((k) this.f28066b).f48072b.setVisibility(8);
            ((k) this.f28066b).f48078h.setText(getString(c.f.kid_shield_location_latest, b.i(requireContext(), terminalLocationBean.getTimestamp())));
            ((k) this.f28066b).f48078h.setContentDescription(getString(c.f.on_the_go_locate_card_last_update_label, b.i(requireContext(), terminalLocationBean.getTimestamp())));
            this.f37891x = false;
            if (z10) {
                F1(getString(c.f.kid_shield_location_failed_to_get_real_time, this.f37728l.getProfileName()));
                return;
            }
            return;
        }
        ((k) this.f28066b).f48078h.setActivated(false);
        ((k) this.f28066b).f48077g.setVisibility(8);
        ((k) this.f28066b).f48072b.setVisibility(0);
        TextView textView = ((k) this.f28066b).f48078h;
        if (a10 >= 1) {
            if (a10 == 1) {
                str = getString(c.f.kid_shield_location_min);
            } else {
                str = getString(c.f.kid_shield_location_mins, Integer.valueOf(a10));
            }
            textView.setText(str);
        } else {
            textView.setText(c.f.kid_shield_location_just_now);
        }
        T t10 = this.f28066b;
        ((k) t10).f48078h.setContentDescription(getString(c.f.on_the_go_locate_card_last_update_label, ((k) t10).f48078h.getText()));
        this.f37891x = true;
    }

    private void d2() {
        KidShieldHistoryLocationFragment.F3(this.f37726j).show(getChildFragmentManager(), KidShieldHistoryLocationFragment.class.getName());
    }

    /* access modifiers changed from: protected */
    public void E1() {
        this.f37729m.W4().j(getViewLifecycleOwner(), new q(this));
        this.f37729m.S4().j(getViewLifecycleOwner(), new r(this));
        this.f37729m.D4().j(getViewLifecycleOwner(), new s(this));
    }

    /* access modifiers changed from: protected */
    /* renamed from: S1 */
    public k q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return k.d(layoutInflater, viewGroup, false);
    }

    public void e2(TerminalLocationBean terminalLocationBean, boolean z10) {
        if (terminalLocationBean == null) {
            F1(getString(c.f.kid_shield_location_failed_to_get_real_time, this.f37728l.getProfileName()));
            return;
        }
        ((k) this.f28066b).f48076f.setVisibility(8);
        ((k) this.f28066b).f48079i.setVisibility(0);
        c2(terminalLocationBean, z10);
        GoogleMap googleMap = this.f37888u;
        if (googleMap != null) {
            onMapReady(googleMap);
        }
    }

    public void onMapReady(@NonNull GoogleMap googleMap) {
        this.f37888u = googleMap;
        googleMap.setMapType(1);
        View inflate = ((LayoutInflater) requireActivity().getSystemService("layout_inflater")).inflate(c.d.layout_map_marker, (ViewGroup) null);
        ImageView imageView = (ImageView) inflate.findViewById(c.C0331c.avatar_iv);
        ImageView imageView2 = (ImageView) inflate.findViewById(c.C0331c.marker_iv);
        imageView.setImageResource(n0.e(this.f37728l.getAvatarId()));
        int i10 = 0;
        imageView.setVisibility(this.f37891x ? 0 : 8);
        if (!this.f37891x) {
            i10 = 4;
        }
        imageView2.setVisibility(i10);
        if (this.f37889v != null) {
            Marker marker = this.f37890w;
            if (marker != null) {
                marker.remove();
            }
            this.f37890w = this.f37888u.addMarker(new MarkerOptions().position(this.f37889v).icon(BitmapDescriptorFactory.fromBitmap(n0.b(requireActivity(), inflate))));
            this.f37888u.moveCamera(CameraUpdateFactory.newLatLngZoom(this.f37889v, 17.0f));
            if (this.f37891x) {
                this.f37729m.A4(requireContext(), this.f37889v);
            }
        }
        g.g(inflate).r(new t(this));
    }

    /* access modifiers changed from: protected */
    public void y1() {
    }

    /* access modifiers changed from: protected */
    public void z1() {
        T1();
        ((k) this.f28066b).f48074d.setOnClickListener(new u(this));
        ((k) this.f28066b).f48074d.setProgressText(c.f.kid_shield_location_getting_location);
        ((k) this.f28066b).f48074d.setDefaultText(c.f.kid_shield_location_get_current_action);
        ((k) this.f28066b).f48075e.setText(this.f37728l.getProfileName());
        ((k) this.f28066b).f48077g.setOnClickListener(new v(this));
        e2(this.f37729m.V4(), false);
        g.g(((LayoutInflater) requireActivity().getSystemService("layout_inflater")).inflate(c.d.layout_map_marker, (ViewGroup) null)).r(new w(this));
    }
}
