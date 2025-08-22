package org.apache.commons.net.nntp;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import org.apache.commons.net.io.d;

class l implements Iterator<String>, Iterable<String> {

    /* renamed from: a  reason: collision with root package name */
    private final BufferedReader f95142a;

    /* renamed from: b  reason: collision with root package name */
    private String f95143b;

    /* renamed from: c  reason: collision with root package name */
    private Exception f95144c;

    l(BufferedReader bufferedReader) throws IOException {
        this(bufferedReader, true);
    }

    l(BufferedReader bufferedReader, boolean z10) throws IOException {
        bufferedReader = z10 ? new d(bufferedReader) : bufferedReader;
        this.f95142a = bufferedReader;
        String readLine = bufferedReader.readLine();
        this.f95143b = readLine;
        if (readLine == null) {
            org.apache.commons.net.io.l.a(bufferedReader);
        }
    }

    /* renamed from: b */
    public String next() throws NoSuchElementException {
        if (this.f95144c == null) {
            String str = this.f95143b;
            if (str != null) {
                try {
                    String readLine = this.f95142a.readLine();
                    this.f95143b = readLine;
                    if (readLine == null) {
                        org.apache.commons.net.io.l.a(this.f95142a);
                    }
                } catch (IOException e10) {
                    this.f95144c = e10;
                    org.apache.commons.net.io.l.a(this.f95142a);
                }
                return str;
            }
            throw new NoSuchElementException();
        }
        throw new NoSuchElementException(this.f95144c.toString());
    }

    public boolean hasNext() {
        if (this.f95144c == null) {
            return this.f95143b != null;
        }
        throw new NoSuchElementException(this.f95144c.toString());
    }

    public Iterator<String> iterator() {
        return this;
    }

    public void remove() {
        throw new UnsupportedOperationException();
    }
}
