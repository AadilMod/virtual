package p000;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class dh3 extends fh3 implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final dh3 f3000b = new dh3(0);

    /* JADX INFO: renamed from: c */
    public static final dh3 f3001c = new dh3(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3002a;

    public /* synthetic */ dh3(int i) {
        this.f3002a = i;
    }

    @Override // p000.fh3
    /* JADX INFO: renamed from: a */
    public final fh3 mo2246a() {
        switch (this.f3002a) {
            case 0:
                return f3001c;
            default:
                return f3000b;
        }
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        switch (this.f3002a) {
            case 0:
                Comparable comparable = (Comparable) obj;
                Comparable comparable2 = (Comparable) obj2;
                comparable.getClass();
                comparable2.getClass();
                return comparable.compareTo(comparable2);
            default:
                Comparable comparable3 = (Comparable) obj;
                Comparable comparable4 = (Comparable) obj2;
                comparable3.getClass();
                if (comparable3 == comparable4) {
                    return 0;
                }
                return comparable4.compareTo(comparable3);
        }
    }

    public final String toString() {
        switch (this.f3002a) {
            case 0:
                return "Ordering.natural()";
            default:
                return "Ordering.natural().reverse()";
        }
    }
}
