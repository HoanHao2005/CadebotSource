package com.ubtrobot.async;

import java.lang.Throwable;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class AbstractPromise<D, F extends Throwable> implements Promise<D, F> {
    private final Executor mExecutor;
    private F mResultRejected;
    private D mResultResolved;
    private volatile int mState = 0;
    private final List<DoneCallback<? super D>> mDoneCallbacks = new LinkedList();
    private final List<FailCallback<? super F>> mFailCallbacks = new LinkedList();
    private final List<CancelledCallback> mCancelledCallback = new LinkedList();
    private final List<AlwaysCallback<? super D, ? super F>> mAlwaysCallbacks = new LinkedList();

    protected AbstractPromise(Executor executor) {
        if (executor == null) {
            throw new IllegalArgumentException("Argument executor is null.");
        }
        this.mExecutor = executor;
    }

    @Override // com.ubtrobot.async.Promise
    public int state() {
        return this.mState;
    }

    @Override // com.ubtrobot.async.Promise
    public boolean isPending() {
        return this.mState == 0;
    }

    @Override // com.ubtrobot.async.Promise
    public boolean isResolved() {
        return this.mState == 2;
    }

    @Override // com.ubtrobot.async.Promise
    public boolean isRejected() {
        return this.mState == 1;
    }

    @Override // com.ubtrobot.async.Cancelable
    public boolean isCanceled() {
        return this.mState == 3;
    }

    @Override // com.ubtrobot.async.Cancelable
    public boolean cancel() {
        synchronized (this) {
            if (!isPending()) {
                return false;
            }
            this.mState = 3;
            notifyAll();
            triggerCancelledLocked();
            return true;
        }
    }

    private void triggerCancelledLocked() {
        for (CancelledCallback callback : this.mCancelledCallback) {
            triggerCancelledLocked(callback);
        }
        for (AlwaysCallback<? super D, ? super F> callback2 : this.mAlwaysCallbacks) {
            triggerAlwaysLocked(callback2, 3, null, null);
        }
        clearCallbacksLocked();
    }

    private void triggerCancelledLocked(final CancelledCallback callback) {
        this.mExecutor.execute(new Runnable() { // from class: com.ubtrobot.async.AbstractPromise.1
            @Override // java.lang.Runnable
            public void run() {
                callback.onCancelled();
            }
        });
    }

    protected Executor executor() {
        return this.mExecutor;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean resolve(D resolve) {
        synchronized (this) {
            if (!isPending()) {
                return false;
            }
            this.mState = 2;
            this.mResultResolved = resolve;
            notifyAll();
            triggerDoneLocked(resolve);
            return true;
        }
    }

    private void triggerDoneLocked(D resolved) {
        for (DoneCallback<? super D> callback : this.mDoneCallbacks) {
            triggerDoneLocked(callback, resolved);
        }
        for (AlwaysCallback<? super D, ? super F> callback2 : this.mAlwaysCallbacks) {
            triggerAlwaysLocked(callback2, 2, resolved, null);
        }
        clearCallbacksLocked();
    }

    private void triggerDoneLocked(final DoneCallback<? super D> callback, final D resolved) {
        this.mExecutor.execute(new Runnable() { // from class: com.ubtrobot.async.AbstractPromise.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                callback.onDone(resolved);
            }
        });
    }

    private void clearCallbacksLocked() {
        this.mDoneCallbacks.clear();
        this.mFailCallbacks.clear();
        this.mCancelledCallback.clear();
        this.mAlwaysCallbacks.clear();
        onClearCallbacks();
    }

    protected void onClearCallbacks() {
    }

    @Override // com.ubtrobot.async.Promise
    public Promise<D, F> done(DoneCallback<? super D> callback) {
        synchronized (this) {
            if (isPending()) {
                this.mDoneCallbacks.add(callback);
                return this;
            }
            if (isResolved()) {
                triggerDoneLocked(callback, this.mResultResolved);
            }
            return this;
        }
    }

    @Override // com.ubtrobot.async.Promise
    public Promise<D, F> always(AlwaysCallback<? super D, ? super F> callback) {
        synchronized (this) {
            if (isPending()) {
                this.mAlwaysCallbacks.add(callback);
                return this;
            }
            if (isResolved()) {
                triggerAlwaysLocked(callback, 2, this.mResultResolved, null);
                return this;
            }
            if (isRejected()) {
                triggerAlwaysLocked(callback, 1, null, this.mResultRejected);
            }
            if (isCanceled()) {
                triggerAlwaysLocked(callback, 3, null, null);
            }
            return this;
        }
    }

    private void triggerAlwaysLocked(final AlwaysCallback<? super D, ? super F> callback, final int state, final D resolved, final F reject) {
        this.mExecutor.execute(new Runnable() { // from class: com.ubtrobot.async.AbstractPromise.3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                callback.onAlways(state, resolved, reject);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean reject(F reject) {
        if (reject == null) {
            throw new IllegalArgumentException("Argument reject is null.");
        }
        synchronized (this) {
            if (!isPending()) {
                return false;
            }
            this.mState = 1;
            this.mResultRejected = reject;
            notifyAll();
            triggerFailLocked(reject);
            return true;
        }
    }

    private void triggerFailLocked(F rejected) {
        synchronized (this) {
            for (FailCallback<? super F> callback : this.mFailCallbacks) {
                triggerFailLocked(callback, rejected);
            }
            for (AlwaysCallback<? super D, ? super F> callback2 : this.mAlwaysCallbacks) {
                triggerAlwaysLocked(callback2, 1, null, rejected);
            }
            clearCallbacksLocked();
        }
    }

    private void triggerFailLocked(final FailCallback<? super F> callback, final F rejected) {
        synchronized (this) {
            this.mExecutor.execute(new Runnable() { // from class: com.ubtrobot.async.AbstractPromise.4
                @Override // java.lang.Runnable
                public void run() {
                    callback.onFail(rejected);
                }
            });
        }
    }

    @Override // com.ubtrobot.async.Promise
    public Promise<D, F> fail(FailCallback<? super F> callback) {
        synchronized (this) {
            if (isPending()) {
                this.mFailCallbacks.add(callback);
                return this;
            }
            if (isRejected()) {
                triggerFailLocked(callback, this.mResultRejected);
            }
            return this;
        }
    }

    @Override // com.ubtrobot.async.Promise
    public Promise<D, F> cancelled(CancelledCallback callback) {
        synchronized (this) {
            if (isPending()) {
                this.mCancelledCallback.add(callback);
                return this;
            }
            if (isCanceled()) {
                triggerCancelledLocked(callback);
            }
            return this;
        }
    }

    @Override // com.ubtrobot.async.Promise
    public D get() throws Throwable {
        D d;
        synchronized (this) {
            try {
                try {
                    waitSafely(false, -1L);
                    if (isRejected()) {
                        throw this.mResultRejected;
                    }
                    if (isCanceled()) {
                        throw new CancelledException();
                    }
                    d = this.mResultResolved;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new IllegalStateException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return d;
    }

    @Override // com.ubtrobot.async.Promise
    public D get(long timeout, TimeUnit unit) throws Throwable {
        try {
            return get(false, timeout, unit);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
    }

    @Override // com.ubtrobot.async.Promise
    public D getInterruptibly(long timeout, TimeUnit unit) throws Throwable {
        return get(true, timeout, unit);
    }

    private D get(boolean interruptibly, long timeout, TimeUnit unit) throws Throwable {
        D d;
        if (unit == null) {
            throw new IllegalArgumentException("Argument unit is null.");
        }
        synchronized (this) {
            waitSafely(interruptibly, unit.toMillis(timeout));
            if (isRejected()) {
                throw this.mResultRejected;
            }
            if (isPending()) {
                throw new TimeoutException();
            }
            if (isCanceled()) {
                throw new CancelledException();
            }
            d = this.mResultResolved;
        }
        return d;
    }

    private void waitSafely(boolean interruptibly, long timeout) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        synchronized (this) {
            while (isPending()) {
                if (timeout <= 0) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        if (interruptibly) {
                            throw e;
                        }
                    }
                } else {
                    long elapsed = System.currentTimeMillis() - startTime;
                    long waitTime = timeout - elapsed;
                    if (waitTime <= 0) {
                        return;
                    } else {
                        wait(waitTime);
                    }
                }
            }
        }
    }

    @Override // com.ubtrobot.async.Promise
    public F getFail() {
        F f;
        synchronized (this) {
            f = this.mResultRejected;
        }
        return f;
    }
}
