package p000;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public enum um0 {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    /* JADX INFO: Fake field, exist only in values array */
    DEADLINE_EXCEEDED(4),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_FOUND(5),
    /* JADX INFO: Fake field, exist only in values array */
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED_PRECONDITION(9),
    /* JADX INFO: Fake field, exist only in values array */
    ABORTED(10),
    OUT_OF_RANGE(11),
    /* JADX INFO: Fake field, exist only in values array */
    UNIMPLEMENTED(12),
    /* JADX INFO: Fake field, exist only in values array */
    INTERNAL(13),
    UNAVAILABLE(14),
    /* JADX INFO: Fake field, exist only in values array */
    DATA_LOSS(15),
    UNAUTHENTICATED(16);


    /* JADX INFO: renamed from: q */
    public static final SparseArray f12884q;

    /* JADX INFO: renamed from: a */
    public final int f12886a;

    static {
        SparseArray sparseArray = new SparseArray();
        for (um0 um0Var : values()) {
            um0 um0Var2 = (um0) sparseArray.get(um0Var.f12886a);
            if (um0Var2 != null) {
                StringBuilder sb = new StringBuilder("Code value duplication between ");
                sb.append(um0Var2);
                String strName = um0Var.name();
                sb.append("&");
                sb.append(strName);
                throw new IllegalStateException(sb.toString());
            }
            sparseArray.put(um0Var.f12886a, um0Var);
        }
        f12884q = sparseArray;
    }

    um0(int i) {
        this.f12886a = i;
    }
}
