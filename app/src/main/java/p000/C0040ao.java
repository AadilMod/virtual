package p000;

import java.util.Iterator;

/* JADX INFO: renamed from: ao */
/* JADX INFO: loaded from: classes.dex */
public final class C0040ao implements Iterable, ga1 {

    /* JADX INFO: renamed from: a */
    public final char f881a;

    /* JADX INFO: renamed from: b */
    public final char f882b;

    /* JADX INFO: renamed from: c */
    public final int f883c = 1;

    static {
        new C0040ao((char) 1, (char) 0);
    }

    public C0040ao(char c, char c2) {
        this.f881a = c;
        this.f882b = (char) v41.m7893m(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0040ao)) {
            return false;
        }
        char c = this.f881a;
        char c2 = this.f882b;
        if (c > c2) {
            C0040ao c0040ao = (C0040ao) obj;
            if (c0040ao.f881a > c0040ao.f882b) {
                return true;
            }
        }
        C0040ao c0040ao2 = (C0040ao) obj;
        return c == c0040ao2.f881a && c2 == c0040ao2.f882b;
    }

    public final int hashCode() {
        char c = this.f881a;
        char c2 = this.f882b;
        if (c > c2) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C1103zn(this.f881a, this.f882b, this.f883c);
    }

    public final String toString() {
        return this.f881a + ".." + this.f882b;
    }
}
