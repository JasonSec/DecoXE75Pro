package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;

public class MeshGuidePagViewModel implements ParcelableViewModel {
    public static final String A = "pag/onboarding/installguide/mesh_onboarding_dsl_splitter_ethernet_outlet.pag";
    public static final Parcelable.Creator<MeshGuidePagViewModel> CREATOR = new a();

    /* renamed from: c  reason: collision with root package name */
    public static final String f76806c = "pag/onboarding/installguide/mesh_onboarding_restart_modem.pag";

    /* renamed from: d  reason: collision with root package name */
    public static final String f76807d = "pag/onboarding/installguide/mesh_onboarding_deco_modem.pag";

    /* renamed from: e  reason: collision with root package name */
    public static final String f76808e = "pag/onboarding/installguide/mesh_onboarding_m5_modem.pag";

    /* renamed from: f  reason: collision with root package name */
    public static final String f76809f = "pag/onboarding/installguide/mesh_onboarding_dsl_modem.pag";

    /* renamed from: g  reason: collision with root package name */
    public static final String f76810g = "pag/onboarding/installguide/mesh_onboarding_m4_modem.pag";

    /* renamed from: h  reason: collision with root package name */
    public static final String f76811h = "pag/onboarding/installguide/mesh_onboarding_be25_modem.pag";

    /* renamed from: i  reason: collision with root package name */
    public static final String f76812i = "pag/onboarding/installguide/mesh_onboarding_deco_lan_port.pag";

    /* renamed from: j  reason: collision with root package name */
    public static final String f76813j = "pag/onboarding/installguide/mesh_onboarding_m5_lan_port.pag";

    /* renamed from: k  reason: collision with root package name */
    public static final String f76814k = "pag/onboarding/installguide/mesh_onboarding_dsl_lan_port.pag";

    /* renamed from: l  reason: collision with root package name */
    public static final String f76815l = "pag/onboarding/installguide/mesh_onboarding_m4_lan_port.pag";

    /* renamed from: m  reason: collision with root package name */
    public static final String f76816m = "pag/onboarding/installguide/mesh_onboarding_be25_lan_port.pag";

    /* renamed from: n  reason: collision with root package name */
    public static final String f76817n = "pag/onboarding/installguide/mesh_onboarding_poe_modem.pag";

    /* renamed from: o  reason: collision with root package name */
    public static final String f76818o = "pag/onboarding/installguide/mesh_onboarding_poe_router.pag";

    /* renamed from: p  reason: collision with root package name */
    public static final String f76819p = "pag/onboarding/installguide/mesh_onboarding_poe_lan_port.pag";

    /* renamed from: q  reason: collision with root package name */
    public static final String f76820q = "pag/onboarding/installguide/mesh_onboarding_outdoor_modem.pag";

    /* renamed from: r  reason: collision with root package name */
    public static final String f76821r = "pag/onboarding/installguide/mesh_onboarding_outdoor_router.pag";

    /* renamed from: s  reason: collision with root package name */
    public static final String f76822s = "pag/onboarding/installguide/mesh_onboarding_outdoor_switch_modem.pag";

    /* renamed from: t  reason: collision with root package name */
    public static final String f76823t = "pag/onboarding/installguide/mesh_onboarding_outdoor_switch_router.pag";

    /* renamed from: u  reason: collision with root package name */
    public static final String f76824u = "pag/onboarding/installguide/mesh_onboarding_combo_modem.pag";

    /* renamed from: v  reason: collision with root package name */
    public static final String f76825v = "pag/onboarding/installguide/mesh_onboarding_combo_lan_port.pag";

    /* renamed from: w  reason: collision with root package name */
    public static final String f76826w = "pag/onboarding/installguide/mesh_onboarding_sfp_port_modem.pag";

    /* renamed from: x  reason: collision with root package name */
    public static final String f76827x = "pag/onboarding/installguide/mesh_onboarding_sfp_port_lan_port.pag";

    /* renamed from: y  reason: collision with root package name */
    public static final String f76828y = "pag/onboarding/installguide/mesh_onboarding_cpe_insert_sim_card.pag";

    /* renamed from: z  reason: collision with root package name */
    public static final String f76829z = "pag/onboarding/installguide/mesh_onboarding_dsl_port_ethernet_outlet.pag";
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final String f76830a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f76831b;

    class a implements Parcelable.Creator<MeshGuidePagViewModel> {
        a() {
        }

        /* renamed from: a */
        public MeshGuidePagViewModel createFromParcel(Parcel parcel) {
            return new MeshGuidePagViewModel(parcel);
        }

        /* renamed from: b */
        public MeshGuidePagViewModel[] newArray(int i10) {
            return new MeshGuidePagViewModel[i10];
        }
    }

    public static final class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f76832a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f76833b;

        public b() {
        }

        public b(MeshGuidePagViewModel meshGuidePagViewModel) {
            this.f76832a = meshGuidePagViewModel.f76830a;
            this.f76833b = meshGuidePagViewModel.f76831b;
        }

        public MeshGuidePagViewModel c() {
            return new MeshGuidePagViewModel(this);
        }

        public b d(int i10) {
            this.f76833b = i10;
            return this;
        }

        public b e(String str) {
            this.f76832a = str;
            return this;
        }
    }

    protected MeshGuidePagViewModel(Parcel parcel) {
        this.f76830a = parcel.readString();
        this.f76831b = parcel.readInt();
    }

    public MeshGuidePagViewModel(b bVar) {
        this.f76830a = bVar.f76832a;
        this.f76831b = bVar.f76833b;
    }

    public int d() {
        return this.f76831b;
    }

    public int describeContents() {
        return 0;
    }

    public String f() {
        return this.f76830a;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeString(this.f76830a);
        parcel.writeInt(this.f76831b);
    }
}
