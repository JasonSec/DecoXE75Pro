package com.google.mlkit.vision.text.pipeline;

import com.google.mlkit.vision.text.pipeline.b;

final class e extends b.a {

    /* renamed from: a  reason: collision with root package name */
    private String f26801a;

    /* renamed from: b  reason: collision with root package name */
    private String f26802b;

    /* renamed from: c  reason: collision with root package name */
    private String f26803c;

    e() {
    }

    public final b a() {
        String str;
        String str2;
        String str3 = this.f26801a;
        if (str3 != null && (str = this.f26802b) != null && (str2 = this.f26803c) != null) {
            return new g(str3, str, str2, (f) null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f26801a == null) {
            sb2.append(" configLabel");
        }
        if (this.f26802b == null) {
            sb2.append(" modelDir");
        }
        if (this.f26803c == null) {
            sb2.append(" languageHint");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    /* access modifiers changed from: package-private */
    public final b.a b(String str) {
        if (str != null) {
            this.f26801a = str;
            return this;
        }
        throw new NullPointerException("Null configLabel");
    }

    public final b.a c(String str) {
        if (str != null) {
            this.f26803c = str;
            return this;
        }
        throw new NullPointerException("Null languageHint");
    }

    public final b.a d(String str) {
        if (str != null) {
            this.f26802b = str;
            return this;
        }
        throw new NullPointerException("Null modelDir");
    }
}
