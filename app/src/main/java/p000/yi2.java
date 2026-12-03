package p000;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes.dex */
public final class yi2 extends AtomicReferenceArray implements ch2 {

    /* JADX INFO: renamed from: f */
    public static final Integer f14987f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* JADX INFO: renamed from: a */
    public final int f14988a;

    /* JADX INFO: renamed from: b */
    public final AtomicLong f14989b;

    /* JADX INFO: renamed from: c */
    public long f14990c;

    /* JADX INFO: renamed from: d */
    public final AtomicLong f14991d;

    /* JADX INFO: renamed from: e */
    public final int f14992e;

    public yi2(int i) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i - 1)));
        this.f14988a = length() - 1;
        this.f14989b = new AtomicLong();
        this.f14991d = new AtomicLong();
        this.f14992e = Math.min(i / 4, f14987f.intValue());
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
        return this.f14989b.get() == this.f14991d.get();
    }

    @Override // p000.dh2
    public final boolean offer(Object obj) {
        if (obj == null) {
            C0933v1.m7865l("Null is not a valid element");
            return false;
        }
        AtomicLong atomicLong = this.f14989b;
        long j = atomicLong.get();
        int i = this.f14988a;
        int i2 = ((int) j) & i;
        if (j >= this.f14990c) {
            long j2 = ((long) this.f14992e) + j;
            if (get(i & ((int) j2)) == null) {
                this.f14990c = j2;
            } else if (get(i2) != null) {
                return false;
            }
        }
        lazySet(i2, obj);
        atomicLong.lazySet(j + 1);
        return true;
    }

    @Override // p000.dh2
    public final Object poll() {
        AtomicLong atomicLong = this.f14991d;
        long j = atomicLong.get();
        int i = ((int) j) & this.f14988a;
        Object obj = get(i);
        if (obj == null) {
            return null;
        }
        atomicLong.lazySet(j + 1);
        lazySet(i, null);
        return obj;
    }
}
