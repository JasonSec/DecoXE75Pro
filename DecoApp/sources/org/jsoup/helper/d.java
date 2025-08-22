package org.jsoup.helper;

import java.io.StringWriter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Stack;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.jsoup.internal.c;
import org.jsoup.nodes.f;
import org.jsoup.nodes.k;
import org.jsoup.nodes.n;
import org.jsoup.select.e;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

public class d {

    /* renamed from: a  reason: collision with root package name */
    protected DocumentBuilderFactory f102954a = DocumentBuilderFactory.newInstance();

    protected static class a implements e {

        /* renamed from: d  reason: collision with root package name */
        private static final String f102955d = "xmlns";

        /* renamed from: e  reason: collision with root package name */
        private static final String f102956e = "xmlns:";

        /* renamed from: a  reason: collision with root package name */
        private final Document f102957a;

        /* renamed from: b  reason: collision with root package name */
        private final Stack<HashMap<String, String>> f102958b;

        /* renamed from: c  reason: collision with root package name */
        private Element f102959c;

        public a(Document document) {
            Stack<HashMap<String, String>> stack = new Stack<>();
            this.f102958b = stack;
            this.f102957a = document;
            stack.push(new HashMap());
        }

        private void c(k kVar, Element element) {
            Iterator<org.jsoup.nodes.a> it2 = kVar.j().iterator();
            while (it2.hasNext()) {
                org.jsoup.nodes.a next = it2.next();
                String replaceAll = next.getKey().replaceAll("[^-a-zA-Z0-9_:.]", "");
                if (replaceAll.matches("[a-zA-Z_:][-a-zA-Z0-9_:.]*")) {
                    element.setAttribute(replaceAll, next.getValue());
                }
            }
        }

        private String d(org.jsoup.nodes.Element element) {
            String str;
            Iterator<org.jsoup.nodes.a> it2 = element.j().iterator();
            while (true) {
                str = "";
                if (!it2.hasNext()) {
                    break;
                }
                org.jsoup.nodes.a next = it2.next();
                String d10 = next.getKey();
                if (!d10.equals(f102955d)) {
                    if (d10.startsWith(f102956e)) {
                        str = d10.substring(6);
                    }
                }
                this.f102958b.peek().put(str, next.getValue());
            }
            int indexOf = element.Z1().indexOf(":");
            return indexOf > 0 ? element.Z1().substring(0, indexOf) : str;
        }

        public void a(k kVar, int i10) {
            if ((kVar instanceof org.jsoup.nodes.Element) && (this.f102959c.getParentNode() instanceof Element)) {
                this.f102959c = (Element) this.f102959c.getParentNode();
            }
            this.f102958b.pop();
        }

        public void b(k kVar, int i10) {
            Document document;
            String o02;
            Node createComment;
            this.f102958b.push(new HashMap(this.f102958b.peek()));
            if (kVar instanceof org.jsoup.nodes.Element) {
                org.jsoup.nodes.Element element = (org.jsoup.nodes.Element) kVar;
                String str = (String) this.f102958b.peek().get(d(element));
                String Z1 = element.Z1();
                Element createElementNS = (str != null || !Z1.contains(":")) ? this.f102957a.createElementNS(str, Z1) : this.f102957a.createElementNS("", Z1);
                c(element, createElementNS);
                Node node = this.f102959c;
                if (node == null) {
                    node = this.f102957a;
                }
                node.appendChild(createElementNS);
                this.f102959c = createElementNS;
                return;
            }
            if (kVar instanceof n) {
                document = this.f102957a;
                o02 = ((n) kVar).p0();
            } else if (kVar instanceof org.jsoup.nodes.e) {
                createComment = this.f102957a.createComment(((org.jsoup.nodes.e) kVar).o0());
                this.f102959c.appendChild(createComment);
            } else if (kVar instanceof f) {
                document = this.f102957a;
                o02 = ((f) kVar).o0();
            } else {
                return;
            }
            createComment = document.createTextNode(o02);
            this.f102959c.appendChild(createComment);
        }
    }

    public String a(Document document) {
        try {
            DOMSource dOMSource = new DOMSource(document);
            StringWriter stringWriter = new StringWriter();
            TransformerFactory.newInstance().newTransformer().transform(dOMSource, new StreamResult(stringWriter));
            return stringWriter.toString();
        } catch (TransformerException e10) {
            throw new IllegalStateException(e10);
        }
    }

    public void b(org.jsoup.nodes.Document document, Document document2) {
        if (!c.f(document.t2())) {
            document2.setDocumentURI(document.t2());
        }
        org.jsoup.select.d.d(new a(document2), document.C0(0));
    }

    public Document c(org.jsoup.nodes.Document document) {
        c.j(document);
        try {
            this.f102954a.setNamespaceAware(true);
            Document newDocument = this.f102954a.newDocumentBuilder().newDocument();
            b(document, newDocument);
            return newDocument;
        } catch (ParserConfigurationException e10) {
            throw new IllegalStateException(e10);
        }
    }
}
