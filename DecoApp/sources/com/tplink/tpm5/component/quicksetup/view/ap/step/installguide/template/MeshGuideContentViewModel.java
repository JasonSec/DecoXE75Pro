package com.tplink.tpm5.component.quicksetup.view.ap.step.installguide.template;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.AnimRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;
import java.util.ArrayList;
import java.util.List;

public class MeshGuideContentViewModel implements ParcelableViewModel {
    public static final Parcelable.Creator<MeshGuideContentViewModel> CREATOR = new a();
    @DrawableRes

    /* renamed from: a  reason: collision with root package name */
    private final int f76796a;
    @DrawableRes

    /* renamed from: b  reason: collision with root package name */
    private final int f76797b;
    @AnimRes

    /* renamed from: c  reason: collision with root package name */
    private final int f76798c;
    /* access modifiers changed from: private */
    @DrawableRes

    /* renamed from: d  reason: collision with root package name */
    public final int f76799d;

    /* renamed from: e  reason: collision with root package name */
    private final List<String> f76800e;

    class a implements Parcelable.Creator<MeshGuideContentViewModel> {
        a() {
        }

        /* renamed from: a */
        public MeshGuideContentViewModel createFromParcel(Parcel parcel) {
            return new MeshGuideContentViewModel(parcel);
        }

        /* renamed from: b */
        public MeshGuideContentViewModel[] newArray(int i10) {
            return new MeshGuideContentViewModel[i10];
        }
    }

    public static final class b {
        /* access modifiers changed from: private */
        @DrawableRes

        /* renamed from: a  reason: collision with root package name */
        public int f76801a;
        /* access modifiers changed from: private */
        @DrawableRes

        /* renamed from: b  reason: collision with root package name */
        public int f76802b;
        /* access modifiers changed from: private */
        @AnimRes

        /* renamed from: c  reason: collision with root package name */
        public int f76803c;
        /* access modifiers changed from: private */
        @DrawableRes

        /* renamed from: d  reason: collision with root package name */
        public int f76804d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public final List<String> f76805e = new ArrayList();

        public b() {
        }

        public b(@NonNull MeshGuideContentViewModel meshGuideContentViewModel) {
            this.f76801a = meshGuideContentViewModel.c();
            this.f76802b = meshGuideContentViewModel.f();
            this.f76803c = meshGuideContentViewModel.d();
            this.f76804d = meshGuideContentViewModel.f76799d;
        }

        public MeshGuideContentViewModel f() {
            return new MeshGuideContentViewModel(this);
        }

        public b g(@DrawableRes int i10) {
            this.f76801a = i10;
            return this;
        }

        public b h(@AnimRes int i10) {
            this.f76803c = i10;
            return this;
        }

        public b i(@DrawableRes int i10) {
            this.f76802b = i10;
            return this;
        }

        public b j(@DrawableRes int i10) {
            this.f76804d = i10;
            return this;
        }

        public b k(List<String> list) {
            this.f76805e.addAll(list);
            return this;
        }
    }

    protected MeshGuideContentViewModel(@NonNull Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        this.f76800e = arrayList;
        this.f76796a = parcel.readInt();
        this.f76797b = parcel.readInt();
        this.f76798c = parcel.readInt();
        this.f76799d = parcel.readInt();
        parcel.readStringList(arrayList);
    }

    public MeshGuideContentViewModel(@NonNull b bVar) {
        ArrayList arrayList = new ArrayList();
        this.f76800e = arrayList;
        this.f76796a = bVar.f76801a;
        this.f76797b = bVar.f76802b;
        this.f76798c = bVar.f76803c;
        this.f76799d = bVar.f76804d;
        arrayList.addAll(bVar.f76805e);
    }

    public int c() {
        return this.f76796a;
    }

    public int d() {
        return this.f76798c;
    }

    public int describeContents() {
        return 0;
    }

    public int f() {
        return this.f76797b;
    }

    public int i() {
        return this.f76799d;
    }

    public List<String> k() {
        return this.f76800e;
    }

    public void writeToParcel(@NonNull Parcel parcel, int i10) {
        parcel.writeInt(this.f76796a);
        parcel.writeInt(this.f76797b);
        parcel.writeInt(this.f76798c);
        parcel.writeInt(this.f76799d);
        parcel.writeStringList(this.f76800e);
    }
}
