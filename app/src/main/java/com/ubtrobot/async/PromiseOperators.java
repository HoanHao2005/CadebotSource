package com.ubtrobot.async;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class PromiseOperators {
    private PromiseOperators() {
    }

    public static <D, DO, F extends Throwable> Promise<DO, F> mapDone(Promise<D, F> from, Function<D, DO, F> doneMapper) {
        return map(from, doneMapper, new ReturnInputFunction());
    }

    public static <D, F extends Throwable, FO extends Throwable> Promise<D, FO> mapFail(Promise<D, F> from, Function<F, FO, FO> failMapper) {
        return map(from, new ReturnInputFunction(), failMapper);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <D, DO, F extends Throwable, FO extends Throwable> Promise<DO, FO> map(final Promise<D, F> promise, final Function<D, DO, FO> function, final Function<F, FO, FO> function2) {
        final DeferredObject deferredObject = new DeferredObject(new Executor() { // from class: com.ubtrobot.async.PromiseOperators.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                runnable.run();
            }
        });
        deferredObject.cancelled(new CancelledCallback() { // from class: com.ubtrobot.async.PromiseOperators.2
            @Override // com.ubtrobot.async.CancelledCallback
            public void onCancelled() {
                promise.cancel();
            }
        });
        promise.cancelled(new CancelledCallback() { // from class: com.ubtrobot.async.PromiseOperators.5
            @Override // com.ubtrobot.async.CancelledCallback
            public void onCancelled() {
                deferredObject.cancel();
            }
        }).done(new DoneCallback<D>() { // from class: com.ubtrobot.async.PromiseOperators.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ubtrobot.async.DoneCallback
            public void onDone(D done) {
                try {
                    deferredObject.resolve(function.apply(done));
                } catch (Throwable t) {
                    PromiseOperators.processGenericException(deferredObject, t);
                }
            }
        }).fail(new FailCallback<F>() { // from class: com.ubtrobot.async.PromiseOperators.3
            /* JADX WARN: Incorrect types in method signature: (TF;)V */
            @Override // com.ubtrobot.async.FailCallback
            public void onFail(Throwable th) {
                try {
                    deferredObject.reject((Throwable) function2.apply(th));
                } catch (Throwable t) {
                    PromiseOperators.processGenericException(deferredObject, t);
                }
            }
        });
        return deferredObject;
    }

    static <F extends Throwable> void processGenericException(Deferred<?, F> promise, Throwable t) {
        try {
            promise.reject(t);
        } catch (ClassCastException e) {
            if (t instanceof RuntimeException) {
                throw ((RuntimeException) t);
            }
            if (t instanceof Error) {
                throw ((Error) t);
            }
            throw new IllegalStateException("Impossible here", t);
        }
    }
}
