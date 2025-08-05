package com.example.aopdemo;

public class LoggingAspect {

    public void logBefore() {
        System.out.println("🔹 [Before] Method execution starting...");
    }

    public void logAfterReturning() {
        System.out.println("✅ [AfterReturning] Method executed successfully.");
    }

    public void logAfterThrowing(Exception e) {
        System.out.println("❌ [AfterThrowing] Exception occurred: " + e.getMessage());
    }

    public void logAround(LoggingAspect pjp) throws Throwable {
        long start = System.currentTimeMillis();
        Object result = pjp.clone();
        long end = System.currentTimeMillis();
        System.out.println("⏱️ [Around] Execution time: " + (end - start) + "ms");
    }
}
