package p000;

import java.io.IOException;
import java.util.ArrayDeque;

/* JADX INFO: renamed from: ik */
/* JADX INFO: loaded from: classes.dex */
public final class C0462ik {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f5629a;

    public C0462ik(int i) {
        switch (i) {
            case 1:
                this.f5629a = new ArrayDeque(16);
                break;
            default:
                this.f5629a = new ArrayDeque(0);
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m4129a(rx0 rx0Var) {
        rx0Var.f11710b = null;
        rx0Var.f11711c = null;
        this.f5629a.offer(rx0Var);
    }

    /* JADX INFO: renamed from: b */
    public void m4130b() {
        ArrayDeque arrayDeque = this.f5629a;
        if (arrayDeque.isEmpty()) {
            return;
        }
        throw new IOException("data item not completed, stackSize: " + arrayDeque.size() + " scope: " + m4132d());
    }

    /* JADX INFO: renamed from: c */
    public void m4131c(long j) throws IOException {
        long j2;
        long jM4132d = m4132d();
        if (jM4132d != j) {
            if (jM4132d == -1) {
                j2 = jM4132d;
            } else if (jM4132d != -2) {
                return;
            } else {
                j2 = -2;
            }
            p41.m6408h("expected non-string scope or scope ", j, " but found ", j2);
        }
    }

    /* JADX INFO: renamed from: d */
    public long m4132d() {
        ArrayDeque arrayDeque = this.f5629a;
        if (arrayDeque.isEmpty()) {
            return 0L;
        }
        return ((Long) arrayDeque.peek()).longValue();
    }
}
