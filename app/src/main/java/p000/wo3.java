package p000;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class wo3 {

    /* JADX INFO: renamed from: d */
    public static final sa3 f14000d = sa3.m7230a(new byte[0]);

    /* JADX INFO: renamed from: a */
    public final long[] f14001a;

    /* JADX INFO: renamed from: b */
    public final List[] f14002b;

    /* JADX INFO: renamed from: c */
    public final List f14003c;

    public /* synthetic */ wo3(long[] jArr, List[] listArr, List list) {
        this.f14001a = jArr;
        this.f14002b = listArr;
        this.f14003c = list;
    }

    /* JADX INFO: renamed from: b */
    public static long m8301b(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 32) | ((((long) bArr[1]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[3]) & 255) << 8) | (((long) bArr[4]) & 255);
    }

    /* JADX INFO: renamed from: a */
    public final List m8302a(byte[] bArr) {
        int iBinarySearch;
        Objects.requireNonNull(bArr, "text must be non-null");
        long[] jArr = this.f14001a;
        return (jArr.length == 0 || bArr.length < 5 || (iBinarySearch = Arrays.binarySearch(jArr, m8301b(bArr))) < 0) ? this.f14003c : this.f14002b[iBinarySearch];
    }
}
