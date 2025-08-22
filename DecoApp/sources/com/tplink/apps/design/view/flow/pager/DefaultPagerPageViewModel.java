package com.tplink.apps.design.view.flow.pager;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.tplink.apps.design.view.flow.template.navigation.PageNavigationAction;
import com.tplink.apps.design.view.flow.template.page.PagerPageViewModel;
import com.tplink.apps.design.view.flow.template.page.ParcelableViewModel;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class DefaultPagerPageViewModel<T extends ParcelableViewModel> implements PagerPageViewModel<T> {
    public static final Parcelable.Creator<DefaultPagerPageViewModel<?>> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    private final String f29634a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f29635b;

    /* renamed from: c  reason: collision with root package name */
    private final T f29636c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Integer, PageNavigationAction> f29637d;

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
        public String f29638a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public Integer f29639b = -1;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public T f29640c;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public Map<Integer, PageNavigationAction> f29641d;

        public b() {
        }

        public b(PagerPageViewModel<T> pagerPageViewModel) {
            this.f29640c = pagerPageViewModel.e();
            this.f29639b = pagerPageViewModel.a();
            this.f29641d = pagerPageViewModel.j();
            this.f29638a = pagerPageViewModel.h();
        }

        public DefaultPagerPageViewModel<T> e() {
            return new DefaultPagerPageViewModel<>(this);
        }

        public b<T> f(String str) {
            this.f29638a = str;
            return this;
        }

        public b<T> g(Integer num) {
            this.f29639b = num;
            return this;
        }

        public b<T> h(Integer num, PageNavigationAction pageNavigationAction) {
            if (this.f29641d == null) {
                this.f29641d = new HashMap(16);
            }
            this.f29641d.put(num, pageNavigationAction);
            return this;
        }

        public b<T> i(Map<Integer, PageNavigationAction> map) {
            this.f29641d = map;
            return this;
        }

        public b<T> j(T t10) {
            this.f29640c = t10;
            return this;
        }
    }

    protected DefaultPagerPageViewModel(Parcel parcel) {
        T t10;
        Map<Integer, PageNavigationAction> map;
        this.f29634a = parcel.readString();
        this.f29635b = (Integer) parcel.readValue(Integer.class.getClassLoader());
        try {
            t10 = (ParcelableViewModel) parcel.readParcelable(Class.forName(parcel.readString()).getClassLoader());
        } catch (ClassNotFoundException unused) {
            t10 = null;
        }
        this.f29636c = t10;
        try {
            map = (Map) parcel.readBundle(getClass().getClassLoader()).getSerializable("pageNavigation");
        } catch (Exception unused2) {
            map = new HashMap<>();
        }
        this.f29637d = map;
    }

    protected DefaultPagerPageViewModel(b<T> bVar) {
        this.f29634a = bVar.f29638a;
        this.f29635b = bVar.f29639b;
        this.f29636c = bVar.f29640c;
        this.f29637d = bVar.f29641d;
    }

    public Integer a() {
        return this.f29635b;
    }

    public int describeContents() {
        return 0;
    }

    public T e() {
        return this.f29636c;
    }

    @Nullable
    public String h() {
        return this.f29634a;
    }

    public Map<Integer, PageNavigationAction> j() {
        return this.f29637d;
    }

    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f29634a);
        parcel.writeValue(this.f29635b);
        parcel.writeString(this.f29636c.getClass().getName());
        parcel.writeParcelable(this.f29636c, i10);
        Bundle bundle = new Bundle();
        bundle.putSerializable("pageNavigation", (Serializable) this.f29637d);
        parcel.writeBundle(bundle);
    }
}
