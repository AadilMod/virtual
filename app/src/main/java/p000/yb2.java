package p000;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yb2 implements ju0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14825a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14826b;

    public /* synthetic */ yb2(Object obj, int i) {
        this.f14825a = i;
        this.f14826b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0033  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x009c A[LOOP:0: B:25:0x006c->B:36:0x009c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00d4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6 A[LOOP:2: B:42:0x00a7->B:53:0x00d6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:66:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x0141 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x0148  */
    /* JADX WARN: Code duplicated, block: B:85:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x0033 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:79:0x0148, please report this as an issue */
    @Override // p000.ju0
    public final Object invoke(Object obj, Object obj2) {
        Object next;
        String str;
        wv1 wv1Var;
        String str2;
        Object next2;
        String str3;
        String str4;
        int i = this.f14825a;
        Object obj3 = this.f14826b;
        c91 c91Var = null;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                InterfaceC1039xx interfaceC1039xx = (InterfaceC1039xx) obj2;
                InterfaceC1076yx key = interfaceC1039xx.getKey();
                InterfaceC1039xx interfaceC1039xx2 = ((vb2) obj3).f13268b.get(key);
                if (key == w11.f13681e) {
                    c91 c91Var2 = (c91) interfaceC1039xx2;
                    c91 parent = (c91) interfaceC1039xx;
                    while (parent != null) {
                        if (parent != c91Var2 && (parent instanceof td2)) {
                            InterfaceC0919uo interfaceC0919uoM6715v = ((td2) parent).m6715v();
                            parent = interfaceC0919uoM6715v != null ? interfaceC0919uoM6715v.getParent() : null;
                        } else {
                            c91Var = parent;
                            if (c91Var == c91Var2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + c91Var + ", expected child of " + c91Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (c91Var2 != null) {
                                iIntValue++;
                            }
                        }
                    }
                    if (c91Var == c91Var2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + c91Var + ", expected child of " + c91Var2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (c91Var2 != null) {
                        iIntValue++;
                    }
                } else if (interfaceC1039xx != interfaceC1039xx2) {
                    iIntValue = Integer.MIN_VALUE;
                } else {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            case 1:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iM259N = al2.m259N(charSequence, (char[]) obj3, iIntValue2, false);
                if (iM259N < 0) {
                    return null;
                }
                return new wv1(Integer.valueOf(iM259N), 1);
            default:
                List list = (List) obj3;
                CharSequence charSequence2 = (CharSequence) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                charSequence2.getClass();
                if (list.size() == 1) {
                    int size = list.size();
                    if (size == 0) {
                        throw new NoSuchElementException("List is empty.");
                    }
                    if (size != 1) {
                        pt1.m6581o("List has more than one element.");
                        return null;
                    }
                    String str5 = (String) list.get(0);
                    int iM258M = al2.m258M(charSequence2, str5, iIntValue3, false, 4);
                    if (iM258M < 0) {
                        wv1Var = null;
                    } else {
                        wv1Var = new wv1(Integer.valueOf(iM258M), str5);
                    }
                } else {
                    if (iIntValue3 < 0) {
                        iIntValue3 = 0;
                    }
                    t61 t61Var = new t61(iIntValue3, charSequence2.length(), 1);
                    boolean z = charSequence2 instanceof String;
                    int i2 = t61Var.f11382c;
                    int i3 = t61Var.f11381b;
                    if (z) {
                        if ((i2 <= 0 || iIntValue3 > i3) && (i2 >= 0 || i3 > iIntValue3)) {
                            wv1Var = null;
                        } else {
                            while (true) {
                                Iterator it = list.iterator();
                                do {
                                    if (it.hasNext()) {
                                        next2 = it.next();
                                        str4 = (String) next2;
                                    } else {
                                        next2 = null;
                                    }
                                    str3 = (String) next2;
                                    if (str3 != null) {
                                        wv1Var = new wv1(Integer.valueOf(iIntValue3), str3);
                                    } else if (iIntValue3 != i3) {
                                        iIntValue3 += i2;
                                    } else {
                                        wv1Var = null;
                                    }
                                } while (!str4.regionMatches(0, (String) charSequence2, iIntValue3, str4.length()));
                                str3 = (String) next2;
                                if (str3 != null) {
                                    wv1Var = new wv1(Integer.valueOf(iIntValue3), str3);
                                } else if (iIntValue3 != i3) {
                                    iIntValue3 += i2;
                                } else {
                                    wv1Var = null;
                                }
                            }
                        }
                    } else if ((i2 <= 0 || iIntValue3 > i3) && (i2 >= 0 || i3 > iIntValue3)) {
                        wv1Var = null;
                    } else {
                        int i4 = iIntValue3;
                        while (true) {
                            Iterator it2 = list.iterator();
                            do {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    str2 = (String) next;
                                } else {
                                    next = null;
                                }
                                str = (String) next;
                                if (str != null) {
                                    wv1Var = new wv1(Integer.valueOf(i4), str);
                                } else if (i4 != i3) {
                                    i4 += i2;
                                } else {
                                    wv1Var = null;
                                }
                            } while (!al2.m266U(str2, 0, charSequence2, i4, str2.length(), false));
                            str = (String) next;
                            if (str != null) {
                                wv1Var = new wv1(Integer.valueOf(i4), str);
                            } else if (i4 != i3) {
                                i4 += i2;
                            } else {
                                wv1Var = null;
                            }
                        }
                    }
                }
                if (wv1Var != null) {
                    return new wv1(wv1Var.f14111a, Integer.valueOf(((String) wv1Var.f14112b).length()));
                }
                return null;
        }
    }
}
