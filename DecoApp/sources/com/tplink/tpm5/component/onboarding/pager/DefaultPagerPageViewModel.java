package com.tplink.tpm5.component.onboarding.pager;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.onboarding.template.navigation.PageNavigationAction;
import com.tplink.tpm5.component.onboarding.template.page.PagerPageViewModel;
import com.tplink.tpm5.component.onboarding.template.page.ParcelableViewModel;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class DefaultPagerPageViewModel<T extends ParcelableViewModel> implements PagerPageViewModel<T> {
    public static final Parcelable.Creator<DefaultPagerPageViewModel<?>> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f75292a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f75293b;

    /* renamed from: c  reason: collision with root package name */
    private final T f75294c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, PageNavigationAction> f75295d;

    class a implements Parcelable.Creator<DefaultPagerPageViewModel<?>> {
        a() {
        }

        /* renamed from: a */
        public DefaultPagerPageViewModel<?> createFromParcel(Parcel parcel) {
            return new DefaultPagerPageViewModel<>(parcel);
        }

        /* renamed from: b */
        public DefaultPagerPageViewModel<?>[] newArray(int i10) {
            return new DefaultPagerPageViewModel[i10];
        }
    }

    public static class b<T extends ParcelableViewModel> {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public String f75296a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public Integer f75297b = Integer.valueOf(R.layout.fragment_onboarding_mesh_guide_generic);
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public T f75298c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public Map<Integer, PageNavigationAction> f75299d;

        public b() {
        }

        public b(PagerPageViewModel<T> pagerPageViewModel) {
            this.f75298c = pagerPageViewModel.e();
            this.f75297b = pagerPageViewModel.a();
            this.f75299d = pagerPageViewModel.j();
            this.f75296a = pagerPageViewModel.h();
        }

        public DefaultPagerPageViewModel<T> e() {
            return new DefaultPagerPageViewModel<>(this);
        }

        public b<T> f(String str) {
            this.f75296a = str;
            return this;
        }

        public b<T> g(Integer num) {
            this.f75297b = num;
            return this;
        }

        public b<T> h(Integer num, PageNavigationAction pageNavigationAction) {
            if (this.f75299d == null) {
                this.f75299d = new HashMap(16);
            }
            this.f75299d.put(num, pageNavigationAction);
            return this;
        }

        public b<T> i(Map<Integer, PageNavigationAction> map) {
            this.f75299d = map;
            return this;
        }

        public b<T> j(T t10) {
            this.f75298c = t10;
            return this;
        }
    }

    protected DefaultPagerPageViewModel(Parcel parcel) {
        T t10;
        Map<Integer, PageNavigationAction> map;
        this.f75292a = parcel.readString();
        this.f75293b = (Integer) parcel.readValue(Integer.class.getClassLoader());
        try {
            t10 = (ParcelableViewModel) parcel.readParcelable(Class.forName(parcel.readString()).getClassLoader());
        } catch (ClassNotFoundException unused) {
            t10 = null;
        }
        this.f75294c = t10;
        try {
            map = (Map) parcel.readBundle(getClass().getClassLoader()).getSerializable("pageNavigation");
        } catch (Exception unused2) {
            map = new HashMap<>();
        }
        this.f75295d = map;
    }

    protected DefaultPagerPageViewModel(b<T> bVar) {
        this.f75292a = bVar.f75296a;
        this.f75293b = bVar.f75297b;
        this.f75294c = bVar.f75298c;
        this.f75295d = bVar.f75299d;
    }

    public Integer a() {
        return this.f75293b;
    }

    public int describeContents() {
        return 0;
    }

    public T e() {
        return this.f75294c;
    }

    @Nullable
    public String h() {
        return this.f75292a;
    }

    public Map<Integer, PageNavigationAction> j() {
        return this.f75295d;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f75292a);
        parcel.writeValue(this.f75293b);
        parcel.writeString(this.f75294c.getClass().getName());
        parcel.writeParcelable(this.f75294c, i10);
        Bundle bundle = new Bundle();
        bundle.putSerializable("pageNavigation", (Serializable) this.f75295d);
        parcel.writeBundle(bundle);
    }
}
