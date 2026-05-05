package com.ubtrobot.async;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class ProgressivePromiseOperators {
    private ProgressivePromiseOperators() {
    }

    public static <D, DO, F extends Throwable, P> ProgressivePromise<DO, F, P> mapDone(ProgressivePromise<D, F, P> from, Function<D, DO, F> doneMapper) {
        return map(from, doneMapper, new ReturnInputFunction(), new ReturnInputFunction());
    }

    public static <D, F extends Throwable, FO extends Throwable, P> ProgressivePromise<D, FO, P> mapFail(ProgressivePromise<D, F, P> from, Function<F, FO, FO> failMapper) {
        return map(from, new ReturnInputFunction(), failMapper, new ReturnInputFunction());
    }

    public static <D, F extends Throwable, P, PO> ProgressivePromise<D, F, PO> mapProgress(ProgressivePromise<D, F, P> from, Function<P, PO, F> progressMapper) {
        return map(from, new ReturnInputFunction(), new ReturnInputFunction(), progressMapper);
    }

    public static <D, DO, F extends Throwable, FO extends Throwable, P> ProgressivePromise<DO, FO, P> mapDoneFail(ProgressivePromise<D, F, P> from, Function<D, DO, FO> doneMapper, Function<F, FO, FO> failMapper) {
        return map(from, doneMapper, failMapper, new ReturnInputFunction());
    }

    public static <D, DO, F extends Throwable, P, PO> ProgressivePromise<DO, F, PO> mapDoneProgress(ProgressivePromise<D, F, P> from, Function<D, DO, F> doneMapper, Function<P, PO, F> progressMapper) {
        return map(from, doneMapper, new ReturnInputFunction(), progressMapper);
    }

    public static <D, F extends Throwable, FO extends Throwable, P, PO> ProgressivePromise<D, FO, PO> mapFailProgress(ProgressivePromise<D, F, P> from, Function<F, FO, FO> failMapper, Function<P, PO, FO> progressMapper) {
        return map(from, new ReturnInputFunction(), failMapper, progressMapper);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <D, DO, F extends Throwable, FO extends Throwable, P, PO> ProgressivePromise<DO, FO, PO> map(final ProgressivePromise<D, F, P> progressivePromise, final Function<D, DO, FO> function, final Function<F, FO, FO> function2, final Function<P, PO, FO> function3) {
        final ProgressiveDeferredObject progressiveDeferredObject = new ProgressiveDeferredObject(new Executor() { // from class: com.ubtrobot.async.ProgressivePromiseOperators.1
            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                runnable.run();
            }
        });
        progressiveDeferredObject.cancelled(new CancelledCallback() { // from class: com.ubtrobot.async.ProgressivePromiseOperators.2
            @Override // com.ubtrobot.async.CancelledCallback
            public void onCancelled() {
                progressivePromise.cancel();
            }
        });
        progressivePromise.cancelled(new CancelledCallback() { // from class: com.ubtrobot.async.ProgressivePromiseOperators.6
            @Override // com.ubtrobot.async.CancelledCallback
            public void onCancelled() {
                progressiveDeferredObject.cancel();
            }
        }).progress(new ProgressCallback<P>() { // from class: com.ubtrobot.async.ProgressivePromiseOperators.5
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ubtrobot.async.ProgressCallback
            public void onProgress(P progress) {
                try {
                    progressiveDeferredObject.report(function3.apply(progress));
                } catch (Throwable t) {
                    PromiseOperators.processGenericException(progressiveDeferredObject, t);
                }
            }
        }).done((DoneCallback) new DoneCallback<D>() { // from class: com.ubtrobot.async.ProgressivePromiseOperators.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.ubtrobot.async.DoneCallback
            public void onDone(D done) {
                try {
                    progressiveDeferredObject.resolve(function.apply(done));
                } catch (Throwable t) {
                    PromiseOperators.processGenericException(progressiveDeferredObject, t);
                }
            }
        }).fail((FailCallback) new FailCallback<F>() { // from class: com.ubtrobot.async.ProgressivePromiseOperators.3
            /* JADX WARN: Incorrect types in method signature: (TF;)V */
            @Override // com.ubtrobot.async.FailCallback
            public void onFail(Throwable th) {
                try {
                    progressiveDeferredObject.reject((Throwable) function2.apply(th));
                } catch (Throwable t) {
                    PromiseOperators.processGenericException(progressiveDeferredObject, t);
                }
            }
        });
        return progressiveDeferredObject;
    }
}
