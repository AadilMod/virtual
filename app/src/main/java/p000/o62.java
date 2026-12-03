package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class o62 extends y31 {

    /* JADX INFO: renamed from: e */
    public static final o62 f8875e = new o62(0, new Object[0]);

    /* JADX INFO: renamed from: c */
    public final transient Object[] f8876c;

    /* JADX INFO: renamed from: d */
    public final transient int f8877d;

    public o62(int i, Object[] objArr) {
        this.f8876c = objArr;
        this.f8877d = i;
    }

    @Override // p000.y31, p000.w31
    /* JADX INFO: renamed from: d */
    public final int mo5808d(Object[] objArr) {
        Object[] objArr2 = this.f8876c;
        int i = this.f8877d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wx0.m8387k(i, this.f8877d);
        Object obj = this.f8876c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: q */
    public final Object[] mo5809q() {
        return this.f8876c;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: s */
    public final int mo5810s() {
        return this.f8877d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f8877d;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: t */
    public final int mo5811t() {
        return 0;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: u */
    public final boolean mo5812u() {
        return false;
    }
}
