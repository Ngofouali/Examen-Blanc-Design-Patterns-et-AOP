package ma.enset.dessin.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Aspect de journalisation — Spring AOP.
 *
 * Cible : toute méthode annotée {@link ma.enset.dessin.security.Loggable}.
 *
 * Affiche :
 *  - un message à l'entrée de la méthode (avec les arguments) ;
 *  - un message à la sortie (avec la durée d'exécution en ms) ;
 *  - un message d'erreur en cas d'exception.
 */
@Aspect
@Component
public class LoggingAspect {

    @Around("@annotation(ma.enset.dessin.security.Loggable)")
    public Object autourMethode(ProceedingJoinPoint pjp) throws Throwable {
        String methode = pjp.getSignature().toShortString();
        Object[] args = pjp.getArgs();
        long t0 = System.nanoTime();

        System.out.println("[LOG][ENTRÉE] " + methode + " args=" + Arrays.toString(args));

        try {
            Object resultat = pjp.proceed();
            long ms = (System.nanoTime() - t0) / 1_000_000;
            System.out.println("[LOG][SORTIE] " + methode + " (durée = " + ms + " ms)");
            return resultat;
        } catch (Throwable t) {
            long ms = (System.nanoTime() - t0) / 1_000_000;
            System.out.println("[LOG][ERREUR] " + methode + " (durée = " + ms + " ms) → "
                    + t.getClass().getSimpleName() + ": " + t.getMessage());
            throw t;
        }
    }
}
