package circuitBreakerDesignPattern;

public class CircuitBreaker {
private enum State { CLOSED, OPEN, HALF_OPEN }
private State state = State.CLOSED;
private final int failureThreshold;
private final long resetTimeout;
private int failureCount = 0;
private long lastFailureTime;
public CircuitBreaker(int failureThreshold, long resetTimeout) {
this.failureThreshold = failureThreshold;
this.resetTimeout = resetTimeout;
}
public void recordSuccess() {

state = State.CLOSED;
failureCount = 0;
System.out.println("Circuit Breaker: Reset to CLOSED");
}
public void recordFailure() {
failureCount++;
if (failureCount >= failureThreshold) {
state = State.OPEN;
lastFailureTime = System.currentTimeMillis();
System.out.println("Circuit Breaker: Tripped to OPEN");
}
}
public boolean allowRequest() {
if (state == State.OPEN) {
long now = System.currentTimeMillis();
if (now - lastFailureTime > resetTimeout) {
state = State.HALF_OPEN;
System.out.println("Circuit Breaker: Trying HALF_OPEN");
return true;
}
return false;
}
return true;
}
public State getState() {
return state;
}
public static void main(String[] args) throws InterruptedException {
CircuitBreaker breaker = new CircuitBreaker(3, 5000); 
for (int i = 1; i <= 10; i++) {
Thread.sleep(1000); // Simulate delay
if (!breaker.allowRequest()) {

System.out.println("Request blocked (Circuit OPEN)");
continue;
}
try {
boolean success = callExternalService();
if (success) {
breaker.recordSuccess();
System.out.println("Request succeeded");
} else {
breaker.recordFailure();
System.out.println("Request failed");
}
} catch (Exception e) {
breaker.recordFailure();
System.out.println("Request failed with exception");
}
}
}
private static boolean callExternalService() {

return Math.random() > 0.4;
}
}
