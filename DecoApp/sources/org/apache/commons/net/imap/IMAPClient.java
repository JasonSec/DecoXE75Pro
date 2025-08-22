package org.apache.commons.net.imap;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import org.apache.commons.net.imap.IMAP;

public class IMAPClient extends IMAP {
    private static final char E = '\"';
    private static final String F = "\"";

    public enum FETCH_ITEM_NAMES {
        ALL,
        FAST,
        FULL,
        BODY,
        BODYSTRUCTURE,
        ENVELOPE,
        FLAGS,
        INTERNALDATE,
        RFC822,
        UID
    }

    public enum SEARCH_CRITERIA {
        ALL,
        ANSWERED,
        BCC,
        BEFORE,
        BODY,
        CC,
        DELETED,
        DRAFT,
        FLAGGED,
        FROM,
        HEADER,
        KEYWORD,
        LARGER,
        NEW,
        NOT,
        OLD,
        ON,
        OR,
        RECENT,
        SEEN,
        SENTBEFORE,
        SENTON,
        SENTSINCE,
        SINCE,
        SMALLER,
        SUBJECT,
        TEXT,
        TO,
        UID,
        UNANSWERED,
        UNDELETED,
        UNDRAFT,
        UNFLAGGED,
        UNKEYWORD,
        UNSEEN
    }

    public enum STATUS_DATA_ITEMS {
        MESSAGES,
        RECENT,
        UIDNEXT,
        UIDVALIDITY,
        UNSEEN
    }

    public boolean A0(String str, String str2) throws IOException {
        IMAPCommand iMAPCommand = IMAPCommand.FETCH;
        return c0(iMAPCommand, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
    }

    public boolean B0(String str, String str2) throws IOException {
        IMAPCommand iMAPCommand = IMAPCommand.LIST;
        return c0(iMAPCommand, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
    }

    public boolean C0(String str, String str2) throws IOException {
        if (g0() != IMAP.IMAPState.NOT_AUTH_STATE) {
            return false;
        }
        IMAPCommand iMAPCommand = IMAPCommand.LOGIN;
        if (!c0(iMAPCommand, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2)) {
            return false;
        }
        o0(IMAP.IMAPState.AUTH_STATE);
        return true;
    }

    public boolean D0() throws IOException {
        return b0(IMAPCommand.LOGOUT);
    }

    public boolean E0(String str, String str2) throws IOException {
        IMAPCommand iMAPCommand = IMAPCommand.LSUB;
        return c0(iMAPCommand, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
    }

    public boolean F0() throws IOException {
        return b0(IMAPCommand.NOOP);
    }

    public boolean G0(String str, String str2) throws IOException {
        IMAPCommand iMAPCommand = IMAPCommand.RENAME;
        return c0(iMAPCommand, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
    }

    public boolean H0(String str) throws IOException {
        return I0((String) null, str);
    }

    public boolean I0(String str, String str2) throws IOException {
        String str3 = "";
        if (str != null) {
            str3 = str3 + "CHARSET " + str;
        }
        return c0(IMAPCommand.SEARCH, str3 + str2);
    }

    public boolean J0(String str) throws IOException {
        return c0(IMAPCommand.SELECT, str);
    }

    public boolean K0(String str, String[] strArr) throws IOException {
        if (strArr == null || strArr.length < 1) {
            throw new IllegalArgumentException("STATUS command requires at least one data item name");
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" (");
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            sb2.append(strArr[i10]);
        }
        sb2.append(")");
        return c0(IMAPCommand.STATUS, sb2.toString());
    }

    public boolean L0(String str, String str2, String str3) throws IOException {
        IMAPCommand iMAPCommand = IMAPCommand.STORE;
        return c0(iMAPCommand, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str3);
    }

    public boolean M0(String str) throws IOException {
        return c0(IMAPCommand.SUBSCRIBE, str);
    }

    public boolean N0(String str, String str2) throws IOException {
        IMAPCommand iMAPCommand = IMAPCommand.UID;
        return c0(iMAPCommand, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
    }

    public boolean O0(String str) throws IOException {
        return c0(IMAPCommand.UNSUBSCRIBE, str);
    }

    @Deprecated
    public boolean p0(String str) throws IOException {
        return q0(str, (String) null, (String) null);
    }

    @Deprecated
    public boolean q0(String str, String str2, String str3) throws IOException {
        StringBuilder sb2;
        if (str2 != null) {
            str = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2;
        }
        if (str3 != null) {
            if (str3.charAt(0) == '{') {
                sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                sb2.append(str3);
            } else {
                sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(" {");
                sb2.append(str3);
                sb2.append("}");
            }
            str = sb2.toString();
        }
        return c0(IMAPCommand.APPEND, str);
    }

    public boolean r0(String str, String str2, String str3, String str4) throws IOException {
        StringBuilder sb2 = new StringBuilder(str);
        if (str2 != null) {
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(str2);
        }
        if (str3 != null) {
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            if (str3.charAt(0) == '\"') {
                sb2.append(str3);
            } else {
                sb2.append('\"');
                sb2.append(str3);
                sb2.append('\"');
            }
        }
        sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        if (!str4.startsWith(F) || !str4.endsWith(F)) {
            sb2.append('{');
            sb2.append(str4.length());
            sb2.append('}');
            return a.d(k0(IMAPCommand.APPEND, sb2.toString())) && a.f(m0(str4));
        }
        sb2.append(str4);
        return c0(IMAPCommand.APPEND, sb2.toString());
    }

    public boolean s0() throws IOException {
        return b0(IMAPCommand.CAPABILITY);
    }

    public boolean t0() throws IOException {
        return b0(IMAPCommand.CHECK);
    }

    public boolean u0() throws IOException {
        return b0(IMAPCommand.CLOSE);
    }

    public boolean v0(String str, String str2) throws IOException {
        IMAPCommand iMAPCommand = IMAPCommand.COPY;
        return c0(iMAPCommand, str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2);
    }

    public boolean w0(String str) throws IOException {
        return c0(IMAPCommand.CREATE, str);
    }

    public boolean x0(String str) throws IOException {
        return c0(IMAPCommand.DELETE, str);
    }

    public boolean y0(String str) throws IOException {
        return c0(IMAPCommand.EXAMINE, str);
    }

    public boolean z0() throws IOException {
        return b0(IMAPCommand.EXPUNGE);
    }
}
