package p000;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class t50 implements rh2 {

    /* JADX INFO: renamed from: a */
    public final OutputStream f12252a;

    /* JADX INFO: renamed from: b */
    public final ii2 f12253b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ if2 f12254c;

    public t50(if2 if2Var) {
        this.f12254c = if2Var;
        Socket socket = (Socket) if2Var.f5506b;
        this.f12252a = socket.getOutputStream();
        this.f12253b = new ii2(socket);
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: a */
    public final yq2 mo140a() {
        return this.f12253b;
    }

    @Override // p000.rh2, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        int i;
        OutputStream outputStream = this.f12252a;
        if2 if2Var = this.f12254c;
        ii2 ii2Var = this.f12253b;
        ii2Var.m3032h();
        try {
            try {
                AtomicInteger atomicInteger = (AtomicInteger) if2Var.f5507c;
                Socket socket = (Socket) if2Var.f5506b;
                atomicInteger.getClass();
                while (true) {
                    int i2 = atomicInteger.get();
                    if ((i2 & 1) != 0) {
                        i = 0;
                        break;
                    }
                    int i3 = i2 | 1;
                    if (atomicInteger.compareAndSet(i2, i3)) {
                        i = i3;
                        break;
                    }
                }
                if (i == 0) {
                    ii2Var.m3033i();
                    return;
                }
                if (i != 3) {
                    if (!socket.isClosed() && !socket.isOutputShutdown()) {
                        outputStream.flush();
                        try {
                            socket.shutdownOutput();
                        } catch (UnsupportedOperationException unused) {
                            outputStream.close();
                        }
                    }
                    ii2Var.m3033i();
                    return;
                }
                socket.close();
                if (ii2Var.m3033i()) {
                    throw ii2Var.m4107k(null);
                }
            } catch (Throwable th) {
                ii2Var.m3033i();
                throw th;
            }
        } catch (IOException e) {
            if (!ii2Var.m3033i()) {
                throw e;
            }
            throw ii2Var.m4107k(e);
        }
    }

    @Override // p000.rh2, java.io.Flushable
    public final void flush() throws IOException {
        ii2 ii2Var = this.f12253b;
        ii2Var.m3032h();
        try {
            try {
                this.f12252a.flush();
                if (ii2Var.m3033i()) {
                    throw ii2Var.m4107k(null);
                }
            } catch (IOException e) {
                if (!ii2Var.m3033i()) {
                    throw e;
                }
                throw ii2Var.m4107k(e);
            }
        } catch (Throwable th) {
            ii2Var.m3033i();
            throw th;
        }
    }

    @Override // p000.rh2
    /* JADX INFO: renamed from: m */
    public final void mo142m(long j, C0802rj c0802rj) throws IOException {
        do0.m2308k(c0802rj.f11564b, 0L, j);
        while (j > 0) {
            ii2 ii2Var = this.f12253b;
            ii2Var.mo653f();
            de2 de2Var = c0802rj.f11563a;
            de2Var.getClass();
            int iMin = (int) Math.min(j, de2Var.f2966c - de2Var.f2965b);
            ii2Var.m3032h();
            try {
                try {
                    this.f12252a.write(de2Var.f2964a, de2Var.f2965b, iMin);
                    if (ii2Var.m3033i()) {
                        throw ii2Var.m4107k(null);
                    }
                    int i = de2Var.f2965b + iMin;
                    de2Var.f2965b = i;
                    long j2 = iMin;
                    j -= j2;
                    c0802rj.f11564b -= j2;
                    if (i == de2Var.f2966c) {
                        c0802rj.f11563a = de2Var.m2233a();
                        fe2.m3052a(de2Var);
                    }
                } catch (IOException e) {
                    if (!ii2Var.m3033i()) {
                        throw e;
                    }
                    throw ii2Var.m4107k(e);
                }
            } catch (Throwable th) {
                ii2Var.m3033i();
                throw th;
            }
        }
    }

    public final String toString() {
        return "sink(" + ((Socket) this.f12254c.f5506b) + ')';
    }
}
