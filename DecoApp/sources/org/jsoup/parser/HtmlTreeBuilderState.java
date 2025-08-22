package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.v;
import com.google.firebase.messaging.Constants;
import com.tplink.lib.networktoolsbox.common.utils.h;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import com.tplink.tpm5.component.more.dslsetting.view.DSLSettingDialogFragment;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.ArrayList;
import org.jsoup.internal.c;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.g;
import org.jsoup.parser.Token;

enum HtmlTreeBuilderState {
    Initial {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (HtmlTreeBuilderState.m(token)) {
                return true;
            }
            if (token.h()) {
                bVar.P(token.b());
            } else if (token.i()) {
                Token.e c10 = token.c();
                g gVar = new g(bVar.f103179h.c(c10.p()), c10.r(), c10.s());
                gVar.o0(c10.q());
                bVar.x().r0(gVar);
                if (c10.t()) {
                    bVar.x().E2(Document.QuirksMode.quirks);
                }
                bVar.C0(HtmlTreeBuilderState.BeforeHtml);
            } else {
                bVar.C0(HtmlTreeBuilderState.BeforeHtml);
                return bVar.f(token);
            }
            return true;
        }
    },
    BeforeHtml {
        private boolean q(Token token, b bVar) {
            bVar.W("html");
            bVar.C0(HtmlTreeBuilderState.BeforeHead);
            return bVar.f(token);
        }

        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (token.i()) {
                bVar.q(this);
                return false;
            }
            if (token.h()) {
                bVar.P(token.b());
            } else if (HtmlTreeBuilderState.m(token)) {
                return true;
            } else {
                if (token.l() && token.e().E().equals("html")) {
                    bVar.M(token.e());
                    bVar.C0(HtmlTreeBuilderState.BeforeHead);
                } else if (token.k() && c.c(token.d().E(), "head", "body", "html", "br")) {
                    return q(token, bVar);
                } else {
                    if (!token.k()) {
                        return q(token, bVar);
                    }
                    bVar.q(this);
                    return false;
                }
            }
            return true;
        }
    },
    BeforeHead {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (HtmlTreeBuilderState.m(token)) {
                return true;
            }
            if (token.h()) {
                bVar.P(token.b());
            } else if (token.i()) {
                bVar.q(this);
                return false;
            } else if (token.l() && token.e().E().equals("html")) {
                return HtmlTreeBuilderState.InBody.p(token, bVar);
            } else {
                if (token.l() && token.e().E().equals("head")) {
                    bVar.A0(bVar.M(token.e()));
                    bVar.C0(HtmlTreeBuilderState.InHead);
                } else if (token.k() && c.c(token.d().E(), "head", "body", "html", "br")) {
                    bVar.h("head");
                    return bVar.f(token);
                } else if (token.k()) {
                    bVar.q(this);
                    return false;
                } else {
                    bVar.h("head");
                    return bVar.f(token);
                }
            }
            return true;
        }
    },
    InHead {
        private boolean q(Token token, i iVar) {
            iVar.g("head");
            return iVar.f(token);
        }

        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            if (HtmlTreeBuilderState.m(token)) {
                bVar.O(token.a());
                return true;
            }
            int i10 = a.f103044a[token.f103066a.ordinal()];
            if (i10 == 1) {
                bVar.P(token.b());
            } else if (i10 != 2) {
                if (i10 == 3) {
                    Token.h e10 = token.e();
                    String E = e10.E();
                    if (E.equals("html")) {
                        return HtmlTreeBuilderState.InBody.p(token, bVar);
                    }
                    if (c.c(E, "base", "basefont", "bgsound", "command", "link")) {
                        Element Q = bVar.Q(e10);
                        if (E.equals("base") && Q.A(SVGParser.f20123q)) {
                            bVar.f0(Q);
                        }
                    } else if (E.equals("meta")) {
                        bVar.Q(e10);
                    } else if (E.equals("title")) {
                        HtmlTreeBuilderState.k(e10, bVar);
                    } else if (c.c(E, "noframes", "style")) {
                        HtmlTreeBuilderState.j(e10, bVar);
                    } else if (E.equals("noscript")) {
                        bVar.M(e10);
                        htmlTreeBuilderState = HtmlTreeBuilderState.InHeadNoscript;
                    } else if (E.equals("script")) {
                        bVar.f103174c.x(TokeniserState.ScriptData);
                        bVar.e0();
                        bVar.C0(HtmlTreeBuilderState.Text);
                        bVar.M(e10);
                    } else if (!E.equals("head")) {
                        return q(token, bVar);
                    } else {
                        bVar.q(this);
                        return false;
                    }
                } else if (i10 != 4) {
                    return q(token, bVar);
                } else {
                    String E2 = token.d().E();
                    if (E2.equals("head")) {
                        bVar.j0();
                        htmlTreeBuilderState = HtmlTreeBuilderState.AfterHead;
                    } else if (c.c(E2, "body", "html", "br")) {
                        return q(token, bVar);
                    } else {
                        bVar.q(this);
                        return false;
                    }
                }
                bVar.C0(htmlTreeBuilderState);
            } else {
                bVar.q(this);
                return false;
            }
            return true;
        }
    },
    InHeadNoscript {
        private boolean q(Token token, b bVar) {
            bVar.q(this);
            bVar.O(new Token.c().p(token.toString()));
            return true;
        }

        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (token.i()) {
                bVar.q(this);
                return true;
            } else if (token.l() && token.e().E().equals("html")) {
                return bVar.n0(token, HtmlTreeBuilderState.InBody);
            } else {
                if (token.k() && token.d().E().equals("noscript")) {
                    bVar.j0();
                    bVar.C0(HtmlTreeBuilderState.InHead);
                    return true;
                } else if (HtmlTreeBuilderState.m(token) || token.h() || (token.l() && c.c(token.e().E(), "basefont", "bgsound", "link", "meta", "noframes", "style"))) {
                    return bVar.n0(token, HtmlTreeBuilderState.InHead);
                } else {
                    if (token.k() && token.d().E().equals("br")) {
                        return q(token, bVar);
                    }
                    if ((!token.l() || !c.c(token.e().E(), "head", "noscript")) && !token.k()) {
                        return q(token, bVar);
                    }
                    bVar.q(this);
                    return false;
                }
            }
        }
    },
    AfterHead {
        private boolean q(Token token, b bVar) {
            bVar.h("body");
            bVar.r(true);
            return bVar.f(token);
        }

        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            Token token2 = token;
            b bVar2 = bVar;
            if (HtmlTreeBuilderState.m(token)) {
                bVar2.O(token.a());
                return true;
            } else if (token.h()) {
                bVar2.P(token.b());
                return true;
            } else if (token.i()) {
                bVar2.q(this);
                return true;
            } else {
                if (token.l()) {
                    Token.h e10 = token.e();
                    String E = e10.E();
                    if (E.equals("html")) {
                        return bVar2.n0(token2, HtmlTreeBuilderState.InBody);
                    }
                    if (E.equals("body")) {
                        bVar2.M(e10);
                        bVar2.r(false);
                        htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                    } else if (E.equals("frameset")) {
                        bVar2.M(e10);
                        htmlTreeBuilderState = HtmlTreeBuilderState.InFrameset;
                    } else if (c.c(E, "base", "basefont", "bgsound", "link", "meta", "noframes", "script", "style", "title")) {
                        bVar2.q(this);
                        Element A = bVar.A();
                        bVar2.o0(A);
                        bVar2.n0(token2, HtmlTreeBuilderState.InHead);
                        bVar2.s0(A);
                        return true;
                    } else if (E.equals("head")) {
                        bVar2.q(this);
                        return false;
                    }
                    bVar2.C0(htmlTreeBuilderState);
                    return true;
                } else if (token.k() && !c.c(token.d().E(), "body", "html")) {
                    bVar2.q(this);
                    return false;
                }
                q(token, bVar);
                return true;
            }
        }
    },
    InBody {
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:106:0x01e7, code lost:
            if (r18.a().F1().equals(r5) == false) goto L_0x01b5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:140:0x026b, code lost:
            if (r18.a().F1().equals(r5) == false) goto L_0x01b5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:148:0x0290, code lost:
            if (r18.a().F1().equals(r5) == false) goto L_0x01b5;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:198:0x0367, code lost:
            if (r2.D("p") != false) goto L_0x0369;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:217:0x03be, code lost:
            if (r2.D("p") != false) goto L_0x0369;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:301:0x056d, code lost:
            if (r2.D("p") != false) goto L_0x0369;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:335:0x0627, code lost:
            if (r2.Q(r3).h("type").equalsIgnoreCase("hidden") == false) goto L_0x0356;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:92:0x01b3, code lost:
            if (r18.a().F1().equals(r5) == false) goto L_0x01b5;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(org.jsoup.parser.Token r17, org.jsoup.parser.b r18) {
            /*
                r16 = this;
                r0 = r16
                r1 = r17
                r2 = r18
                int[] r3 = org.jsoup.parser.HtmlTreeBuilderState.a.f103044a
                org.jsoup.parser.Token$TokenType r4 = r1.f103066a
                int r4 = r4.ordinal()
                r3 = r3[r4]
                r4 = 1
                if (r3 == r4) goto L_0x07f1
                r5 = 2
                r6 = 0
                if (r3 == r5) goto L_0x07ed
                java.lang.String r7 = "name"
                java.lang.String r8 = "html"
                java.lang.String r9 = "span"
                r10 = 3
                java.lang.String r11 = "form"
                java.lang.String r12 = "li"
                java.lang.String r13 = "body"
                java.lang.String r14 = "p"
                if (r3 == r10) goto L_0x0314
                r5 = 4
                if (r3 == r5) goto L_0x0064
                r5 = 5
                if (r3 == r5) goto L_0x0031
            L_0x002e:
                r1 = r4
                goto L_0x07f9
            L_0x0031:
                org.jsoup.parser.Token$c r1 = r17.a()
                java.lang.String r3 = r1.q()
                java.lang.String r5 = org.jsoup.parser.HtmlTreeBuilderState.f103043a
                boolean r3 = r3.equals(r5)
                if (r3 == 0) goto L_0x0047
                r2.q(r0)
                return r6
            L_0x0047:
                boolean r3 = r18.s()
                if (r3 == 0) goto L_0x005a
                boolean r3 = org.jsoup.parser.HtmlTreeBuilderState.m(r1)
                if (r3 == 0) goto L_0x005a
                r18.q0()
                r2.O(r1)
                goto L_0x002e
            L_0x005a:
                r18.q0()
                r2.O(r1)
                r2.r(r6)
                goto L_0x002e
            L_0x0064:
                org.jsoup.parser.Token$g r3 = r17.d()
                java.lang.String r5 = r3.E()
                java.lang.String[] r15 = org.jsoup.parser.HtmlTreeBuilderState.b.f103060p
                boolean r15 = org.jsoup.internal.c.d(r5, r15)
                r10 = 0
                if (r15 == 0) goto L_0x0192
                r3 = r6
            L_0x0076:
                r7 = 8
                if (r3 >= r7) goto L_0x002e
                org.jsoup.nodes.Element r7 = r2.v(r5)
                if (r7 != 0) goto L_0x0085
                boolean r1 = r16.q(r17, r18)
                return r1
            L_0x0085:
                boolean r8 = r2.h0(r7)
                if (r8 != 0) goto L_0x0092
                r2.q(r0)
            L_0x008e:
                r2.r0(r7)
                return r4
            L_0x0092:
                java.lang.String r8 = r7.F1()
                boolean r8 = r2.F(r8)
                if (r8 != 0) goto L_0x00a0
                r2.q(r0)
                return r6
            L_0x00a0:
                org.jsoup.nodes.Element r8 = r18.a()
                if (r8 == r7) goto L_0x00a9
                r2.q(r0)
            L_0x00a9:
                java.util.ArrayList r8 = r18.C()
                int r9 = r8.size()
                r11 = r6
                r12 = r11
                r13 = r10
            L_0x00b4:
                if (r11 >= r9) goto L_0x00d9
                r14 = 64
                if (r11 >= r14) goto L_0x00d9
                java.lang.Object r14 = r8.get(r11)
                org.jsoup.nodes.Element r14 = (org.jsoup.nodes.Element) r14
                if (r14 != r7) goto L_0x00cd
                int r12 = r11 + -1
                java.lang.Object r12 = r8.get(r12)
                r13 = r12
                org.jsoup.nodes.Element r13 = (org.jsoup.nodes.Element) r13
                r12 = r4
                goto L_0x00d6
            L_0x00cd:
                if (r12 == 0) goto L_0x00d6
                boolean r15 = r2.c0(r14)
                if (r15 == 0) goto L_0x00d6
                goto L_0x00da
            L_0x00d6:
                int r11 = r11 + 1
                goto L_0x00b4
            L_0x00d9:
                r14 = r10
            L_0x00da:
                if (r14 != 0) goto L_0x00e4
                java.lang.String r1 = r7.F1()
                r2.l0(r1)
                goto L_0x008e
            L_0x00e4:
                r8 = r6
                r9 = r14
                r11 = r9
            L_0x00e7:
                r12 = 3
                if (r8 >= r12) goto L_0x012c
                boolean r15 = r2.h0(r9)
                if (r15 == 0) goto L_0x00f4
                org.jsoup.nodes.Element r9 = r2.k(r9)
            L_0x00f4:
                boolean r15 = r2.a0(r9)
                if (r15 != 0) goto L_0x00fe
                r2.s0(r9)
                goto L_0x0128
            L_0x00fe:
                if (r9 != r7) goto L_0x0101
                goto L_0x012c
            L_0x0101:
                org.jsoup.nodes.Element r15 = new org.jsoup.nodes.Element
                java.lang.String r12 = r9.H()
                org.jsoup.parser.d r4 = org.jsoup.parser.d.f103124d
                org.jsoup.parser.f r4 = org.jsoup.parser.f.r(r12, r4)
                java.lang.String r12 = r18.w()
                r15.<init>(r4, r12)
                r2.u0(r9, r15)
                r2.w0(r9, r15)
                org.jsoup.nodes.Element r4 = r11.O()
                if (r4 == 0) goto L_0x0123
                r11.S()
            L_0x0123:
                r15.r0(r11)
                r9 = r15
                r11 = r9
            L_0x0128:
                int r8 = r8 + 1
                r4 = 1
                goto L_0x00e7
            L_0x012c:
                java.lang.String r4 = r13.F1()
                java.lang.String[] r8 = org.jsoup.parser.HtmlTreeBuilderState.b.f103061q
                boolean r4 = org.jsoup.internal.c.d(r4, r8)
                if (r4 == 0) goto L_0x0145
                org.jsoup.nodes.Element r4 = r11.O()
                if (r4 == 0) goto L_0x0141
                r11.S()
            L_0x0141:
                r2.S(r11)
                goto L_0x0151
            L_0x0145:
                org.jsoup.nodes.Element r4 = r11.O()
                if (r4 == 0) goto L_0x014e
                r11.S()
            L_0x014e:
                r13.r0(r11)
            L_0x0151:
                org.jsoup.nodes.Element r4 = new org.jsoup.nodes.Element
                org.jsoup.parser.f r8 = r7.Y1()
                java.lang.String r9 = r18.w()
                r4.<init>(r8, r9)
                org.jsoup.nodes.b r8 = r4.j()
                org.jsoup.nodes.b r9 = r7.j()
                r8.k(r9)
                java.util.List r8 = r14.q()
                org.jsoup.nodes.k[] r9 = new org.jsoup.nodes.k[r6]
                java.lang.Object[] r8 = r8.toArray(r9)
                org.jsoup.nodes.k[] r8 = (org.jsoup.nodes.k[]) r8
                int r9 = r8.length
                r11 = r6
            L_0x0177:
                if (r11 >= r9) goto L_0x0181
                r12 = r8[r11]
                r4.r0(r12)
                int r11 = r11 + 1
                goto L_0x0177
            L_0x0181:
                r14.r0(r4)
                r2.r0(r7)
                r2.s0(r7)
                r2.V(r14, r4)
                int r3 = r3 + 1
                r4 = 1
                goto L_0x0076
            L_0x0192:
                java.lang.String[] r4 = org.jsoup.parser.HtmlTreeBuilderState.b.f103059o
                boolean r4 = org.jsoup.internal.c.d(r5, r4)
                if (r4 == 0) goto L_0x01bd
                boolean r1 = r2.F(r5)
                if (r1 != 0) goto L_0x01a4
                r2.q(r0)
                return r6
            L_0x01a4:
                r18.t()
                org.jsoup.nodes.Element r1 = r18.a()
                java.lang.String r1 = r1.F1()
                boolean r1 = r1.equals(r5)
                if (r1 != 0) goto L_0x01b8
            L_0x01b5:
                r2.q(r0)
            L_0x01b8:
                r2.l0(r5)
                goto L_0x07f8
            L_0x01bd:
                boolean r4 = r5.equals(r9)
                if (r4 == 0) goto L_0x01c8
                boolean r1 = r16.q(r17, r18)
                return r1
            L_0x01c8:
                boolean r4 = r5.equals(r12)
                if (r4 == 0) goto L_0x01ea
                boolean r1 = r2.E(r5)
                if (r1 != 0) goto L_0x01d8
                r2.q(r0)
                return r6
            L_0x01d8:
                r2.u(r5)
                org.jsoup.nodes.Element r1 = r18.a()
                java.lang.String r1 = r1.F1()
                boolean r1 = r1.equals(r5)
                if (r1 != 0) goto L_0x01b8
                goto L_0x01b5
            L_0x01ea:
                boolean r4 = r5.equals(r13)
                if (r4 == 0) goto L_0x0201
                boolean r1 = r2.F(r13)
                if (r1 != 0) goto L_0x01fa
                r2.q(r0)
                return r6
            L_0x01fa:
                org.jsoup.parser.HtmlTreeBuilderState r1 = org.jsoup.parser.HtmlTreeBuilderState.AfterBody
            L_0x01fc:
                r2.C0(r1)
                goto L_0x07f8
            L_0x0201:
                boolean r4 = r5.equals(r8)
                if (r4 == 0) goto L_0x0212
                boolean r1 = r2.g(r13)
                if (r1 == 0) goto L_0x07f8
                boolean r1 = r2.f(r3)
                return r1
            L_0x0212:
                boolean r4 = r5.equals(r11)
                if (r4 == 0) goto L_0x0245
                org.jsoup.nodes.i r1 = r18.y()
                r2.y0(r10)
                if (r1 == 0) goto L_0x0241
                boolean r3 = r2.F(r5)
                if (r3 != 0) goto L_0x0228
                goto L_0x0241
            L_0x0228:
                r18.t()
                org.jsoup.nodes.Element r3 = r18.a()
                java.lang.String r3 = r3.F1()
                boolean r3 = r3.equals(r5)
                if (r3 != 0) goto L_0x023c
                r2.q(r0)
            L_0x023c:
                r2.s0(r1)
                goto L_0x07f8
            L_0x0241:
                r2.q(r0)
                return r6
            L_0x0245:
                boolean r4 = r5.equals(r14)
                if (r4 == 0) goto L_0x026f
                boolean r1 = r2.D(r5)
                if (r1 != 0) goto L_0x025c
                r2.q(r0)
                r2.h(r5)
                boolean r1 = r2.f(r3)
                return r1
            L_0x025c:
                r2.u(r5)
                org.jsoup.nodes.Element r1 = r18.a()
                java.lang.String r1 = r1.F1()
                boolean r1 = r1.equals(r5)
                if (r1 != 0) goto L_0x01b8
                goto L_0x01b5
            L_0x026f:
                java.lang.String[] r3 = org.jsoup.parser.HtmlTreeBuilderState.b.f103050f
                boolean r3 = org.jsoup.internal.c.d(r5, r3)
                if (r3 == 0) goto L_0x0294
                boolean r1 = r2.F(r5)
                if (r1 != 0) goto L_0x0281
                r2.q(r0)
                return r6
            L_0x0281:
                r2.u(r5)
                org.jsoup.nodes.Element r1 = r18.a()
                java.lang.String r1 = r1.F1()
                boolean r1 = r1.equals(r5)
                if (r1 != 0) goto L_0x01b8
                goto L_0x01b5
            L_0x0294:
                java.lang.String[] r3 = org.jsoup.parser.HtmlTreeBuilderState.b.f103047c
                boolean r4 = org.jsoup.internal.c.d(r5, r3)
                if (r4 == 0) goto L_0x02bf
                boolean r1 = r2.H(r3)
                if (r1 != 0) goto L_0x02a6
                r2.q(r0)
                return r6
            L_0x02a6:
                r2.u(r5)
                org.jsoup.nodes.Element r1 = r18.a()
                java.lang.String r1 = r1.F1()
                boolean r1 = r1.equals(r5)
                if (r1 != 0) goto L_0x02ba
                r2.q(r0)
            L_0x02ba:
                r2.m0(r3)
                goto L_0x07f8
            L_0x02bf:
                java.lang.String r3 = "sarcasm"
                boolean r3 = r5.equals(r3)
                if (r3 == 0) goto L_0x02cc
                boolean r1 = r16.q(r17, r18)
                return r1
            L_0x02cc:
                java.lang.String[] r3 = org.jsoup.parser.HtmlTreeBuilderState.b.f103052h
                boolean r3 = org.jsoup.internal.c.d(r5, r3)
                if (r3 == 0) goto L_0x0300
                boolean r1 = r2.F(r7)
                if (r1 != 0) goto L_0x07f8
                boolean r1 = r2.F(r5)
                if (r1 != 0) goto L_0x02e4
                r2.q(r0)
                return r6
            L_0x02e4:
                r18.t()
                org.jsoup.nodes.Element r1 = r18.a()
                java.lang.String r1 = r1.F1()
                boolean r1 = r1.equals(r5)
                if (r1 != 0) goto L_0x02f8
                r2.q(r0)
            L_0x02f8:
                r2.l0(r5)
                r18.l()
                goto L_0x07f8
            L_0x0300:
                java.lang.String r3 = "br"
                boolean r4 = r5.equals(r3)
                if (r4 == 0) goto L_0x030f
                r2.q(r0)
                r2.h(r3)
                return r6
            L_0x030f:
                boolean r1 = r16.q(r17, r18)
                return r1
            L_0x0314:
                org.jsoup.parser.Token$h r3 = r17.e()
                java.lang.String r4 = r3.E()
                java.lang.String r10 = "a"
                boolean r15 = r4.equals(r10)
                if (r15 == 0) goto L_0x0348
                org.jsoup.nodes.Element r1 = r2.v(r10)
                if (r1 == 0) goto L_0x033c
                r2.q(r0)
                r2.g(r10)
                org.jsoup.nodes.Element r1 = r2.z(r10)
                if (r1 == 0) goto L_0x033c
                r2.r0(r1)
                r2.s0(r1)
            L_0x033c:
                r18.q0()
            L_0x033f:
                org.jsoup.nodes.Element r1 = r2.M(r3)
                r2.p0(r1)
                goto L_0x07f8
            L_0x0348:
                java.lang.String[] r10 = org.jsoup.parser.HtmlTreeBuilderState.b.f103053i
                boolean r10 = org.jsoup.internal.c.d(r4, r10)
                if (r10 == 0) goto L_0x035b
                r18.q0()
            L_0x0353:
                r2.Q(r3)
            L_0x0356:
                r2.r(r6)
                goto L_0x07f8
            L_0x035b:
                java.lang.String[] r10 = org.jsoup.parser.HtmlTreeBuilderState.b.f103046b
                boolean r10 = org.jsoup.internal.c.d(r4, r10)
                if (r10 == 0) goto L_0x036d
                boolean r1 = r2.D(r14)
                if (r1 == 0) goto L_0x0376
            L_0x0369:
                r2.g(r14)
                goto L_0x0376
            L_0x036d:
                boolean r9 = r4.equals(r9)
                if (r9 == 0) goto L_0x037b
            L_0x0373:
                r18.q0()
            L_0x0376:
                r2.M(r3)
                goto L_0x07f8
            L_0x037b:
                boolean r9 = r4.equals(r12)
                if (r9 == 0) goto L_0x03c1
                r2.r(r6)
                java.util.ArrayList r1 = r18.C()
                int r4 = r1.size()
                r5 = 1
                int r4 = r4 - r5
            L_0x038e:
                if (r4 <= 0) goto L_0x03ba
                java.lang.Object r5 = r1.get(r4)
                org.jsoup.nodes.Element r5 = (org.jsoup.nodes.Element) r5
                java.lang.String r6 = r5.F1()
                boolean r6 = r6.equals(r12)
                if (r6 == 0) goto L_0x03a4
                r2.g(r12)
                goto L_0x03ba
            L_0x03a4:
                boolean r6 = r2.c0(r5)
                if (r6 == 0) goto L_0x03b7
                java.lang.String r5 = r5.F1()
                java.lang.String[] r6 = org.jsoup.parser.HtmlTreeBuilderState.b.f103049e
                boolean r5 = org.jsoup.internal.c.d(r5, r6)
                if (r5 != 0) goto L_0x03b7
                goto L_0x03ba
            L_0x03b7:
                int r4 = r4 + -1
                goto L_0x038e
            L_0x03ba:
                boolean r1 = r2.D(r14)
                if (r1 == 0) goto L_0x0376
                goto L_0x0369
            L_0x03c1:
                boolean r8 = r4.equals(r8)
                if (r8 == 0) goto L_0x03fa
                r2.q(r0)
                java.util.ArrayList r1 = r18.C()
                java.lang.Object r1 = r1.get(r6)
                org.jsoup.nodes.Element r1 = (org.jsoup.nodes.Element) r1
                org.jsoup.nodes.b r2 = r3.z()
                java.util.Iterator r2 = r2.iterator()
            L_0x03dc:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L_0x07f8
                java.lang.Object r3 = r2.next()
                org.jsoup.nodes.a r3 = (org.jsoup.nodes.a) r3
                java.lang.String r4 = r3.getKey()
                boolean r4 = r1.A(r4)
                if (r4 != 0) goto L_0x03dc
                org.jsoup.nodes.b r4 = r1.j()
                r4.W(r3)
                goto L_0x03dc
            L_0x03fa:
                java.lang.String[] r8 = org.jsoup.parser.HtmlTreeBuilderState.b.f103045a
                boolean r8 = org.jsoup.internal.c.d(r4, r8)
                if (r8 == 0) goto L_0x0409
                org.jsoup.parser.HtmlTreeBuilderState r3 = org.jsoup.parser.HtmlTreeBuilderState.InHead
                boolean r1 = r2.n0(r1, r3)
                return r1
            L_0x0409:
                boolean r1 = r4.equals(r13)
                if (r1 == 0) goto L_0x0464
                r2.q(r0)
                java.util.ArrayList r1 = r18.C()
                int r4 = r1.size()
                r7 = 1
                if (r4 == r7) goto L_0x0463
                int r4 = r1.size()
                if (r4 <= r5) goto L_0x0434
                java.lang.Object r4 = r1.get(r7)
                org.jsoup.nodes.Element r4 = (org.jsoup.nodes.Element) r4
                java.lang.String r4 = r4.F1()
                boolean r4 = r4.equals(r13)
                if (r4 != 0) goto L_0x0434
                goto L_0x0463
            L_0x0434:
                r2.r(r6)
                java.lang.Object r1 = r1.get(r7)
                org.jsoup.nodes.Element r1 = (org.jsoup.nodes.Element) r1
                org.jsoup.nodes.b r2 = r3.z()
                java.util.Iterator r2 = r2.iterator()
            L_0x0445:
                boolean r3 = r2.hasNext()
                if (r3 == 0) goto L_0x07f8
                java.lang.Object r3 = r2.next()
                org.jsoup.nodes.a r3 = (org.jsoup.nodes.a) r3
                java.lang.String r4 = r3.getKey()
                boolean r4 = r1.A(r4)
                if (r4 != 0) goto L_0x0445
                org.jsoup.nodes.b r4 = r1.j()
                r4.W(r3)
                goto L_0x0445
            L_0x0463:
                return r6
            L_0x0464:
                java.lang.String r1 = "frameset"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x04bf
                r2.q(r0)
                java.util.ArrayList r1 = r18.C()
                int r4 = r1.size()
                r7 = 1
                if (r4 == r7) goto L_0x04be
                int r4 = r1.size()
                if (r4 <= r5) goto L_0x0491
                java.lang.Object r4 = r1.get(r7)
                org.jsoup.nodes.Element r4 = (org.jsoup.nodes.Element) r4
                java.lang.String r4 = r4.F1()
                boolean r4 = r4.equals(r13)
                if (r4 != 0) goto L_0x0491
                goto L_0x04be
            L_0x0491:
                boolean r4 = r18.s()
                if (r4 != 0) goto L_0x0498
                return r6
            L_0x0498:
                java.lang.Object r4 = r1.get(r7)
                org.jsoup.nodes.Element r4 = (org.jsoup.nodes.Element) r4
                org.jsoup.nodes.Element r5 = r4.O()
                if (r5 == 0) goto L_0x04a7
                r4.S()
            L_0x04a7:
                int r4 = r1.size()
                if (r4 <= r7) goto L_0x04b7
                int r4 = r1.size()
                int r4 = r4 - r7
                r1.remove(r4)
                r7 = 1
                goto L_0x04a7
            L_0x04b7:
                r2.M(r3)
                org.jsoup.parser.HtmlTreeBuilderState r1 = org.jsoup.parser.HtmlTreeBuilderState.InFrameset
                goto L_0x01fc
            L_0x04be:
                return r6
            L_0x04bf:
                java.lang.String[] r1 = org.jsoup.parser.HtmlTreeBuilderState.b.f103047c
                boolean r5 = org.jsoup.internal.c.d(r4, r1)
                if (r5 == 0) goto L_0x04e6
                boolean r4 = r2.D(r14)
                if (r4 == 0) goto L_0x04d0
                r2.g(r14)
            L_0x04d0:
                org.jsoup.nodes.Element r4 = r18.a()
                java.lang.String r4 = r4.F1()
                boolean r1 = org.jsoup.internal.c.d(r4, r1)
                if (r1 == 0) goto L_0x0376
                r2.q(r0)
                r18.j0()
                goto L_0x0376
            L_0x04e6:
                java.lang.String[] r1 = org.jsoup.parser.HtmlTreeBuilderState.b.f103048d
                boolean r1 = org.jsoup.internal.c.d(r4, r1)
                if (r1 == 0) goto L_0x0503
                boolean r1 = r2.D(r14)
                if (r1 == 0) goto L_0x04f7
                r2.g(r14)
            L_0x04f7:
                r2.M(r3)
                org.jsoup.parser.a r1 = r2.f103173b
                java.lang.String r3 = "\n"
                r1.v(r3)
                goto L_0x0356
            L_0x0503:
                boolean r1 = r4.equals(r11)
                if (r1 == 0) goto L_0x0522
                org.jsoup.nodes.i r1 = r18.y()
                if (r1 == 0) goto L_0x0513
                r2.q(r0)
                return r6
            L_0x0513:
                boolean r1 = r2.D(r14)
                if (r1 == 0) goto L_0x051c
                r2.g(r14)
            L_0x051c:
                r1 = 1
                r2.R(r3, r1)
                goto L_0x07f9
            L_0x0522:
                r1 = 1
                java.lang.String[] r5 = org.jsoup.parser.HtmlTreeBuilderState.b.f103050f
                boolean r5 = org.jsoup.internal.c.d(r4, r5)
                if (r5 == 0) goto L_0x0571
                r2.r(r6)
                java.util.ArrayList r4 = r18.C()
                int r5 = r4.size()
                int r5 = r5 - r1
            L_0x0537:
                if (r5 <= 0) goto L_0x0569
                java.lang.Object r1 = r4.get(r5)
                org.jsoup.nodes.Element r1 = (org.jsoup.nodes.Element) r1
                java.lang.String r6 = r1.F1()
                java.lang.String[] r7 = org.jsoup.parser.HtmlTreeBuilderState.b.f103050f
                boolean r6 = org.jsoup.internal.c.d(r6, r7)
                if (r6 == 0) goto L_0x0553
                java.lang.String r1 = r1.F1()
                r2.g(r1)
                goto L_0x0569
            L_0x0553:
                boolean r6 = r2.c0(r1)
                if (r6 == 0) goto L_0x0566
                java.lang.String r1 = r1.F1()
                java.lang.String[] r6 = org.jsoup.parser.HtmlTreeBuilderState.b.f103049e
                boolean r1 = org.jsoup.internal.c.d(r1, r6)
                if (r1 != 0) goto L_0x0566
                goto L_0x0569
            L_0x0566:
                int r5 = r5 + -1
                goto L_0x0537
            L_0x0569:
                boolean r1 = r2.D(r14)
                if (r1 == 0) goto L_0x0376
                goto L_0x0369
            L_0x0571:
                java.lang.String r1 = "plaintext"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x058e
                boolean r1 = r2.D(r14)
                if (r1 == 0) goto L_0x0582
                r2.g(r14)
            L_0x0582:
                r2.M(r3)
                org.jsoup.parser.h r1 = r2.f103174c
                org.jsoup.parser.TokeniserState r2 = org.jsoup.parser.TokeniserState.PLAINTEXT
                r1.x(r2)
                goto L_0x07f8
            L_0x058e:
                java.lang.String r1 = "button"
                boolean r5 = r4.equals(r1)
                if (r5 == 0) goto L_0x05af
                boolean r4 = r2.D(r1)
                if (r4 == 0) goto L_0x05a7
                r2.q(r0)
                r2.g(r1)
                r2.f(r3)
                goto L_0x07f8
            L_0x05a7:
                r18.q0()
                r2.M(r3)
                goto L_0x0356
            L_0x05af:
                java.lang.String[] r1 = org.jsoup.parser.HtmlTreeBuilderState.b.f103051g
                boolean r1 = org.jsoup.internal.c.d(r4, r1)
                if (r1 == 0) goto L_0x05b9
                goto L_0x033c
            L_0x05b9:
                java.lang.String r1 = "nobr"
                boolean r5 = r4.equals(r1)
                if (r5 == 0) goto L_0x05d2
                r18.q0()
                boolean r4 = r2.F(r1)
                if (r4 == 0) goto L_0x033f
                r2.q(r0)
                r2.g(r1)
                goto L_0x033c
            L_0x05d2:
                java.lang.String[] r1 = org.jsoup.parser.HtmlTreeBuilderState.b.f103052h
                boolean r1 = org.jsoup.internal.c.d(r4, r1)
                if (r1 == 0) goto L_0x05e5
                r18.q0()
                r2.M(r3)
                r18.T()
                goto L_0x0356
            L_0x05e5:
                java.lang.String r1 = "table"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x060c
                org.jsoup.nodes.Document r1 = r18.x()
                org.jsoup.nodes.Document$QuirksMode r1 = r1.D2()
                org.jsoup.nodes.Document$QuirksMode r4 = org.jsoup.nodes.Document.QuirksMode.quirks
                if (r1 == r4) goto L_0x0602
                boolean r1 = r2.D(r14)
                if (r1 == 0) goto L_0x0602
                r2.g(r14)
            L_0x0602:
                r2.M(r3)
                r2.r(r6)
                org.jsoup.parser.HtmlTreeBuilderState r1 = org.jsoup.parser.HtmlTreeBuilderState.InTable
                goto L_0x01fc
            L_0x060c:
                java.lang.String r1 = "input"
                boolean r5 = r4.equals(r1)
                if (r5 == 0) goto L_0x062b
                r18.q0()
                org.jsoup.nodes.Element r1 = r2.Q(r3)
                java.lang.String r3 = "type"
                java.lang.String r1 = r1.h(r3)
                java.lang.String r3 = "hidden"
                boolean r1 = r1.equalsIgnoreCase(r3)
                if (r1 != 0) goto L_0x07f8
                goto L_0x0356
            L_0x062b:
                java.lang.String[] r5 = org.jsoup.parser.HtmlTreeBuilderState.b.f103054j
                boolean r5 = org.jsoup.internal.c.d(r4, r5)
                if (r5 == 0) goto L_0x0638
                r2.Q(r3)
                goto L_0x07f8
            L_0x0638:
                java.lang.String r5 = "hr"
                boolean r8 = r4.equals(r5)
                if (r8 == 0) goto L_0x064b
                boolean r1 = r2.D(r14)
                if (r1 == 0) goto L_0x0353
                r2.g(r14)
                goto L_0x0353
            L_0x064b:
                java.lang.String r8 = "image"
                boolean r8 = r4.equals(r8)
                if (r8 == 0) goto L_0x0666
                java.lang.String r1 = "svg"
                org.jsoup.nodes.Element r1 = r2.z(r1)
                if (r1 != 0) goto L_0x0376
                java.lang.String r1 = "img"
                org.jsoup.parser.Token$i r1 = r3.C(r1)
                boolean r1 = r2.f(r1)
                return r1
            L_0x0666:
                java.lang.String r8 = "isindex"
                boolean r9 = r4.equals(r8)
                if (r9 == 0) goto L_0x06f5
                r2.q(r0)
                org.jsoup.nodes.i r4 = r18.y()
                if (r4 == 0) goto L_0x0678
                return r6
            L_0x0678:
                r2.h(r11)
                org.jsoup.nodes.b r4 = r3.f103083j
                java.lang.String r6 = "action"
                boolean r4 = r4.G(r6)
                if (r4 == 0) goto L_0x0692
                org.jsoup.nodes.i r4 = r18.y()
                org.jsoup.nodes.b r9 = r3.f103083j
                java.lang.String r9 = r9.w(r6)
                r4.i(r6, r9)
            L_0x0692:
                r2.h(r5)
                java.lang.String r4 = "label"
                r2.h(r4)
                org.jsoup.nodes.b r4 = r3.f103083j
                java.lang.String r6 = "prompt"
                boolean r4 = r4.G(r6)
                if (r4 == 0) goto L_0x06ad
                org.jsoup.nodes.b r4 = r3.f103083j
                java.lang.String r6 = "prompt"
                java.lang.String r4 = r4.w(r6)
                goto L_0x06af
            L_0x06ad:
                java.lang.String r4 = "This is a searchable index. Enter search keywords: "
            L_0x06af:
                org.jsoup.parser.Token$c r6 = new org.jsoup.parser.Token$c
                r6.<init>()
                org.jsoup.parser.Token$c r4 = r6.p(r4)
                r2.f(r4)
                org.jsoup.nodes.b r4 = new org.jsoup.nodes.b
                r4.<init>()
                org.jsoup.nodes.b r3 = r3.f103083j
                java.util.Iterator r3 = r3.iterator()
            L_0x06c6:
                boolean r6 = r3.hasNext()
                if (r6 == 0) goto L_0x06e2
                java.lang.Object r6 = r3.next()
                org.jsoup.nodes.a r6 = (org.jsoup.nodes.a) r6
                java.lang.String r9 = r6.getKey()
                java.lang.String[] r10 = org.jsoup.parser.HtmlTreeBuilderState.b.f103055k
                boolean r9 = org.jsoup.internal.c.d(r9, r10)
                if (r9 != 0) goto L_0x06c6
                r4.W(r6)
                goto L_0x06c6
            L_0x06e2:
                r4.T(r7, r8)
                r2.i(r1, r4)
                java.lang.String r1 = "label"
                r2.g(r1)
                r2.h(r5)
                r2.g(r11)
                goto L_0x07f8
            L_0x06f5:
                java.lang.String r1 = "textarea"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x0711
                r2.M(r3)
                org.jsoup.parser.h r1 = r2.f103174c
                org.jsoup.parser.TokeniserState r3 = org.jsoup.parser.TokeniserState.Rcdata
                r1.x(r3)
                r18.e0()
                r2.r(r6)
                org.jsoup.parser.HtmlTreeBuilderState r1 = org.jsoup.parser.HtmlTreeBuilderState.Text
                goto L_0x01fc
            L_0x0711:
                java.lang.String r1 = "xmp"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x0726
                boolean r1 = r2.D(r14)
                if (r1 == 0) goto L_0x0722
                r2.g(r14)
            L_0x0722:
                r18.q0()
                goto L_0x072e
            L_0x0726:
                java.lang.String r1 = "iframe"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x0736
            L_0x072e:
                r2.r(r6)
            L_0x0731:
                org.jsoup.parser.HtmlTreeBuilderState.j(r3, r2)
                goto L_0x07f8
            L_0x0736:
                java.lang.String r1 = "noembed"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x073f
                goto L_0x0731
            L_0x073f:
                java.lang.String r1 = "select"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x0785
                r18.q0()
                r2.M(r3)
                r2.r(r6)
                org.jsoup.parser.HtmlTreeBuilderState r1 = r18.B0()
                org.jsoup.parser.HtmlTreeBuilderState r3 = org.jsoup.parser.HtmlTreeBuilderState.InTable
                boolean r3 = r1.equals(r3)
                if (r3 != 0) goto L_0x0781
                org.jsoup.parser.HtmlTreeBuilderState r3 = org.jsoup.parser.HtmlTreeBuilderState.InCaption
                boolean r3 = r1.equals(r3)
                if (r3 != 0) goto L_0x0781
                org.jsoup.parser.HtmlTreeBuilderState r3 = org.jsoup.parser.HtmlTreeBuilderState.InTableBody
                boolean r3 = r1.equals(r3)
                if (r3 != 0) goto L_0x0781
                org.jsoup.parser.HtmlTreeBuilderState r3 = org.jsoup.parser.HtmlTreeBuilderState.InRow
                boolean r3 = r1.equals(r3)
                if (r3 != 0) goto L_0x0781
                org.jsoup.parser.HtmlTreeBuilderState r3 = org.jsoup.parser.HtmlTreeBuilderState.InCell
                boolean r1 = r1.equals(r3)
                if (r1 == 0) goto L_0x077d
                goto L_0x0781
            L_0x077d:
                org.jsoup.parser.HtmlTreeBuilderState r1 = org.jsoup.parser.HtmlTreeBuilderState.InSelect
                goto L_0x01fc
            L_0x0781:
                org.jsoup.parser.HtmlTreeBuilderState r1 = org.jsoup.parser.HtmlTreeBuilderState.InSelectInTable
                goto L_0x01fc
            L_0x0785:
                java.lang.String[] r1 = org.jsoup.parser.HtmlTreeBuilderState.b.f103056l
                boolean r1 = org.jsoup.internal.c.d(r4, r1)
                if (r1 == 0) goto L_0x07a4
                org.jsoup.nodes.Element r1 = r18.a()
                java.lang.String r1 = r1.F1()
                java.lang.String r4 = "option"
                boolean r1 = r1.equals(r4)
                if (r1 == 0) goto L_0x0373
                java.lang.String r1 = "option"
                r2.g(r1)
                goto L_0x0373
            L_0x07a4:
                java.lang.String[] r1 = org.jsoup.parser.HtmlTreeBuilderState.b.f103057m
                boolean r1 = org.jsoup.internal.c.d(r4, r1)
                if (r1 == 0) goto L_0x07cd
                java.lang.String r1 = "ruby"
                boolean r4 = r2.F(r1)
                if (r4 == 0) goto L_0x07f8
                r18.t()
                org.jsoup.nodes.Element r4 = r18.a()
                java.lang.String r4 = r4.F1()
                boolean r4 = r4.equals(r1)
                if (r4 != 0) goto L_0x0376
                r2.q(r0)
                r2.k0(r1)
                goto L_0x0376
            L_0x07cd:
                java.lang.String r1 = "math"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x07d7
                goto L_0x0373
            L_0x07d7:
                java.lang.String r1 = "svg"
                boolean r1 = r4.equals(r1)
                if (r1 == 0) goto L_0x07e1
                goto L_0x0373
            L_0x07e1:
                java.lang.String[] r1 = org.jsoup.parser.HtmlTreeBuilderState.b.f103058n
                boolean r1 = org.jsoup.internal.c.d(r4, r1)
                if (r1 == 0) goto L_0x0373
                r2.q(r0)
                return r6
            L_0x07ed:
                r2.q(r0)
                return r6
            L_0x07f1:
                org.jsoup.parser.Token$d r1 = r17.b()
                r2.P(r1)
            L_0x07f8:
                r1 = 1
            L_0x07f9:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.AnonymousClass7.p(org.jsoup.parser.Token, org.jsoup.parser.b):boolean");
        }

        /* access modifiers changed from: package-private */
        public boolean q(Token token, b bVar) {
            String str = token.d().f103076c;
            ArrayList<Element> C = bVar.C();
            int size = C.size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                Element element = C.get(size);
                if (element.F1().equals(str)) {
                    bVar.u(str);
                    if (!str.equals(bVar.a().F1())) {
                        bVar.q(this);
                    }
                    bVar.l0(str);
                } else if (bVar.c0(element)) {
                    bVar.q(this);
                    return false;
                } else {
                    size--;
                }
            }
            return true;
        }
    },
    Text {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (token.g()) {
                bVar.O(token.a());
                return true;
            } else if (token.j()) {
                bVar.q(this);
                bVar.j0();
                bVar.C0(bVar.i0());
                return bVar.f(token);
            } else if (!token.k()) {
                return true;
            } else {
                bVar.j0();
                bVar.C0(bVar.i0());
                return true;
            }
        }
    },
    InTable {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            Token token2 = token;
            b bVar2 = bVar;
            if (token.g()) {
                bVar.g0();
                bVar.e0();
                bVar2.C0(HtmlTreeBuilderState.InTableText);
                return bVar2.f(token2);
            } else if (token.h()) {
                bVar2.P(token.b());
                return true;
            } else if (token.i()) {
                bVar2.q(this);
                return false;
            } else if (token.l()) {
                Token.h e10 = token.e();
                String E = e10.E();
                if (E.equals("caption")) {
                    bVar.o();
                    bVar.T();
                    bVar2.M(e10);
                    htmlTreeBuilderState = HtmlTreeBuilderState.InCaption;
                } else if (E.equals("colgroup")) {
                    bVar.o();
                    bVar2.M(e10);
                    htmlTreeBuilderState = HtmlTreeBuilderState.InColumnGroup;
                } else if (E.equals("col")) {
                    bVar2.h("colgroup");
                    return bVar2.f(token2);
                } else if (c.c(E, "tbody", "tfoot", "thead")) {
                    bVar.o();
                    bVar2.M(e10);
                    htmlTreeBuilderState = HtmlTreeBuilderState.InTableBody;
                } else if (c.c(E, "td", "th", "tr")) {
                    bVar2.h("tbody");
                    return bVar2.f(token2);
                } else {
                    if (E.equals("table")) {
                        bVar2.q(this);
                        if (bVar2.g("table")) {
                            return bVar2.f(token2);
                        }
                    } else if (c.c(E, "style", "script")) {
                        return bVar2.n0(token2, HtmlTreeBuilderState.InHead);
                    } else {
                        if (E.equals(VoiceSettingInputFragment.f69184y2)) {
                            if (!e10.f103083j.w("type").equalsIgnoreCase("hidden")) {
                                return q(token, bVar);
                            }
                            bVar2.Q(e10);
                        } else if (!E.equals("form")) {
                            return q(token, bVar);
                        } else {
                            bVar2.q(this);
                            if (bVar.y() != null) {
                                return false;
                            }
                            bVar2.R(e10, false);
                        }
                    }
                    return true;
                }
                bVar2.C0(htmlTreeBuilderState);
                return true;
            } else if (token.k()) {
                String E2 = token.d().E();
                if (E2.equals("table")) {
                    if (!bVar2.L(E2)) {
                        bVar2.q(this);
                        return false;
                    }
                    bVar2.l0("table");
                    bVar.x0();
                    return true;
                } else if (!c.c(E2, "body", "caption", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr")) {
                    return q(token, bVar);
                } else {
                    bVar2.q(this);
                    return false;
                }
            } else if (!token.j()) {
                return q(token, bVar);
            } else {
                if (bVar.a().F1().equals("html")) {
                    bVar2.q(this);
                }
                return true;
            }
        }

        /* access modifiers changed from: package-private */
        public boolean q(Token token, b bVar) {
            bVar.q(this);
            if (!c.c(bVar.a().F1(), "table", "tbody", "tfoot", "thead", "tr")) {
                return bVar.n0(token, HtmlTreeBuilderState.InBody);
            }
            bVar.z0(true);
            boolean n02 = bVar.n0(token, HtmlTreeBuilderState.InBody);
            bVar.z0(false);
            return n02;
        }
    },
    InTableText {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (a.f103044a[token.f103066a.ordinal()] != 5) {
                if (bVar.B().size() > 0) {
                    for (String next : bVar.B()) {
                        if (!HtmlTreeBuilderState.l(next)) {
                            bVar.q(this);
                            if (c.c(bVar.a().F1(), "table", "tbody", "tfoot", "thead", "tr")) {
                                bVar.z0(true);
                                bVar.n0(new Token.c().p(next), HtmlTreeBuilderState.InBody);
                                bVar.z0(false);
                            } else {
                                bVar.n0(new Token.c().p(next), HtmlTreeBuilderState.InBody);
                            }
                        } else {
                            bVar.O(new Token.c().p(next));
                        }
                    }
                    bVar.g0();
                }
                bVar.C0(bVar.i0());
                return bVar.f(token);
            }
            Token.c a10 = token.a();
            if (a10.q().equals(HtmlTreeBuilderState.f103043a)) {
                bVar.q(this);
                return false;
            }
            bVar.B().add(a10.q());
            return true;
        }
    },
    InCaption {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (!token.k() || !token.d().E().equals("caption")) {
                if ((token.l() && c.c(token.e().E(), "caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr")) || (token.k() && token.d().E().equals("table"))) {
                    bVar.q(this);
                    if (bVar.g("caption")) {
                        return bVar.f(token);
                    }
                    return true;
                } else if (!token.k() || !c.c(token.d().E(), "body", "col", "colgroup", "html", "tbody", "td", "tfoot", "th", "thead", "tr")) {
                    return bVar.n0(token, HtmlTreeBuilderState.InBody);
                } else {
                    bVar.q(this);
                    return false;
                }
            } else if (!bVar.L(token.d().E())) {
                bVar.q(this);
                return false;
            } else {
                bVar.t();
                if (!bVar.a().F1().equals("caption")) {
                    bVar.q(this);
                }
                bVar.l0("caption");
                bVar.l();
                bVar.C0(HtmlTreeBuilderState.InTable);
                return true;
            }
        }
    },
    InColumnGroup {
        private boolean q(Token token, i iVar) {
            if (iVar.g("colgroup")) {
                return iVar.f(token);
            }
            return true;
        }

        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (HtmlTreeBuilderState.m(token)) {
                bVar.O(token.a());
                return true;
            }
            int i10 = a.f103044a[token.f103066a.ordinal()];
            if (i10 == 1) {
                bVar.P(token.b());
            } else if (i10 == 2) {
                bVar.q(this);
            } else if (i10 == 3) {
                Token.h e10 = token.e();
                String E = e10.E();
                E.hashCode();
                if (!E.equals("col")) {
                    return !E.equals("html") ? q(token, bVar) : bVar.n0(token, HtmlTreeBuilderState.InBody);
                }
                bVar.Q(e10);
            } else if (i10 != 4) {
                if (i10 != 6) {
                    return q(token, bVar);
                }
                if (bVar.a().F1().equals("html")) {
                    return true;
                }
                return q(token, bVar);
            } else if (!token.d().f103076c.equals("colgroup")) {
                return q(token, bVar);
            } else {
                if (bVar.a().F1().equals("html")) {
                    bVar.q(this);
                    return false;
                }
                bVar.j0();
                bVar.C0(HtmlTreeBuilderState.InTable);
            }
            return true;
        }
    },
    InTableBody {
        private boolean q(Token token, b bVar) {
            return bVar.n0(token, HtmlTreeBuilderState.InTable);
        }

        private boolean r(Token token, b bVar) {
            if (bVar.L("tbody") || bVar.L("thead") || bVar.F("tfoot")) {
                bVar.n();
                bVar.g(bVar.a().F1());
                return bVar.f(token);
            }
            bVar.q(this);
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            int i10 = a.f103044a[token.f103066a.ordinal()];
            if (i10 == 3) {
                Token.h e10 = token.e();
                String E = e10.E();
                if (E.equals("template")) {
                    bVar.M(e10);
                    return true;
                } else if (E.equals("tr")) {
                    bVar.n();
                    bVar.M(e10);
                    htmlTreeBuilderState = HtmlTreeBuilderState.InRow;
                } else if (!c.c(E, "th", "td")) {
                    return c.c(E, "caption", "col", "colgroup", "tbody", "tfoot", "thead") ? r(token, bVar) : q(token, bVar);
                } else {
                    bVar.q(this);
                    bVar.h("tr");
                    return bVar.f(e10);
                }
            } else if (i10 != 4) {
                return q(token, bVar);
            } else {
                String E2 = token.d().E();
                if (c.c(E2, "tbody", "tfoot", "thead")) {
                    if (!bVar.L(E2)) {
                        bVar.q(this);
                        return false;
                    }
                    bVar.n();
                    bVar.j0();
                    htmlTreeBuilderState = HtmlTreeBuilderState.InTable;
                } else if (E2.equals("table")) {
                    return r(token, bVar);
                } else {
                    if (!c.c(E2, "body", "caption", "col", "colgroup", "html", "td", "th", "tr")) {
                        return q(token, bVar);
                    }
                    bVar.q(this);
                    return false;
                }
            }
            bVar.C0(htmlTreeBuilderState);
            return true;
        }
    },
    InRow {
        private boolean q(Token token, b bVar) {
            return bVar.n0(token, HtmlTreeBuilderState.InTable);
        }

        private boolean r(Token token, i iVar) {
            if (iVar.g("tr")) {
                return iVar.f(token);
            }
            return false;
        }

        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (token.l()) {
                Token.h e10 = token.e();
                String E = e10.E();
                if (E.equals("template")) {
                    bVar.M(e10);
                    return true;
                } else if (!c.c(E, "th", "td")) {
                    return c.c(E, "caption", "col", "colgroup", "tbody", "tfoot", "thead", "tr") ? r(token, bVar) : q(token, bVar);
                } else {
                    bVar.p();
                    bVar.M(e10);
                    bVar.C0(HtmlTreeBuilderState.InCell);
                    bVar.T();
                    return true;
                }
            } else if (!token.k()) {
                return q(token, bVar);
            } else {
                String E2 = token.d().E();
                if (E2.equals("tr")) {
                    if (!bVar.L(E2)) {
                        bVar.q(this);
                        return false;
                    }
                    bVar.p();
                    bVar.j0();
                    bVar.C0(HtmlTreeBuilderState.InTableBody);
                    return true;
                } else if (E2.equals("table")) {
                    return r(token, bVar);
                } else {
                    if (c.c(E2, "tbody", "tfoot", "thead")) {
                        if (!bVar.L(E2)) {
                            bVar.q(this);
                            return false;
                        }
                        bVar.g("tr");
                        return bVar.f(token);
                    } else if (!c.c(E2, "body", "caption", "col", "colgroup", "html", "td", "th")) {
                        return q(token, bVar);
                    } else {
                        bVar.q(this);
                        return false;
                    }
                }
            }
        }
    },
    InCell {
        private boolean q(Token token, b bVar) {
            return bVar.n0(token, HtmlTreeBuilderState.InBody);
        }

        private void r(b bVar) {
            String str = "td";
            if (!bVar.L(str)) {
                str = "th";
            }
            bVar.g(str);
        }

        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (token.k()) {
                String E = token.d().E();
                if (c.d(E, b.f103062r)) {
                    if (!bVar.L(E)) {
                        bVar.q(this);
                        bVar.C0(HtmlTreeBuilderState.InRow);
                        return false;
                    }
                    bVar.t();
                    if (!bVar.a().F1().equals(E)) {
                        bVar.q(this);
                    }
                    bVar.l0(E);
                    bVar.l();
                    bVar.C0(HtmlTreeBuilderState.InRow);
                    return true;
                } else if (c.d(E, b.f103063s)) {
                    bVar.q(this);
                    return false;
                } else if (!c.d(E, b.f103064t)) {
                    return q(token, bVar);
                } else {
                    if (!bVar.L(E)) {
                        bVar.q(this);
                        return false;
                    }
                }
            } else if (!token.l() || !c.d(token.e().E(), b.f103065u)) {
                return q(token, bVar);
            } else {
                if (!bVar.L("td") && !bVar.L("th")) {
                    bVar.q(this);
                    return false;
                }
            }
            r(bVar);
            return bVar.f(token);
        }
    },
    InSelect {
        private boolean q(Token token, b bVar) {
            bVar.q(this);
            return false;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Can't fix incorrect switch cases order */
        /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b9, code lost:
            if (r10.a().F1().equals("optgroup") != false) goto L_0x00dc;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:41:0x00da, code lost:
            if (r10.a().F1().equals("option") != false) goto L_0x00dc;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:42:0x00dc, code lost:
            r10.j0();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:50:0x0108, code lost:
            if (r10.a().F1().equals("option") != false) goto L_0x010a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:5:0x0028, code lost:
            if (r10.a().F1().equals("html") == false) goto L_0x002a;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:6:0x002a, code lost:
            r10.q(r8);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(org.jsoup.parser.Token r9, org.jsoup.parser.b r10) {
            /*
                r8 = this;
                int[] r0 = org.jsoup.parser.HtmlTreeBuilderState.a.f103044a
                org.jsoup.parser.Token$TokenType r1 = r9.f103066a
                int r1 = r1.ordinal()
                r0 = r0[r1]
                r1 = 1
                java.lang.String r2 = "html"
                java.lang.String r3 = "select"
                r4 = 0
                java.lang.String r5 = "optgroup"
                java.lang.String r6 = "option"
                switch(r0) {
                    case 1: goto L_0x0181;
                    case 2: goto L_0x017d;
                    case 3: goto L_0x00e1;
                    case 4: goto L_0x004a;
                    case 5: goto L_0x002f;
                    case 6: goto L_0x001c;
                    default: goto L_0x0017;
                }
            L_0x0017:
                boolean r9 = r8.q(r9, r10)
                return r9
            L_0x001c:
                org.jsoup.nodes.Element r9 = r10.a()
                java.lang.String r9 = r9.F1()
                boolean r9 = r9.equals(r2)
                if (r9 != 0) goto L_0x0188
            L_0x002a:
                r10.q(r8)
                goto L_0x0188
            L_0x002f:
                org.jsoup.parser.Token$c r9 = r9.a()
                java.lang.String r0 = r9.q()
                java.lang.String r2 = org.jsoup.parser.HtmlTreeBuilderState.f103043a
                boolean r0 = r0.equals(r2)
                if (r0 == 0) goto L_0x0045
                r10.q(r8)
                return r4
            L_0x0045:
                r10.O(r9)
                goto L_0x0188
            L_0x004a:
                org.jsoup.parser.Token$g r0 = r9.d()
                java.lang.String r0 = r0.E()
                r0.hashCode()
                int r2 = r0.hashCode()
                r7 = -1
                switch(r2) {
                    case -1010136971: goto L_0x0070;
                    case -906021636: goto L_0x0067;
                    case -80773204: goto L_0x005e;
                    default: goto L_0x005d;
                }
            L_0x005d:
                goto L_0x0078
            L_0x005e:
                boolean r2 = r0.equals(r5)
                if (r2 != 0) goto L_0x0065
                goto L_0x0078
            L_0x0065:
                r7 = 2
                goto L_0x0078
            L_0x0067:
                boolean r2 = r0.equals(r3)
                if (r2 != 0) goto L_0x006e
                goto L_0x0078
            L_0x006e:
                r7 = r1
                goto L_0x0078
            L_0x0070:
                boolean r2 = r0.equals(r6)
                if (r2 != 0) goto L_0x0077
                goto L_0x0078
            L_0x0077:
                r7 = r4
            L_0x0078:
                switch(r7) {
                    case 0: goto L_0x00ce;
                    case 1: goto L_0x00bc;
                    case 2: goto L_0x0080;
                    default: goto L_0x007b;
                }
            L_0x007b:
                boolean r9 = r8.q(r9, r10)
                return r9
            L_0x0080:
                org.jsoup.nodes.Element r9 = r10.a()
                java.lang.String r9 = r9.F1()
                boolean r9 = r9.equals(r6)
                if (r9 == 0) goto L_0x00ad
                org.jsoup.nodes.Element r9 = r10.a()
                org.jsoup.nodes.Element r9 = r10.k(r9)
                if (r9 == 0) goto L_0x00ad
                org.jsoup.nodes.Element r9 = r10.a()
                org.jsoup.nodes.Element r9 = r10.k(r9)
                java.lang.String r9 = r9.F1()
                boolean r9 = r9.equals(r5)
                if (r9 == 0) goto L_0x00ad
                r10.g(r6)
            L_0x00ad:
                org.jsoup.nodes.Element r9 = r10.a()
                java.lang.String r9 = r9.F1()
                boolean r9 = r9.equals(r5)
                if (r9 == 0) goto L_0x002a
                goto L_0x00dc
            L_0x00bc:
                boolean r9 = r10.I(r0)
                if (r9 != 0) goto L_0x00c6
                r10.q(r8)
                return r4
            L_0x00c6:
                r10.l0(r0)
                r10.x0()
                goto L_0x0188
            L_0x00ce:
                org.jsoup.nodes.Element r9 = r10.a()
                java.lang.String r9 = r9.F1()
                boolean r9 = r9.equals(r6)
                if (r9 == 0) goto L_0x002a
            L_0x00dc:
                r10.j0()
                goto L_0x0188
            L_0x00e1:
                org.jsoup.parser.Token$h r0 = r9.e()
                java.lang.String r7 = r0.E()
                boolean r2 = r7.equals(r2)
                if (r2 == 0) goto L_0x00f6
                org.jsoup.parser.HtmlTreeBuilderState r9 = org.jsoup.parser.HtmlTreeBuilderState.InBody
                boolean r9 = r10.n0(r0, r9)
                return r9
            L_0x00f6:
                boolean r2 = r7.equals(r6)
                if (r2 == 0) goto L_0x0112
                org.jsoup.nodes.Element r9 = r10.a()
                java.lang.String r9 = r9.F1()
                boolean r9 = r9.equals(r6)
                if (r9 == 0) goto L_0x010d
            L_0x010a:
                r10.g(r6)
            L_0x010d:
                r10.M(r0)
                goto L_0x0188
            L_0x0112:
                boolean r2 = r7.equals(r5)
                if (r2 == 0) goto L_0x0139
                org.jsoup.nodes.Element r9 = r10.a()
                java.lang.String r9 = r9.F1()
                boolean r9 = r9.equals(r6)
                if (r9 == 0) goto L_0x0127
                goto L_0x010a
            L_0x0127:
                org.jsoup.nodes.Element r9 = r10.a()
                java.lang.String r9 = r9.F1()
                boolean r9 = r9.equals(r5)
                if (r9 == 0) goto L_0x010d
                r10.g(r5)
                goto L_0x010d
            L_0x0139:
                boolean r1 = r7.equals(r3)
                if (r1 == 0) goto L_0x0147
                r10.q(r8)
                boolean r9 = r10.g(r3)
                return r9
            L_0x0147:
                java.lang.String r1 = "keygen"
                java.lang.String r2 = "textarea"
                java.lang.String r5 = "input"
                java.lang.String[] r1 = new java.lang.String[]{r5, r1, r2}
                boolean r1 = org.jsoup.internal.c.c(r7, r1)
                if (r1 == 0) goto L_0x0169
                r10.q(r8)
                boolean r9 = r10.I(r3)
                if (r9 != 0) goto L_0x0161
                return r4
            L_0x0161:
                r10.g(r3)
                boolean r9 = r10.f(r0)
                return r9
            L_0x0169:
                java.lang.String r0 = "script"
                boolean r0 = r7.equals(r0)
                if (r0 == 0) goto L_0x0178
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.InHead
                boolean r9 = r10.n0(r9, r0)
                return r9
            L_0x0178:
                boolean r9 = r8.q(r9, r10)
                return r9
            L_0x017d:
                r10.q(r8)
                return r4
            L_0x0181:
                org.jsoup.parser.Token$d r9 = r9.b()
                r10.P(r9)
            L_0x0188:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.AnonymousClass16.p(org.jsoup.parser.Token, org.jsoup.parser.b):boolean");
        }
    },
    InSelectInTable {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (token.l() && c.c(token.e().E(), "caption", "table", "tbody", "tfoot", "thead", "tr", "td", "th")) {
                bVar.q(this);
                bVar.g(DSLSettingDialogFragment.f62628y2);
                return bVar.f(token);
            } else if (!token.k() || !c.c(token.d().E(), "caption", "table", "tbody", "tfoot", "thead", "tr", "td", "th")) {
                return bVar.n0(token, HtmlTreeBuilderState.InSelect);
            } else {
                bVar.q(this);
                if (!bVar.L(token.d().E())) {
                    return false;
                }
                bVar.g(DSLSettingDialogFragment.f62628y2);
                return bVar.f(token);
            }
        }
    },
    AfterBody {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (HtmlTreeBuilderState.m(token)) {
                return bVar.n0(token, HtmlTreeBuilderState.InBody);
            }
            if (token.h()) {
                bVar.P(token.b());
                return true;
            } else if (token.i()) {
                bVar.q(this);
                return false;
            } else if (token.l() && token.e().E().equals("html")) {
                return bVar.n0(token, HtmlTreeBuilderState.InBody);
            } else {
                if (!token.k() || !token.d().E().equals("html")) {
                    if (token.j()) {
                        return true;
                    }
                    bVar.q(this);
                    bVar.C0(HtmlTreeBuilderState.InBody);
                    return bVar.f(token);
                } else if (bVar.Z()) {
                    bVar.q(this);
                    return false;
                } else {
                    bVar.C0(HtmlTreeBuilderState.AfterAfterBody);
                    return true;
                }
            }
        }
    },
    InFrameset {
        /* access modifiers changed from: package-private */
        /* JADX WARNING: Code restructure failed: missing block: B:31:0x007c, code lost:
            return r9.n0(r8, r0);
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean p(org.jsoup.parser.Token r8, org.jsoup.parser.b r9) {
            /*
                r7 = this;
                boolean r0 = org.jsoup.parser.HtmlTreeBuilderState.m(r8)
                r1 = 1
                if (r0 == 0) goto L_0x0010
                org.jsoup.parser.Token$c r8 = r8.a()
                r9.O(r8)
                goto L_0x00e2
            L_0x0010:
                boolean r0 = r8.h()
                if (r0 == 0) goto L_0x001f
                org.jsoup.parser.Token$d r8 = r8.b()
                r9.P(r8)
                goto L_0x00e2
            L_0x001f:
                boolean r0 = r8.i()
                r2 = 0
                if (r0 == 0) goto L_0x002a
                r9.q(r7)
                return r2
            L_0x002a:
                boolean r0 = r8.l()
                java.lang.String r3 = "html"
                java.lang.String r4 = "frameset"
                if (r0 == 0) goto L_0x0088
                org.jsoup.parser.Token$h r8 = r8.e()
                java.lang.String r0 = r8.E()
                r0.hashCode()
                int r5 = r0.hashCode()
                r6 = -1
                switch(r5) {
                    case -1644953643: goto L_0x0067;
                    case 3213227: goto L_0x005e;
                    case 97692013: goto L_0x0053;
                    case 1192721831: goto L_0x0048;
                    default: goto L_0x0047;
                }
            L_0x0047:
                goto L_0x006f
            L_0x0048:
                java.lang.String r3 = "noframes"
                boolean r0 = r0.equals(r3)
                if (r0 != 0) goto L_0x0051
                goto L_0x006f
            L_0x0051:
                r6 = 3
                goto L_0x006f
            L_0x0053:
                java.lang.String r3 = "frame"
                boolean r0 = r0.equals(r3)
                if (r0 != 0) goto L_0x005c
                goto L_0x006f
            L_0x005c:
                r6 = 2
                goto L_0x006f
            L_0x005e:
                boolean r0 = r0.equals(r3)
                if (r0 != 0) goto L_0x0065
                goto L_0x006f
            L_0x0065:
                r6 = r1
                goto L_0x006f
            L_0x0067:
                boolean r0 = r0.equals(r4)
                if (r0 != 0) goto L_0x006e
                goto L_0x006f
            L_0x006e:
                r6 = r2
            L_0x006f:
                switch(r6) {
                    case 0: goto L_0x0084;
                    case 1: goto L_0x0081;
                    case 2: goto L_0x007d;
                    case 3: goto L_0x0076;
                    default: goto L_0x0072;
                }
            L_0x0072:
                r9.q(r7)
                return r2
            L_0x0076:
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.InHead
            L_0x0078:
                boolean r8 = r9.n0(r8, r0)
                return r8
            L_0x007d:
                r9.Q(r8)
                goto L_0x00e2
            L_0x0081:
                org.jsoup.parser.HtmlTreeBuilderState r0 = org.jsoup.parser.HtmlTreeBuilderState.InBody
                goto L_0x0078
            L_0x0084:
                r9.M(r8)
                goto L_0x00e2
            L_0x0088:
                boolean r0 = r8.k()
                if (r0 == 0) goto L_0x00cb
                org.jsoup.parser.Token$g r0 = r8.d()
                java.lang.String r0 = r0.E()
                boolean r0 = r0.equals(r4)
                if (r0 == 0) goto L_0x00cb
                org.jsoup.nodes.Element r8 = r9.a()
                java.lang.String r8 = r8.F1()
                boolean r8 = r8.equals(r3)
                if (r8 == 0) goto L_0x00ae
                r9.q(r7)
                return r2
            L_0x00ae:
                r9.j0()
                boolean r8 = r9.Z()
                if (r8 != 0) goto L_0x00e2
                org.jsoup.nodes.Element r8 = r9.a()
                java.lang.String r8 = r8.F1()
                boolean r8 = r8.equals(r4)
                if (r8 != 0) goto L_0x00e2
                org.jsoup.parser.HtmlTreeBuilderState r8 = org.jsoup.parser.HtmlTreeBuilderState.AfterFrameset
                r9.C0(r8)
                goto L_0x00e2
            L_0x00cb:
                boolean r8 = r8.j()
                if (r8 == 0) goto L_0x00e3
                org.jsoup.nodes.Element r8 = r9.a()
                java.lang.String r8 = r8.F1()
                boolean r8 = r8.equals(r3)
                if (r8 != 0) goto L_0x00e2
                r9.q(r7)
            L_0x00e2:
                return r1
            L_0x00e3:
                r9.q(r7)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.AnonymousClass19.p(org.jsoup.parser.Token, org.jsoup.parser.b):boolean");
        }
    },
    AfterFrameset {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            HtmlTreeBuilderState htmlTreeBuilderState;
            if (HtmlTreeBuilderState.m(token)) {
                bVar.O(token.a());
                return true;
            } else if (token.h()) {
                bVar.P(token.b());
                return true;
            } else if (token.i()) {
                bVar.q(this);
                return false;
            } else {
                if (token.l() && token.e().E().equals("html")) {
                    htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
                } else if (token.k() && token.d().E().equals("html")) {
                    bVar.C0(HtmlTreeBuilderState.AfterAfterFrameset);
                    return true;
                } else if (token.l() && token.e().E().equals("noframes")) {
                    htmlTreeBuilderState = HtmlTreeBuilderState.InHead;
                } else if (token.j()) {
                    return true;
                } else {
                    bVar.q(this);
                    return false;
                }
                return bVar.n0(token, htmlTreeBuilderState);
            }
        }
    },
    AfterAfterBody {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (token.h()) {
                bVar.P(token.b());
                return true;
            } else if (token.i() || HtmlTreeBuilderState.m(token) || (token.l() && token.e().E().equals("html"))) {
                return bVar.n0(token, HtmlTreeBuilderState.InBody);
            } else {
                if (token.j()) {
                    return true;
                }
                bVar.q(this);
                bVar.C0(HtmlTreeBuilderState.InBody);
                return bVar.f(token);
            }
        }
    },
    AfterAfterFrameset {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            if (token.h()) {
                bVar.P(token.b());
                return true;
            } else if (token.i() || HtmlTreeBuilderState.m(token) || (token.l() && token.e().E().equals("html"))) {
                return bVar.n0(token, HtmlTreeBuilderState.InBody);
            } else {
                if (token.j()) {
                    return true;
                }
                if (token.l() && token.e().E().equals("noframes")) {
                    return bVar.n0(token, HtmlTreeBuilderState.InHead);
                }
                bVar.q(this);
                return false;
            }
        }
    },
    ForeignContent {
        /* access modifiers changed from: package-private */
        public boolean p(Token token, b bVar) {
            return true;
        }
    };
    
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public static String f103043a;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f103044a = null;

        /* JADX WARNING: Can't wrap try/catch for region: R(14:0|1|2|3|4|5|6|7|8|9|10|11|12|14) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                org.jsoup.parser.Token$TokenType[] r0 = org.jsoup.parser.Token.TokenType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f103044a = r0
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.Comment     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f103044a     // Catch:{ NoSuchFieldError -> 0x001d }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.Doctype     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f103044a     // Catch:{ NoSuchFieldError -> 0x0028 }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.StartTag     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f103044a     // Catch:{ NoSuchFieldError -> 0x0033 }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.EndTag     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f103044a     // Catch:{ NoSuchFieldError -> 0x003e }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.Character     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f103044a     // Catch:{ NoSuchFieldError -> 0x0049 }
                org.jsoup.parser.Token$TokenType r1 = org.jsoup.parser.Token.TokenType.EOF     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.HtmlTreeBuilderState.a.<clinit>():void");
        }
    }

    static final class b {

        /* renamed from: a  reason: collision with root package name */
        static final String[] f103045a = null;

        /* renamed from: b  reason: collision with root package name */
        static final String[] f103046b = null;

        /* renamed from: c  reason: collision with root package name */
        static final String[] f103047c = null;

        /* renamed from: d  reason: collision with root package name */
        static final String[] f103048d = null;

        /* renamed from: e  reason: collision with root package name */
        static final String[] f103049e = null;

        /* renamed from: f  reason: collision with root package name */
        static final String[] f103050f = null;

        /* renamed from: g  reason: collision with root package name */
        static final String[] f103051g = null;

        /* renamed from: h  reason: collision with root package name */
        static final String[] f103052h = null;

        /* renamed from: i  reason: collision with root package name */
        static final String[] f103053i = null;

        /* renamed from: j  reason: collision with root package name */
        static final String[] f103054j = null;

        /* renamed from: k  reason: collision with root package name */
        static final String[] f103055k = null;

        /* renamed from: l  reason: collision with root package name */
        static final String[] f103056l = null;

        /* renamed from: m  reason: collision with root package name */
        static final String[] f103057m = null;

        /* renamed from: n  reason: collision with root package name */
        static final String[] f103058n = null;

        /* renamed from: o  reason: collision with root package name */
        static final String[] f103059o = null;

        /* renamed from: p  reason: collision with root package name */
        static final String[] f103060p = null;

        /* renamed from: q  reason: collision with root package name */
        static final String[] f103061q = null;

        /* renamed from: r  reason: collision with root package name */
        static final String[] f103062r = null;

        /* renamed from: s  reason: collision with root package name */
        static final String[] f103063s = null;

        /* renamed from: t  reason: collision with root package name */
        static final String[] f103064t = null;

        /* renamed from: u  reason: collision with root package name */
        static final String[] f103065u = null;

        static {
            f103045a = new String[]{"base", "basefont", "bgsound", "command", "link", "meta", "noframes", "script", "style", "title"};
            f103046b = new String[]{"address", "article", "aside", "blockquote", "center", org.bouncycastle.i18n.a.f16331l, "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "menu", "nav", "ol", "p", "section", org.bouncycastle.i18n.a.f16330k, "ul"};
            f103047c = new String[]{"h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6"};
            f103048d = new String[]{"listing", "pre"};
            f103049e = new String[]{"address", "div", "p"};
            f103050f = new String[]{"dd", "dt"};
            f103051g = new String[]{"b", "big", e.f17505f, "em", "font", "i", "s", "small", "strike", DeviceTopologyBean.PlcSignal.STRONG, "tt", "u"};
            f103052h = new String[]{"applet", "marquee", "object"};
            f103053i = new String[]{"area", "br", "embed", "img", "keygen", "wbr"};
            f103054j = new String[]{"param", Constants.ScionAnalytics.PARAM_SOURCE, "track"};
            f103055k = new String[]{h.f54092e, "name", "prompt"};
            f103056l = new String[]{"optgroup", "option"};
            f103057m = new String[]{"rp", "rt"};
            f103058n = new String[]{"caption", "col", "colgroup", v.a.L, "head", "tbody", "td", "tfoot", "th", "thead", "tr"};
            f103059o = new String[]{"address", "article", "aside", "blockquote", a0.B, "center", org.bouncycastle.i18n.a.f16331l, "dir", "div", "dl", "fieldset", "figcaption", "figure", "footer", "header", "hgroup", "listing", "menu", "nav", "ol", "pre", "section", org.bouncycastle.i18n.a.f16330k, "ul"};
            f103060p = new String[]{"a", "b", "big", e.f17505f, "em", "font", "i", "nobr", "s", "small", "strike", DeviceTopologyBean.PlcSignal.STRONG, "tt", "u"};
            f103061q = new String[]{"table", "tbody", "tfoot", "thead", "tr"};
            f103062r = new String[]{"td", "th"};
            f103063s = new String[]{"body", "caption", "col", "colgroup", "html"};
            f103064t = new String[]{"table", "tbody", "tfoot", "thead", "tr"};
            f103065u = new String[]{"caption", "col", "colgroup", "tbody", "td", "tfoot", "th", "thead", "tr"};
        }

        b() {
        }
    }

    static {
        f103043a = String.valueOf(0);
    }

    /* access modifiers changed from: private */
    public static void j(Token.h hVar, b bVar) {
        bVar.f103174c.x(TokeniserState.Rawtext);
        bVar.e0();
        bVar.C0(Text);
        bVar.M(hVar);
    }

    /* access modifiers changed from: private */
    public static void k(Token.h hVar, b bVar) {
        bVar.f103174c.x(TokeniserState.Rcdata);
        bVar.e0();
        bVar.C0(Text);
        bVar.M(hVar);
    }

    /* access modifiers changed from: private */
    public static boolean l(String str) {
        return c.f(str);
    }

    /* access modifiers changed from: private */
    public static boolean m(Token token) {
        if (token.g()) {
            return l(token.a().q());
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public abstract boolean p(Token token, b bVar);
}
