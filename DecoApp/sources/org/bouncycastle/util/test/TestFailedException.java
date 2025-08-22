package org.bouncycastle.util.test;

public class TestFailedException extends RuntimeException {
    private f _result;

    public TestFailedException(f fVar) {
        this._result = fVar;
    }

    public f getResult() {
        return this._result;
    }
}
