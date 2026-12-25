package org.kiwiproject.retry;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

import java.util.concurrent.Callable;

class RetryerAssert {

    private final Retryer retryer;
    private Object result;

    private RetryerAssert(Retryer retryer) {
        this.retryer = retryer;
    }

    static RetryerAssert assertThatRetryer(Retryer retryer) {
        return new RetryerAssert(retryer);
    }

    <T> RetryExceptionAssert throwsRetryExceptionCalling(Callable<T> callable) {
        var retryException = catchThrowableOfType(RetryException.class, () -> retryer.call(callable));
        return new RetryExceptionAssert(retryException);
    }

    <T> RetryerAssert completesSuccessfullyCalling(Callable<T> callable) {
        result = assertDoesNotThrow(() -> retryer.call(callable));
        return this;
    }

    @SuppressWarnings({"UnusedReturnValue", "SameParameterValue"})
    <T> RetryerAssert hasResult(T expected) {
        assertThat(result).isEqualTo(expected);
        return this;
    }
}
