package p000;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: r0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0783r0 {
    protected int memoizedHashCode;

    /* JADX INFO: renamed from: b */
    public static void m6879b(Iterable iterable, List list) {
        byte[] bArr = z61.f15270a;
        iterable.getClass();
        if (iterable instanceof mz1) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof w02) {
                w02 w02Var = (w02) list;
                int i = w02Var.f13672c + size;
                Object[] objArr = w02Var.f13671b;
                if (i > objArr.length) {
                    if (objArr.length == 0) {
                        w02Var.f13671b = new Object[Math.max(i, 10)];
                    } else {
                        int length = objArr.length;
                        while (length < i) {
                            length = ky2.m4901b(length, 3, 2, 1, 10);
                        }
                        w02Var.f13671b = Arrays.copyOf(w02Var.f13671b, length);
                    }
                }
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    gw0.m3524g(size2, list);
                    throw null;
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj2 = list2.get(i2);
            if (obj2 == null) {
                gw0.m3524g(size2, list);
                throw null;
            }
            list.add(obj2);
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo4884c(nd2 nd2Var);

    /* JADX INFO: renamed from: d */
    public final byte[] m6880d() {
        try {
            int iMo4884c = ((kw0) this).mo4884c(null);
            byte[] bArr = new byte[iMo4884c];
            C0286ds c0286ds = new C0286ds(bArr, 0, iMo4884c);
            mo4885e(c0286ds);
            c0286ds.m5864b();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e);
        }
    }

    /* JADX INFO: renamed from: e */
    public abstract void mo4885e(oe3 oe3Var);
}
