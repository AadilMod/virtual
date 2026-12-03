package p000;

import java.util.HashMap;

/* JADX INFO: renamed from: wn */
/* JADX INFO: loaded from: classes.dex */
public final class C0992wn {

    /* JADX INFO: renamed from: c */
    public static final HashMap f13975c;

    /* JADX INFO: renamed from: d */
    public static final HashMap f13976d;

    /* JADX INFO: renamed from: a */
    public final int f13977a;

    /* JADX INFO: renamed from: b */
    public final int[] f13978b;

    static {
        int[] iArr = {48, 57};
        int[] iArr2 = {9, 10, 12, 13, 32, 32};
        int[] iArr3 = {48, 57, 65, 90, 95, 95, 97, 122};
        HashMap map = new HashMap();
        f13975c = map;
        map.put("\\d", new C0992wn(iArr, 1));
        map.put("\\D", new C0992wn(iArr, -1));
        map.put("\\s", new C0992wn(iArr2, 1));
        map.put("\\S", new C0992wn(iArr2, -1));
        map.put("\\w", new C0992wn(iArr3, 1));
        map.put("\\W", new C0992wn(iArr3, -1));
        int[] iArr4 = {48, 57, 65, 90, 97, 122};
        int[] iArr5 = {65, 90, 97, 122};
        int[] iArr6 = {0, 127};
        int[] iArr7 = {9, 9, 32, 32};
        int[] iArr8 = {0, 31, 127, 127};
        int[] iArr9 = {48, 57};
        int[] iArr10 = {33, 126};
        int[] iArr11 = {97, 122};
        int[] iArr12 = {32, 126};
        int[] iArr13 = {33, 47, 58, 64, 91, 96, 123, 126};
        int[] iArr14 = {9, 13, 32, 32};
        int[] iArr15 = {65, 90};
        int[] iArr16 = {48, 57, 65, 90, 95, 95, 97, 122};
        int[] iArr17 = {48, 57, 65, 70, 97, 102};
        HashMap map2 = new HashMap();
        f13976d = map2;
        map2.put("[:alnum:]", new C0992wn(iArr4, 1));
        map2.put("[:^alnum:]", new C0992wn(iArr4, -1));
        map2.put("[:alpha:]", new C0992wn(iArr5, 1));
        map2.put("[:^alpha:]", new C0992wn(iArr5, -1));
        map2.put("[:ascii:]", new C0992wn(iArr6, 1));
        map2.put("[:^ascii:]", new C0992wn(iArr6, -1));
        map2.put("[:blank:]", new C0992wn(iArr7, 1));
        map2.put("[:^blank:]", new C0992wn(iArr7, -1));
        map2.put("[:cntrl:]", new C0992wn(iArr8, 1));
        map2.put("[:^cntrl:]", new C0992wn(iArr8, -1));
        map2.put("[:digit:]", new C0992wn(iArr9, 1));
        map2.put("[:^digit:]", new C0992wn(iArr9, -1));
        map2.put("[:graph:]", new C0992wn(iArr10, 1));
        map2.put("[:^graph:]", new C0992wn(iArr10, -1));
        map2.put("[:lower:]", new C0992wn(iArr11, 1));
        map2.put("[:^lower:]", new C0992wn(iArr11, -1));
        map2.put("[:print:]", new C0992wn(iArr12, 1));
        map2.put("[:^print:]", new C0992wn(iArr12, -1));
        map2.put("[:punct:]", new C0992wn(iArr13, 1));
        map2.put("[:^punct:]", new C0992wn(iArr13, -1));
        map2.put("[:space:]", new C0992wn(iArr14, 1));
        map2.put("[:^space:]", new C0992wn(iArr14, -1));
        map2.put("[:upper:]", new C0992wn(iArr15, 1));
        map2.put("[:^upper:]", new C0992wn(iArr15, -1));
        map2.put("[:word:]", new C0992wn(iArr16, 1));
        map2.put("[:^word:]", new C0992wn(iArr16, -1));
        map2.put("[:xdigit:]", new C0992wn(iArr17, 1));
        map2.put("[:^xdigit:]", new C0992wn(iArr17, -1));
    }

    public C0992wn(int[] iArr, int i) {
        this.f13977a = i;
        this.f13978b = iArr;
    }
}
