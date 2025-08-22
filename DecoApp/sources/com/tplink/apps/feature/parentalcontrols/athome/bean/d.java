package com.tplink.apps.feature.parentalcontrols.athome.bean;

import com.tplink.apps.data.client.model.ClientSampleModel;
import java.util.List;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private String f36153a;

    /* renamed from: b  reason: collision with root package name */
    private String f36154b;

    /* renamed from: c  reason: collision with root package name */
    private List<String> f36155c;

    /* renamed from: d  reason: collision with root package name */
    private ClientSampleModel f36156d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f36157e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f36158f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f36159g = false;

    public d() {
    }

    public d(String str, ClientSampleModel clientSampleModel, boolean z10, boolean z11) {
        this.f36154b = str;
        this.f36156d = clientSampleModel;
        this.f36157e = z10;
        this.f36158f = z11;
    }

    public d(String str, List<String> list) {
        this.f36153a = str;
        this.f36155c = list;
    }

    public ClientSampleModel a() {
        return this.f36156d;
    }

    public List<String> b() {
        return this.f36155c;
    }

    public String c() {
        return this.f36154b;
    }

    public String d() {
        return this.f36153a;
    }

    public boolean e() {
        return this.f36158f;
    }

    public boolean f() {
        return this.f36157e;
    }

    public boolean g() {
        return this.f36159g;
    }

    public void h(ClientSampleModel clientSampleModel) {
        this.f36156d = clientSampleModel;
    }

    public void i(List<String> list) {
        this.f36155c = list;
    }

    public void j(boolean z10) {
        this.f36158f = z10;
    }

    public void k(String str) {
        this.f36154b = str;
    }

    public void l(String str) {
        this.f36153a = str;
    }

    public void m(boolean z10) {
        this.f36157e = z10;
    }

    public void n(boolean z10) {
        this.f36159g = z10;
    }
}
