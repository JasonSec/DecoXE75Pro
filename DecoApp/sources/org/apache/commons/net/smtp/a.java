package org.apache.commons.net.smtp;

import java.util.Enumeration;
import java.util.Vector;
import kotlin.text.y;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    Vector<String> f95217a = new Vector<>();

    /* renamed from: b  reason: collision with root package name */
    String f95218b;

    public a(String str) {
        this.f95218b = str;
    }

    public void a(String str) {
        this.f95217a.addElement(str);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y.f92898e);
        Enumeration<String> elements = this.f95217a.elements();
        if (elements.hasMoreElements()) {
            sb2.append('@');
            while (true) {
                sb2.append(elements.nextElement());
                if (!elements.hasMoreElements()) {
                    break;
                }
                sb2.append(",@");
            }
            sb2.append(':');
        }
        sb2.append(this.f95218b);
        sb2.append(y.f92899f);
        return sb2.toString();
    }
}
