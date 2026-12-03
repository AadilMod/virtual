package p000;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class we2 implements Executor {

    /* JADX INFO: renamed from: c */
    public static final Logger f13860c = Logger.getLogger(we2.class.getName());

    /* JADX INFO: renamed from: a */
    public boolean f13861a;

    /* JADX INFO: renamed from: b */
    public ArrayDeque f13862b;

    /* JADX INFO: renamed from: a */
    public final void m8257a() {
        while (true) {
            Runnable runnable = (Runnable) this.f13862b.poll();
            if (runnable == null) {
                return;
            }
            try {
                runnable.run();
            } catch (Throwable th) {
                f13860c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        wx0.m8388l(runnable, "'task' must not be null.");
        if (this.f13861a) {
            if (this.f13862b == null) {
                this.f13862b = new ArrayDeque(4);
            }
            this.f13862b.add(runnable);
            return;
        }
        this.f13861a = true;
        try {
            runnable.run();
            if (this.f13862b != null) {
                m8257a();
            }
            this.f13861a = false;
        } catch (Throwable th) {
            try {
                f13860c.log(Level.SEVERE, "Exception while executing runnable " + runnable, th);
            } finally {
                if (this.f13862b != null) {
                    m8257a();
                }
                this.f13861a = false;
            }
        }
    }
}
