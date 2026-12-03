package p000;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: ns */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0654ns extends AbstractC0694on {
    /* JADX INFO: renamed from: D */
    public static int m5681D(List list) {
        list.getClass();
        return list.size() - 1;
    }

    /* JADX INFO: renamed from: E */
    public static List m5682E(Object... objArr) {
        if (objArr.length <= 0) {
            return hf0.f4949a;
        }
        List listAsList = Arrays.asList(objArr);
        listAsList.getClass();
        return listAsList;
    }

    /* JADX INFO: renamed from: F */
    public static final List m5683F(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : AbstractC0694on.m6243i(list.get(0));
        }
        return hf0.f4949a;
    }

    /* JADX INFO: renamed from: G */
    public static void m5684G() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
