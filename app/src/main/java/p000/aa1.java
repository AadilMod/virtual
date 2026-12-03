package p000;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class aa1 implements Closeable {

    /* JADX INFO: renamed from: a */
    public boolean f146a;

    /* JADX INFO: renamed from: b */
    public int f147b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f148c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final RandomAccessFile f149d;

    public aa1(RandomAccessFile randomAccessFile) {
        this.f149d = randomAccessFile;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ReentrantLock reentrantLock = this.f148c;
        reentrantLock.lock();
        try {
            if (this.f146a) {
                reentrantLock.unlock();
                return;
            }
            this.f146a = true;
            if (this.f147b != 0) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            synchronized (this) {
                this.f149d.close();
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final bl0 m132f(long j) {
        ReentrantLock reentrantLock = this.f148c;
        reentrantLock.lock();
        try {
            if (this.f146a) {
                throw new IllegalStateException("closed");
            }
            this.f147b++;
            reentrantLock.unlock();
            return new bl0(this, j);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final long size() {
        long length;
        ReentrantLock reentrantLock = this.f148c;
        reentrantLock.lock();
        try {
            if (this.f146a) {
                throw new IllegalStateException("closed");
            }
            reentrantLock.unlock();
            synchronized (this) {
                length = this.f149d.length();
            }
            return length;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
