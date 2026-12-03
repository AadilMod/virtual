package p000;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class zi2 implements ch2 {

    /* JADX INFO: renamed from: o */
    public static final int f15550o = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* JADX INFO: renamed from: p */
    public static final Object f15551p = new Object();

    /* JADX INFO: renamed from: a */
    public final AtomicLong f15552a;

    /* JADX INFO: renamed from: b */
    public final int f15553b;

    /* JADX INFO: renamed from: c */
    public long f15554c;

    /* JADX INFO: renamed from: d */
    public final int f15555d;

    /* JADX INFO: renamed from: e */
    public AtomicReferenceArray f15556e;

    /* JADX INFO: renamed from: f */
    public final int f15557f;

    /* JADX INFO: renamed from: m */
    public AtomicReferenceArray f15558m;

    /* JADX INFO: renamed from: n */
    public final AtomicLong f15559n;

    public zi2(int i) {
        AtomicLong atomicLong = new AtomicLong();
        this.f15552a = atomicLong;
        this.f15559n = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i) - 1));
        int i2 = iNumberOfLeadingZeros - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iNumberOfLeadingZeros + 1);
        this.f15556e = atomicReferenceArray;
        this.f15555d = i2;
        this.f15553b = Math.min(iNumberOfLeadingZeros / 4, f15550o);
        this.f15558m = atomicReferenceArray;
        this.f15557f = i2;
        this.f15554c = iNumberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
    }

    @Override // p000.dh2
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return this.f15552a.get() == this.f15559n.get();
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        if (obj == null) {
            C0933v1.m7865l("Null is not a valid element");
            return false;
        }
        AtomicReferenceArray atomicReferenceArray = this.f15556e;
        AtomicLong atomicLong = this.f15552a;
        long j = atomicLong.get();
        int i = this.f15555d;
        int i2 = ((int) j) & i;
        if (j < this.f15554c) {
            atomicReferenceArray.lazySet(i2, obj);
            atomicLong.lazySet(j + 1);
            return true;
        }
        long j2 = ((long) this.f15553b) + j;
        if (atomicReferenceArray.get(((int) j2) & i) == null) {
            this.f15554c = j2 - 1;
            atomicReferenceArray.lazySet(i2, obj);
            atomicLong.lazySet(j + 1);
            return true;
        }
        long j3 = j + 1;
        if (atomicReferenceArray.get(((int) j3) & i) == null) {
            atomicReferenceArray.lazySet(i2, obj);
            atomicLong.lazySet(j3);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f15556e = atomicReferenceArray2;
        this.f15554c = (j + ((long) i)) - 1;
        atomicReferenceArray2.lazySet(i2, obj);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i2, f15551p);
        atomicLong.lazySet(j3);
        return true;
    }

    @Override // p000.dh2
    public final Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.f15558m;
        AtomicLong atomicLong = this.f15559n;
        long j = atomicLong.get();
        int i = this.f15557f;
        int i2 = ((int) j) & i;
        Object obj = atomicReferenceArray.get(i2);
        boolean z = obj == f15551p;
        if (obj != null && !z) {
            atomicReferenceArray.lazySet(i2, null);
            atomicLong.lazySet(j + 1);
            return obj;
        }
        if (!z) {
            return null;
        }
        int i3 = i + 1;
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i3);
        atomicReferenceArray.lazySet(i3, null);
        this.f15558m = atomicReferenceArray2;
        Object obj2 = atomicReferenceArray2.get(i2);
        if (obj2 != null) {
            atomicReferenceArray2.lazySet(i2, null);
            atomicLong.lazySet(j + 1);
        }
        return obj2;
    }
}
