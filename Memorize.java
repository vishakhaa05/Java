import java.util.*;

// Functional interface for different function signatures
@FunctionalInterface
interface Func {
    int apply(int... args);
}

class MemoizedFunction {
    private final Func fn;
    private final Map<String, Integer> cache;
    private int callCount;

    public MemoizedFunction(Func fn) {
        this.fn = fn;
        this.cache = new HashMap<>();
        this.callCount = 0;
    }

    private String makeKey(int... args) {
        StringBuilder sb = new StringBuilder();
        for (int arg : args) {
            sb.append(arg).append(",");
        }
        return sb.toString();
    }

    public int call(int... args) {
        String key = makeKey(args);
        if (cache.containsKey(key)) {
            return cache.get(key);
        }
        int result = fn.apply(args);
        cache.put(key, result);
        callCount++;
        return result;
    }

    public int getCallCount() {
        return callCount;
    }
}

public class MemoizeSolution {
    public static void main(String[] args) {
        // Example 1: sum
        Func sum = (argsArr) -> argsArr[0] + argsArr[1];
        MemoizedFunction memoSum = new MemoizedFunction(sum);

        System.out.println(memoSum.call(2, 2)); // 4
        System.out.println(memoSum.call(2, 2)); // 4 (cached)
        System.out.println(memoSum.getCallCount()); // 1
        System.out.println(memoSum.call(1, 2)); // 3
        System.out.println(memoSum.getCallCount()); // 2

        // Example 2: factorial
        Func factorial = new Func() {
            @Override
            public int apply(int... argsArr) {
                int n = argsArr[0];
                if (n <= 1) return 1;
                return n * this.apply(n - 1);
            }
        };
        MemoizedFunction memoFactorial = new MemoizedFunction(factorial);

        System.out.println(memoFactorial.call(2)); // 2
        System.out.println(memoFactorial.call(3)); // 6
        System.out.println(memoFactorial.call(2)); // 2 (cached)
        System.out.println(memoFactorial.getCallCount()); // 2

        // Example 3: fibonacci
        Func fib = new Func() {
            @Override
            public int apply(int... argsArr) {
                int n = argsArr[0];
                if (n <= 1) return 1;
                return this.apply(n - 1) + this.apply(n - 2);
            }
        };
        MemoizedFunction memoFib = new MemoizedFunction(fib);

        System.out.println(memoFib.call(5)); // 8
        System.out.println(memoFib.getCallCount()); // 1
    }
}
