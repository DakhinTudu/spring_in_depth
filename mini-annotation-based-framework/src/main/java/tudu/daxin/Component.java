package tudu.daxin;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;


/**
 * @Retention: Determines how long the annotation is retained.
 * <p>
 * RUNTIME: Makes it available through runtime reflection.
 *
 * @Target: Determines where the annotation can be applied.
 *
 * TYPE: Allows it on classes, interfaces, enums, etc
 */


@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
public @interface Component {
}
