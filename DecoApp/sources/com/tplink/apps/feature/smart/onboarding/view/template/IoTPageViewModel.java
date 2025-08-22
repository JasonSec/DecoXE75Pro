package com.tplink.apps.feature.smart.onboarding.view.template;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;
import com.tplink.apps.extensions.spannable.TPSpannableStringBuilder;

public class IoTPageViewModel implements ParcelableViewModel {
    public static final Parcelable.Creator<IoTPageViewModel> CREATOR = new a();
    public static final int I = 1;
    private final int A;
    private final int B;
    private final int C;
    private View.OnClickListener D;
    private View.OnClickListener E;
    private View.OnClickListener F;
    private View.OnClickListener G;
    private View.OnClickListener H;
    @LayoutRes

    /* renamed from: a  reason: collision with root package name */
    private final int f41740a;
    @DrawableRes

    /* renamed from: b  reason: collision with root package name */
    private final int f41741b;

    /* renamed from: c  reason: collision with root package name */
    private final int f41742c;

    /* renamed from: d  reason: collision with root package name */
    private final String f41743d;

    /* renamed from: e  reason: collision with root package name */
    private final String f41744e;

    /* renamed from: f  reason: collision with root package name */
    private final int f41745f;

    /* renamed from: g  reason: collision with root package name */
    private final int f41746g;

    /* renamed from: h  reason: collision with root package name */
    private final int f41747h;

    /* renamed from: i  reason: collision with root package name */
    private final int f41748i;

    /* renamed from: j  reason: collision with root package name */
    private final int f41749j;

    /* renamed from: k  reason: collision with root package name */
    private final String f41750k;

    /* renamed from: l  reason: collision with root package name */
    private final int f41751l;

    /* renamed from: m  reason: collision with root package name */
    private final int f41752m;

    /* renamed from: n  reason: collision with root package name */
    private final int f41753n;

    /* renamed from: o  reason: collision with root package name */
    private final TPSpannableStringBuilder f41754o;

    /* renamed from: p  reason: collision with root package name */
    private final int f41755p;

    /* renamed from: q  reason: collision with root package name */
    private final IoTPageTipViewModel f41756q;

    /* renamed from: r  reason: collision with root package name */
    private final IoTPageResetTipViewModel f41757r;

    /* renamed from: s  reason: collision with root package name */
    private final int f41758s;

    /* renamed from: t  reason: collision with root package name */
    private final TPSpannableStringBuilder f41759t;

    /* renamed from: u  reason: collision with root package name */
    private final int f41760u;

    /* renamed from: v  reason: collision with root package name */
    private final TPSpannableStringBuilder f41761v;

    /* renamed from: w  reason: collision with root package name */
    private final int f41762w;

    /* renamed from: x  reason: collision with root package name */
    private final int f41763x;

    /* renamed from: y  reason: collision with root package name */
    private final int f41764y;

    /* renamed from: z  reason: collision with root package name */
    private final int f41765z;

    class a implements Parcelable.Creator<IoTPageViewModel> {
        a() {
        }

        /* renamed from: a */
        public IoTPageViewModel createFromParcel(Parcel parcel) {
            return new IoTPageViewModel(parcel);
        }

        /* renamed from: b */
        public IoTPageViewModel[] newArray(int i10) {
            return new IoTPageViewModel[i10];
        }
    }

    public static final class b {
        /* access modifiers changed from: private */
        public int A;
        /* access modifiers changed from: private */
        public int B;
        /* access modifiers changed from: private */
        public int C;
        /* access modifiers changed from: private */
        public View.OnClickListener D;
        /* access modifiers changed from: private */
        public View.OnClickListener E;
        /* access modifiers changed from: private */
        public View.OnClickListener F;
        /* access modifiers changed from: private */
        public View.OnClickListener G;
        /* access modifiers changed from: private */
        public View.OnClickListener H;
        /* access modifiers changed from: private */
        @LayoutRes

        /* renamed from: a  reason: collision with root package name */
        public int f41766a;
        /* access modifiers changed from: private */
        @DrawableRes

        /* renamed from: b  reason: collision with root package name */
        public int f41767b;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public int f41768c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public String f41769d;
        /* access modifiers changed from: private */

        /* renamed from: e  reason: collision with root package name */
        public String f41770e;
        /* access modifiers changed from: private */

        /* renamed from: f  reason: collision with root package name */
        public int f41771f;
        /* access modifiers changed from: private */

        /* renamed from: g  reason: collision with root package name */
        public int f41772g;
        /* access modifiers changed from: private */

        /* renamed from: h  reason: collision with root package name */
        public int f41773h;
        /* access modifiers changed from: private */

        /* renamed from: i  reason: collision with root package name */
        public int f41774i;
        /* access modifiers changed from: private */

        /* renamed from: j  reason: collision with root package name */
        public int f41775j;
        /* access modifiers changed from: private */

        /* renamed from: k  reason: collision with root package name */
        public String f41776k;
        /* access modifiers changed from: private */

        /* renamed from: l  reason: collision with root package name */
        public int f41777l;
        /* access modifiers changed from: private */

        /* renamed from: m  reason: collision with root package name */
        public int f41778m;
        /* access modifiers changed from: private */

        /* renamed from: n  reason: collision with root package name */
        public int f41779n;
        /* access modifiers changed from: private */

        /* renamed from: o  reason: collision with root package name */
        public TPSpannableStringBuilder f41780o;
        /* access modifiers changed from: private */

        /* renamed from: p  reason: collision with root package name */
        public int f41781p;
        /* access modifiers changed from: private */

        /* renamed from: q  reason: collision with root package name */
        public IoTPageTipViewModel f41782q;
        /* access modifiers changed from: private */

        /* renamed from: r  reason: collision with root package name */
        public IoTPageResetTipViewModel f41783r;
        /* access modifiers changed from: private */

        /* renamed from: s  reason: collision with root package name */
        public int f41784s;
        /* access modifiers changed from: private */

        /* renamed from: t  reason: collision with root package name */
        public TPSpannableStringBuilder f41785t;
        /* access modifiers changed from: private */

        /* renamed from: u  reason: collision with root package name */
        public int f41786u;
        /* access modifiers changed from: private */

        /* renamed from: v  reason: collision with root package name */
        public TPSpannableStringBuilder f41787v;
        /* access modifiers changed from: private */

        /* renamed from: w  reason: collision with root package name */
        public int f41788w;
        /* access modifiers changed from: private */

        /* renamed from: x  reason: collision with root package name */
        public int f41789x;
        /* access modifiers changed from: private */

        /* renamed from: y  reason: collision with root package name */
        public int f41790y;
        /* access modifiers changed from: private */

        /* renamed from: z  reason: collision with root package name */
        public int f41791z;

        public b() {
        }

        public b(IoTPageViewModel ioTPageViewModel) {
            this.f41766a = ioTPageViewModel.m();
            this.f41767b = ioTPageViewModel.G();
            this.f41768c = ioTPageViewModel.t();
            this.f41769d = ioTPageViewModel.w();
            this.f41770e = ioTPageViewModel.H();
            this.f41771f = ioTPageViewModel.b();
            this.f41772g = ioTPageViewModel.c();
            this.f41773h = ioTPageViewModel.i();
            this.f41774i = ioTPageViewModel.f();
            this.f41775j = ioTPageViewModel.k();
            this.f41776k = ioTPageViewModel.d();
            this.f41777l = ioTPageViewModel.n();
            this.f41778m = ioTPageViewModel.o();
            this.f41779n = ioTPageViewModel.e0();
            this.f41780o = ioTPageViewModel.d0();
            this.f41781p = ioTPageViewModel.b0();
            this.f41782q = ioTPageViewModel.c0();
            this.f41784s = ioTPageViewModel.s();
            this.f41785t = ioTPageViewModel.p();
            this.f41786u = ioTPageViewModel.Z();
            this.f41787v = ioTPageViewModel.X();
            this.f41788w = ioTPageViewModel.Y();
            this.f41789x = ioTPageViewModel.L();
            this.f41790y = ioTPageViewModel.S();
            this.f41791z = ioTPageViewModel.W();
            this.A = ioTPageViewModel.K();
            this.B = ioTPageViewModel.a0();
            this.C = ioTPageViewModel.v();
            this.D = ioTPageViewModel.E();
            this.E = ioTPageViewModel.J();
            this.F = ioTPageViewModel.Q();
            this.G = ioTPageViewModel.V();
            this.H = ioTPageViewModel.u();
        }

        public IoTPageViewModel I() {
            return new IoTPageViewModel(this, (a) null);
        }

        public b J(@DrawableRes int i10) {
            this.f41771f = i10;
            return this;
        }

        public b K(@DrawableRes int i10) {
            this.f41772g = i10;
            return this;
        }

        public b L(@DrawableRes int i10) {
            this.f41774i = i10;
            return this;
        }

        public b M(@DrawableRes int i10) {
            this.f41773h = i10;
            return this;
        }

        public b N(@DrawableRes int i10) {
            this.f41775j = i10;
            return this;
        }

        public b O(String str) {
            this.f41776k = str;
            return this;
        }

        public b P(@LayoutRes int i10) {
            this.f41766a = i10;
            return this;
        }

        public b Q(@DrawableRes int i10) {
            this.f41777l = i10;
            return this;
        }

        public b R(@DrawableRes int i10) {
            this.f41778m = i10;
            return this;
        }

        public b S(TPSpannableStringBuilder tPSpannableStringBuilder) {
            this.f41785t = tPSpannableStringBuilder;
            return this;
        }

        public b T(@StringRes int i10) {
            this.f41784s = i10;
            return this;
        }

        public b U(int i10) {
            this.f41768c = i10;
            return this;
        }

        public b V(@StringRes int i10) {
            this.C = i10;
            return this;
        }

        public b W(View.OnClickListener onClickListener) {
            this.H = onClickListener;
            return this;
        }

        public b X(String str) {
            this.f41769d = str;
            return this;
        }

        public b Y(View.OnClickListener onClickListener) {
            this.D = onClickListener;
            return this;
        }

        public b Z(@DrawableRes int i10) {
            this.f41767b = i10;
            return this;
        }

        public b a0(String str) {
            this.f41770e = str;
            return this;
        }

        public b b0(View.OnClickListener onClickListener) {
            this.E = onClickListener;
            return this;
        }

        public b c0(int i10) {
            this.A = i10;
            return this;
        }

        public b d0(@StringRes int i10) {
            this.f41789x = i10;
            return this;
        }

        public b e0(View.OnClickListener onClickListener) {
            this.F = onClickListener;
            return this;
        }

        public b f0(@StringRes int i10) {
            this.f41790y = i10;
            return this;
        }

        public b g0(IoTPageResetTipViewModel ioTPageResetTipViewModel) {
            this.f41783r = ioTPageResetTipViewModel;
            return this;
        }

        public b h0(View.OnClickListener onClickListener) {
            this.G = onClickListener;
            return this;
        }

        public b i0(@StringRes int i10) {
            this.f41791z = i10;
            return this;
        }

        public b j0(TPSpannableStringBuilder tPSpannableStringBuilder) {
            this.f41787v = tPSpannableStringBuilder;
            return this;
        }

        public b k0(@ColorInt int i10) {
            this.f41788w = i10;
            return this;
        }

        public b l0(@StringRes int i10) {
            this.f41786u = i10;
            return this;
        }

        public b m0(int i10) {
            this.B = i10;
            return this;
        }

        public b n0(@LayoutRes int i10) {
            this.f41781p = i10;
            return this;
        }

        public b o0(IoTPageTipViewModel ioTPageTipViewModel) {
            this.f41782q = ioTPageTipViewModel;
            return this;
        }

        public b p0(TPSpannableStringBuilder tPSpannableStringBuilder) {
            this.f41780o = tPSpannableStringBuilder;
            return this;
        }

        public b q0(@StringRes int i10) {
            this.f41779n = i10;
            return this;
        }
    }

    protected IoTPageViewModel(Parcel parcel) {
        this.f41740a = parcel.readInt();
        this.f41741b = parcel.readInt();
        this.f41742c = parcel.readInt();
        this.f41743d = parcel.readString();
        this.f41744e = parcel.readString();
        this.f41745f = parcel.readInt();
        this.f41746g = parcel.readInt();
        this.f41747h = parcel.readInt();
        this.f41748i = parcel.readInt();
        this.f41749j = parcel.readInt();
        this.f41750k = parcel.readString();
        this.f41751l = parcel.readInt();
        this.f41752m = parcel.readInt();
        this.f41753n = parcel.readInt();
        this.f41754o = (TPSpannableStringBuilder) parcel.readSerializable();
        this.f41755p = parcel.readInt();
        this.f41756q = (IoTPageTipViewModel) parcel.readParcelable(IoTPageTipViewModel.class.getClassLoader());
        this.f41757r = (IoTPageResetTipViewModel) parcel.readParcelable(IoTPageResetTipViewModel.class.getClassLoader());
        this.f41758s = parcel.readInt();
        this.f41759t = (TPSpannableStringBuilder) parcel.readSerializable();
        this.f41760u = parcel.readInt();
        this.f41761v = (TPSpannableStringBuilder) parcel.readSerializable();
        this.f41762w = parcel.readInt();
        this.f41763x = parcel.readInt();
        this.f41764y = parcel.readInt();
        this.f41765z = parcel.readInt();
        this.A = parcel.readInt();
        this.B = parcel.readInt();
        this.C = parcel.readInt();
    }

    private IoTPageViewModel(b bVar) {
        this.f41740a = bVar.f41766a;
        this.f41741b = bVar.f41767b;
        this.f41742c = bVar.f41768c;
        this.f41743d = bVar.f41769d;
        this.f41744e = bVar.f41770e;
        this.f41745f = bVar.f41771f;
        this.f41746g = bVar.f41772g;
        this.f41747h = bVar.f41773h;
        this.f41748i = bVar.f41774i;
        this.f41749j = bVar.f41775j;
        this.f41750k = bVar.f41776k;
        this.f41751l = bVar.f41777l;
        this.f41752m = bVar.f41778m;
        this.f41753n = bVar.f41779n;
        this.f41754o = bVar.f41780o;
        this.f41755p = bVar.f41781p;
        this.f41756q = bVar.f41782q;
        this.f41757r = bVar.f41783r;
        this.f41758s = bVar.f41784s;
        this.f41759t = bVar.f41785t;
        this.f41760u = bVar.f41786u;
        this.f41761v = bVar.f41787v;
        this.f41762w = bVar.f41788w;
        this.f41763x = bVar.f41789x;
        this.f41764y = bVar.f41790y;
        this.f41765z = bVar.f41791z;
        this.A = bVar.A;
        this.B = bVar.B;
        this.C = bVar.C;
        this.D = bVar.D;
        this.E = bVar.E;
        this.F = bVar.F;
        this.G = bVar.G;
        this.H = bVar.H;
    }

    /* synthetic */ IoTPageViewModel(b bVar, a aVar) {
        this(bVar);
    }

    public View.OnClickListener E() {
        return this.D;
    }

    public int G() {
        return this.f41741b;
    }

    public String H() {
        return this.f41744e;
    }

    public View.OnClickListener J() {
        return this.E;
    }

    public int K() {
        return this.A;
    }

    public int L() {
        return this.f41763x;
    }

    public View.OnClickListener Q() {
        return this.F;
    }

    public int S() {
        return this.f41764y;
    }

    public IoTPageResetTipViewModel T() {
        return this.f41757r;
    }

    public View.OnClickListener V() {
        return this.G;
    }

    public int W() {
        return this.f41765z;
    }

    public TPSpannableStringBuilder X() {
        return this.f41761v;
    }

    public int Y() {
        return this.f41762w;
    }

    public int Z() {
        return this.f41760u;
    }

    public int a0() {
        return this.B;
    }

    public int b() {
        return this.f41745f;
    }

    public int b0() {
        return this.f41755p;
    }

    public int c() {
        return this.f41746g;
    }

    public IoTPageTipViewModel c0() {
        return this.f41756q;
    }

    public String d() {
        return this.f41750k;
    }

    public TPSpannableStringBuilder d0() {
        return this.f41754o;
    }

    public int describeContents() {
        return 0;
    }

    public int e0() {
        return this.f41753n;
    }

    public int f() {
        return this.f41748i;
    }

    public int i() {
        return this.f41747h;
    }

    public int k() {
        return this.f41749j;
    }

    public int m() {
        return this.f41740a;
    }

    public int n() {
        return this.f41751l;
    }

    public int o() {
        return this.f41752m;
    }

    public TPSpannableStringBuilder p() {
        return this.f41759t;
    }

    public int s() {
        return this.f41758s;
    }

    public int t() {
        return this.f41742c;
    }

    public View.OnClickListener u() {
        return this.H;
    }

    public int v() {
        return this.C;
    }

    public String w() {
        return this.f41743d;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f41740a);
        parcel.writeInt(this.f41741b);
        parcel.writeInt(this.f41742c);
        parcel.writeString(this.f41743d);
        parcel.writeString(this.f41744e);
        parcel.writeInt(this.f41745f);
        parcel.writeInt(this.f41746g);
        parcel.writeInt(this.f41747h);
        parcel.writeInt(this.f41748i);
        parcel.writeInt(this.f41749j);
        parcel.writeString(this.f41750k);
        parcel.writeInt(this.f41751l);
        parcel.writeInt(this.f41752m);
        parcel.writeInt(this.f41753n);
        parcel.writeSerializable(this.f41754o);
        parcel.writeInt(this.f41755p);
        parcel.writeParcelable(this.f41756q, i10);
        parcel.writeParcelable(this.f41757r, i10);
        parcel.writeSerializable(Integer.valueOf(this.f41758s));
        parcel.writeSerializable(this.f41759t);
        parcel.writeSerializable(Integer.valueOf(this.f41760u));
        parcel.writeSerializable(this.f41761v);
        parcel.writeSerializable(Integer.valueOf(this.f41762w));
        parcel.writeInt(this.f41763x);
        parcel.writeInt(this.f41764y);
        parcel.writeInt(this.f41765z);
        parcel.writeInt(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C);
    }
}
