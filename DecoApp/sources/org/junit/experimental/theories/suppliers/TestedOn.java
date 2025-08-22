package org.junit.experimental.theories.suppliers;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kp.a;
import org.junit.experimental.theories.ParametersSuppliedBy;

@ParametersSuppliedBy(a.class)
@Target({ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface TestedOn {
    int[] ints();
}
