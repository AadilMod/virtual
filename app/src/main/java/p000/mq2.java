package p000;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public class mq2 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f7988b = AtomicIntegerFieldUpdater.newUpdater(mq2.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a */
    public ch0[] f7989a;

    /* JADX INFO: renamed from: a */
    public final void m5416a(ch0 ch0Var) {
        ch0Var.m1393q((dh0) this);
        ch0[] ch0VarArr = this.f7989a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7988b;
        if (ch0VarArr == null) {
            ch0VarArr = new ch0[4];
            this.f7989a = ch0VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= ch0VarArr.length) {
            ch0VarArr = (ch0[]) Arrays.copyOf(ch0VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            this.f7989a = ch0VarArr;
        }
        int i = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i + 1);
        ch0VarArr[i] = ch0Var;
        ch0Var.f1702b = i;
        m5418c(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final ch0 m5417b(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f7989a;
        objArr2.getClass();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f7988b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i < atomicIntegerFieldUpdater.get(this)) {
            m5419d(i, atomicIntegerFieldUpdater.get(this));
            int i5 = (i - 1) / 2;
            if (i > 0) {
                ch0 ch0Var = objArr2[i];
                ch0Var.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (ch0Var.compareTo(obj2) < 0) {
                    m5419d(i, i5);
                    m5418c(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f7989a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        m5419d(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f7989a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    m5419d(i, i4);
                    i = i4;
                }
            }
        }
        ch0 ch0Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        ch0Var2.getClass();
        ch0Var2.m1393q(null);
        ch0Var2.f1702b = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return ch0Var2;
    }

    /* JADX INFO: renamed from: c */
    public final void m5418c(int i) {
        while (i > 0) {
            ch0[] ch0VarArr = this.f7989a;
            ch0VarArr.getClass();
            int i2 = (i - 1) / 2;
            ch0 ch0Var = ch0VarArr[i2];
            ch0Var.getClass();
            ch0 ch0Var2 = ch0VarArr[i];
            ch0Var2.getClass();
            if (ch0Var.compareTo(ch0Var2) <= 0) {
                return;
            }
            m5419d(i, i2);
            i = i2;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m5419d(int i, int i2) {
        ch0[] ch0VarArr = this.f7989a;
        ch0VarArr.getClass();
        ch0 ch0Var = ch0VarArr[i2];
        ch0Var.getClass();
        ch0 ch0Var2 = ch0VarArr[i];
        ch0Var2.getClass();
        ch0VarArr[i] = ch0Var;
        ch0VarArr[i2] = ch0Var2;
        ch0Var.f1702b = i;
        ch0Var2.f1702b = i2;
    }
}
