package p000;

/* JADX INFO: loaded from: classes.dex */
public final class hq0 extends AbstractC0680oh {

    /* JADX INFO: renamed from: a */
    public final Object[] f5139a;

    /* JADX INFO: renamed from: b */
    public int f5140b;

    /* JADX INFO: renamed from: c */
    public volatile boolean f5141c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ int f5142d;

    /* JADX INFO: renamed from: e */
    public final xq0 f5143e;

    public hq0(xq0 xq0Var, Object[] objArr, int i) {
        this.f5142d = i;
        this.f5139a = objArr;
        this.f5143e = xq0Var;
    }

    @Override // p000.lm2
    public final void cancel() {
        this.f5141c = true;
    }

    @Override // p000.dh2
    public final void clear() {
        this.f5140b = this.f5139a.length;
    }

    @Override // p000.lm2
    /* JADX INFO: renamed from: d */
    public final void mo2348d(long j) {
        if (rm2.m7060q(j) && f40.m2921b(this, j) == 0) {
            if (j == Long.MAX_VALUE) {
                switch (this.f5142d) {
                    case 0:
                        Object[] objArr = this.f5139a;
                        int length = objArr.length;
                        InterfaceC0739pv interfaceC0739pv = (InterfaceC0739pv) this.f5143e;
                        int i = this.f5140b;
                        while (true) {
                            boolean z = this.f5141c;
                            if (i != length) {
                                if (!z) {
                                    Object obj = objArr[i];
                                    if (obj == null) {
                                        interfaceC0739pv.onError(new NullPointerException(li2.m5066g("The element at index ", i, " is null")));
                                    } else {
                                        interfaceC0739pv.mo604f(obj);
                                        i++;
                                    }
                                }
                                break;
                            } else if (!z) {
                                interfaceC0739pv.mo1794a();
                                break;
                            }
                        }
                        break;
                    default:
                        Object[] objArr2 = this.f5139a;
                        int length2 = objArr2.length;
                        xq0 xq0Var = this.f5143e;
                        int i2 = this.f5140b;
                        while (true) {
                            boolean z2 = this.f5141c;
                            if (i2 != length2) {
                                if (!z2) {
                                    Object obj2 = objArr2[i2];
                                    if (obj2 == null) {
                                        xq0Var.onError(new NullPointerException(li2.m5066g("The element at index ", i2, " is null")));
                                    } else {
                                        xq0Var.mo603e(obj2);
                                        i2++;
                                    }
                                }
                                break;
                            } else if (!z2) {
                                xq0Var.mo1794a();
                                break;
                            }
                        }
                        break;
                }
            }
            switch (this.f5142d) {
                case 0:
                    Object[] objArr3 = this.f5139a;
                    int length3 = objArr3.length;
                    int i3 = this.f5140b;
                    InterfaceC0739pv interfaceC0739pv2 = (InterfaceC0739pv) this.f5143e;
                    do {
                        long j2 = 0;
                        while (true) {
                            if (j2 != j && i3 != length3) {
                                if (!this.f5141c) {
                                    Object obj3 = objArr3[i3];
                                    if (obj3 == null) {
                                        interfaceC0739pv2.onError(new NullPointerException(li2.m5066g("The element at index ", i3, " is null")));
                                    } else {
                                        if (interfaceC0739pv2.mo604f(obj3)) {
                                            j2++;
                                        }
                                        i3++;
                                    }
                                }
                                break;
                            } else if (i3 == length3) {
                                if (!this.f5141c) {
                                    interfaceC0739pv2.mo1794a();
                                }
                                break;
                            } else {
                                j = get();
                                if (j2 == j) {
                                }
                            }
                        }
                        this.f5140b = i3;
                        j = addAndGet(-j2);
                    } while (j != 0);
                    break;
                default:
                    Object[] objArr4 = this.f5139a;
                    int length4 = objArr4.length;
                    int i4 = this.f5140b;
                    xq0 xq0Var2 = this.f5143e;
                    do {
                        long j3 = 0;
                        while (true) {
                            if (j3 != j && i4 != length4) {
                                if (!this.f5141c) {
                                    Object obj4 = objArr4[i4];
                                    if (obj4 == null) {
                                        xq0Var2.onError(new NullPointerException(li2.m5066g("The element at index ", i4, " is null")));
                                    } else {
                                        xq0Var2.mo603e(obj4);
                                        j3++;
                                        i4++;
                                    }
                                }
                                break;
                            } else if (i4 == length4) {
                                if (!this.f5141c) {
                                    xq0Var2.mo1794a();
                                }
                                break;
                            } else {
                                j = get();
                                if (j3 == j) {
                                }
                            }
                        }
                        this.f5140b = i4;
                        j = addAndGet(-j3);
                    } while (j != 0);
                    break;
            }
        }
    }

    @Override // p000.dh2
    public final boolean isEmpty() {
        return this.f5140b == this.f5139a.length;
    }

    @Override // p000.dh2
    public final Object poll() {
        int i = this.f5140b;
        Object[] objArr = this.f5139a;
        if (i == objArr.length) {
            return null;
        }
        this.f5140b = i + 1;
        Object obj = objArr[i];
        xk1.m8604v(obj, "array element is null");
        return obj;
    }

    @Override // p000.w22
    /* JADX INFO: renamed from: q */
    public final int mo2989q(int i) {
        return 1;
    }
}
