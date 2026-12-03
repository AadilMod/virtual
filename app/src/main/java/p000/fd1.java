package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class fd1 implements Iterator, ga1 {

    /* JADX INFO: renamed from: a */
    public final CharSequence f3894a;

    /* JADX INFO: renamed from: b */
    public int f3895b;

    /* JADX INFO: renamed from: c */
    public int f3896c;

    /* JADX INFO: renamed from: d */
    public int f3897d;

    /* JADX INFO: renamed from: e */
    public int f3898e;

    public fd1(CharSequence charSequence) {
        charSequence.getClass();
        this.f3894a = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        int i3 = this.f3895b;
        if (i3 != 0) {
            return i3 == 1;
        }
        if (this.f3898e < 0) {
            this.f3895b = 2;
            return false;
        }
        CharSequence charSequence = this.f3894a;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i4 = this.f3896c; i4 < length2; i4++) {
            char cCharAt = charSequence.charAt(i4);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i4 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i4;
                this.f3895b = 1;
                this.f3898e = i;
                this.f3897d = length;
                return true;
            }
        }
        i = -1;
        this.f3895b = 1;
        this.f3898e = i;
        this.f3897d = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            p41.m6411k();
            return null;
        }
        this.f3895b = 0;
        int i = this.f3897d;
        int i2 = this.f3896c;
        this.f3896c = this.f3898e + i;
        return this.f3894a.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
