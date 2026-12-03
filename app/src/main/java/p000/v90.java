package p000;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class v90 {

    /* JADX INFO: renamed from: a */
    public final ArrayDeque f13208a;

    public v90(int i) {
        switch (i) {
            case 1:
                this.f13208a = new ArrayDeque();
                break;
            default:
                this.f13208a = new ArrayDeque();
                break;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7951a(AbstractC0074bl abstractC0074bl) {
        if (!abstractC0074bl.mo1082C()) {
            if (!(abstractC0074bl instanceof ma2)) {
                pt1.m6580n(abstractC0074bl.getClass(), "Has a new type of ByteString been created? Found ");
                return;
            }
            ma2 ma2Var = (ma2) abstractC0074bl;
            m7951a(ma2Var.f7683e);
            m7951a(ma2Var.f7684f);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(ma2.f7681o, abstractC0074bl.size());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int iM5283J = ma2.m5283J(iBinarySearch + 1);
        ArrayDeque arrayDeque = this.f13208a;
        if (arrayDeque.isEmpty() || ((AbstractC0074bl) arrayDeque.peek()).size() >= iM5283J) {
            arrayDeque.push(abstractC0074bl);
            return;
        }
        int iM5283J2 = ma2.m5283J(iBinarySearch);
        AbstractC0074bl ma2Var2 = (AbstractC0074bl) arrayDeque.pop();
        while (!arrayDeque.isEmpty() && ((AbstractC0074bl) arrayDeque.peek()).size() < iM5283J2) {
            ma2Var2 = new ma2((AbstractC0074bl) arrayDeque.pop(), ma2Var2);
        }
        ma2 ma2Var3 = new ma2(ma2Var2, abstractC0074bl);
        while (!arrayDeque.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(ma2.f7681o, ma2Var3.f7682d);
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((AbstractC0074bl) arrayDeque.peek()).size() >= ma2.m5283J(iBinarySearch2 + 1)) {
                break;
            } else {
                ma2Var3 = new ma2((AbstractC0074bl) arrayDeque.pop(), ma2Var3);
            }
        }
        arrayDeque.push(ma2Var3);
    }
}
