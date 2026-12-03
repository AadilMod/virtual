package p000;

import java.io.IOException;
import java.io.Reader;
import java.nio.CharBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class tk2 extends Reader {

    /* JADX INFO: renamed from: a */
    public final ArrayList f12431a;

    /* JADX INFO: renamed from: b */
    public boolean f12432b = false;

    /* JADX INFO: renamed from: c */
    public int f12433c;

    /* JADX INFO: renamed from: e */
    public int f12435e = this.f12433c;

    /* JADX INFO: renamed from: d */
    public int f12434d;

    /* JADX INFO: renamed from: f */
    public int f12436f = this.f12434d;

    /* JADX INFO: renamed from: m */
    public boolean f12437m = false;

    public tk2() {
        this.f12431a = null;
        this.f12431a = new ArrayList();
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        m7549g();
        this.f12432b = true;
    }

    /* JADX INFO: renamed from: f */
    public final long m7548f(long j) {
        long j2 = 0;
        while (this.f12434d < this.f12431a.size() && j2 < j) {
            String strM7550w = m7550w();
            long j3 = j - j2;
            long length = strM7550w == null ? 0 : strM7550w.length() - this.f12433c;
            if (j3 < length) {
                this.f12433c = (int) (((long) this.f12433c) + j3);
                j2 += j3;
            } else {
                j2 += length;
                this.f12433c = 0;
                this.f12434d++;
            }
        }
        return j2;
    }

    /* JADX INFO: renamed from: g */
    public final void m7549g() throws IOException {
        if (this.f12432b) {
            qm0.m6795e("Stream already closed");
        } else {
            if (this.f12437m) {
                return;
            }
            qm0.m6795e("Reader needs to be frozen before read operations can be called");
        }
    }

    @Override // java.io.Reader
    public final void mark(int i) throws IOException {
        m7549g();
        this.f12435e = this.f12433c;
        this.f12436f = this.f12434d;
    }

    @Override // java.io.Reader
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.Reader, java.lang.Readable
    public final int read(CharBuffer charBuffer) throws IOException {
        m7549g();
        int iRemaining = charBuffer.remaining();
        String strM7550w = m7550w();
        int i = 0;
        while (iRemaining > 0 && strM7550w != null) {
            int iMin = Math.min(strM7550w.length() - this.f12433c, iRemaining);
            String str = (String) this.f12431a.get(this.f12434d);
            int i2 = this.f12433c;
            charBuffer.put(str, i2, i2 + iMin);
            iRemaining -= iMin;
            i += iMin;
            m7548f(iMin);
            strM7550w = m7550w();
        }
        if (i > 0 || strM7550w != null) {
            return i;
        }
        return -1;
    }

    @Override // java.io.Reader
    public final boolean ready() throws IOException {
        m7549g();
        return true;
    }

    @Override // java.io.Reader
    public final void reset() {
        this.f12433c = this.f12435e;
        this.f12434d = this.f12436f;
    }

    @Override // java.io.Reader
    public final long skip(long j) throws IOException {
        m7549g();
        return m7548f(j);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.f12431a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append((String) obj);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: w */
    public final String m7550w() {
        int i = this.f12434d;
        ArrayList arrayList = this.f12431a;
        if (i < arrayList.size()) {
            return (String) arrayList.get(this.f12434d);
        }
        return null;
    }

    @Override // java.io.Reader
    public final int read() throws IOException {
        m7549g();
        String strM7550w = m7550w();
        if (strM7550w == null) {
            return -1;
        }
        char cCharAt = strM7550w.charAt(this.f12433c);
        m7548f(1L);
        return cCharAt;
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) throws IOException {
        m7549g();
        String strM7550w = m7550w();
        int i3 = 0;
        while (strM7550w != null && i3 < i2) {
            String strM7550w2 = m7550w();
            int iMin = Math.min(strM7550w2 == null ? 0 : strM7550w2.length() - this.f12433c, i2 - i3);
            int i4 = this.f12433c;
            strM7550w.getChars(i4, i4 + iMin, cArr, i + i3);
            i3 += iMin;
            m7548f(iMin);
            strM7550w = m7550w();
        }
        if (i3 > 0 || strM7550w != null) {
            return i3;
        }
        return -1;
    }
}
