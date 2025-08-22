package org.apache.commons.net.ftp.parser;

import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.apache.commons.net.ftp.g;

public abstract class o extends g {

    /* renamed from: c  reason: collision with root package name */
    private Pattern f94975c = null;

    /* renamed from: d  reason: collision with root package name */
    private MatchResult f94976d = null;

    /* renamed from: e  reason: collision with root package name */
    protected Matcher f94977e = null;

    public o(String str) {
        e(str, 0);
    }

    public o(String str, int i10) {
        e(str, i10);
    }

    private void e(String str, int i10) {
        try {
            this.f94975c = Pattern.compile(str, i10);
        } catch (PatternSyntaxException unused) {
            throw new IllegalArgumentException("Unparseable regex supplied: " + str);
        }
    }

    public int f() {
        MatchResult matchResult = this.f94976d;
        if (matchResult == null) {
            return 0;
        }
        return matchResult.groupCount();
    }

    public String g() {
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 1; i10 <= this.f94976d.groupCount(); i10++) {
            sb2.append(i10);
            sb2.append(") ");
            sb2.append(this.f94976d.group(i10));
            sb2.append(System.getProperty("line.separator"));
        }
        return sb2.toString();
    }

    public String h(int i10) {
        MatchResult matchResult = this.f94976d;
        if (matchResult == null) {
            return null;
        }
        return matchResult.group(i10);
    }

    public boolean i(String str) {
        this.f94976d = null;
        Matcher matcher = this.f94975c.matcher(str);
        this.f94977e = matcher;
        if (matcher.matches()) {
            this.f94976d = this.f94977e.toMatchResult();
        }
        return this.f94976d != null;
    }

    public boolean j(String str) {
        e(str, 0);
        return true;
    }

    public boolean k(String str, int i10) {
        e(str, i10);
        return true;
    }
}
