package com.calfus.shop.config;

import java.lang.reflect.Proxy;
import java.util.List;
import org.hibernate.resource.jdbc.spi.StatementInspector;

/** Prefixes each Hibernate statement with the repository method and application line that caused it. */
public class OriginTaggingInspector implements StatementInspector {
    private static final String APP = "com.calfus.shop.";
    private static final StackWalker WALKER = StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE);

    @Override
    public String inspect(String sql) {
        List<StackWalker.StackFrame> frames = WALKER.walk(s -> s.toList());
        String repo = "-";
        String caller = "-";
        for (StackWalker.StackFrame f : frames) {
            Class<?> type = f.getDeclaringClass();
            if (repo.equals("-") && Proxy.isProxyClass(type)) {
                for (Class<?> i : type.getInterfaces()) {
                    if (i.getName().startsWith(APP)) {
                        repo = i.getName() + "." + f.getMethodName();
                    }
                }
            } else if (type.getName().startsWith(APP + "service.") && !type.getName().contains("$$")) {
                caller = type.getName() + "." + f.getMethodName() + ":" + f.getLineNumber();
                break;
            }
        }
        return "/* origin: " + repo + " caller: " + caller + " */ " + sql;
    }
}
