package org.apache.commons.net.ftp;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import org.apache.commons.net.util.b;

public class k {

    /* renamed from: a  reason: collision with root package name */
    private List<String> f94869a;

    /* renamed from: b  reason: collision with root package name */
    private ListIterator<String> f94870b;

    /* renamed from: c  reason: collision with root package name */
    private final f f94871c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f94872d;

    public k(f fVar) {
        this(fVar, (d) null);
    }

    k(f fVar, d dVar) {
        LinkedList linkedList = new LinkedList();
        this.f94869a = linkedList;
        this.f94870b = linkedList.listIterator();
        this.f94871c = fVar;
        this.f94872d = dVar != null ? dVar.i() : false;
    }

    private void i(InputStream inputStream, String str) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, b.a(str)));
        while (true) {
            String c10 = this.f94871c.c(bufferedReader);
            if (c10 != null) {
                this.f94869a.add(c10);
            } else {
                bufferedReader.close();
                return;
            }
        }
    }

    public FTPFile[] a() throws IOException {
        return b(i.f94867b);
    }

    public FTPFile[] b(h hVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        for (String next : this.f94869a) {
            FTPFile b10 = this.f94871c.b(next);
            if (b10 == null && this.f94872d) {
                b10 = new FTPFile(next);
            }
            if (hVar.a(b10)) {
                arrayList.add(b10);
            }
        }
        return (FTPFile[]) arrayList.toArray(new FTPFile[arrayList.size()]);
    }

    public FTPFile[] c(int i10) {
        LinkedList linkedList = new LinkedList();
        while (i10 > 0 && this.f94870b.hasNext()) {
            String next = this.f94870b.next();
            FTPFile b10 = this.f94871c.b(next);
            if (b10 == null && this.f94872d) {
                b10 = new FTPFile(next);
            }
            linkedList.add(b10);
            i10--;
        }
        return (FTPFile[]) linkedList.toArray(new FTPFile[linkedList.size()]);
    }

    public FTPFile[] d(int i10) {
        LinkedList linkedList = new LinkedList();
        while (i10 > 0 && this.f94870b.hasPrevious()) {
            String previous = this.f94870b.previous();
            FTPFile b10 = this.f94871c.b(previous);
            if (b10 == null && this.f94872d) {
                b10 = new FTPFile(previous);
            }
            linkedList.add(0, b10);
            i10--;
        }
        return (FTPFile[]) linkedList.toArray(new FTPFile[linkedList.size()]);
    }

    public boolean e() {
        return this.f94870b.hasNext();
    }

    public boolean f() {
        return this.f94870b.hasPrevious();
    }

    @Deprecated
    public void g(InputStream inputStream) throws IOException {
        h(inputStream, (String) null);
    }

    public void h(InputStream inputStream, String str) throws IOException {
        this.f94869a = new LinkedList();
        i(inputStream, str);
        this.f94871c.a(this.f94869a);
        j();
    }

    public void j() {
        this.f94870b = this.f94869a.listIterator();
    }
}
