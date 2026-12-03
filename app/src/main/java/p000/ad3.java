package p000;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ad3 extends pb3 {

    /* JADX INFO: renamed from: e */
    public static final ad3 f195e;

    /* JADX INFO: renamed from: f */
    public static final cb3 f196f;

    /* JADX INFO: renamed from: c */
    public final transient Object[] f197c;

    /* JADX INFO: renamed from: d */
    public final transient int f198d;

    static {
        ad3 ad3Var = new ad3(0, new Object[0]);
        f195e = ad3Var;
        f196f = new cb3(ad3Var, 0);
    }

    public ad3(int i, Object[] objArr) {
        this.f197c = objArr;
        this.f198d = i;
    }

    @Override // p000.pb3
    /* JADX INFO: renamed from: a */
    public final int mo150a(Object[] objArr) {
        Object[] objArr2 = this.f197c;
        int i = this.f198d;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // p000.pb3
    /* JADX INFO: renamed from: d */
    public final int mo151d() {
        return this.f198d;
    }

    @Override // java.util.List
    public final Object get(int i) {
        ye3.m8830J(i, this.f198d);
        Object obj = this.f197c[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // p000.pb3
    /* JADX INFO: renamed from: q */
    public final int mo152q() {
        return 0;
    }

    @Override // p000.pb3
    /* JADX INFO: renamed from: s */
    public final Object[] mo153s() {
        return this.f197c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f198d;
    }
}
