package p000;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ne1 {

    /* JADX INFO: renamed from: d */
    public static final Object[][] f8408d = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

    /* JADX INFO: renamed from: a */
    public List f8409a;

    /* JADX INFO: renamed from: b */
    public C0490jc f8410b;

    /* JADX INFO: renamed from: c */
    public Object[][] f8411c;

    /* JADX INFO: renamed from: a */
    public final void m5610a(te0 te0Var, Object obj) {
        Object[][] objArr;
        int length = 0;
        while (true) {
            objArr = this.f8411c;
            if (length >= objArr.length) {
                length = -1;
                break;
            } else if (te0Var == objArr[length][0]) {
                break;
            } else {
                length++;
            }
        }
        if (length == -1) {
            Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, objArr.length + 1, 2);
            Object[][] objArr3 = this.f8411c;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f8411c = objArr2;
            length = objArr2.length - 1;
        }
        this.f8411c[length] = new Object[]{te0Var, obj};
    }

    /* JADX INFO: renamed from: b */
    public final s31 m5611b() {
        return new s31(this.f8409a, this.f8410b, this.f8411c);
    }

    /* JADX INFO: renamed from: c */
    public final void m5612c(List list) {
        wx0.m8383g("addrs is empty", !list.isEmpty());
        this.f8409a = Collections.unmodifiableList(new ArrayList(list));
    }
}
