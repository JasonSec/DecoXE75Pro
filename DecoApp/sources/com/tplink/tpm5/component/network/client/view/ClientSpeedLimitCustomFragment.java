package com.tplink.tpm5.component.network.client.view;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.util.accessibility.g;
import com.tplink.tpm5.R;
import com.zyyoona7.wheel.WheelView;
import gk.kn;
import java.util.Arrays;
import java.util.Locale;
import sb.d;

public class ClientSpeedLimitCustomFragment extends BaseMvvmModalSheet<kn> {
    private static final String O2 = "EXTRA_SPEED_LIMIT_TYPE";
    private static final String V2 = "EXTRA_SPEED_LIMIT_VALUE";

    /* renamed from: w2  reason: collision with root package name */
    private static final String f72624w2 = "%d-%d";

    /* renamed from: x2  reason: collision with root package name */
    private static final int f72625x2 = 1;

    /* renamed from: y2  reason: collision with root package name */
    private static final int f72626y2 = 1000000;
    private boolean V1;

    /* renamed from: b2  reason: collision with root package name */
    private int f72627b2;

    /* renamed from: i2  reason: collision with root package name */
    private c f72628i2;

    /* renamed from: v2  reason: collision with root package name */
    private sb.c f72629v2;

    class a implements vk.b {
        a() {
        }

        public void b(@NonNull WheelView wheelView, @NonNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            ClientSpeedLimitCustomFragment.this.G3(i10);
        }

        @NonNull
        public String h(@NonNull WheelView wheelView, @NonNull com.zyyoona7.wheel.adapter.a<?> aVar, int i10) {
            return ClientSpeedLimitCustomFragment.this.F3(i10);
        }
    }

    class b implements TextWatcher {
        b() {
        }

        public void afterTextChanged(Editable editable) {
            ClientSpeedLimitCustomFragment.this.D3(editable.toString());
        }

        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    public interface c {
        void a(int i10);
    }

    /* access modifiers changed from: private */
    public void D3(String str) {
        int parseInt;
        Boolean valueOf;
        if (xd.b.i(str)) {
            valueOf = Boolean.FALSE;
        } else {
            boolean z10 = false;
            if (str.length() <= String.valueOf(E3()).length() && (parseInt = Integer.parseInt(str)) > 0 && parseInt <= E3()) {
                if (K3()) {
                    parseInt *= 1000;
                }
                if (parseInt != this.f72627b2) {
                    z10 = true;
                }
                valueOf = Boolean.valueOf(z10);
            } else {
                h2(Boolean.FALSE);
                ((kn) this.Y).f83264e.setVisibility(0);
                return;
            }
        }
        h2(valueOf);
        ((kn) this.Y).f83264e.setVisibility(8);
    }

    private int E3() {
        K3();
        return 1000;
    }

    /* access modifiers changed from: private */
    @NonNull
    public String F3(int i10) {
        return q7.t(requireContext(), getString(i10 > 0 ? R.string.common_unit_kbps_title : R.string.common_unit_mbps_title));
    }

    /* access modifiers changed from: private */
    public void G3(int i10) {
        TextView textView;
        int i11;
        if (i10 == 0) {
            textView = ((kn) this.Y).f83266g;
            i11 = R.string.common_unit_mbps_title;
        } else {
            textView = ((kn) this.Y).f83266g;
            i11 = R.string.common_unit_kbps_title;
        }
        textView.setText(getString(i11));
        U3();
        W3();
        D3(((kn) this.Y).f83262c.getText().toString());
    }

    private void H3() {
        if (getArguments() != null) {
            if (getArguments().containsKey(O2)) {
                this.V1 = getArguments().getBoolean(O2, true);
            }
            if (getArguments().containsKey(V2)) {
                this.f72627b2 = getArguments().getInt(V2, Integer.MIN_VALUE);
            }
        }
    }

    private void I3() {
        C2(Integer.valueOf(R.string.client_speed_limit_custom));
        u2(Integer.valueOf(R.drawable.mp_svg_nav_cross));
        q2(Integer.valueOf(R.string.talkback_close));
        o2(Integer.valueOf(R.string.common_done));
        h2(Boolean.FALSE);
        V1(new h7(this));
        S1(Integer.valueOf(R.layout.sheet_client_speed_limit_custom));
    }

    private void J3() {
        TextView textView;
        String string;
        ((kn) this.Y).f83265f.setText(this.V1 ? R.string.client_speed_limit_download : R.string.client_speed_limit_upload);
        int i10 = this.f72627b2;
        if (i10 == Integer.MIN_VALUE) {
            ((kn) this.Y).f83262c.setText("");
        } else if (i10 >= 1000) {
            ((kn) this.Y).f83262c.setText(String.valueOf(i10 / 1000));
        } else {
            ((kn) this.Y).f83262c.setText(String.valueOf(i10));
            textView = ((kn) this.Y).f83266g;
            string = getString(R.string.common_unit_kbps_title);
            textView.setText(string);
            ((kn) this.Y).f83266g.setOnClickListener(new d7(this));
            ((kn) this.Y).f83267h.setData(Arrays.asList(new String[]{getString(R.string.common_unit_mbps_title), getString(R.string.common_unit_kbps_title)}));
            ((kn) this.Y).f83267h.setSelectedPosition(K3() ^ true ? 1 : 0);
            ((kn) this.Y).f83267h.setOnItemSelectedListener(new a());
            W3();
            ((kn) this.Y).f83262c.addTextChangedListener(new b());
            ((kn) this.Y).f83262c.setImeOptions(6);
            ((kn) this.Y).f83262c.setOnEditorActionListener(new e7(this));
            ((kn) this.Y).f83262c.setOnClickListener(new f7(this));
            ((kn) this.Y).f83262c.setOnFocusChangeListener(new g7(this));
            ((kn) this.Y).f83262c.requestFocus();
            T t10 = this.Y;
            ((kn) t10).f83262c.setSelection(((kn) t10).f83262c.getText().length());
            nk.b.A(requireActivity(), requireDialog(), ((kn) this.Y).f83262c);
        }
        textView = ((kn) this.Y).f83266g;
        string = getString(R.string.common_unit_mbps_title);
        textView.setText(string);
        ((kn) this.Y).f83266g.setOnClickListener(new d7(this));
        ((kn) this.Y).f83267h.setData(Arrays.asList(new String[]{getString(R.string.common_unit_mbps_title), getString(R.string.common_unit_kbps_title)}));
        ((kn) this.Y).f83267h.setSelectedPosition(K3() ^ true ? 1 : 0);
        ((kn) this.Y).f83267h.setOnItemSelectedListener(new a());
        W3();
        ((kn) this.Y).f83262c.addTextChangedListener(new b());
        ((kn) this.Y).f83262c.setImeOptions(6);
        ((kn) this.Y).f83262c.setOnEditorActionListener(new e7(this));
        ((kn) this.Y).f83262c.setOnClickListener(new f7(this));
        ((kn) this.Y).f83262c.setOnFocusChangeListener(new g7(this));
        ((kn) this.Y).f83262c.requestFocus();
        T t102 = this.Y;
        ((kn) t102).f83262c.setSelection(((kn) t102).f83262c.getText().length());
        nk.b.A(requireActivity(), requireDialog(), ((kn) this.Y).f83262c);
    }

    private boolean K3() {
        return getString(R.string.common_unit_mbps_title).contentEquals(((kn) this.Y).f83266g.getText());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L3(TPModalBottomSheet tPModalBottomSheet) {
        nk.b.x(requireActivity(), requireDialog(), ((kn) this.Y).f83262c);
        T3();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M3(View view) {
        if (this.f72629v2 == null) {
            this.f72629v2 = new sb.c();
        }
        if (!this.f72629v2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientSpeedLimitCustomFragment", "lambda$initView$1", new Object[]{view}))) {
            ((kn) this.Y).f83262c.clearFocus();
            nk.b.x(requireActivity(), requireDialog(), ((kn) this.Y).f83262c);
            if (((kn) this.Y).f83267h.getVisibility() != 8) {
                ((kn) this.Y).f83267h.setVisibility(8);
                ((kn) this.Y).f83263d.setVisibility(8);
                return;
            }
            ((kn) this.Y).f83267h.setVisibility(0);
            ((kn) this.Y).f83263d.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean N3(TextView textView, int i10, KeyEvent keyEvent) {
        if (i10 != 6 || !Boolean.TRUE.equals(a1())) {
            return false;
        }
        T3();
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O3(View view) {
        if (this.f72629v2 == null) {
            this.f72629v2 = new sb.c();
        }
        if (!this.f72629v2.b(d.b("com/tplink/tpm5/component/network/client/view/ClientSpeedLimitCustomFragment", "lambda$initView$3", new Object[]{view})) && ((kn) this.Y).f83267h.getVisibility() == 0) {
            ((kn) this.Y).f83267h.setVisibility(8);
            ((kn) this.Y).f83263d.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void P3(View view, boolean z10) {
        if (z10 && ((kn) this.Y).f83267h.getVisibility() == 0) {
            ((kn) this.Y).f83267h.setVisibility(8);
            ((kn) this.Y).f83263d.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String Q3() {
        return q7.t(requireContext(), ((kn) this.Y).f83266g.getText().toString());
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String R3() {
        return getString(R.string.client_speed_limit_custom_unit_hint);
    }

    @NonNull
    public static ClientSpeedLimitCustomFragment S3(boolean z10, int i10) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(O2, z10);
        bundle.putInt(V2, i10);
        ClientSpeedLimitCustomFragment clientSpeedLimitCustomFragment = new ClientSpeedLimitCustomFragment();
        clientSpeedLimitCustomFragment.setArguments(bundle);
        return clientSpeedLimitCustomFragment;
    }

    private void T3() {
        c cVar;
        if (this.f72628i2 != null) {
            int parseInt = Integer.parseInt(((kn) this.Y).f83262c.getText().toString());
            if (K3()) {
                cVar = this.f72628i2;
                parseInt *= 1000;
            } else {
                cVar = this.f72628i2;
            }
            cVar.a(parseInt);
        }
        dismiss();
    }

    private void U3() {
        g.g(((kn) this.Y).f83266g).g().r(new b7(this)).h(new c7(this));
    }

    private void W3() {
        ((kn) this.Y).f83262c.setHint(String.format(Locale.getDefault(), f72624w2, new Object[]{1, Integer.valueOf(E3())}));
        ((kn) this.Y).f83264e.setText(String.format(Locale.getDefault(), f72624w2, new Object[]{1, Integer.valueOf(E3())}));
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: C3 */
    public kn G2(@NonNull View view, @Nullable Bundle bundle) {
        return kn.a(view);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        I3();
    }

    public void V3(c cVar) {
        this.f72628i2 = cVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        H3();
        J3();
        U3();
    }
}
