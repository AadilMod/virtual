package p000;

import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class tf1 extends Writer {

    /* JADX INFO: renamed from: a */
    public final StringBuilder f12369a = new StringBuilder(128);

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m7540f();
    }

    /* JADX INFO: renamed from: f */
    public final void m7540f() {
        StringBuilder sb = this.f12369a;
        if (sb.length() > 0) {
            sb.toString();
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m7540f();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3++) {
            char c = cArr[i + i3];
            if (c == '\n') {
                m7540f();
            } else {
                this.f12369a.append(c);
            }
        }
    }
}
