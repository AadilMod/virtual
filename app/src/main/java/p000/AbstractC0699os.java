package p000;

import java.util.Collection;

/* JADX INFO: renamed from: os */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0699os extends AbstractC0654ns {
    /* JADX INFO: renamed from: H */
    public static int m6302H(Iterable iterable, int i) {
        iterable.getClass();
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }
}
