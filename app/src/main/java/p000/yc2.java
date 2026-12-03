package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class yc2 extends AtomicReferenceArray implements Runnable, Callable, ra0 {

    /* JADX INFO: renamed from: b */
    public static final Object f14861b = new Object();

    /* JADX INFO: renamed from: c */
    public static final Object f14862c = new Object();

    /* JADX INFO: renamed from: d */
    public static final Object f14863d = new Object();

    /* JADX INFO: renamed from: e */
    public static final Object f14864e = new Object();

    /* JADX INFO: renamed from: a */
    public final Runnable f14865a;

    public yc2(Runnable runnable, C0962vu c0962vu) {
        super(3);
        this.f14865a = runnable;
        lazySet(0, c0962vu);
    }

    /* JADX INFO: renamed from: a */
    public final void m8807a(Future future) {
        Object obj;
        do {
            obj = get(1);
            if (obj == f14864e) {
                return;
            }
            if (obj == f14862c) {
                future.cancel(false);
                return;
            } else if (obj == f14863d) {
                future.cancel(true);
                return;
            }
        } while (!compareAndSet(1, obj, future));
    }

    @Override // p000.ra0
    /* JADX INFO: renamed from: c */
    public final void mo724c() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        while (true) {
            Object obj6 = get(1);
            obj = f14864e;
            if (obj6 == obj || obj6 == (obj4 = f14862c) || obj6 == (obj5 = f14863d)) {
                break;
            }
            boolean z = get(2) != Thread.currentThread();
            if (z) {
                obj4 = obj5;
            }
            if (compareAndSet(1, obj6, obj4)) {
                if (obj6 == null) {
                    break;
                }
                ((Future) obj6).cancel(z);
                break;
            }
        }
        do {
            obj2 = get(0);
            if (obj2 == obj || obj2 == (obj3 = f14861b) || obj2 == null) {
                return;
            }
        } while (!compareAndSet(0, obj2, obj3));
        ((C0962vu) obj2).m8041b(this);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        run();
        return null;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Object obj2 = f14863d;
        Object obj3 = f14862c;
        Object obj4 = f14861b;
        Object obj5 = f14864e;
        lazySet(2, Thread.currentThread());
        try {
            this.f14865a.run();
        } catch (Throwable th) {
            try {
                AbstractC0694on.m6246n(th);
            } finally {
                lazySet(2, null);
                Object obj6 = get(0);
                if (obj6 != obj4 && compareAndSet(0, obj6, obj5) && obj6 != null) {
                    ((C0962vu) obj6).m8041b(this);
                }
                do {
                    obj = get(1);
                    if (obj == obj3 || obj == obj2) {
                        break;
                    }
                } while (!compareAndSet(1, obj, obj5));
            }
        }
        lazySet(2, null);
        Object obj7 = get(0);
        if (obj7 != obj4 && compareAndSet(0, obj7, obj5) && obj7 != null) {
            ((C0962vu) obj7).m8041b(this);
        }
        while (r2 != obj3 && r2 != obj2 && !compareAndSet(1, get(i), obj5)) {
        }
    }
}
