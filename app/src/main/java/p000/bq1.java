package p000;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class bq1 implements Comparator {

    /* JADX INFO: renamed from: b */
    public static final bq1 f1382b = new bq1(0);

    /* JADX INFO: renamed from: c */
    public static final bq1 f1383c = new bq1(1);

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1384a;

    public /* synthetic */ bq1(int i) {
        this.f1384a = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1384a) {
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
                comparable4.getClass();
                return comparable4.compareTo(comparable3);
        }
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        switch (this.f1384a) {
            case 0:
                return f1383c;
            default:
                return f1382b;
        }
    }
}
