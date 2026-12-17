package co.za.learn.springbootcloud.demoaop.aspect;

import org.springframework.core.annotation.AliasFor;
import org.springframework.web.bind.annotation.RequestParam;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

@Target({java.lang.annotation.ElementType.PARAMETER})
@Retention(java.lang.annotation.RetentionPolicy.RUNTIME)
public @interface CustomParam {

    @AliasFor(annotation = RequestParam.class, attribute = "name")
    String value() default "";
}
