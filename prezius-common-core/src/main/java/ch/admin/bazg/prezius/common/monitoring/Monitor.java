package ch.admin.bazg.prezius.common.monitoring;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Monitor {

    /**
     * This is the name for the counter which should be increased on every method call.
     * When no name is set the method calls will not be counted.
     * @return the counter name.
     */
    String[] call() default "";

    /**
     * This is the name for the counter which should be increased when an exception was thrown.
     * When no name is set the exceptions will not be counted.
     * @return the counter name.
     */
    String[] exception() default "";

    /**
     * This is the name for the timer which stores the execution duration of the called method.
     * When no name is set the duration will not be measured.
     * @return the timer name.
     */
    String duration() default "";
}
