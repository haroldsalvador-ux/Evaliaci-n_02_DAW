package com.tecsup.evaluacion02.aspect;

import com.tecsup.evaluacion02.entity.AuditoriaLog;
import com.tecsup.evaluacion02.repository.AuditoriaLogRepository;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class AuditoriaAspect {
    @Autowired
    private AuditoriaLogRepository auditoriaLogRepository;

    @AfterReturning(pointcut = "execution(* com.tecsup.evaluacion02.service.*.guardar*(..)) || execution(* com.tecsup.evaluacion02.service.*.actualizar*(..)) || execution(* com.tecsup.evaluacion02.service.*.eliminar*(..))")
    public void registrarAuditoria(JoinPoint joinPoint) {
        AuditoriaLog log = new AuditoriaLog();
        log.setMetodo(joinPoint.getSignature().getName());
        
        String accion = "EJECUCION";
        if (log.getMetodo().contains("guardar")) accion = "CREACION";
        else if (log.getMetodo().contains("actualizar")) accion = "ACTUALIZACION";
        else if (log.getMetodo().contains("eliminar")) accion = "ELIMINACION";
        
        log.setAccion(accion);
        log.setFecha(LocalDateTime.now());
        
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        log.setUsuario(auth != null ? auth.getName() : "SISTEMA");
        
        auditoriaLogRepository.save(log);
    }
}
