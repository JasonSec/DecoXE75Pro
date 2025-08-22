package com.tplink.apps.feature.parentalcontrols.athome.view.timecontrol;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import b7.b;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.architecture.BaseMvvmModalSheet;
import com.tplink.apps.design.c;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.bottomsheet.TPModalBottomSheet;
import com.tplink.design.checkbox.TPCheckbox;
import com.tplink.design.util.accessibility.g;
import g8.b2;
import java.util.Iterator;
import java.util.TreeMap;
import sb.c;
import sb.d;

public class AtHomeWorkdaySyncFragment extends BaseMvvmModalSheet<b2> {
    public static final String O2 = "sync_week";
    private int V1;

    /* renamed from: b2  reason: collision with root package name */
    private byte f37122b2 = 0;

    /* renamed from: i2  reason: collision with root package name */
    private byte f37123i2 = 0;

    /* renamed from: v2  reason: collision with root package name */
    private final TreeMap<Integer, String> f37124v2 = new TreeMap<>();

    /* renamed from: w2  reason: collision with root package name */
    private b2 f37125w2;

    /* renamed from: x2  reason: collision with root package name */
    private a f37126x2;

    /* renamed from: y2  reason: collision with root package name */
    private c f37127y2;

    public interface a {
        void a(byte b10);
    }

    /* access modifiers changed from: private */
    public void A3(CompoundButton compoundButton, boolean z10) {
        int i10;
        int id2 = compoundButton.getId();
        if (id2 == c.d.workday_edit_monday_cb) {
            i10 = 1;
        } else if (id2 == c.d.workday_edit_tuesday_cb) {
            i10 = 2;
        } else if (id2 == c.d.workday_edit_wednesday_cb) {
            i10 = 3;
        } else if (id2 == c.d.workday_edit_thursday_cb) {
            i10 = 4;
        } else if (id2 == c.d.workday_edit_friday_cb) {
            i10 = 5;
        } else if (id2 == c.d.workday_edit_saturday_cb) {
            i10 = 6;
        } else if (id2 == c.d.workday_edit_sunday_cb) {
            i10 = 0;
        } else {
            return;
        }
        Q3(z10, i10);
    }

    private void B3() {
        this.f37126x2.a(this.f37123i2);
        dismiss();
    }

    private void C3() {
        g.x(W0(), ((b2) this.Y).f47178k);
        L3(this.f37125w2.f47173f, 1);
        L3(this.f37125w2.f47179l, 2);
        L3(this.f37125w2.f47180m, 3);
        L3(this.f37125w2.f47176i, 4);
        L3(this.f37125w2.f47172e, 5);
        L3(this.f37125w2.f47174g, 6);
        L3(this.f37125w2.f47175h, 0);
        this.f37125w2.f47181n.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(requireContext(), c.f.mp_shape_circle_dot_color_primary), ContextCompat.getDrawable(requireContext(), c.f.mp_shape_circle_dot_color_primary_high_contrast), (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.f37125w2.f47182o.setCompoundDrawablesWithIntrinsicBounds(ContextCompat.getDrawable(requireContext(), c.f.mp_shape_circle_dot_text_color_secondary), ContextCompat.getDrawable(requireContext(), c.f.mp_shape_circle_dot_color_gray_dark_high_contrast), (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void D3() {
        Y1(TPModalBottomSheet.ScreenType.AUTO_HEIGHT_SCREEN);
        Boolean bool = Boolean.FALSE;
        U1(bool);
        u2(Integer.valueOf(c.f.mp_svg_date));
        r2(bool);
        k2(Integer.valueOf(c.f.mp_svg_cross_circle_surface));
        g2(Integer.valueOf(c.k.common_close));
        S1(Integer.valueOf(c.e.sheet_parent_control_workday_edit));
    }

    private void E3() {
        this.f37124v2.clear();
        this.f37125w2.f47177j.setVisibility(8);
        this.f37125w2.f47181n.setVisibility(8);
        this.f37125w2.f47182o.setVisibility(8);
        this.f37125w2.f47178k.setText(c.h.parent_control_sync);
        this.f37125w2.f47175h.setChecked(F3(0));
        this.f37125w2.f47173f.setChecked(F3(1));
        this.f37125w2.f47179l.setChecked(F3(2));
        this.f37125w2.f47180m.setChecked(F3(3));
        this.f37125w2.f47176i.setChecked(F3(4));
        this.f37125w2.f47172e.setChecked(F3(5));
        this.f37125w2.f47174g.setChecked(F3(6));
        this.f37125w2.f47173f.setOnCheckedChangeListener(new o2(this));
        this.f37125w2.f47179l.setOnCheckedChangeListener(new o2(this));
        this.f37125w2.f47180m.setOnCheckedChangeListener(new o2(this));
        this.f37125w2.f47176i.setOnCheckedChangeListener(new o2(this));
        this.f37125w2.f47172e.setOnCheckedChangeListener(new o2(this));
        this.f37125w2.f47174g.setOnCheckedChangeListener(new o2(this));
        this.f37125w2.f47175h.setOnCheckedChangeListener(new o2(this));
        this.f37125w2.f47170c.setOnClickListener(new p2(this));
        O3();
        P3();
        C3();
    }

    private boolean F3(int i10) {
        int i11 = 6 - i10;
        if (((this.f37122b2 >> i11) & 1) == 1) {
            this.f37124v2.put(Integer.valueOf(i10), z3(i10));
        }
        return ((this.f37122b2 >> i11) & 1) == 1;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void G3(View view) {
        if (this.f37127y2 == null) {
            this.f37127y2 = new sb.c();
        }
        if (!this.f37127y2.b(d.b("com/tplink/apps/feature/parentalcontrols/athome/view/timecontrol/AtHomeWorkdaySyncFragment", "lambda$initView$0", new Object[]{view}))) {
            B3();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String H3(int i10) {
        return b.h0(requireContext(), i10);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ String I3(TPCheckbox tPCheckbox) {
        return getString(!tPCheckbox.isEnabled() ? c.h.mp_hs_parent_control_current_day : tPCheckbox.isChecked() ? c.h.mp_hs_parent_control_to_unsync : c.h.mp_hs_parent_control_to_sync);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ Boolean J3(TPCheckbox tPCheckbox) {
        return !tPCheckbox.isEnabled() ? Boolean.TRUE : Boolean.valueOf(tPCheckbox.isChecked());
    }

    public static AtHomeWorkdaySyncFragment K3(int i10, byte b10) {
        Bundle bundle = new Bundle();
        bundle.putInt("data_source", i10);
        bundle.putByte(O2, b10);
        AtHomeWorkdaySyncFragment atHomeWorkdaySyncFragment = new AtHomeWorkdaySyncFragment();
        atHomeWorkdaySyncFragment.setArguments(bundle);
        return atHomeWorkdaySyncFragment;
    }

    private void L3(TPCheckbox tPCheckbox, int i10) {
        g.g(tPCheckbox).g().r(new q2(this, i10)).h(new r2(this, tPCheckbox)).i(new s2(tPCheckbox));
        tPCheckbox.setBackgroundResourceHighContrast(c.f.mp_selector_checkbox_circle_high_contrast);
    }

    private void M3(CheckBox checkBox) {
        checkBox.setEnabled(false);
    }

    private void O3() {
        TPCheckbox tPCheckbox;
        switch (this.V1) {
            case 35:
                tPCheckbox = this.f37125w2.f47173f;
                break;
            case 36:
                tPCheckbox = this.f37125w2.f47179l;
                break;
            case 37:
                tPCheckbox = this.f37125w2.f47180m;
                break;
            case 38:
                tPCheckbox = this.f37125w2.f47176i;
                break;
            case 39:
                tPCheckbox = this.f37125w2.f47172e;
                break;
            case 40:
                tPCheckbox = this.f37125w2.f47174g;
                break;
            case 41:
                tPCheckbox = this.f37125w2.f47175h;
                break;
            default:
                return;
        }
        M3(tPCheckbox);
    }

    private void P3() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it2 = this.f37124v2.values().iterator();
        int i10 = 0;
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String next = it2.next();
            if (i10 != this.f37124v2.size() - 1) {
                int size = this.f37124v2.size();
                sb2.append(next);
                str = size == 2 ? MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR : ", ";
            } else if (this.f37124v2.size() == 1) {
                sb2.append(next);
                break;
            } else {
                str = String.format(getString(c.h.parent_control_sync_connect), new Object[]{next});
            }
            sb2.append(str);
            i10++;
        }
        if (this.f37124v2.isEmpty()) {
            this.f37125w2.f47171d.setVisibility(4);
            return;
        }
        this.f37125w2.f47171d.setVisibility(0);
        this.f37125w2.f47171d.setText(String.format(getString(c.h.parent_control_sync_tip), new Object[]{sb2}));
    }

    private void Q3(boolean z10, int i10) {
        byte b10;
        if (z10) {
            if (!this.f37124v2.containsKey(Integer.valueOf(i10))) {
                this.f37124v2.put(Integer.valueOf(i10), z3(i10));
            }
            b10 = this.f37123i2 | (1 << (6 - i10));
        } else {
            this.f37124v2.remove(Integer.valueOf(i10));
            b10 = this.f37123i2 & (127 - (1 << (6 - i10)));
        }
        this.f37123i2 = (byte) b10;
        P3();
    }

    private void y3() {
        if (getArguments() != null) {
            if (getArguments().containsKey("data_source")) {
                this.V1 = getArguments().getInt("data_source");
            }
            if (getArguments().containsKey(O2)) {
                byte b10 = getArguments().getByte(O2);
                this.f37122b2 = b10;
                this.f37123i2 = b10;
            }
        }
    }

    private String z3(int i10) {
        int i11;
        switch (i10) {
            case 0:
                i11 = c.k.parent_control_time_control_sunday;
                break;
            case 1:
                i11 = c.k.parent_control_time_control_monday;
                break;
            case 2:
                i11 = c.k.parent_control_time_control_tuesday;
                break;
            case 3:
                i11 = c.k.parent_control_time_control_wednesday;
                break;
            case 4:
                i11 = c.k.parent_control_time_control_thursday;
                break;
            case 5:
                i11 = c.k.parent_control_time_control_friday;
                break;
            case 6:
                i11 = c.k.parent_control_time_control_saturday;
                break;
            default:
                return "";
        }
        return getString(i11);
    }

    /* access modifiers changed from: protected */
    public void L2(@Nullable Bundle bundle) {
        super.L2(bundle);
        D3();
        y3();
    }

    public void N3(a aVar) {
        this.f37126x2 = aVar;
    }

    /* access modifiers changed from: protected */
    public void q3(@Nullable Bundle bundle) {
        E3();
    }

    /* access modifiers changed from: protected */
    @NonNull
    /* renamed from: x3 */
    public b2 G2(@NonNull View view, @org.jetbrains.annotations.Nullable Bundle bundle) {
        b2 a10 = b2.a(view);
        this.f37125w2 = a10;
        return a10;
    }
}
