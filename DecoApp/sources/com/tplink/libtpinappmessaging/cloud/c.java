package com.tplink.libtpinappmessaging.cloud;

import android.text.TextUtils;
import cd.b;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.CanaryUserStatus;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.DiscoverEntranceResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.Event;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.MaterialsResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskParams;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.ShowedTaskResult;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.TokenInfo;
import com.tplink.libtpinappmessaging.utils.i;
import dd.e;
import dd.h;
import io.reactivex.z;
import java.util.List;
import retrofit2.s;
import zc.a;

public class c implements h {

    /* renamed from: i  reason: collision with root package name */
    private static final String f55389i = "IAMCloudImp";

    /* renamed from: a  reason: collision with root package name */
    private String f55390a;

    /* renamed from: b  reason: collision with root package name */
    private String f55391b;

    /* renamed from: c  reason: collision with root package name */
    private a f55392c;

    /* renamed from: d  reason: collision with root package name */
    private final String f55393d;

    /* renamed from: e  reason: collision with root package name */
    private final String f55394e;

    /* renamed from: f  reason: collision with root package name */
    private String f55395f = "US";

    /* renamed from: g  reason: collision with root package name */
    private String f55396g;

    /* renamed from: h  reason: collision with root package name */
    private String f55397h;

    public c(a aVar, String str, String str2) {
        this.f55392c = aVar;
        this.f55393d = str;
        this.f55394e = str2;
    }

    public void a(String str) {
        this.f55390a = str;
    }

    public void b(String str) {
        this.f55395f = str;
    }

    public z<s<ShowedTaskResult>> c(String str, String str2) {
        ShowedTaskParams showedTaskParams = new ShowedTaskParams();
        showedTaskParams.setAccountId(this.f55390a);
        showedTaskParams.setTaskId(str);
        return this.f55392c.e(this.f55391b, showedTaskParams, this.f55395f, this.f55396g, str2);
    }

    public void clear() {
        this.f55390a = null;
    }

    public void d(String str, String str2, e eVar) {
        b.a().execute(new d(str, str2, this.f55393d, eVar));
    }

    public void e(Event event) {
        if (i.g().f() == 1) {
            td.a.e(f55389i, "data analysis disable,do not upload event");
        } else {
            this.f55392c.b(this.f55391b, event, this.f55395f, this.f55396g).O(new b()).N0(io.reactivex.schedulers.b.b(cd.a.a())).J0();
        }
    }

    public z<CanaryUserStatus> f(String str, String str2, String str3, String str4) {
        a aVar = this.f55392c;
        if (!TextUtils.isEmpty(this.f55391b)) {
            str = this.f55391b;
        }
        return aVar.d(str, str2, str3, str4);
    }

    public void g(String str) {
        this.f55391b = str;
    }

    public z<s<CanaryUserStatus>> h(String str, String str2) {
        return this.f55392c.g(this.f55391b, this.f55390a, str, this.f55395f, this.f55396g, str2);
    }

    public void i(String str, String str2, e eVar, boolean z10) {
        b.a().execute(new d(str, str2, z10 ? this.f55393d : this.f55394e, eVar));
    }

    public z<TokenInfo> j(String str) {
        return this.f55392c.f(this.f55391b, str, this.f55395f);
    }

    public z<s<DiscoverEntranceResult>> k(String str, long j10, int i10, String str2) {
        return this.f55392c.a(this.f55391b, this.f55390a, j10, i10, str, this.f55396g, str2);
    }

    public void l(Event event, int i10) {
        this.f55392c.c(this.f55391b, event, this.f55395f, i10, this.f55396g).O(new b()).N0(io.reactivex.schedulers.b.b(cd.a.a())).J0();
    }

    public void m(String str) {
        this.f55396g = str;
    }

    public z<s<MaterialsResult>> n(String str, String str2) {
        return this.f55392c.i(this.f55391b, this.f55390a, str, this.f55395f, this.f55396g, str2);
    }

    public z<s<CanaryUserStatus>> o(List<String> list, String str) {
        return this.f55392c.h(this.f55391b, this.f55390a, list, this.f55395f, this.f55396g, str);
    }

    public String p() {
        return this.f55397h;
    }

    public void q(String str) {
        this.f55397h = str;
    }
}
