package com.tplink.tpm5.component.parentalcontrol.tm.bean;

import android.graphics.Bitmap;
import com.tplink.tpm5.component.parentalcontrol.tm.repository.bo.base.OwnerBean;
import java.util.ArrayList;
import java.util.List;

public class a implements Comparable<a> {

    /* renamed from: a  reason: collision with root package name */
    private String f75765a = "";

    /* renamed from: b  reason: collision with root package name */
    private String f75766b = "";

    /* renamed from: c  reason: collision with root package name */
    private Bitmap f75767c = null;

    /* renamed from: d  reason: collision with root package name */
    private boolean f75768d = false;

    /* renamed from: e  reason: collision with root package name */
    private boolean f75769e = false;

    /* renamed from: f  reason: collision with root package name */
    private List<String> f75770f = new ArrayList();

    /* renamed from: g  reason: collision with root package name */
    private OwnerBean f75771g;

    /* renamed from: a */
    public int compareTo(a aVar) {
        if (this.f75766b == null && aVar.k() == null) {
            return 0;
        }
        if (aVar.k() == null) {
            return 1;
        }
        String str = this.f75766b;
        if (str == null) {
            return -1;
        }
        return str.compareToIgnoreCase(aVar.k());
    }

    public List<String> c() {
        return this.f75770f;
    }

    public boolean e() {
        return this.f75769e;
    }

    public OwnerBean g() {
        return this.f75771g;
    }

    public Bitmap h() {
        return this.f75767c;
    }

    public String j() {
        return this.f75765a;
    }

    public String k() {
        return this.f75766b;
    }

    public boolean l() {
        return this.f75768d;
    }

    public void m(List<String> list) {
        this.f75770f = list;
    }

    public void p(boolean z10) {
        this.f75769e = z10;
    }

    public void q(OwnerBean ownerBean) {
        this.f75771g = ownerBean;
    }

    public void r(Bitmap bitmap) {
        this.f75767c = bitmap;
    }

    public void s(String str) {
        this.f75765a = str;
    }

    public void t(String str) {
        this.f75766b = str;
    }

    public void u(boolean z10) {
        this.f75768d = z10;
    }
}
