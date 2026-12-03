package p000;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: nb */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0637nb implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ List f8345a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ArrayList f8346b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f8347c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C0719pb f8348d;

    public RunnableC0637nb(C0719pb c0719pb, ArrayList arrayList, ArrayList arrayList2, int i) {
        this.f8348d = c0719pb;
        this.f8345a = arrayList;
        this.f8346b = arrayList2;
        this.f8347c = i;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x00df  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:44:0x0104  */
    /* JADX WARN: Code duplicated, block: B:46:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0129  */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        h90 h90Var;
        int i2;
        g90 g90Var;
        d90 d90Var;
        int i3;
        int i4;
        h90 h90Var2;
        h90 h90Var3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        w73 w73Var = new w73(this);
        int size = this.f8345a.size();
        int size2 = this.f8346b.size();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        g90 g90Var2 = new g90();
        int i19 = 0;
        g90Var2.f4403a = 0;
        g90Var2.f4404b = size;
        g90Var2.f4405c = 0;
        g90Var2.f4406d = size2;
        arrayList2.add(g90Var2);
        int i20 = size + size2;
        int i21 = 1;
        int i22 = (((i20 + 1) / 2) * 2) + 1;
        int[] iArr = new int[i22];
        int i23 = i22 / 2;
        int[] iArr2 = new int[i22];
        ArrayList arrayList3 = new ArrayList();
        while (!arrayList2.isEmpty()) {
            g90 g90Var3 = (g90) arrayList2.remove(arrayList2.size() - i21);
            if (g90Var3.m3291b() >= i21 && g90Var3.m3290a() >= i21) {
                int iM3290a = ((g90Var3.m3290a() + g90Var3.m3291b()) + i21) / 2;
                int i24 = i21 + i23;
                iArr[i24] = g90Var3.f4403a;
                iArr2[i24] = g90Var3.f4404b;
                int i25 = i19;
                while (true) {
                    if (i25 >= iM3290a) {
                        i = i23;
                        h90Var = null;
                        break;
                    }
                    int i26 = Math.abs(g90Var3.m3291b() - g90Var3.m3290a()) % 2 == i21 ? i21 : i19;
                    int iM3291b = g90Var3.m3291b() - g90Var3.m3290a();
                    int i27 = -i25;
                    int i28 = i27;
                    while (true) {
                        if (i28 > i25) {
                            i3 = i19;
                            i = i23;
                            i4 = iM3290a;
                            h90Var2 = null;
                            break;
                        }
                        if (i28 != i27) {
                            if (i28 != i25) {
                                i9 = i28;
                                if (iArr[i28 + 1 + i23] > iArr[(i28 - 1) + i23]) {
                                }
                                i = i23;
                                i12 = ((i11 - g90Var3.f4403a) + g90Var3.f4405c) - i9;
                                if (i25 == 0 && i11 == i10) {
                                    i13 = i12 - 1;
                                } else {
                                    i13 = i12;
                                }
                                int i29 = iM3290a;
                                i14 = i12;
                                i15 = i11;
                                i4 = i29;
                                i16 = i26;
                                while (i15 < g90Var3.f4404b && i14 < g90Var3.f4406d && w73Var.m8161p(i15, i14)) {
                                    i15++;
                                    i14++;
                                }
                                iArr[i9 + i] = i15;
                                if (i16 != 0) {
                                    i18 = iM3291b - i9;
                                    i17 = iM3291b;
                                    if (i18 >= i27 + 1 && i18 <= i25 - 1 && iArr2[i18 + i] <= i15) {
                                        h90Var2 = new h90();
                                        h90Var2.f4876a = i10;
                                        h90Var2.f4877b = i13;
                                        h90Var2.f4878c = i15;
                                        h90Var2.f4879d = i14;
                                        i3 = 0;
                                        h90Var2.f4880e = false;
                                        break;
                                    }
                                } else {
                                    i17 = iM3291b;
                                }
                                i19 = 0;
                                i28 = i9 + 2;
                                i23 = i;
                                iM3290a = i4;
                                i26 = i16;
                                iM3291b = i17;
                            } else {
                                i9 = i28;
                            }
                            i10 = iArr[(i9 - 1) + i23];
                            i11 = i10 + 1;
                            i = i23;
                            i12 = ((i11 - g90Var3.f4403a) + g90Var3.f4405c) - i9;
                            if (i25 == 0) {
                                i13 = i12;
                            } else {
                                i13 = i12;
                            }
                            int i210 = iM3290a;
                            i14 = i12;
                            i15 = i11;
                            i4 = i210;
                            i16 = i26;
                            while (i15 < g90Var3.f4404b) {
                                i15++;
                                i14++;
                            }
                            iArr[i9 + i] = i15;
                            if (i16 != 0) {
                                i18 = iM3291b - i9;
                                i17 = iM3291b;
                                if (i18 >= i27 + 1) {
                                    h90Var2 = new h90();
                                    h90Var2.f4876a = i10;
                                    h90Var2.f4877b = i13;
                                    h90Var2.f4878c = i15;
                                    h90Var2.f4879d = i14;
                                    i3 = 0;
                                    h90Var2.f4880e = false;
                                    break;
                                }
                            } else {
                                i17 = iM3291b;
                            }
                            i19 = 0;
                            i28 = i9 + 2;
                            i23 = i;
                            iM3290a = i4;
                            i26 = i16;
                            iM3291b = i17;
                        } else {
                            i9 = i28;
                        }
                        i10 = iArr[i9 + 1 + i23];
                        i11 = i10;
                        i = i23;
                        i12 = ((i11 - g90Var3.f4403a) + g90Var3.f4405c) - i9;
                        if (i25 == 0) {
                            i13 = i12;
                        } else {
                            i13 = i12;
                        }
                        int i211 = iM3290a;
                        i14 = i12;
                        i15 = i11;
                        i4 = i211;
                        i16 = i26;
                        while (i15 < g90Var3.f4404b) {
                            i15++;
                            i14++;
                        }
                        iArr[i9 + i] = i15;
                        if (i16 != 0) {
                            i18 = iM3291b - i9;
                            i17 = iM3291b;
                            if (i18 >= i27 + 1) {
                                h90Var2 = new h90();
                                h90Var2.f4876a = i10;
                                h90Var2.f4877b = i13;
                                h90Var2.f4878c = i15;
                                h90Var2.f4879d = i14;
                                i3 = 0;
                                h90Var2.f4880e = false;
                                break;
                            }
                        } else {
                            i17 = iM3291b;
                        }
                        i19 = 0;
                        i28 = i9 + 2;
                        i23 = i;
                        iM3290a = i4;
                        i26 = i16;
                        iM3291b = i17;
                    }
                    if (h90Var2 != null) {
                        h90Var = h90Var2;
                        break;
                    }
                    int i30 = (g90Var3.m3291b() - g90Var3.m3290a()) % 2 == 0 ? 1 : i3;
                    int iM3291b2 = g90Var3.m3291b() - g90Var3.m3290a();
                    int i31 = i27;
                    while (true) {
                        if (i31 > i25) {
                            h90Var3 = null;
                            break;
                        }
                        if (i31 == i27 || (i31 != i25 && iArr2[i31 + 1 + i] < iArr2[(i31 - 1) + i])) {
                            i5 = iArr2[i31 + 1 + i];
                            i6 = i5;
                        } else {
                            i5 = iArr2[(i31 - 1) + i];
                            i6 = i5 - 1;
                        }
                        int i32 = g90Var3.f4406d - ((g90Var3.f4404b - i6) - i31);
                        if (i25 != 0 && i6 == i5) {
                            i32++;
                        }
                        int i33 = i30;
                        int i34 = i6;
                        int i35 = i32;
                        int i36 = iM3291b2;
                        while (true) {
                            if (i34 > g90Var3.f4403a && i35 > g90Var3.f4405c) {
                                i7 = i31;
                                if (!w73Var.m8161p(i34 - 1, i35 - 1)) {
                                    break;
                                }
                                i34--;
                                i35--;
                                i31 = i7;
                            } else {
                                i7 = i31;
                                break;
                            }
                        }
                        iArr2[i7 + i] = i34;
                        if (i33 != 0 && (i8 = i36 - i7) >= i27 && i8 <= i25 && iArr[i8 + i] >= i34) {
                            h90Var3 = new h90();
                            h90Var3.f4876a = i34;
                            h90Var3.f4877b = i35;
                            h90Var3.f4878c = i5;
                            h90Var3.f4879d = i32;
                            h90Var3.f4880e = true;
                            break;
                        }
                        i31 = i7 + 2;
                        i30 = i33;
                        iM3291b2 = i36;
                    }
                    if (h90Var3 != null) {
                        h90Var = h90Var3;
                        break;
                    }
                    i25++;
                    i23 = i;
                    iM3290a = i4;
                    i21 = 1;
                    i19 = 0;
                }
            } else {
                i = i23;
                h90Var = null;
                break;
            }
            if (h90Var != null) {
                if (h90Var.m3645a() > 0) {
                    int i37 = h90Var.f4879d;
                    int i38 = h90Var.f4877b;
                    int i39 = i37 - i38;
                    int i40 = h90Var.f4878c;
                    int i41 = h90Var.f4876a;
                    int i42 = i40 - i41;
                    if (i39 == i42) {
                        d90Var = new d90(i41, i38, i42);
                    } else if (h90Var.f4880e) {
                        d90Var = new d90(i41, i38, h90Var.m3645a());
                    } else {
                        d90Var = i39 > i42 ? new d90(i41, i38 + 1, h90Var.m3645a()) : new d90(i41 + 1, i38, h90Var.m3645a());
                    }
                    arrayList.add(d90Var);
                }
                if (arrayList3.isEmpty()) {
                    g90Var = new g90();
                    i2 = 1;
                } else {
                    i2 = 1;
                    g90Var = (g90) arrayList3.remove(arrayList3.size() - 1);
                }
                g90Var.f4403a = g90Var3.f4403a;
                g90Var.f4405c = g90Var3.f4405c;
                g90Var.f4404b = h90Var.f4876a;
                g90Var.f4406d = h90Var.f4877b;
                arrayList2.add(g90Var);
                g90Var3.f4404b = g90Var3.f4404b;
                g90Var3.f4406d = g90Var3.f4406d;
                g90Var3.f4403a = h90Var.f4878c;
                g90Var3.f4405c = h90Var.f4879d;
                arrayList2.add(g90Var3);
            } else {
                i2 = 1;
                arrayList3.add(g90Var3);
            }
            i21 = i2;
            i23 = i;
            i19 = 0;
        }
        Collections.sort(arrayList, mb1.f7698c);
        this.f8348d.f10247c.execute(new RunnableC0592m3(7, this, new e90(w73Var, arrayList, iArr, iArr2)));
    }
}
