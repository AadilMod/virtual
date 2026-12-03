package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class gh3 extends lg3 {

    /* JADX INFO: renamed from: m */
    public static final gh3 f4523m = new gh3(0, new Object[0]);

    /* JADX INFO: renamed from: e */
    public final transient Object[] f4524e;

    /* JADX INFO: renamed from: f */
    public final transient int f4525f;

    public gh3(int i, Object[] objArr) {
        super(1);
        this.f4524e = objArr;
        this.f4525f = i;
    }

    @Override // p000.lg3, p000.u93
    /* JADX INFO: renamed from: a */
    public final int mo3390a(Object[] objArr) {
        Object[] objArr2 = this.f4524e;
        int i = this.f4525f;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: d */
    public final int mo3391d() {
        return this.f4525f;
    }

    @Override // java.util.List
    public final Object get(int i) {
        AbstractC0694on.m6251s(i, this.f4525f);
        Object obj = this.f4524e[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: s */
    public final int mo2219s() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4525f;
    }

    @Override // p000.u93
    /* JADX INFO: renamed from: v */
    public final Object[] mo3392v() {
        return this.f4524e;
    }
}
