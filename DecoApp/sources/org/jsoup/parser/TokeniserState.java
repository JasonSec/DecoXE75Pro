package org.jsoup.parser;

import i.c;
import io.netty.util.internal.StringUtil;
import kotlin.text.y;
import org.apache.commons.codec.language.l;
import org.jsoup.nodes.g;
import org.jsoup.parser.Token;

enum TokeniserState {
    Data {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char q10 = aVar.q();
            if (q10 != 0) {
                if (q10 == '&') {
                    tokeniserState = TokeniserState.CharacterReferenceInData;
                } else if (q10 == '<') {
                    tokeniserState = TokeniserState.TagOpen;
                } else if (q10 != 65535) {
                    hVar.k(aVar.e());
                    return;
                } else {
                    hVar.l(new Token.f());
                    return;
                }
                hVar.a(tokeniserState);
                return;
            }
            hVar.t(this);
            hVar.j(aVar.d());
        }
    },
    CharacterReferenceInData {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.p(hVar, TokeniserState.Data);
        }
    },
    Rcdata {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char q10 = aVar.q();
            if (q10 != 0) {
                if (q10 == '&') {
                    tokeniserState = TokeniserState.CharacterReferenceInRcdata;
                } else if (q10 == '<') {
                    tokeniserState = TokeniserState.RcdataLessthanSign;
                } else if (q10 != 65535) {
                    hVar.k(aVar.m(y.f92897d, y.f92898e, 0));
                    return;
                } else {
                    hVar.l(new Token.f());
                    return;
                }
                hVar.a(tokeniserState);
                return;
            }
            hVar.t(this);
            aVar.a();
            hVar.j(TokeniserState.f103089f);
        }
    },
    CharacterReferenceInRcdata {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.p(hVar, TokeniserState.Rcdata);
        }
    },
    Rawtext {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.q(hVar, aVar, this, TokeniserState.RawtextLessthanSign);
        }
    },
    ScriptData {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.q(hVar, aVar, this, TokeniserState.ScriptDataLessthanSign);
        }
    },
    PLAINTEXT {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            char q10 = aVar.q();
            if (q10 == 0) {
                hVar.t(this);
                aVar.a();
                hVar.j(TokeniserState.f103089f);
            } else if (q10 != 65535) {
                hVar.k(aVar.k(0));
            } else {
                hVar.l(new Token.f());
            }
        }
    },
    TagOpen {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            TokeniserState tokeniserState2;
            char q10 = aVar.q();
            if (q10 == '!') {
                tokeniserState = TokeniserState.MarkupDeclarationOpen;
            } else if (q10 == '/') {
                tokeniserState = TokeniserState.EndTagOpen;
            } else if (q10 != '?') {
                if (aVar.D()) {
                    hVar.g(true);
                    tokeniserState2 = TokeniserState.TagName;
                } else {
                    hVar.t(this);
                    hVar.j(y.f92898e);
                    tokeniserState2 = TokeniserState.Data;
                }
                hVar.x(tokeniserState2);
                return;
            } else {
                tokeniserState = TokeniserState.BogusComment;
            }
            hVar.a(tokeniserState);
        }
    },
    EndTagOpen {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            if (aVar.s()) {
                hVar.r(this);
                hVar.k("</");
                tokeniserState = TokeniserState.Data;
            } else if (aVar.D()) {
                hVar.g(false);
                tokeniserState = TokeniserState.TagName;
            } else {
                boolean x10 = aVar.x(y.f92899f);
                hVar.t(this);
                hVar.a(x10 ? TokeniserState.Data : TokeniserState.BogusComment);
                return;
            }
            hVar.x(tokeniserState);
        }
    },
    TagName {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            hVar.f103163i.w(aVar.j());
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != ' ') {
                    if (d10 != '/') {
                        if (d10 == '<') {
                            hVar.t(this);
                            aVar.K();
                        } else if (d10 != '>') {
                            if (d10 == 65535) {
                                hVar.r(this);
                                tokeniserState = TokeniserState.Data;
                            } else if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13)) {
                                hVar.f103163i.v(d10);
                                return;
                            }
                        }
                        hVar.q();
                        tokeniserState = TokeniserState.Data;
                    } else {
                        tokeniserState = TokeniserState.SelfClosingStartTag;
                    }
                    hVar.x(tokeniserState);
                    return;
                }
                tokeniserState = TokeniserState.BeforeAttributeName;
                hVar.x(tokeniserState);
                return;
            }
            hVar.f103163i.w(TokeniserState.f103090g);
        }
    },
    RcdataLessthanSign {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            if (aVar.x(c.f16177b)) {
                hVar.h();
                hVar.a(TokeniserState.RCDATAEndTagOpen);
                return;
            }
            if (aVar.D() && hVar.b() != null) {
                if (!aVar.p("</" + hVar.b())) {
                    hVar.f103163i = hVar.g(false).C(hVar.b());
                    hVar.q();
                    aVar.K();
                    tokeniserState = TokeniserState.Data;
                    hVar.x(tokeniserState);
                }
            }
            hVar.k("<");
            tokeniserState = TokeniserState.Rcdata;
            hVar.x(tokeniserState);
        }
    },
    RCDATAEndTagOpen {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            if (aVar.D()) {
                hVar.g(false);
                hVar.f103163i.v(aVar.q());
                hVar.f103162h.append(aVar.q());
                hVar.a(TokeniserState.RCDATAEndTagName);
                return;
            }
            hVar.k("</");
            hVar.x(TokeniserState.Rcdata);
        }
    },
    RCDATAEndTagName {
        private void s(h hVar, a aVar) {
            hVar.k("</" + hVar.f103162h.toString());
            aVar.K();
            hVar.x(TokeniserState.Rcdata);
        }

        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            if (aVar.D()) {
                String h10 = aVar.h();
                hVar.f103163i.w(h10);
                hVar.f103162h.append(h10);
                return;
            }
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                if (hVar.v()) {
                    tokeniserState = TokeniserState.BeforeAttributeName;
                    hVar.x(tokeniserState);
                    return;
                }
            } else if (d10 != '/') {
                if (d10 == '>' && hVar.v()) {
                    hVar.q();
                    tokeniserState = TokeniserState.Data;
                    hVar.x(tokeniserState);
                    return;
                }
            } else if (hVar.v()) {
                tokeniserState = TokeniserState.SelfClosingStartTag;
                hVar.x(tokeniserState);
                return;
            }
            s(hVar, aVar);
        }
    },
    RawtextLessthanSign {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            if (aVar.x(c.f16177b)) {
                hVar.h();
                hVar.a(TokeniserState.RawtextEndTagOpen);
                return;
            }
            hVar.j(y.f92898e);
            hVar.x(TokeniserState.Rawtext);
        }
    },
    RawtextEndTagOpen {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.r(hVar, aVar, TokeniserState.RawtextEndTagName, TokeniserState.Rawtext);
        }
    },
    RawtextEndTagName {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.l(hVar, aVar, TokeniserState.Rawtext);
        }
    },
    ScriptDataLessthanSign {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 == '!') {
                hVar.k("<!");
                tokeniserState = TokeniserState.ScriptDataEscapeStart;
            } else if (d10 != '/') {
                hVar.k("<");
                aVar.K();
                tokeniserState = TokeniserState.ScriptData;
            } else {
                hVar.h();
                tokeniserState = TokeniserState.ScriptDataEndTagOpen;
            }
            hVar.x(tokeniserState);
        }
    },
    ScriptDataEndTagOpen {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.r(hVar, aVar, TokeniserState.ScriptDataEndTagName, TokeniserState.ScriptData);
        }
    },
    ScriptDataEndTagName {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.l(hVar, aVar, TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStart {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            if (aVar.x(l.f94698d)) {
                hVar.j(l.f94698d);
                hVar.a(TokeniserState.ScriptDataEscapeStartDash);
                return;
            }
            hVar.x(TokeniserState.ScriptData);
        }
    },
    ScriptDataEscapeStartDash {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            if (aVar.x(l.f94698d)) {
                hVar.j(l.f94698d);
                hVar.a(TokeniserState.ScriptDataEscapedDashDash);
                return;
            }
            hVar.x(TokeniserState.ScriptData);
        }
    },
    ScriptDataEscaped {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            if (aVar.s()) {
                hVar.r(this);
                hVar.x(TokeniserState.Data);
                return;
            }
            char q10 = aVar.q();
            if (q10 != 0) {
                if (q10 == '-') {
                    hVar.j(l.f94698d);
                    tokeniserState = TokeniserState.ScriptDataEscapedDash;
                } else if (q10 != '<') {
                    hVar.k(aVar.m(l.f94698d, y.f92898e, 0));
                    return;
                } else {
                    tokeniserState = TokeniserState.ScriptDataEscapedLessthanSign;
                }
                hVar.a(tokeniserState);
                return;
            }
            hVar.t(this);
            aVar.a();
            hVar.j(TokeniserState.f103089f);
        }
    },
    ScriptDataEscapedDash {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            if (aVar.s()) {
                hVar.r(this);
                hVar.x(TokeniserState.Data);
                return;
            }
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 == '-') {
                    hVar.j(d10);
                    tokeniserState = TokeniserState.ScriptDataEscapedDashDash;
                } else if (d10 == '<') {
                    tokeniserState = TokeniserState.ScriptDataEscapedLessthanSign;
                }
                hVar.x(tokeniserState);
            }
            hVar.t(this);
            d10 = TokeniserState.f103089f;
            hVar.j(d10);
            tokeniserState = TokeniserState.ScriptDataEscaped;
            hVar.x(tokeniserState);
        }
    },
    ScriptDataEscapedDashDash {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            if (aVar.s()) {
                hVar.r(this);
                hVar.x(TokeniserState.Data);
                return;
            }
            char d10 = aVar.d();
            if (d10 == 0) {
                hVar.t(this);
                hVar.j(TokeniserState.f103089f);
            } else if (d10 != '-') {
                if (d10 != '<') {
                    hVar.j(d10);
                    if (d10 == '>') {
                        tokeniserState = TokeniserState.ScriptData;
                    }
                } else {
                    tokeniserState = TokeniserState.ScriptDataEscapedLessthanSign;
                }
                hVar.x(tokeniserState);
            } else {
                hVar.j(d10);
                return;
            }
            tokeniserState = TokeniserState.ScriptDataEscaped;
            hVar.x(tokeniserState);
        }
    },
    ScriptDataEscapedLessthanSign {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            if (aVar.D()) {
                hVar.h();
                hVar.f103162h.append(aVar.q());
                hVar.k("<" + aVar.q());
                tokeniserState = TokeniserState.ScriptDataDoubleEscapeStart;
            } else if (aVar.x(c.f16177b)) {
                hVar.h();
                tokeniserState = TokeniserState.ScriptDataEscapedEndTagOpen;
            } else {
                hVar.j(y.f92898e);
                hVar.x(TokeniserState.ScriptDataEscaped);
                return;
            }
            hVar.a(tokeniserState);
        }
    },
    ScriptDataEscapedEndTagOpen {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            if (aVar.D()) {
                hVar.g(false);
                hVar.f103163i.v(aVar.q());
                hVar.f103162h.append(aVar.q());
                hVar.a(TokeniserState.ScriptDataEscapedEndTagName);
                return;
            }
            hVar.k("</");
            hVar.x(TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataEscapedEndTagName {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.l(hVar, aVar, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscapeStart {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.k(hVar, aVar, TokeniserState.ScriptDataDoubleEscaped, TokeniserState.ScriptDataEscaped);
        }
    },
    ScriptDataDoubleEscaped {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char q10 = aVar.q();
            if (q10 != 0) {
                if (q10 == '-') {
                    hVar.j(q10);
                    tokeniserState = TokeniserState.ScriptDataDoubleEscapedDash;
                } else if (q10 == '<') {
                    hVar.j(q10);
                    tokeniserState = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
                } else if (q10 != 65535) {
                    hVar.k(aVar.m(l.f94698d, y.f92898e, 0));
                    return;
                } else {
                    hVar.r(this);
                    hVar.x(TokeniserState.Data);
                    return;
                }
                hVar.a(tokeniserState);
                return;
            }
            hVar.t(this);
            aVar.a();
            hVar.j(TokeniserState.f103089f);
        }
    },
    ScriptDataDoubleEscapedDash {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 == '-') {
                    hVar.j(d10);
                    tokeniserState = TokeniserState.ScriptDataDoubleEscapedDashDash;
                } else if (d10 == '<') {
                    hVar.j(d10);
                    tokeniserState = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
                } else if (d10 == 65535) {
                    hVar.r(this);
                    tokeniserState = TokeniserState.Data;
                }
                hVar.x(tokeniserState);
            }
            hVar.t(this);
            d10 = TokeniserState.f103089f;
            hVar.j(d10);
            tokeniserState = TokeniserState.ScriptDataDoubleEscaped;
            hVar.x(tokeniserState);
        }
    },
    ScriptDataDoubleEscapedDashDash {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 == 0) {
                hVar.t(this);
                d10 = TokeniserState.f103089f;
            } else if (d10 != '-') {
                if (d10 == '<') {
                    hVar.j(d10);
                    tokeniserState = TokeniserState.ScriptDataDoubleEscapedLessthanSign;
                } else if (d10 == '>') {
                    hVar.j(d10);
                    tokeniserState = TokeniserState.ScriptData;
                } else if (d10 == 65535) {
                    hVar.r(this);
                    tokeniserState = TokeniserState.Data;
                }
                hVar.x(tokeniserState);
            } else {
                hVar.j(d10);
                return;
            }
            hVar.j(d10);
            tokeniserState = TokeniserState.ScriptDataDoubleEscaped;
            hVar.x(tokeniserState);
        }
    },
    ScriptDataDoubleEscapedLessthanSign {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            if (aVar.x(c.f16177b)) {
                hVar.j(c.f16177b);
                hVar.h();
                hVar.a(TokeniserState.ScriptDataDoubleEscapeEnd);
                return;
            }
            hVar.x(TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    ScriptDataDoubleEscapeEnd {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState.k(hVar, aVar, TokeniserState.ScriptDataEscaped, TokeniserState.ScriptDataDoubleEscaped);
        }
    },
    BeforeAttributeName {
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0035, code lost:
            r3.q();
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void m(org.jsoup.parser.h r3, org.jsoup.parser.a r4) {
            /*
                r2 = this;
                char r0 = r4.d()
                if (r0 == 0) goto L_0x0053
                r1 = 32
                if (r0 == r1) goto L_0x0061
                r1 = 34
                if (r0 == r1) goto L_0x0045
                r1 = 39
                if (r0 == r1) goto L_0x0045
                r1 = 47
                if (r0 == r1) goto L_0x0042
                r1 = 65535(0xffff, float:9.1834E-41)
                if (r0 == r1) goto L_0x003e
                r1 = 9
                if (r0 == r1) goto L_0x0061
                r1 = 10
                if (r0 == r1) goto L_0x0061
                r1 = 12
                if (r0 == r1) goto L_0x0061
                r1 = 13
                if (r0 == r1) goto L_0x0061
                switch(r0) {
                    case 60: goto L_0x002f;
                    case 61: goto L_0x0045;
                    case 62: goto L_0x0035;
                    default: goto L_0x002e;
                }
            L_0x002e:
                goto L_0x0056
            L_0x002f:
                r3.t(r2)
                r4.K()
            L_0x0035:
                r3.q()
            L_0x0038:
                org.jsoup.parser.TokeniserState r4 = org.jsoup.parser.TokeniserState.Data
            L_0x003a:
                r3.x(r4)
                goto L_0x0061
            L_0x003e:
                r3.r(r2)
                goto L_0x0038
            L_0x0042:
                org.jsoup.parser.TokeniserState r4 = org.jsoup.parser.TokeniserState.SelfClosingStartTag
                goto L_0x003a
            L_0x0045:
                r3.t(r2)
                org.jsoup.parser.Token$i r4 = r3.f103163i
                r4.D()
                org.jsoup.parser.Token$i r4 = r3.f103163i
                r4.p(r0)
                goto L_0x005e
            L_0x0053:
                r3.t(r2)
            L_0x0056:
                org.jsoup.parser.Token$i r0 = r3.f103163i
                r0.D()
                r4.K()
            L_0x005e:
                org.jsoup.parser.TokeniserState r4 = org.jsoup.parser.TokeniserState.AttributeName
                goto L_0x003a
            L_0x0061:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.TokeniserState.AnonymousClass34.m(org.jsoup.parser.h, org.jsoup.parser.a):void");
        }
    },
    AttributeName {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            Token.i iVar;
            TokeniserState tokeniserState;
            hVar.f103163i.q(aVar.n(TokeniserState.f103087d));
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != ' ') {
                    if (!(d10 == '\"' || d10 == '\'')) {
                        if (d10 != '/') {
                            if (d10 != 65535) {
                                if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13)) {
                                    switch (d10) {
                                        case '<':
                                            break;
                                        case '=':
                                            tokeniserState = TokeniserState.BeforeAttributeValue;
                                            break;
                                        case '>':
                                            hVar.q();
                                            break;
                                    }
                                }
                            } else {
                                hVar.r(this);
                            }
                            tokeniserState = TokeniserState.Data;
                        } else {
                            tokeniserState = TokeniserState.SelfClosingStartTag;
                        }
                        hVar.x(tokeniserState);
                        return;
                    }
                    hVar.t(this);
                    iVar = hVar.f103163i;
                }
                tokeniserState = TokeniserState.AfterAttributeName;
                hVar.x(tokeniserState);
                return;
            }
            hVar.t(this);
            iVar = hVar.f103163i;
            d10 = TokeniserState.f103089f;
            iVar.p(d10);
        }
    },
    AfterAttributeName {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            Token.i iVar;
            char d10 = aVar.d();
            if (d10 == 0) {
                hVar.t(this);
                iVar = hVar.f103163i;
                d10 = TokeniserState.f103089f;
            } else if (d10 != ' ') {
                if (!(d10 == '\"' || d10 == '\'')) {
                    if (d10 != '/') {
                        if (d10 != 65535) {
                            if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13) {
                                switch (d10) {
                                    case '<':
                                        break;
                                    case '=':
                                        tokeniserState = TokeniserState.BeforeAttributeValue;
                                        break;
                                    case '>':
                                        hVar.q();
                                        break;
                                    default:
                                        hVar.f103163i.D();
                                        aVar.K();
                                        break;
                                }
                            } else {
                                return;
                            }
                        } else {
                            hVar.r(this);
                        }
                        tokeniserState = TokeniserState.Data;
                    } else {
                        tokeniserState = TokeniserState.SelfClosingStartTag;
                    }
                    hVar.x(tokeniserState);
                }
                hVar.t(this);
                hVar.f103163i.D();
                iVar = hVar.f103163i;
            } else {
                return;
            }
            iVar.p(d10);
            tokeniserState = TokeniserState.AttributeName;
            hVar.x(tokeniserState);
        }
    },
    BeforeAttributeValue {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            Token.i iVar;
            char d10 = aVar.d();
            if (d10 == 0) {
                hVar.t(this);
                iVar = hVar.f103163i;
                d10 = TokeniserState.f103089f;
            } else if (d10 != ' ') {
                if (d10 != '\"') {
                    if (d10 != '`') {
                        if (d10 == 65535) {
                            hVar.r(this);
                        } else if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13) {
                            if (d10 != '&') {
                                if (d10 != '\'') {
                                    switch (d10) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            hVar.t(this);
                                            break;
                                    }
                                } else {
                                    tokeniserState = TokeniserState.AttributeValue_singleQuoted;
                                }
                            }
                            aVar.K();
                            tokeniserState = TokeniserState.AttributeValue_unquoted;
                        } else {
                            return;
                        }
                        hVar.q();
                        tokeniserState = TokeniserState.Data;
                    }
                    hVar.t(this);
                    iVar = hVar.f103163i;
                } else {
                    tokeniserState = TokeniserState.AttributeValue_doubleQuoted;
                }
                hVar.x(tokeniserState);
            } else {
                return;
            }
            iVar.r(d10);
            tokeniserState = TokeniserState.AttributeValue_unquoted;
            hVar.x(tokeniserState);
        }
    },
    AttributeValue_doubleQuoted {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            Token.i iVar;
            TokeniserState tokeniserState;
            String m10 = aVar.m(TokeniserState.f103086c);
            if (m10.length() > 0) {
                hVar.f103163i.s(m10);
            } else {
                hVar.f103163i.G();
            }
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 == '\"') {
                    tokeniserState = TokeniserState.AfterAttributeValue_quoted;
                } else if (d10 == '&') {
                    int[] d11 = hVar.d('\"', true);
                    Token.i iVar2 = hVar.f103163i;
                    if (d11 != null) {
                        iVar2.u(d11);
                        return;
                    } else {
                        iVar2.r(y.f92897d);
                        return;
                    }
                } else if (d10 != 65535) {
                    iVar = hVar.f103163i;
                } else {
                    hVar.r(this);
                    tokeniserState = TokeniserState.Data;
                }
                hVar.x(tokeniserState);
                return;
            }
            hVar.t(this);
            iVar = hVar.f103163i;
            d10 = TokeniserState.f103089f;
            iVar.r(d10);
        }
    },
    AttributeValue_singleQuoted {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            Token.i iVar;
            TokeniserState tokeniserState;
            String m10 = aVar.m(TokeniserState.f103085b);
            if (m10.length() > 0) {
                hVar.f103163i.s(m10);
            } else {
                hVar.f103163i.G();
            }
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 == 65535) {
                    hVar.r(this);
                    tokeniserState = TokeniserState.Data;
                } else if (d10 == '&') {
                    int[] d11 = hVar.d('\'', true);
                    Token.i iVar2 = hVar.f103163i;
                    if (d11 != null) {
                        iVar2.u(d11);
                        return;
                    } else {
                        iVar2.r(y.f92897d);
                        return;
                    }
                } else if (d10 != '\'') {
                    iVar = hVar.f103163i;
                } else {
                    tokeniserState = TokeniserState.AfterAttributeValue_quoted;
                }
                hVar.x(tokeniserState);
                return;
            }
            hVar.t(this);
            iVar = hVar.f103163i;
            d10 = TokeniserState.f103089f;
            iVar.r(d10);
        }
    },
    AttributeValue_unquoted {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            Token.i iVar;
            TokeniserState tokeniserState;
            String n10 = aVar.n(TokeniserState.f103088e);
            if (n10.length() > 0) {
                hVar.f103163i.s(n10);
            }
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != ' ') {
                    if (!(d10 == '\"' || d10 == '`')) {
                        if (d10 == 65535) {
                            hVar.r(this);
                        } else if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13)) {
                            if (d10 != '&') {
                                if (d10 != '\'') {
                                    switch (d10) {
                                        case '<':
                                        case '=':
                                            break;
                                        case '>':
                                            hVar.q();
                                            break;
                                    }
                                }
                            } else {
                                int[] d11 = hVar.d(Character.valueOf(y.f92899f), true);
                                Token.i iVar2 = hVar.f103163i;
                                if (d11 != null) {
                                    iVar2.u(d11);
                                    return;
                                } else {
                                    iVar2.r(y.f92897d);
                                    return;
                                }
                            }
                        }
                        tokeniserState = TokeniserState.Data;
                        hVar.x(tokeniserState);
                        return;
                    }
                    hVar.t(this);
                    iVar = hVar.f103163i;
                }
                tokeniserState = TokeniserState.BeforeAttributeName;
                hVar.x(tokeniserState);
                return;
            }
            hVar.t(this);
            iVar = hVar.f103163i;
            d10 = TokeniserState.f103089f;
            iVar.r(d10);
        }
    },
    AfterAttributeValue_quoted {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ')) {
                if (d10 != '/') {
                    if (d10 == '>') {
                        hVar.q();
                    } else if (d10 != 65535) {
                        hVar.t(this);
                        aVar.K();
                    } else {
                        hVar.r(this);
                    }
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.SelfClosingStartTag;
                }
                hVar.x(tokeniserState);
            }
            tokeniserState = TokeniserState.BeforeAttributeName;
            hVar.x(tokeniserState);
        }
    },
    SelfClosingStartTag {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 == '>') {
                hVar.f103163i.f103082i = true;
                hVar.q();
            } else if (d10 != 65535) {
                hVar.t(this);
                aVar.K();
                tokeniserState = TokeniserState.BeforeAttributeName;
                hVar.x(tokeniserState);
            } else {
                hVar.r(this);
            }
            tokeniserState = TokeniserState.Data;
            hVar.x(tokeniserState);
        }
    },
    BogusComment {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            aVar.K();
            Token.d dVar = new Token.d();
            dVar.f103069c = true;
            dVar.f103068b.append(aVar.k(y.f92899f));
            hVar.l(dVar);
            hVar.a(TokeniserState.Data);
        }
    },
    MarkupDeclarationOpen {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            if (aVar.v("--")) {
                hVar.e();
                tokeniserState = TokeniserState.CommentStart;
            } else if (aVar.w("DOCTYPE")) {
                tokeniserState = TokeniserState.Doctype;
            } else if (aVar.v("[CDATA[")) {
                hVar.h();
                tokeniserState = TokeniserState.CdataSection;
            } else {
                hVar.t(this);
                hVar.a(TokeniserState.BogusComment);
                return;
            }
            hVar.x(tokeniserState);
        }
    },
    CommentStart {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != '-') {
                    if (d10 == '>') {
                        hVar.t(this);
                    } else if (d10 != 65535) {
                        hVar.f103168n.f103068b.append(d10);
                    } else {
                        hVar.r(this);
                    }
                    hVar.o();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.CommentStartDash;
                }
                hVar.x(tokeniserState);
            }
            hVar.t(this);
            hVar.f103168n.f103068b.append(TokeniserState.f103089f);
            tokeniserState = TokeniserState.Comment;
            hVar.x(tokeniserState);
        }
    },
    CommentStartDash {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != '-') {
                    if (d10 == '>') {
                        hVar.t(this);
                    } else if (d10 != 65535) {
                        hVar.f103168n.f103068b.append(d10);
                    } else {
                        hVar.r(this);
                    }
                    hVar.o();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.CommentStartDash;
                }
                hVar.x(tokeniserState);
            }
            hVar.t(this);
            hVar.f103168n.f103068b.append(TokeniserState.f103089f);
            tokeniserState = TokeniserState.Comment;
            hVar.x(tokeniserState);
        }
    },
    Comment {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            char q10 = aVar.q();
            if (q10 == 0) {
                hVar.t(this);
                aVar.a();
                hVar.f103168n.f103068b.append(TokeniserState.f103089f);
            } else if (q10 == '-') {
                hVar.a(TokeniserState.CommentEndDash);
            } else if (q10 != 65535) {
                hVar.f103168n.f103068b.append(aVar.m(l.f94698d, 0));
            } else {
                hVar.r(this);
                hVar.o();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    CommentEndDash {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 == '-') {
                    tokeniserState = TokeniserState.CommentEnd;
                } else if (d10 != 65535) {
                    StringBuilder sb2 = hVar.f103168n.f103068b;
                    sb2.append(l.f94698d);
                    sb2.append(d10);
                } else {
                    hVar.r(this);
                    hVar.o();
                    tokeniserState = TokeniserState.Data;
                }
                hVar.x(tokeniserState);
            }
            hVar.t(this);
            StringBuilder sb3 = hVar.f103168n.f103068b;
            sb3.append(l.f94698d);
            sb3.append(TokeniserState.f103089f);
            tokeniserState = TokeniserState.Comment;
            hVar.x(tokeniserState);
        }
    },
    CommentEnd {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 == '!') {
                    hVar.t(this);
                    tokeniserState = TokeniserState.CommentEndBang;
                } else if (d10 != '-') {
                    if (d10 != '>') {
                        if (d10 != 65535) {
                            hVar.t(this);
                            StringBuilder sb2 = hVar.f103168n.f103068b;
                            sb2.append("--");
                            sb2.append(d10);
                        } else {
                            hVar.r(this);
                        }
                    }
                    hVar.o();
                    tokeniserState = TokeniserState.Data;
                } else {
                    hVar.t(this);
                    hVar.f103168n.f103068b.append(l.f94698d);
                    return;
                }
                hVar.x(tokeniserState);
            }
            hVar.t(this);
            StringBuilder sb3 = hVar.f103168n.f103068b;
            sb3.append("--");
            sb3.append(TokeniserState.f103089f);
            tokeniserState = TokeniserState.Comment;
            hVar.x(tokeniserState);
        }
    },
    CommentEndBang {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != '-') {
                    if (d10 != '>') {
                        if (d10 != 65535) {
                            StringBuilder sb2 = hVar.f103168n.f103068b;
                            sb2.append("--!");
                            sb2.append(d10);
                        } else {
                            hVar.r(this);
                        }
                    }
                    hVar.o();
                    tokeniserState = TokeniserState.Data;
                } else {
                    hVar.f103168n.f103068b.append("--!");
                    tokeniserState = TokeniserState.CommentEndDash;
                }
                hVar.x(tokeniserState);
            }
            hVar.t(this);
            StringBuilder sb3 = hVar.f103168n.f103068b;
            sb3.append("--!");
            sb3.append(TokeniserState.f103089f);
            tokeniserState = TokeniserState.Comment;
            hVar.x(tokeniserState);
        }
    },
    Doctype {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ')) {
                if (d10 != '>') {
                    if (d10 != 65535) {
                        hVar.t(this);
                    } else {
                        hVar.r(this);
                    }
                }
                hVar.t(this);
                hVar.f();
                hVar.f103167m.f103074f = true;
                hVar.p();
                tokeniserState = TokeniserState.Data;
                hVar.x(tokeniserState);
            }
            tokeniserState = TokeniserState.BeforeDoctypeName;
            hVar.x(tokeniserState);
        }
    },
    BeforeDoctypeName {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            if (aVar.D()) {
                hVar.f();
                hVar.x(TokeniserState.DoctypeName);
                return;
            }
            char d10 = aVar.d();
            if (d10 == 0) {
                hVar.t(this);
                hVar.f();
                hVar.f103167m.f103070b.append(TokeniserState.f103089f);
            } else if (d10 == ' ') {
                return;
            } else {
                if (d10 == 65535) {
                    hVar.r(this);
                    hVar.f();
                    hVar.f103167m.f103074f = true;
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                    hVar.x(tokeniserState);
                } else if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13) {
                    hVar.f();
                    hVar.f103167m.f103070b.append(d10);
                } else {
                    return;
                }
            }
            tokeniserState = TokeniserState.DoctypeName;
            hVar.x(tokeniserState);
        }
    },
    DoctypeName {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            StringBuilder sb2;
            TokeniserState tokeniserState;
            if (aVar.D()) {
                hVar.f103167m.f103070b.append(aVar.h());
                return;
            }
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != ' ') {
                    if (d10 != '>') {
                        if (d10 == 65535) {
                            hVar.r(this);
                            hVar.f103167m.f103074f = true;
                        } else if (!(d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13)) {
                            sb2 = hVar.f103167m.f103070b;
                        }
                    }
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                    hVar.x(tokeniserState);
                    return;
                }
                tokeniserState = TokeniserState.AfterDoctypeName;
                hVar.x(tokeniserState);
                return;
            }
            hVar.t(this);
            sb2 = hVar.f103167m.f103070b;
            d10 = TokeniserState.f103089f;
            sb2.append(d10);
        }
    },
    AfterDoctypeName {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            TokeniserState tokeniserState2;
            if (aVar.s()) {
                hVar.r(this);
                hVar.f103167m.f103074f = true;
                hVar.p();
                hVar.x(TokeniserState.Data);
            } else if (aVar.z(9, 10, StringUtil.CARRIAGE_RETURN, 12, ' ')) {
                aVar.a();
            } else {
                if (aVar.x(y.f92899f)) {
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                } else {
                    if (aVar.w(g.f103023f)) {
                        hVar.f103167m.f103071c = g.f103023f;
                        tokeniserState2 = TokeniserState.AfterDoctypePublicKeyword;
                    } else if (aVar.w(g.f103024g)) {
                        hVar.f103167m.f103071c = g.f103024g;
                        tokeniserState2 = TokeniserState.AfterDoctypeSystemKeyword;
                    } else {
                        hVar.t(this);
                        hVar.f103167m.f103074f = true;
                        tokeniserState = TokeniserState.BogusDoctype;
                    }
                    hVar.x(tokeniserState2);
                    return;
                }
                hVar.a(tokeniserState);
            }
        }
    },
    AfterDoctypePublicKeyword {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                tokeniserState = TokeniserState.BeforeDoctypePublicIdentifier;
            } else if (d10 == '\"') {
                hVar.t(this);
                tokeniserState = TokeniserState.DoctypePublicIdentifier_doubleQuoted;
            } else if (d10 != '\'') {
                if (d10 == '>') {
                    hVar.t(this);
                } else if (d10 != 65535) {
                    hVar.t(this);
                    hVar.f103167m.f103074f = true;
                    tokeniserState = TokeniserState.BogusDoctype;
                } else {
                    hVar.r(this);
                }
                hVar.f103167m.f103074f = true;
                hVar.p();
                tokeniserState = TokeniserState.Data;
            } else {
                hVar.t(this);
                tokeniserState = TokeniserState.DoctypePublicIdentifier_singleQuoted;
            }
            hVar.x(tokeniserState);
        }
    },
    BeforeDoctypePublicIdentifier {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13 && d10 != ' ') {
                if (d10 == '\"') {
                    tokeniserState = TokeniserState.DoctypePublicIdentifier_doubleQuoted;
                } else if (d10 != '\'') {
                    if (d10 == '>') {
                        hVar.t(this);
                    } else if (d10 != 65535) {
                        hVar.t(this);
                        hVar.f103167m.f103074f = true;
                        tokeniserState = TokeniserState.BogusDoctype;
                    } else {
                        hVar.r(this);
                    }
                    hVar.f103167m.f103074f = true;
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.DoctypePublicIdentifier_singleQuoted;
                }
                hVar.x(tokeniserState);
            }
        }
    },
    DoctypePublicIdentifier_doubleQuoted {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            StringBuilder sb2;
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != '\"') {
                    if (d10 == '>') {
                        hVar.t(this);
                    } else if (d10 != 65535) {
                        sb2 = hVar.f103167m.f103072d;
                    } else {
                        hVar.r(this);
                    }
                    hVar.f103167m.f103074f = true;
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.AfterDoctypePublicIdentifier;
                }
                hVar.x(tokeniserState);
                return;
            }
            hVar.t(this);
            sb2 = hVar.f103167m.f103072d;
            d10 = TokeniserState.f103089f;
            sb2.append(d10);
        }
    },
    DoctypePublicIdentifier_singleQuoted {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            StringBuilder sb2;
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != '\'') {
                    if (d10 == '>') {
                        hVar.t(this);
                    } else if (d10 != 65535) {
                        sb2 = hVar.f103167m.f103072d;
                    } else {
                        hVar.r(this);
                    }
                    hVar.f103167m.f103074f = true;
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.AfterDoctypePublicIdentifier;
                }
                hVar.x(tokeniserState);
                return;
            }
            hVar.t(this);
            sb2 = hVar.f103167m.f103072d;
            d10 = TokeniserState.f103089f;
            sb2.append(d10);
        }
    },
    AfterDoctypePublicIdentifier {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                tokeniserState = TokeniserState.BetweenDoctypePublicAndSystemIdentifiers;
            } else if (d10 == '\"') {
                hVar.t(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
            } else if (d10 != '\'') {
                if (d10 != '>') {
                    if (d10 != 65535) {
                        hVar.t(this);
                        hVar.f103167m.f103074f = true;
                        tokeniserState = TokeniserState.BogusDoctype;
                    } else {
                        hVar.r(this);
                        hVar.f103167m.f103074f = true;
                    }
                }
                hVar.p();
                tokeniserState = TokeniserState.Data;
            } else {
                hVar.t(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
            }
            hVar.x(tokeniserState);
        }
    },
    BetweenDoctypePublicAndSystemIdentifiers {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13 && d10 != ' ') {
                if (d10 == '\"') {
                    hVar.t(this);
                    tokeniserState = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
                } else if (d10 != '\'') {
                    if (d10 != '>') {
                        if (d10 != 65535) {
                            hVar.t(this);
                            hVar.f103167m.f103074f = true;
                            tokeniserState = TokeniserState.BogusDoctype;
                        } else {
                            hVar.r(this);
                            hVar.f103167m.f103074f = true;
                        }
                    }
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                } else {
                    hVar.t(this);
                    tokeniserState = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                }
                hVar.x(tokeniserState);
            }
        }
    },
    AfterDoctypeSystemKeyword {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                tokeniserState = TokeniserState.BeforeDoctypeSystemIdentifier;
            } else if (d10 == '\"') {
                hVar.t(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
            } else if (d10 != '\'') {
                if (d10 == '>') {
                    hVar.t(this);
                } else if (d10 != 65535) {
                    hVar.t(this);
                    hVar.f103167m.f103074f = true;
                    hVar.p();
                    return;
                } else {
                    hVar.r(this);
                }
                hVar.f103167m.f103074f = true;
                hVar.p();
                tokeniserState = TokeniserState.Data;
            } else {
                hVar.t(this);
                tokeniserState = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
            }
            hVar.x(tokeniserState);
        }
    },
    BeforeDoctypeSystemIdentifier {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13 && d10 != ' ') {
                if (d10 == '\"') {
                    tokeniserState = TokeniserState.DoctypeSystemIdentifier_doubleQuoted;
                } else if (d10 != '\'') {
                    if (d10 == '>') {
                        hVar.t(this);
                    } else if (d10 != 65535) {
                        hVar.t(this);
                        hVar.f103167m.f103074f = true;
                        tokeniserState = TokeniserState.BogusDoctype;
                    } else {
                        hVar.r(this);
                    }
                    hVar.f103167m.f103074f = true;
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.DoctypeSystemIdentifier_singleQuoted;
                }
                hVar.x(tokeniserState);
            }
        }
    },
    DoctypeSystemIdentifier_doubleQuoted {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            StringBuilder sb2;
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != '\"') {
                    if (d10 == '>') {
                        hVar.t(this);
                    } else if (d10 != 65535) {
                        sb2 = hVar.f103167m.f103073e;
                    } else {
                        hVar.r(this);
                    }
                    hVar.f103167m.f103074f = true;
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.AfterDoctypeSystemIdentifier;
                }
                hVar.x(tokeniserState);
                return;
            }
            hVar.t(this);
            sb2 = hVar.f103167m.f103073e;
            d10 = TokeniserState.f103089f;
            sb2.append(d10);
        }
    },
    DoctypeSystemIdentifier_singleQuoted {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            StringBuilder sb2;
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 0) {
                if (d10 != '\'') {
                    if (d10 == '>') {
                        hVar.t(this);
                    } else if (d10 != 65535) {
                        sb2 = hVar.f103167m.f103073e;
                    } else {
                        hVar.r(this);
                    }
                    hVar.f103167m.f103074f = true;
                    hVar.p();
                    tokeniserState = TokeniserState.Data;
                } else {
                    tokeniserState = TokeniserState.AfterDoctypeSystemIdentifier;
                }
                hVar.x(tokeniserState);
                return;
            }
            hVar.t(this);
            sb2 = hVar.f103167m.f103073e;
            d10 = TokeniserState.f103089f;
            sb2.append(d10);
        }
    },
    AfterDoctypeSystemIdentifier {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            TokeniserState tokeniserState;
            char d10 = aVar.d();
            if (d10 != 9 && d10 != 10 && d10 != 12 && d10 != 13 && d10 != ' ') {
                if (d10 != '>') {
                    if (d10 != 65535) {
                        hVar.t(this);
                        tokeniserState = TokeniserState.BogusDoctype;
                        hVar.x(tokeniserState);
                    }
                    hVar.r(this);
                    hVar.f103167m.f103074f = true;
                }
                hVar.p();
                tokeniserState = TokeniserState.Data;
                hVar.x(tokeniserState);
            }
        }
    },
    BogusDoctype {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            char d10 = aVar.d();
            if (d10 == '>' || d10 == 65535) {
                hVar.p();
                hVar.x(TokeniserState.Data);
            }
        }
    },
    CdataSection {
        /* access modifiers changed from: package-private */
        public void m(h hVar, a aVar) {
            hVar.f103162h.append(aVar.l("]]>"));
            if (aVar.v("]]>") || aVar.s()) {
                hVar.l(new Token.b(hVar.f103162h.toString()));
                hVar.x(TokeniserState.Data);
            }
        }
    };
    

    /* renamed from: a  reason: collision with root package name */
    static final char f103084a = '\u0000';

    /* renamed from: b  reason: collision with root package name */
    static final char[] f103085b = null;

    /* renamed from: c  reason: collision with root package name */
    static final char[] f103086c = null;

    /* renamed from: d  reason: collision with root package name */
    static final char[] f103087d = null;

    /* renamed from: e  reason: collision with root package name */
    static final char[] f103088e = null;

    /* renamed from: f  reason: collision with root package name */
    private static final char f103089f = '�';
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static final String f103090g = null;

    /* renamed from: h  reason: collision with root package name */
    private static final char f103091h = '￿';

    static {
        f103085b = new char[]{0, y.f92897d, '\''};
        f103086c = new char[]{0, '\"', y.f92897d};
        f103087d = new char[]{0, 9, 10, 12, StringUtil.CARRIAGE_RETURN, ' ', '\"', '\'', c.f16177b, y.f92898e, '=', y.f92899f};
        f103088e = new char[]{0, 9, 10, 12, StringUtil.CARRIAGE_RETURN, ' ', '\"', y.f92897d, '\'', y.f92898e, '=', y.f92899f, '`'};
        f103090g = String.valueOf(f103089f);
    }

    /* access modifiers changed from: private */
    public static void k(h hVar, a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (aVar.D()) {
            String h10 = aVar.h();
            hVar.f103162h.append(h10);
            hVar.k(h10);
            return;
        }
        char d10 = aVar.d();
        if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ' || d10 == '/' || d10 == '>') {
            if (hVar.f103162h.toString().equals("script")) {
                hVar.x(tokeniserState);
            } else {
                hVar.x(tokeniserState2);
            }
            hVar.j(d10);
            return;
        }
        aVar.K();
        hVar.x(tokeniserState2);
    }

    /* access modifiers changed from: private */
    public static void l(h hVar, a aVar, TokeniserState tokeniserState) {
        TokeniserState tokeniserState2;
        if (aVar.D()) {
            String h10 = aVar.h();
            hVar.f103163i.w(h10);
            hVar.f103162h.append(h10);
            return;
        }
        boolean z10 = true;
        if (hVar.v() && !aVar.s()) {
            char d10 = aVar.d();
            if (d10 == 9 || d10 == 10 || d10 == 12 || d10 == 13 || d10 == ' ') {
                tokeniserState2 = BeforeAttributeName;
            } else if (d10 == '/') {
                tokeniserState2 = SelfClosingStartTag;
            } else if (d10 != '>') {
                hVar.f103162h.append(d10);
            } else {
                hVar.q();
                tokeniserState2 = Data;
            }
            hVar.x(tokeniserState2);
            z10 = false;
        }
        if (z10) {
            hVar.k("</" + hVar.f103162h.toString());
            hVar.x(tokeniserState);
        }
    }

    /* access modifiers changed from: private */
    public static void p(h hVar, TokeniserState tokeniserState) {
        int[] d10 = hVar.d((Character) null, false);
        if (d10 == null) {
            hVar.j(y.f92897d);
        } else {
            hVar.n(d10);
        }
        hVar.x(tokeniserState);
    }

    /* access modifiers changed from: private */
    public static void q(h hVar, a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        char q10 = aVar.q();
        if (q10 == 0) {
            hVar.t(tokeniserState);
            aVar.a();
            hVar.j(f103089f);
        } else if (q10 == '<') {
            hVar.a(tokeniserState2);
        } else if (q10 != 65535) {
            hVar.k(aVar.m(y.f92898e, 0));
        } else {
            hVar.l(new Token.f());
        }
    }

    /* access modifiers changed from: private */
    public static void r(h hVar, a aVar, TokeniserState tokeniserState, TokeniserState tokeniserState2) {
        if (aVar.D()) {
            hVar.g(false);
            hVar.x(tokeniserState);
            return;
        }
        hVar.k("</");
        hVar.x(tokeniserState2);
    }

    /* access modifiers changed from: package-private */
    public abstract void m(h hVar, a aVar);
}
