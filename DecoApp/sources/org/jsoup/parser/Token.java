package org.jsoup.parser;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;

abstract class Token {

    /* renamed from: a  reason: collision with root package name */
    TokenType f103066a;

    public enum TokenType {
        Doctype,
        StartTag,
        EndTag,
        Comment,
        Character,
        EOF
    }

    static final class b extends c {
        b(String str) {
            p(str);
        }

        public String toString() {
            return "<![CDATA[" + q() + "]]>";
        }
    }

    static class c extends Token {

        /* renamed from: b  reason: collision with root package name */
        private String f103067b;

        c() {
            super();
            this.f103066a = TokenType.Character;
        }

        /* access modifiers changed from: package-private */
        public Token m() {
            this.f103067b = null;
            return this;
        }

        /* access modifiers changed from: package-private */
        public c p(String str) {
            this.f103067b = str;
            return this;
        }

        /* access modifiers changed from: package-private */
        public String q() {
            return this.f103067b;
        }

        public String toString() {
            return q();
        }
    }

    static final class d extends Token {

        /* renamed from: b  reason: collision with root package name */
        final StringBuilder f103068b = new StringBuilder();

        /* renamed from: c  reason: collision with root package name */
        boolean f103069c = false;

        d() {
            super();
            this.f103066a = TokenType.Comment;
        }

        /* access modifiers changed from: package-private */
        public Token m() {
            Token.n(this.f103068b);
            this.f103069c = false;
            return this;
        }

        /* access modifiers changed from: package-private */
        public String p() {
            return this.f103068b.toString();
        }

        public String toString() {
            return "<!--" + p() + "-->";
        }
    }

    static final class e extends Token {

        /* renamed from: b  reason: collision with root package name */
        final StringBuilder f103070b = new StringBuilder();

        /* renamed from: c  reason: collision with root package name */
        String f103071c = null;

        /* renamed from: d  reason: collision with root package name */
        final StringBuilder f103072d = new StringBuilder();

        /* renamed from: e  reason: collision with root package name */
        final StringBuilder f103073e = new StringBuilder();

        /* renamed from: f  reason: collision with root package name */
        boolean f103074f = false;

        e() {
            super();
            this.f103066a = TokenType.Doctype;
        }

        /* access modifiers changed from: package-private */
        public Token m() {
            Token.n(this.f103070b);
            this.f103071c = null;
            Token.n(this.f103072d);
            Token.n(this.f103073e);
            this.f103074f = false;
            return this;
        }

        /* access modifiers changed from: package-private */
        public String p() {
            return this.f103070b.toString();
        }

        /* access modifiers changed from: package-private */
        public String q() {
            return this.f103071c;
        }

        /* access modifiers changed from: package-private */
        public String r() {
            return this.f103072d.toString();
        }

        public String s() {
            return this.f103073e.toString();
        }

        public boolean t() {
            return this.f103074f;
        }
    }

    static final class f extends Token {
        f() {
            super();
            this.f103066a = TokenType.EOF;
        }

        /* access modifiers changed from: package-private */
        public Token m() {
            return this;
        }
    }

    static final class g extends i {
        g() {
            this.f103066a = TokenType.EndTag;
        }

        public String toString() {
            return "</" + B() + ">";
        }
    }

    static final class h extends i {
        h() {
            this.f103083j = new org.jsoup.nodes.b();
            this.f103066a = TokenType.StartTag;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: F */
        public i m() {
            super.m();
            this.f103083j = new org.jsoup.nodes.b();
            return this;
        }

        /* access modifiers changed from: package-private */
        public h H(String str, org.jsoup.nodes.b bVar) {
            this.f103075b = str;
            this.f103083j = bVar;
            this.f103076c = org.jsoup.internal.b.a(str);
            return this;
        }

        public String toString() {
            StringBuilder sb2;
            String B;
            org.jsoup.nodes.b bVar = this.f103083j;
            if (bVar == null || bVar.size() <= 0) {
                sb2 = new StringBuilder();
                sb2.append("<");
                B = B();
            } else {
                sb2 = new StringBuilder();
                sb2.append("<");
                sb2.append(B());
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                B = this.f103083j.toString();
            }
            sb2.append(B);
            sb2.append(">");
            return sb2.toString();
        }
    }

    static abstract class i extends Token {

        /* renamed from: b  reason: collision with root package name */
        protected String f103075b;

        /* renamed from: c  reason: collision with root package name */
        protected String f103076c;

        /* renamed from: d  reason: collision with root package name */
        private String f103077d;

        /* renamed from: e  reason: collision with root package name */
        private StringBuilder f103078e = new StringBuilder();

        /* renamed from: f  reason: collision with root package name */
        private String f103079f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f103080g = false;

        /* renamed from: h  reason: collision with root package name */
        private boolean f103081h = false;

        /* renamed from: i  reason: collision with root package name */
        boolean f103082i = false;

        /* renamed from: j  reason: collision with root package name */
        org.jsoup.nodes.b f103083j;

        i() {
            super();
        }

        private void x() {
            this.f103081h = true;
            String str = this.f103079f;
            if (str != null) {
                this.f103078e.append(str);
                this.f103079f = null;
            }
        }

        /* access modifiers changed from: package-private */
        public final boolean A() {
            return this.f103082i;
        }

        /* access modifiers changed from: package-private */
        public final String B() {
            String str = this.f103075b;
            org.jsoup.helper.c.b(str == null || str.length() == 0);
            return this.f103075b;
        }

        /* access modifiers changed from: package-private */
        public final i C(String str) {
            this.f103075b = str;
            this.f103076c = org.jsoup.internal.b.a(str);
            return this;
        }

        /* access modifiers changed from: package-private */
        public final void D() {
            if (this.f103083j == null) {
                this.f103083j = new org.jsoup.nodes.b();
            }
            String str = this.f103077d;
            if (str != null) {
                String trim = str.trim();
                this.f103077d = trim;
                if (trim.length() > 0) {
                    this.f103083j.T(this.f103077d, this.f103081h ? this.f103078e.length() > 0 ? this.f103078e.toString() : this.f103079f : this.f103080g ? "" : null);
                }
            }
            this.f103077d = null;
            this.f103080g = false;
            this.f103081h = false;
            Token.n(this.f103078e);
            this.f103079f = null;
        }

        /* access modifiers changed from: package-private */
        public final String E() {
            return this.f103076c;
        }

        /* access modifiers changed from: package-private */
        /* renamed from: F */
        public i m() {
            this.f103075b = null;
            this.f103076c = null;
            this.f103077d = null;
            Token.n(this.f103078e);
            this.f103079f = null;
            this.f103080g = false;
            this.f103081h = false;
            this.f103082i = false;
            this.f103083j = null;
            return this;
        }

        /* access modifiers changed from: package-private */
        public final void G() {
            this.f103080g = true;
        }

        /* access modifiers changed from: package-private */
        public final void p(char c10) {
            q(String.valueOf(c10));
        }

        /* access modifiers changed from: package-private */
        public final void q(String str) {
            String str2 = this.f103077d;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f103077d = str;
        }

        /* access modifiers changed from: package-private */
        public final void r(char c10) {
            x();
            this.f103078e.append(c10);
        }

        /* access modifiers changed from: package-private */
        public final void s(String str) {
            x();
            if (this.f103078e.length() == 0) {
                this.f103079f = str;
            } else {
                this.f103078e.append(str);
            }
        }

        /* access modifiers changed from: package-private */
        public final void t(char[] cArr) {
            x();
            this.f103078e.append(cArr);
        }

        /* access modifiers changed from: package-private */
        public final void u(int[] iArr) {
            x();
            for (int appendCodePoint : iArr) {
                this.f103078e.appendCodePoint(appendCodePoint);
            }
        }

        /* access modifiers changed from: package-private */
        public final void v(char c10) {
            w(String.valueOf(c10));
        }

        /* access modifiers changed from: package-private */
        public final void w(String str) {
            String str2 = this.f103075b;
            if (str2 != null) {
                str = str2.concat(str);
            }
            this.f103075b = str;
            this.f103076c = org.jsoup.internal.b.a(str);
        }

        /* access modifiers changed from: package-private */
        public final void y() {
            if (this.f103077d != null) {
                D();
            }
        }

        /* access modifiers changed from: package-private */
        public final org.jsoup.nodes.b z() {
            return this.f103083j;
        }
    }

    private Token() {
    }

    static void n(StringBuilder sb2) {
        if (sb2 != null) {
            sb2.delete(0, sb2.length());
        }
    }

    /* access modifiers changed from: package-private */
    public final c a() {
        return (c) this;
    }

    /* access modifiers changed from: package-private */
    public final d b() {
        return (d) this;
    }

    /* access modifiers changed from: package-private */
    public final e c() {
        return (e) this;
    }

    /* access modifiers changed from: package-private */
    public final g d() {
        return (g) this;
    }

    /* access modifiers changed from: package-private */
    public final h e() {
        return (h) this;
    }

    /* access modifiers changed from: package-private */
    public final boolean f() {
        return this instanceof b;
    }

    /* access modifiers changed from: package-private */
    public final boolean g() {
        return this.f103066a == TokenType.Character;
    }

    /* access modifiers changed from: package-private */
    public final boolean h() {
        return this.f103066a == TokenType.Comment;
    }

    /* access modifiers changed from: package-private */
    public final boolean i() {
        return this.f103066a == TokenType.Doctype;
    }

    /* access modifiers changed from: package-private */
    public final boolean j() {
        return this.f103066a == TokenType.EOF;
    }

    /* access modifiers changed from: package-private */
    public final boolean k() {
        return this.f103066a == TokenType.EndTag;
    }

    /* access modifiers changed from: package-private */
    public final boolean l() {
        return this.f103066a == TokenType.StartTag;
    }

    /* access modifiers changed from: package-private */
    public abstract Token m();

    /* access modifiers changed from: package-private */
    public String o() {
        return getClass().getSimpleName();
    }
}
