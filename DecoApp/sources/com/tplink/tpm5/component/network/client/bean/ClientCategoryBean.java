package com.tplink.tpm5.component.network.client.bean;

import com.tplink.tpm5.component.network.scaffold.bean.NetworkDeviceBean;
import io.reactivex.annotations.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

public class ClientCategoryBean {

    /* renamed from: a  reason: collision with root package name */
    private boolean f72439a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f72440b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f72441c;

    /* renamed from: d  reason: collision with root package name */
    private String f72442d;

    /* renamed from: e  reason: collision with root package name */
    private int f72443e;

    /* renamed from: f  reason: collision with root package name */
    private Boolean f72444f;

    /* renamed from: g  reason: collision with root package name */
    private int f72445g;
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private NetworkDeviceBean f72446h;

    /* renamed from: i  reason: collision with root package name */
    private List<ClientCategoryBean> f72447i;

    @Retention(RetentionPolicy.SOURCE)
    public @interface TitleSortMode {
        public static final int SORT_MODE_CLIENT_FING_TYPE_AUDIO_VIDEO = 19;
        public static final int SORT_MODE_CLIENT_FING_TYPE_HOME_OFFICE = 20;
        public static final int SORT_MODE_CLIENT_FING_TYPE_IOT_DEVICE = 21;
        public static final int SORT_MODE_CLIENT_FING_TYPE_MOBILE = 18;
        public static final int SORT_MODE_CLIENT_FING_TYPE_NETWORK = 22;
        public static final int SORT_MODE_CLIENT_NAME = 0;
        public static final int SORT_MODE_CLIENT_TYPE_IOT_DEVICE = 14;
        public static final int SORT_MODE_CLIENT_TYPE_LAPTOP = 12;
        public static final int SORT_MODE_CLIENT_TYPE_OTHER = 15;
        public static final int SORT_MODE_CLIENT_TYPE_PC = 13;
        public static final int SORT_MODE_CLIENT_TYPE_PHONE = 10;
        public static final int SORT_MODE_CLIENT_TYPE_TABLET = 11;
        public static final int SORT_MODE_CONNECTION_TYPE_BAND2_4 = 7;
        public static final int SORT_MODE_CONNECTION_TYPE_BAND5 = 6;
        public static final int SORT_MODE_CONNECTION_TYPE_BAND6 = 5;
        public static final int SORT_MODE_CONNECTION_TYPE_MLO = 4;
        public static final int SORT_MODE_CONNECTION_TYPE_OTHER = 9;
        public static final int SORT_MODE_CONNECTION_TYPE_WIRED = 8;
        public static final int SORT_MODE_IP_ADDRESS = 16;
        public static final int SORT_MODE_MAC_ADDRESS = 17;
        public static final int SORT_MODE_NETWORK_TYPE_GUEST = 2;
        public static final int SORT_MODE_NETWORK_TYPE_IOT = 3;
        public static final int SORT_MODE_NETWORK_TYPE_MAIN_MLO = 1;
    }

    public List<ClientCategoryBean> a() {
        return this.f72447i;
    }

    public NetworkDeviceBean b() {
        return this.f72446h;
    }

    public int c() {
        return this.f72445g;
    }

    public String d() {
        return this.f72442d;
    }

    public Boolean e() {
        return this.f72444f;
    }

    public int f() {
        return this.f72443e;
    }

    public boolean g() {
        return this.f72440b;
    }

    public boolean h() {
        return this.f72441c;
    }

    public boolean i() {
        return this.f72439a;
    }

    public void j(List<ClientCategoryBean> list) {
        this.f72447i = list;
    }

    public void k(boolean z10) {
        this.f72440b = z10;
    }

    public void l(NetworkDeviceBean networkDeviceBean) {
        this.f72446h = networkDeviceBean;
    }

    public void m(boolean z10) {
        this.f72441c = z10;
    }

    public void n(int i10) {
        this.f72445g = i10;
    }

    public void o(String str) {
        this.f72442d = str;
    }

    public void p(boolean z10) {
        this.f72439a = z10;
    }

    public void q(Boolean bool) {
        this.f72444f = bool;
    }

    public void r(int i10) {
        this.f72443e = i10;
    }
}
