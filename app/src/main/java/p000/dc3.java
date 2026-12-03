package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class dc3 extends ob3 {

    /* JADX INFO: renamed from: m */
    public static final dc3 f2923m = new dc3(0, new Object[0]);

    /* JADX INFO: renamed from: e */
    public final transient Object[] f2924e;

    /* JADX INFO: renamed from: f */
    public final transient int f2925f;

    public dc3(int i, Object[] objArr) {
        super(0);
        this.f2924e = objArr;
        this.f2925f = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        e20.m2546g0(i, this.f2925f);
        Object obj = this.f2924e[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: q */
    public final Object[] mo2218q() {
        return this.f2924e;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: s */
    public final int mo2219s() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f2925f;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: t */
    public final int mo2220t() {
        return this.f2925f;
    }

    @Override // p000.ob3, p000.u93
    /* JADX INFO: renamed from: w */
    public final int mo2221w(Object[] objArr) {
        Object[] objArr2 = this.f2924e;
        int i = this.f2925f;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }
}
