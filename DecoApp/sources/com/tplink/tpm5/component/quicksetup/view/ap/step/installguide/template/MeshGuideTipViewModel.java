package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;
import java.util.List;

public class MeshGuideTipViewModel implements ParcelableViewModel {
    public static final Parcelable.Creator<MeshGuideTipViewModel> CREATOR = new a();
    @DrawableRes

    /* renamed from: a  reason: collision with root package name */
    private final int f76884a;

    /* renamed from: b  reason: collision with root package name */
    private List<String> f76885b;

    class a implements Parcelable.Creator<MeshGuideTipViewModel> {
        a() {
        }

        /* renamed from: a */
        public MeshGuideTipViewModel createFromParcel(Parcel parcel) {
            return new MeshGuideTipViewModel(parcel);
        }

        /* renamed from: b */
        public MeshGuideTipViewModel[] newArray(int i10) {
            return new MeshGuideTipViewModel[i10];
        }
    }

    public static final class b {
        /* access modifiers changed from: private */
        @DrawableRes

        /* renamed from: a  reason: collision with root package name */
        public int f76886a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public List<String> f76887b;

        public b() {
        }

        public b(@NonNull MeshGuideTipViewModel meshGuideTipViewModel) {
            this.f76886a = meshGuideTipViewModel.b();
            this.f76887b = meshGuideTipViewModel.c();
        }

        public MeshGuideTipViewModel c() {
            return new MeshGuideTipViewModel(this);
        }

        public b d(@DrawableRes int i10) {
            this.f76886a = i10;
            return this;
        }

        public b e(List<String> list) {
            this.f76887b = list;
            return this;
        }
    }

    protected MeshGuideTipViewModel(@NonNull Parcel parcel) {
        this.f76884a = parcel.readInt();
        parcel.readList(this.f76885b, String.class.getClassLoader());
    }

    public MeshGuideTipViewModel(@NonNull b bVar) {
        this.f76884a = bVar.f76886a;
        this.f76885b = bVar.f76887b;
    }

    public int b() {
        return this.f76884a;
    }

    public List<String> c() {
        return this.f76885b;
    }

    public int describeContents() {
        return 0;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f76884a);
        parcel.writeStringList(this.f76885b);
    }
}
