package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class vh2 extends d92 implements ju0 {

    /* JADX INFO: renamed from: b */
    public Object f13384b;

    /* JADX INFO: renamed from: c */
    public Iterator f13385c;

    /* JADX INFO: renamed from: d */
    public int f13386d;

    /* JADX INFO: renamed from: e */
    public int f13387e;

    /* JADX INFO: renamed from: f */
    public int f13388f;

    /* JADX INFO: renamed from: m */
    public /* synthetic */ Object f13389m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f13390n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f13391o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Iterator f13392p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vh2(int i, int i2, Iterator it, InterfaceC0659nx interfaceC0659nx) {
        super(interfaceC0659nx);
        this.f13390n = i;
        this.f13391o = i2;
        this.f13392p = it;
    }

    @Override // p000.AbstractC0422hg
    public final InterfaceC0659nx create(Object obj, InterfaceC0659nx interfaceC0659nx) {
        vh2 vh2Var = new vh2(this.f13390n, this.f13391o, this.f13392p, interfaceC0659nx);
        vh2Var.f13389m = obj;
        return vh2Var;
    }

    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        return ((vh2) create((re2) obj, (InterfaceC0659nx) obj2)).invokeSuspend(fu2.f4218a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0088  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x0101  */
    /* JADX WARN: Code duplicated, block: B:51:0x0106  */
    /* JADX WARN: Code duplicated, block: B:52:0x010b  */
    /* JADX WARN: Code duplicated, block: B:62:0x013e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0153  */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:70:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0119 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0082 A[SYNTHETIC] */
    @Override // p000.AbstractC0422hg
    public final Object invokeSuspend(Object obj) {
        int i;
        int i2;
        int i3;
        Iterator it;
        ha2 ha2Var;
        ArrayList arrayList;
        int i4;
        Iterator it2;
        int i5;
        Object next;
        int i6;
        Object[] objArr;
        int i7;
        ha2 ha2Var2;
        Object next2;
        boolean z;
        int i8;
        Object[] array;
        re2 re2Var = (re2) this.f13389m;
        int i9 = this.f13388f;
        int i10 = this.f13391o;
        boolean z2 = true;
        int i11 = this.f13390n;
        EnumC0475iy enumC0475iy = EnumC0475iy.f5865a;
        if (i9 == 0) {
            iw2.m4236H(obj);
            int i12 = i11 <= 1024 ? i11 : 1024;
            i = i10 - i11;
            Iterator it3 = this.f13392p;
            if (i >= 0) {
                arrayList = new ArrayList(i12);
                i4 = i12;
                it2 = it3;
                i5 = 0;
                while (it2.hasNext()) {
                    next = it2.next();
                    if (i5 > 0) {
                        i5--;
                    } else {
                        arrayList.add(next);
                        if (arrayList.size() == i11) {
                            this.f13389m = re2Var;
                            this.f13384b = arrayList;
                            this.f13385c = it2;
                            this.f13386d = i4;
                            this.f13387e = i;
                            this.f13388f = 1;
                            re2Var.m6981d(arrayList, this);
                            return enumC0475iy;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.f13389m = null;
                    this.f13384b = null;
                    this.f13385c = null;
                    this.f13386d = i4;
                    this.f13387e = i;
                    this.f13388f = 2;
                    re2Var.m6981d(arrayList, this);
                    return enumC0475iy;
                }
            } else {
                ha2 ha2Var3 = new ha2(0, new Object[i12]);
                i2 = i12;
                i3 = i;
                it = it3;
                ha2Var = ha2Var3;
                while (true) {
                    i6 = ha2Var.f4889b;
                    objArr = ha2Var.f4888a;
                    if (it.hasNext()) {
                        i7 = i2;
                        ha2Var2 = ha2Var;
                        break;
                    }
                    next2 = it.next();
                    z = z2;
                    if (ha2Var.mo3669d() != i6) {
                        C0933v1.m7860g("ring buffer is full");
                        return null;
                    }
                    int i13 = ha2Var.f4890c;
                    int i14 = ha2Var.f4891d;
                    objArr[(i13 + i14) % i6] = next2;
                    ha2Var.f4891d = i14 + 1;
                    if (ha2Var.mo3669d() != i6) {
                        if (ha2Var.f4891d < i11) {
                            ArrayList arrayList2 = new ArrayList(ha2Var);
                            this.f13389m = re2Var;
                            this.f13384b = ha2Var;
                            this.f13385c = it;
                            this.f13386d = i2;
                            this.f13387e = i3;
                            this.f13388f = 3;
                            re2Var.m6981d(arrayList2, this);
                            return enumC0475iy;
                        }
                        i8 = i6 + (i6 >> 1) + 1;
                        if (i8 > i11) {
                            i8 = i11;
                        }
                        if (ha2Var.f4890c == 0) {
                            array = Arrays.copyOf(objArr, i8);
                        } else {
                            array = ha2Var.toArray(new Object[i8]);
                        }
                        ha2Var = new ha2(ha2Var.f4891d, array);
                    }
                    z2 = z;
                }
                if (ha2Var2.f4891d > i10) {
                    ArrayList arrayList3 = new ArrayList(ha2Var2);
                    this.f13389m = re2Var;
                    this.f13384b = ha2Var2;
                    this.f13385c = null;
                    this.f13386d = i7;
                    this.f13387e = i3;
                    this.f13388f = 4;
                    re2Var.m6981d(arrayList3, this);
                    return enumC0475iy;
                }
                if (!ha2Var2.isEmpty()) {
                    this.f13389m = null;
                    this.f13384b = null;
                    this.f13385c = null;
                    this.f13386d = i7;
                    this.f13387e = i3;
                    this.f13388f = 5;
                    re2Var.m6981d(ha2Var2, this);
                    return enumC0475iy;
                }
            }
        } else if (i9 != 1) {
            if (i9 != 2) {
                if (i9 == 3) {
                    i3 = this.f13387e;
                    i2 = this.f13386d;
                    it = this.f13385c;
                    ha2Var = (ha2) this.f13384b;
                    iw2.m4236H(obj);
                    ha2Var.m3670q(i10);
                    while (true) {
                        i6 = ha2Var.f4889b;
                        objArr = ha2Var.f4888a;
                        if (it.hasNext()) {
                            i7 = i2;
                            ha2Var2 = ha2Var;
                            break;
                        }
                        next2 = it.next();
                        z = z2;
                        if (ha2Var.mo3669d() != i6) {
                            C0933v1.m7860g("ring buffer is full");
                            return null;
                        }
                        int i15 = ha2Var.f4890c;
                        int i16 = ha2Var.f4891d;
                        objArr[(i15 + i16) % i6] = next2;
                        ha2Var.f4891d = i16 + 1;
                        if (ha2Var.mo3669d() != i6) {
                            if (ha2Var.f4891d < i11) {
                                ArrayList arrayList4 = new ArrayList(ha2Var);
                                this.f13389m = re2Var;
                                this.f13384b = ha2Var;
                                this.f13385c = it;
                                this.f13386d = i2;
                                this.f13387e = i3;
                                this.f13388f = 3;
                                re2Var.m6981d(arrayList4, this);
                                return enumC0475iy;
                            }
                            i8 = i6 + (i6 >> 1) + 1;
                            if (i8 > i11) {
                                i8 = i11;
                            }
                            if (ha2Var.f4890c == 0) {
                                array = Arrays.copyOf(objArr, i8);
                            } else {
                                array = ha2Var.toArray(new Object[i8]);
                            }
                            ha2Var = new ha2(ha2Var.f4891d, array);
                        }
                        z2 = z;
                    }
                } else if (i9 == 4) {
                    i3 = this.f13387e;
                    i7 = this.f13386d;
                    ha2Var2 = (ha2) this.f13384b;
                    iw2.m4236H(obj);
                    ha2Var2.m3670q(i10);
                } else {
                    if (i9 != 5) {
                        C0933v1.m7860g("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                }
                if (ha2Var2.f4891d > i10) {
                    ArrayList arrayList5 = new ArrayList(ha2Var2);
                    this.f13389m = re2Var;
                    this.f13384b = ha2Var2;
                    this.f13385c = null;
                    this.f13386d = i7;
                    this.f13387e = i3;
                    this.f13388f = 4;
                    re2Var.m6981d(arrayList5, this);
                    return enumC0475iy;
                }
                if (!ha2Var2.isEmpty()) {
                    this.f13389m = null;
                    this.f13384b = null;
                    this.f13385c = null;
                    this.f13386d = i7;
                    this.f13387e = i3;
                    this.f13388f = 5;
                    re2Var.m6981d(ha2Var2, this);
                    return enumC0475iy;
                }
            }
            iw2.m4236H(obj);
        } else {
            i5 = this.f13387e;
            i4 = this.f13386d;
            it2 = this.f13385c;
            iw2.m4236H(obj);
            arrayList = new ArrayList(i11);
            i = i5;
            while (it2.hasNext()) {
                next = it2.next();
                if (i5 > 0) {
                    i5--;
                } else {
                    arrayList.add(next);
                    if (arrayList.size() == i11) {
                        this.f13389m = re2Var;
                        this.f13384b = arrayList;
                        this.f13385c = it2;
                        this.f13386d = i4;
                        this.f13387e = i;
                        this.f13388f = 1;
                        re2Var.m6981d(arrayList, this);
                        return enumC0475iy;
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                this.f13389m = null;
                this.f13384b = null;
                this.f13385c = null;
                this.f13386d = i4;
                this.f13387e = i;
                this.f13388f = 2;
                re2Var.m6981d(arrayList, this);
                return enumC0475iy;
            }
        }
        return fu2.f4218a;
    }
}
