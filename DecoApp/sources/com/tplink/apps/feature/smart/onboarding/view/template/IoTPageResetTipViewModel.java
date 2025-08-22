package com.tplink.apps.feature.smart.onboarding.view.template;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;

public class IoTPageResetTipViewModel implements ParcelableViewModel {
    public static final Parcelable.Creator<IoTPageResetTipViewModel> CREATOR = new a();
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final int f41710a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f41711b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final int f41712c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final int f41713d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final int f41714e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public final int f41715f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final int f41716g;

    /* renamed from: h  reason: collision with root package name */
    private View.OnClickListener f41717h;

    class a implements Parcelable.Creator<IoTPageResetTipViewModel> {
        a() {
        }

        /* renamed from: a */
        public IoTPageResetTipViewModel createFromParcel(Parcel parcel) {
            return new IoTPageResetTipViewModel(parcel);
        }

        /* renamed from: b */
        public IoTPageResetTipViewModel[] newArray(int i10) {
            return new IoTPageResetTipViewModel[i10];
        }
    }

    public static final class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f41718a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public int f41719b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f41720c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public int f41721d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public int f41722e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f41723f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f41724g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public View.OnClickListener f41725h;

        public b() {
        }

        public b(IoTPageResetTipViewModel ioTPageResetTipViewModel) {
            this.f41718a = ioTPageResetTipViewModel.f41710a;
            this.f41719b = ioTPageResetTipViewModel.f41711b;
            this.f41720c = ioTPageResetTipViewModel.f41712c;
            this.f41721d = ioTPageResetTipViewModel.f41713d;
            this.f41722e = ioTPageResetTipViewModel.f41714e;
            this.f41723f = ioTPageResetTipViewModel.f41715f;
            this.f41724g = ioTPageResetTipViewModel.f41716g;
            this.f41725h = ioTPageResetTipViewModel.t();
        }

        public IoTPageResetTipViewModel i() {
            return new IoTPageResetTipViewModel(this, (a) null);
        }

        public b j(@DrawableRes int i10) {
            this.f41719b = i10;
            return this;
        }

        public b k(@StringRes int i10) {
            this.f41718a = i10;
            return this;
        }

        public b l(@StringRes int i10) {
            this.f41720c = i10;
            return this;
        }

        public b m(@StringRes int i10) {
            this.f41723f = i10;
            return this;
        }

        public b n(View.OnClickListener onClickListener) {
            this.f41725h = onClickListener;
            return this;
        }

        public b o(@StringRes int i10) {
            this.f41724g = i10;
            return this;
        }

        public b p(@StringRes int i10) {
            this.f41721d = i10;
            return this;
        }

        public b q(@StringRes int i10) {
            this.f41722e = i10;
            return this;
        }
    }

    protected IoTPageResetTipViewModel(Parcel parcel) {
        this.f41710a = parcel.readInt();
        this.f41711b = parcel.readInt();
        this.f41712c = parcel.readInt();
        this.f41713d = parcel.readInt();
        this.f41714e = parcel.readInt();
        this.f41715f = parcel.readInt();
        this.f41716g = parcel.readInt();
    }

    private IoTPageResetTipViewModel(b bVar) {
        this.f41710a = bVar.f41718a;
        this.f41711b = bVar.f41719b;
        this.f41712c = bVar.f41720c;
        this.f41713d = bVar.f41721d;
        this.f41714e = bVar.f41722e;
        this.f41715f = bVar.f41723f;
        this.f41716g = bVar.f41724g;
        this.f41717h = bVar.f41725h;
    }

    /* synthetic */ IoTPageResetTipViewModel(b bVar, a aVar) {
        this(bVar);
    }

    public int describeContents() {
        return 0;
    }

    public int n() {
        return this.f41711b;
    }

    public int o() {
        return this.f41710a;
    }

    public int p() {
        return this.f41712c;
    }

    public int s() {
        return this.f41715f;
    }

    public View.OnClickListener t() {
        return this.f41717h;
    }

    public int u() {
        return this.f41716g;
    }

    public int v() {
        return this.f41713d;
    }

    public int w() {
        return this.f41714e;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f41710a);
        parcel.writeInt(this.f41711b);
        parcel.writeInt(this.f41712c);
        parcel.writeInt(this.f41713d);
        parcel.writeInt(this.f41714e);
        parcel.writeInt(this.f41715f);
        parcel.writeInt(this.f41716g);
    }
}
