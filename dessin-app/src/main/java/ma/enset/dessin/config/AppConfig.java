package ma.enset.dessin.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * Configuration Spring de l'application.
 *
 *  - {@code @ComponentScan} scanne les classes annotées (@Component, @Aspect…)
 *    dans tout le package {@code ma.enset.dessin}.
 *  - {@code @EnableAspectJAutoProxy} active les proxys AOP basés sur AspectJ
 *    afin que les annotations @Loggable et @Secured soient interceptées.
 */
@Configuration
@ComponentScan(basePackages = "ma.enset.dessin")
@EnableAspectJAutoProxy
public class AppConfig {
}
