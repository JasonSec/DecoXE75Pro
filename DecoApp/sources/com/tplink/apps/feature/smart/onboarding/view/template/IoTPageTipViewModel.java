package com.tplink.apps.feature.smart.onboarding.view.template;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.StringRes;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;

public class IoTPageTipViewModel implements ParcelableViewModel {
    public static final Parcelable.Creator<IoTPageTipViewModel> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final int f41726a;

    /* renamed from: b  reason: collision with root package name */
    private final TPSpannableStringBuilder f41727b;

    /* renamed from: c  reason: collision with root package name */
    private final TPSpannableStringBuilder f41728c;

    /* renamed from: d  reason: collision with root package name */
    private final int f41729d;

    /* renamed from: e  reason: collision with root package name */
    private final TPSpannableStringBuilder f41730e;

    /* renamed from: f  reason: collision with root package name */
    private final TPSpannableStringBuilder f41731f;

    /* renamed from: g  reason: collision with root package name */
    private final int f41732g;

    class a implements Parcelable.Creator<IoTPageTipViewModel> {
        a() {
        }

        /* renamed from: a */
        public IoTPageTipViewModel createFromParcel(Parcel parcel) {
            return new IoTPageTipViewModel(parcel);
        }

        /* renamed from: b */
        public IoTPageTipViewModel[] newArray(int i10) {
            return new IoTPageTipViewModel[i10];
        }
    }

    public static final class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f41733a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public TPSpannableStringBuilder f41734b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public TPSpannableStringBuilder f41735c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f41736d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public TPSpannableStringBuilder f41737e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public TPSpannableStringBuilder f41738f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f41739g;

        public b() {
        }

        public b(IoTPageTipViewModel ioTPageTipViewModel) {
            this.f41733a = ioTPageTipViewModel.m();
            this.f41734b = ioTPageTipViewModel.d();
            this.f41735c = ioTPageTipViewModel.b();
            this.f41736d = ioTPageTipViewModel.c();
            this.f41737e = ioTPageTipViewModel.k();
            this.f41738f = ioTPageTipViewModel.f();
            this.f41739g = ioTPageTipViewModel.i();
        }

        public IoTPageTipViewModel h() {
            return new IoTPageTipViewModel(this, (a) null);
        }

        public b i(TPSpannableStringBuilder tPSpannableStringBuilder) {
            this.f41735c = tPSpannableStringBuilder;
            return this;
        }

        public b j(@StringRes int i10) {
            this.f41736d = i10;
            return this;
        }

        public b k(TPSpannableStringBuilder tPSpannableStringBuilder) {
            this.f41734b = tPSpannableStringBuilder;
            return this;
        }

        public b l(TPSpannableStringBuilder tPSpannableStringBuilder) {
            this.f41738f = tPSpannableStringBuilder;
            return this;
        }

        public b m(@StringRes int i10) {
            this.f41739g = i10;
            return this;
        }

        public b n(TPSpannableStringBuilder tPSpannableStringBuilder) {
            this.f41737e = tPSpannableStringBuilder;
            return this;
        }

        public b o(@StringRes int i10) {
            this.f41733a = i10;
            return this;
        }
    }

    protected IoTPageTipViewModel(Parcel parcel) {
        this.f41726a = parcel.readInt();
        this.f41727b = (TPSpannableStringBuilder) parcel.readSerializable();
        this.f41728c = (TPSpannableStringBuilder) parcel.readSerializable();
        this.f41729d = parcel.readInt();
        this.f41730e = (TPSpannableStringBuilder) parcel.readSerializable();
        this.f41731f = (TPSpannableStringBuilder) parcel.readSerializable();
        this.f41732g = parcel.readInt();
    }

    private IoTPageTipViewModel(b bVar) {
        this.f41726a = bVar.f41733a;
        this.f41727b = bVar.f41734b;
        this.f41728c = bVar.f41735c;
        this.f41729d = bVar.f41736d;
        this.f41730e = bVar.f41737e;
        this.f41731f = bVar.f41738f;
        this.f41732g = bVar.f41739g;
    }

    /* synthetic */ IoTPageTipViewModel(b bVar, a aVar) {
        this(bVar);
    }

    public TPSpannableStringBuilder b() {
        return this.f41728c;
    }

    public int c() {
        return this.f41729d;
    }

    public TPSpannableStringBuilder d() {
        return this.f41727b;
    }

    public int describeContents() {
        return 0;
    }

    public TPSpannableStringBuilder f() {
        return this.f41731f;
    }

    public int i() {
        return this.f41732g;
    }

    public TPSpannableStringBuilder k() {
        return this.f41730e;
    }

    public int m() {
        return this.f41726a;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f41726a);
        parcel.writeSerializable(this.f41727b);
        parcel.writeSerializable(this.f41728c);
        parcel.writeInt(this.f41729d);
        parcel.writeSerializable(this.f41730e);
        parcel.writeSerializable(this.f41731f);
        parcel.writeInt(this.f41732g);
    }
}
