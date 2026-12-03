package p000;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l32 implements Iterable {

    /* JADX INFO: renamed from: a */
    public final long f7051a;

    /* JADX INFO: renamed from: b */
    public final int f7052b;

    public l32(int i) {
        int i2 = i + 1;
        int iFloor = (int) Math.floor(Math.log(i2) / Math.log(2.0d));
        this.f7052b = iFloor;
        this.f7051a = (((long) Math.pow(2.0d, iFloor)) - 1) & ((long) i2);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new gw1(this);
    }
}
