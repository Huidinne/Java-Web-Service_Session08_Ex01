package org.example.ex_01.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    // pointcut uses args to capture id, username, role
    @Before("execution(* org.example.ex_01.service.InventoryService.deleteProduct(..)) && args(id, username, role)")
    public void checkDeletePermission(Long id, String username, String role) {
        if (role == null || !role.equalsIgnoreCase("ADMIN")) {
            throw new SecurityException("User " + username + " does not have permission to delete product");
        }
    }
}

