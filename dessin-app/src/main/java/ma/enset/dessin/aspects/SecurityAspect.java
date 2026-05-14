package ma.enset.dessin.aspects;

import ma.enset.dessin.security.Secured;
import ma.enset.dessin.security.SecurityContext;
import ma.enset.dessin.security.User;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Aspect de sécurité — Spring AOP.
 *
 * Cible : toute méthode annotée {@link Secured}.
 *
 * Vérifie :
 *  1. qu'un utilisateur est authentifié (SecurityContext non vide) ;
 *  2. que cet utilisateur possède au moins un des rôles requis par l'annotation.
 *
 * En cas d'échec, une {@link SecurityException} est levée et la méthode
 * cible n'est pas exécutée.
 *
 * {@code @Order(1)} garantit que cet aspect s'exécute avant LoggingAspect
 * (priorité plus haute = numéro plus bas).
 */
@Aspect
@Component
@Order(1)
public class SecurityAspect {

    @Around("@annotation(ma.enset.dessin.security.Secured)")
    public Object verifierAcces(ProceedingJoinPoint pjp) throws Throwable {
        MethodSignature sig = (MethodSignature) pjp.getSignature();
        Secured ann = sig.getMethod().getAnnotation(Secured.class);

        User user = SecurityContext.getInstance().getCurrentUser();
        if (user == null) {
            throw new SecurityException(
                    "Authentification requise pour appeler : " + sig.getName());
        }

        boolean autorise = Arrays.stream(ann.roles())
                                 .anyMatch(user::possedeRole);
        if (!autorise) {
            throw new SecurityException(
                    "Accès refusé : l'utilisateur '" + user.getUsername()
                  + "' ne possède aucun des rôles requis " + Arrays.toString(ann.roles())
                  + " pour la méthode '" + sig.getName() + "'.");
        }

        System.out.println("[SECURITY] '" + user.getUsername()
                + "' autorisé sur " + sig.getName()
                + " (rôles requis = " + Arrays.toString(ann.roles()) + ")");
        return pjp.proceed();
    }
}
