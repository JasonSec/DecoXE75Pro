package org.junit.runner;

import org.junit.runner.manipulation.a;

public interface FilterFactory {

    public static class FilterNotCreatedException extends Exception {
        public FilterNotCreatedException(Exception exc) {
            super(exc.getMessage(), exc);
        }
    }

    a a(d dVar) throws FilterNotCreatedException;
}
