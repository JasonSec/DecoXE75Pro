package androidx.constraintlayout.core.parser;

public class CLParsingException extends Exception {
    private final String mElementClass;
    private final int mLineNumber;
    private final String mReason;

    public CLParsingException(String str, c cVar) {
        int i10;
        this.mReason = str;
        if (cVar != null) {
            this.mElementClass = cVar.p();
            i10 = cVar.n();
        } else {
            this.mElementClass = "unknown";
            i10 = 0;
        }
        this.mLineNumber = i10;
    }

    public String reason() {
        return this.mReason + " (" + this.mElementClass + " at line " + this.mLineNumber + ")";
    }

    public String toString() {
        return "CLParsingException (" + hashCode() + ") : " + reason();
    }
}
