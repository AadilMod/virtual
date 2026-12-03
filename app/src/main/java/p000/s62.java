package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class s62 extends y31 {

    /* JADX INFO: renamed from: c */
    public final transient Object[] f11847c;

    /* JADX INFO: renamed from: d */
    public final transient int f11848d;

    /* JADX INFO: renamed from: e */
    public final transient int f11849e;

    public s62(int i, int i2, Object[] objArr) {
        this.f11847c = objArr;
        this.f11848d = i;
        this.f11849e = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        wx0.m8387k(i, this.f11849e);
        Object obj = this.f11847c[(i * 2) + this.f11848d];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11849e;
    }

    @Override // p000.w31
    /* JADX INFO: renamed from: u */
    public final boolean mo5812u() {
        return true;
    }
}
