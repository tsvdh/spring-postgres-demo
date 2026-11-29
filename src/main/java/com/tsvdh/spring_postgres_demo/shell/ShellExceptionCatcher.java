package com.tsvdh.spring_postgres_demo.shell;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.shell.core.command.annotation.Command;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class ShellExceptionCatcher {

    private boolean showStackTrace = false;

    @Command(name = "toggle-stack-trace", description = "Toggle printing of stack trace")
    public void toggleStackTrace() {
        showStackTrace = !showStackTrace;
    }

    @AfterThrowing(
            pointcut = "@annotation(org.springframework.shell.core.command.annotation.Command)",
            throwing = "exception")
    public void catchAnyException(Exception exception) {
        if (showStackTrace)
            log.warn(exception.getMessage(), exception);
    }
}
