package p000;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public enum zj2 {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);


    /* JADX INFO: renamed from: a */
    public final int f15587a;

    /* JADX INFO: renamed from: b */
    public final byte[] f15588b;

    zj2(int i) {
        this.f15587a = i;
        this.f15588b = Integer.toString(i).getBytes(StandardCharsets.US_ASCII);
    }

    /* JADX INFO: renamed from: a */
    public final ak2 m9216a() {
        return (ak2) ak2.f299d.get(this.f15587a);
    }
}
