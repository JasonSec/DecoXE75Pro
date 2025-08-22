package com.tplink.apps.feature.parentalcontrols.onthego.view.location.map;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import com.tplink.apps.extensions.resource.k;
import com.tplink.apps.feature.parentalcontrols.onthego.c;
import com.tplink.apps.feature.parentalcontrols.onthego.view.base.OnTheGoBaseFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.location.guide.KidShieldAuthorizationGuideFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.view.n0;
import com.tplink.apps.feature.parentalcontrols.onthego.view.profile.OnTheGoProfileCreateFragment;
import com.tplink.apps.feature.parentalcontrols.onthego.viewmodel.OnTheGoProfileDetailViewModel;
import com.tplink.design.util.accessibility.g;
import com.tplink.nbu.bean.kidshield.TerminalLocationBean;
import i8.h;
import org.libpag.PAGFile;
import sb.c;
import sb.d;
import td.a;

public class KidShieldLocationCardFragment extends OnTheGoBaseFragment<h> implements OnMapReadyCallback {

    /* renamed from: u  reason: collision with root package name */
    private static final String f37882u = "pag/parentalcontrol/pag_kid_shield_location_get.pag";

    /* renamed from: p  reason: collision with root package name */
    private GoogleMap f37883p;

    /* renamed from: q  reason: collision with root package name */
    private LatLng f37884q;

    /* renamed from: r  reason: collision with root package name */
    private Marker f37885r;

    /* renamed from: s  reason: collision with root package name */
    private boolean f37886s = true;

    /* renamed from: t  reason: collision with root package name */
    private c f37887t;

    private void T1(boolean z10, boolean z11) {
        ((h) this.f28066b).f48048m.setVisibility(8);
        ((h) this.f28066b).f48049n.setVisibility(0);
        if (z10 || z11) {
            ((h) this.f28066b).f48041f.setText(z10 ? getString(c.f.kid_shield_location_authorization_note, this.f37728l.getProfileName()) : getString(c.f.kid_shield_location_history_note));
            ((h) this.f28066b).f48038c.setText(z10 ? c.f.kid_shield_location_enable_authorization : c.f.kid_shield_location_get_current_action);
            ((h) this.f28066b).f48042g.setVisibility(8);
            ((h) this.f28066b).f48039d.setVisibility(0);
            ((h) this.f28066b).f48053r.freeCache();
            ((h) this.f28066b).f48053r.stop();
        } else if (!((h) this.f28066b).f48053r.isPlaying()) {
            ((h) this.f28066b).f48042g.setVisibility(0);
            ((h) this.f28066b).f48039d.setVisibility(8);
            ((h) this.f28066b).f48053r.setComposition(PAGFile.Load(getResources().getAssets(), f37882u));
            ((h) this.f28066b).f48053r.setRepeatCount(0);
            ((h) this.f28066b).f48053r.play();
        }
    }

    private void U1() {
        if (this.f37729m.f5()) {
            T1(true, false);
        } else if (this.f37729m.V4() != null) {
            m2(this.f37729m.V4());
        } else {
            T1(false, true);
        }
        ((h) this.f28066b).f48037b.setInProgress(false);
    }

    private void V1() {
        SupportMapFragment newInstance = SupportMapFragment.newInstance(new GoogleMapOptions().compassEnabled(false).mapToolbarEnabled(false).tiltGesturesEnabled(false).scrollGesturesEnabled(false).zoomGesturesEnabled(false).rotateGesturesEnabled(false));
        getChildFragmentManager().u().C(c.C0331c.location_map_frame_ly, newInstance).r();
        newInstance.getMapAsync(this);
    }

    private boolean W1() {
        TerminalLocationBean V4 = this.f37729m.V4();
        return V4 == null || n0.a(V4.getTimestamp(), System.currentTimeMillis()) >= 10 || this.f37729m.f5();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void X1(View view) {
        if (this.f37887t == null) {
            this.f37887t = new sb.c();
        }
        if (!this.f37887t.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/map/KidShieldLocationCardFragment", "lambda$initView$0", new Object[]{view}))) {
            if (this.f37729m.f5()) {
                k2();
                return;
            }
            T1(false, false);
            this.f37729m.U4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Y1(View view) {
        if (this.f37887t == null) {
            this.f37887t = new sb.c();
        }
        if (!this.f37887t.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/map/KidShieldLocationCardFragment", "lambda$initView$1", new Object[]{view}))) {
            this.f37729m.U4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void Z1(View view) {
        if (this.f37887t == null) {
            this.f37887t = new sb.c();
        }
        if (!this.f37887t.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/map/KidShieldLocationCardFragment", "lambda$initView$2", new Object[]{view}))) {
            j2(true);
            this.f37729m.U4(true);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a2(View view) {
        if (this.f37887t == null) {
            this.f37887t = new sb.c();
        }
        if (!this.f37887t.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/map/KidShieldLocationCardFragment", "lambda$initView$3", new Object[]{view}))) {
            i2();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String b2() {
        return getString(c.f.on_the_go_locate_card_hint);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String c2() {
        return getString(c.f.kid_shield_location_getting_location);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d2(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            F1(getString(c.f.kid_shield_location_request_freguent));
            U1();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e2(String str) {
        if (!TextUtils.isEmpty(str)) {
            ((h) this.f28066b).f48052q.setText(str);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String f2() {
        return getString(c.f.on_the_go_locate_getting_location_label);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g2(View view) {
        if (this.f37887t == null) {
            this.f37887t = new sb.c();
        }
        if (!this.f37887t.b(d.b("com/tplink/apps/feature/parentalcontrols/onthego/view/location/map/KidShieldLocationCardFragment", "lambda$showLocationAccessGuideFragment$9", new Object[]{view}))) {
            T1(false, false);
            this.f37729m.U4(true);
        }
    }

    public static KidShieldLocationCardFragment h2(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(OnTheGoProfileCreateFragment.M3, str);
        bundle.putString(OnTheGoBaseFragment.f37725o, str2);
        KidShieldLocationCardFragment kidShieldLocationCardFragment = new KidShieldLocationCardFragment();
        kidShieldLocationCardFragment.setArguments(bundle);
        return kidShieldLocationCardFragment;
    }

    private void i2() {
        KidShieldHistoryLocationFragment.F3(this.f37726j).show(getChildFragmentManager(), KidShieldHistoryLocationFragment.class.getName());
    }

    private void j2(boolean z10) {
        ((h) this.f28066b).f48048m.setVisibility(0);
        ((h) this.f28066b).f48049n.setVisibility(8);
        ((h) this.f28066b).f48046k.setClickable(!z10);
        ((h) this.f28066b).f48039d.setVisibility(8);
        if (z10) {
            ((h) this.f28066b).f48046k.setText(c.f.common_updating);
            ((h) this.f28066b).f48046k.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            T t10 = this.f28066b;
            ((h) t10).f48045j.setVisibility(((h) t10).f48046k.getVisibility());
            g.g(((h) this.f28066b).f48050o).r(new f(this));
            return;
        }
        ((h) this.f28066b).f48046k.setText(c.f.kid_shield_location_locate_action);
        ((h) this.f28066b).f48046k.setCompoundDrawablesWithIntrinsicBounds(c.b.svg_locate, 0, 0, 0);
        g.g(((h) this.f28066b).f48046k).g();
        ((h) this.f28066b).f48045j.setVisibility(8);
        ((h) this.f28066b).f48050o.setImportantForAccessibility(2);
    }

    private void k2() {
        KidShieldAuthorizationGuideFragment D3 = KidShieldAuthorizationGuideFragment.D3(this.f37726j, this.f37727k);
        D3.E3(new k(this));
        D3.show(getChildFragmentManager(), KidShieldAuthorizationGuideFragment.class.getSimpleName());
    }

    private void l2(TerminalLocationBean terminalLocationBean) {
        ((h) this.f28066b).f48054s.setActivated(false);
        ((h) this.f28066b).f48052q.setSelected(true);
        ((h) this.f28066b).f48052q.setClickable(false);
        ((h) this.f28066b).f48052q.setText("");
        ((h) this.f28066b).f48037b.setVisibility(8);
        ((h) this.f28066b).f48046k.setVisibility(0);
        if (terminalLocationBean != null) {
            n2(terminalLocationBean);
            this.f37884q = new LatLng(terminalLocationBean.getLatitude(), terminalLocationBean.getLongitude());
            GoogleMap googleMap = this.f37883p;
            if (googleMap != null) {
                onMapReady(googleMap);
            }
        }
    }

    private void m2(TerminalLocationBean terminalLocationBean) {
        a.g(getClass().getSimpleName(), " testtttt showMapView");
        j2(false);
        l2(terminalLocationBean);
    }

    private void n2(TerminalLocationBean terminalLocationBean) {
        int a10 = n0.a(terminalLocationBean.getTimestamp(), System.currentTimeMillis());
        this.f37886s = true;
        if (a10 >= 10) {
            ((h) this.f28066b).f48054s.setText(getString(c.f.kid_shield_location_latest, b.i(requireContext(), terminalLocationBean.getTimestamp())));
            ((h) this.f28066b).f48054s.setContentDescription(getString(c.f.on_the_go_locate_card_last_update_label, b.i(requireContext(), terminalLocationBean.getTimestamp())));
            ((h) this.f28066b).f48054s.setActivated(true);
            ((h) this.f28066b).f48052q.setText(c.f.kid_shield_location_view_history);
            ((h) this.f28066b).f48052q.setSelected(false);
            ((h) this.f28066b).f48052q.setClickable(true);
            ((h) this.f28066b).f48037b.setVisibility(0);
            ((h) this.f28066b).f48046k.setVisibility(8);
            this.f37886s = false;
            return;
        }
        TextView textView = ((h) this.f28066b).f48054s;
        if (a10 > 1) {
            textView.setText(getString(c.f.kid_shield_location_mins, Integer.valueOf(a10)));
        } else {
            textView.setText(a10 == 1 ? c.f.kid_shield_location_min : c.f.kid_shield_location_just_now);
        }
        T t10 = this.f28066b;
        ((h) t10).f48054s.setContentDescription(getString(c.f.on_the_go_locate_card_last_update_label, ((h) t10).f48054s.getText()));
    }

    /* access modifiers changed from: private */
    public void o2(k<TerminalLocationBean> kVar) {
        if (kVar.h()) {
            if (W1()) {
                T1(false, false);
                return;
            }
            j2(true);
            l2(this.f37729m.V4());
        } else if (kVar.g()) {
            a.g(getClass().getSimpleName(), " testtttt updateView isError ");
            if (!this.f37729m.f5()) {
                F1(getString(c.f.kid_shield_location_failed_to_get_real_time, this.f37728l.getProfileName()));
            }
            U1();
        } else {
            TerminalLocationBean c10 = kVar.c();
            if (c10 != null && n0.a(c10.getTimestamp(), System.currentTimeMillis()) >= 10) {
                F1(getString(c.f.kid_shield_location_failed_to_get_real_time, this.f37728l.getProfileName()));
                a.g(getClass().getSimpleName(), " testtttt updateView else showSnackBar");
            }
            m2(kVar.c());
            ((h) this.f28066b).f48037b.setInProgress(false);
        }
    }

    /* access modifiers changed from: protected */
    public void A1() {
        OnTheGoProfileDetailViewModel onTheGoProfileDetailViewModel = (OnTheGoProfileDetailViewModel) new w0(requireActivity()).a(OnTheGoProfileDetailViewModel.class);
        this.f37729m = onTheGoProfileDetailViewModel;
        onTheGoProfileDetailViewModel.U4(false);
    }

    /* access modifiers changed from: protected */
    public void E1() {
        this.f37729m.W4().j(getViewLifecycleOwner(), new h(this));
        this.f37729m.S4().j(getViewLifecycleOwner(), new i(this));
        this.f37729m.D4().j(getViewLifecycleOwner(), new j(this));
    }

    /* access modifiers changed from: protected */
    public void F1(CharSequence charSequence) {
        if (R0()) {
            super.F1(charSequence);
        }
    }

    /* access modifiers changed from: protected */
    @Nullable
    /* renamed from: S1 */
    public h q0(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return h.d(layoutInflater, viewGroup, false);
    }

    /* access modifiers changed from: protected */
    public void g1() {
        super.g1();
        if (!S0() && this.f37729m.V4() != null) {
            n2(this.f37729m.V4());
        }
    }

    public void onDestroyView() {
        ((h) this.f28066b).f48053r.freeCache();
        ((h) this.f28066b).f48053r.stop();
        super.onDestroyView();
    }

    public void onMapReady(@NonNull GoogleMap googleMap) {
        this.f37883p = googleMap;
        googleMap.setMapType(1);
        View inflate = ((LayoutInflater) requireActivity().getSystemService("layout_inflater")).inflate(c.d.layout_kid_shield_location_card_maker, (ViewGroup) null);
        if (this.f37884q != null) {
            Marker marker = this.f37885r;
            if (marker != null) {
                marker.remove();
            }
            this.f37885r = this.f37883p.addMarker(new MarkerOptions().position(this.f37884q).icon(BitmapDescriptorFactory.fromBitmap(n0.b(requireActivity(), inflate))));
            this.f37883p.moveCamera(CameraUpdateFactory.newLatLngZoom(this.f37884q, 17.0f));
            if (this.f37886s) {
                this.f37729m.A4(requireContext(), this.f37884q);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void z1() {
        V1();
        ((h) this.f28066b).f48044i.setText(getString(c.f.kid_shield_location_getting, this.f37728l.getProfileName()));
        ((h) this.f28066b).f48038c.setOnClickListener(new l(this));
        ((h) this.f28066b).f48037b.setOnClickListener(new m(this));
        ((h) this.f28066b).f48046k.setOnClickListener(new n(this));
        ((h) this.f28066b).f48052q.setOnClickListener(new o(this));
        g.g(((h) this.f28066b).f48047l).g().h(new p(this));
        g.g(((h) this.f28066b).f48050o).r(new g(this));
    }
}
