package p000;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class e90 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f3386a;

    /* JADX INFO: renamed from: b */
    public final int[] f3387b;

    /* JADX INFO: renamed from: c */
    public final int[] f3388c;

    /* JADX INFO: renamed from: d */
    public final w73 f3389d;

    /* JADX INFO: renamed from: e */
    public final int f3390e;

    /* JADX INFO: renamed from: f */
    public final int f3391f;

    /* JADX INFO: renamed from: g */
    public final boolean f3392g;

    public e90(w73 w73Var, ArrayList arrayList, int[] iArr, int[] iArr2) {
        int i;
        int i2;
        this.f3386a = arrayList;
        this.f3387b = iArr;
        this.f3388c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.f3389d = w73Var;
        RunnableC0637nb runnableC0637nb = (RunnableC0637nb) w73Var.f13766a;
        int size = runnableC0637nb.f8345a.size();
        this.f3390e = size;
        int size2 = runnableC0637nb.f8346b.size();
        this.f3391f = size2;
        this.f3392g = true;
        d90 d90Var = arrayList.isEmpty() ? null : (d90) arrayList.get(0);
        if (d90Var == null || d90Var.f2892a != 0 || d90Var.f2893b != 0) {
            arrayList.add(0, new d90(0, 0, 0));
        }
        arrayList.add(new d90(size, size2, 0));
        int size3 = arrayList.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj = arrayList.get(i3);
            i3++;
            d90 d90Var2 = (d90) obj;
            for (int i4 = 0; i4 < d90Var2.f2894c; i4++) {
                int i5 = d90Var2.f2892a + i4;
                int i6 = d90Var2.f2893b + i4;
                int i7 = w73Var.m8160o(i5, i6) ? 1 : 2;
                iArr[i5] = (i6 << 4) | i7;
                iArr2[i6] = (i5 << 4) | i7;
            }
        }
        if (this.f3392g) {
            int size4 = arrayList.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                Object obj2 = arrayList.get(i9);
                i9++;
                d90 d90Var3 = (d90) obj2;
                while (true) {
                    i = d90Var3.f2892a;
                    if (i8 < i) {
                        if (iArr[i8] == 0) {
                            int size5 = arrayList.size();
                            int i10 = 0;
                            for (int i11 = 0; i11 < size5; i11++) {
                                d90 d90Var4 = (d90) arrayList.get(i11);
                                while (true) {
                                    i2 = d90Var4.f2893b;
                                    if (i10 < i2) {
                                        if (iArr2[i10] == 0 && w73Var.m8161p(i8, i10)) {
                                            int i12 = w73Var.m8160o(i8, i10) ? 8 : 4;
                                            iArr[i8] = (i10 << 4) | i12;
                                            iArr2[i10] = i12 | (i8 << 4);
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                                i10 = d90Var4.f2894c + i2;
                            }
                        }
                        i8++;
                    }
                }
                i8 = d90Var3.f2894c + i;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static f90 m2616a(ArrayDeque arrayDeque, int i, boolean z) {
        f90 f90Var;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                f90Var = null;
                break;
            }
            f90Var = (f90) it.next();
            if (f90Var.f3844a == i && f90Var.f3846c == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            f90 f90Var2 = (f90) it.next();
            if (z) {
                f90Var2.f3845b--;
            } else {
                f90Var2.f3845b++;
            }
        }
        return f90Var;
    }
}
