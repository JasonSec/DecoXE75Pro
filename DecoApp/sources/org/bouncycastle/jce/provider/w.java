package org.bouncycastle.jce.provider;

import java.security.cert.PolicyNode;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class w implements PolicyNode {

    /* renamed from: a  reason: collision with root package name */
    protected List f99766a;

    /* renamed from: b  reason: collision with root package name */
    protected int f99767b;

    /* renamed from: c  reason: collision with root package name */
    protected Set f99768c;

    /* renamed from: d  reason: collision with root package name */
    protected PolicyNode f99769d;

    /* renamed from: e  reason: collision with root package name */
    protected Set f99770e;

    /* renamed from: f  reason: collision with root package name */
    protected String f99771f;

    /* renamed from: g  reason: collision with root package name */
    protected boolean f99772g;

    public w(List list, int i10, Set set, PolicyNode policyNode, Set set2, String str, boolean z10) {
        this.f99766a = list;
        this.f99767b = i10;
        this.f99768c = set;
        this.f99769d = policyNode;
        this.f99770e = set2;
        this.f99771f = str;
        this.f99772g = z10;
    }

    public void a(w wVar) {
        this.f99766a.add(wVar);
        wVar.g(this);
    }

    public w b() {
        HashSet hashSet = new HashSet();
        for (String str : this.f99768c) {
            hashSet.add(new String(str));
        }
        HashSet hashSet2 = new HashSet();
        for (String str2 : this.f99770e) {
            hashSet2.add(new String(str2));
        }
        w wVar = new w(new ArrayList(), this.f99767b, hashSet, (PolicyNode) null, hashSet2, new String(this.f99771f), this.f99772g);
        for (w b10 : this.f99766a) {
            w b11 = b10.b();
            b11.g(wVar);
            wVar.a(b11);
        }
        return wVar;
    }

    public boolean c() {
        return !this.f99766a.isEmpty();
    }

    public Object clone() {
        return b();
    }

    public void d(w wVar) {
        this.f99766a.remove(wVar);
    }

    public void e(boolean z10) {
        this.f99772g = z10;
    }

    public void f(Set set) {
        this.f99768c = set;
    }

    public void g(w wVar) {
        this.f99769d = wVar;
    }

    public Iterator getChildren() {
        return this.f99766a.iterator();
    }

    public int getDepth() {
        return this.f99767b;
    }

    public Set getExpectedPolicies() {
        return this.f99768c;
    }

    public PolicyNode getParent() {
        return this.f99769d;
    }

    public Set getPolicyQualifiers() {
        return this.f99770e;
    }

    public String getValidPolicy() {
        return this.f99771f;
    }

    public String h(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(this.f99771f);
        stringBuffer.append(" {\n");
        for (int i10 = 0; i10 < this.f99766a.size(); i10++) {
            stringBuffer.append(((w) this.f99766a.get(i10)).h(str + "    "));
        }
        stringBuffer.append(str);
        stringBuffer.append("}\n");
        return stringBuffer.toString();
    }

    public boolean isCritical() {
        return this.f99772g;
    }

    public String toString() {
        return h("");
    }
}
