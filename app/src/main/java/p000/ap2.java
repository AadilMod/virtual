package p000;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class ap2 {

    /* JADX INFO: renamed from: a */
    public String f916a;

    /* JADX INFO: renamed from: b */
    public final List f917b;

    /* JADX INFO: renamed from: c */
    public final List f918c;

    /* JADX INFO: renamed from: d */
    public final v82 f919d;

    /* JADX INFO: renamed from: e */
    public final String f920e;

    /* JADX INFO: renamed from: f */
    public final long f921f;

    /* JADX INFO: renamed from: g */
    public final C0645nj f922g;

    /* JADX INFO: renamed from: h */
    public final C0645nj f923h;

    public ap2(v82 v82Var, String str, List list, List list2, long j, C0645nj c0645nj, C0645nj c0645nj2) {
        this.f919d = v82Var;
        this.f920e = str;
        this.f917b = list2;
        this.f918c = list;
        this.f921f = j;
        this.f922g = c0645nj;
        this.f923h = c0645nj2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0044  */
    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[PHI: r8
      0x0047: PHI (r8v20 gx2) = 
      (r8v4 gx2)
      (r8v5 gx2)
      (r8v6 gx2)
      (r8v7 gx2)
      (r8v8 gx2)
      (r8v9 gx2)
      (r8v10 gx2)
      (r8v13 gx2)
      (r8v14 gx2)
      (r8v15 gx2)
      (r8v16 gx2)
      (r8v17 gx2)
      (r8v18 gx2)
      (r8v19 gx2)
      (r8v3 gx2)
      (r8v3 gx2)
      (r8v3 gx2)
     binds: [B:47:0x00aa, B:46:0x00a7, B:45:0x00a4, B:44:0x00a1, B:43:0x009e, B:42:0x009b, B:41:0x0098, B:40:0x0095, B:39:0x0092, B:37:0x008d, B:36:0x008a, B:35:0x0087, B:34:0x0084, B:33:0x0081, B:9:0x002a, B:15:0x0033, B:17:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0090  */
    /* JADX WARN: Switch 'out' block B:20:0x003d for B:32:0x007e already processed. Defaulting to fallback option. */
    /* JADX INFO: renamed from: a */
    public final Pair m599a(C0383ge c0383ge, C0645nj c0645nj) {
        boolean z;
        gx2 gx2Var = rx2.f11718d;
        nk0 nk0Var = c0383ge.f4452a;
        ArrayList arrayListM601c = m601c(nk0Var);
        int size = arrayListM601c.size();
        int i = 1;
        boolean z2 = true;
        int i2 = 0;
        while (true) {
            int i3 = -1;
            if (i2 >= size) {
                if (c0645nj != null) {
                    boolean z3 = c0645nj.f8493a;
                    int i4 = 0;
                    while (true) {
                        List list = this.f917b;
                        if (i4 < list.size()) {
                            if (((yu1) list.get(i4)).f15131b.equals(nk0Var)) {
                                gx2 gx2Var2 = (gx2) c0645nj.f8494b.get(i4);
                                gx2Var.getClass();
                                gx2Var2.getClass();
                                int iM7117c = rx2.m7117c(gx2Var, gx2Var2);
                                if (iM7117c != 0) {
                                    i = iM7117c;
                                } else if (z2 && !z3) {
                                    i = -1;
                                } else if (z2 || !z3) {
                                    i = 0;
                                }
                                if (i < 0) {
                                    gx2Var = gx2Var2;
                                    z2 = z3;
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                return new Pair(gx2Var, Boolean.valueOf(z2));
            }
            Object obj = arrayListM601c.get(i2);
            i2++;
            lk0 lk0Var = (lk0) obj;
            gx2 gx2Var3 = rx2.f11718d;
            kk0 kk0Var = lk0Var.f7316a;
            gx2 gx2Var4 = lk0Var.f7317b;
            int iOrdinal = kk0Var.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                gx2Var3 = rx2.f11731q;
                gx2 gx2Var5 = rx2.f11728n;
                gx2Var4.getClass();
                int iM3559T = gx2Var4.m3559T();
                switch (iM3559T == 0 ? -1 : qx2.f11270a[li2.m5079t(iM3559T)]) {
                    case 1:
                        gx2Var4 = rx2.f11717c;
                        gx2Var3 = gx2Var4;
                        z = true;
                        break;
                    case 2:
                        gx2Var4 = rx2.f11727m;
                        gx2Var3 = gx2Var4;
                        z = true;
                        break;
                    case 3:
                    case 4:
                        gx2Var3 = gx2Var5;
                        z = true;
                        break;
                    case 5:
                        gx2Var4 = rx2.f11729o;
                        gx2Var3 = gx2Var4;
                        z = true;
                        break;
                    case 6:
                        gx2Var4 = rx2.f11730p;
                        gx2Var3 = gx2Var4;
                        z = true;
                        break;
                    case 7:
                        z = true;
                        break;
                    case 8:
                        gx2Var4 = rx2.f11732r;
                        gx2Var3 = gx2Var4;
                        z = true;
                        break;
                    case 9:
                        gx2Var4 = rx2.f11733s;
                        gx2Var3 = gx2Var4;
                        z = true;
                        break;
                    case 10:
                        gx2Var4 = rx2.f11734t;
                        gx2Var3 = gx2Var4;
                        z = true;
                        break;
                    case 11:
                        switch (rx2.m7123i(gx2Var4).ordinal()) {
                            case 0:
                                gx2Var4 = rx2.f11724j;
                                gx2Var3 = gx2Var4;
                                break;
                            case 1:
                                gx2Var4 = rx2.f11723i;
                                gx2Var3 = gx2Var4;
                                break;
                            case 2:
                            case 3:
                                gx2Var3 = gx2Var5;
                                break;
                            case 4:
                                gx2Var4 = rx2.f11722h;
                                gx2Var3 = gx2Var4;
                                break;
                            case 5:
                                break;
                            case 6:
                                gx2Var4 = rx2.f11725k;
                                gx2Var3 = gx2Var4;
                                break;
                            case 7:
                                gx2Var4 = rx2.f11726l;
                                gx2Var3 = gx2Var4;
                                break;
                            case 8:
                            default:
                                gx2Var4 = rx2.f11735u;
                                gx2Var3 = gx2Var4;
                                break;
                            case 9:
                                gx2Var4 = rx2.f11721g;
                                gx2Var3 = gx2Var4;
                                break;
                        }
                        z = true;
                        break;
                    default:
                        pt1.m6581o("Unknown value type: ".concat(hl0.m3747l(gx2Var4.m3559T())));
                        return null;
                }
            } else if (iOrdinal == 2) {
                gx2Var3 = gx2Var4;
                z = true;
            } else if (iOrdinal == 3) {
                gx2Var3 = rx2.f11725k;
                z = true;
            } else if (iOrdinal != 4) {
                if (iOrdinal == 5 || iOrdinal == 8) {
                    gx2Var3 = gx2Var4;
                } else if (iOrdinal == 9) {
                    gx2Var3 = rx2.f11725k;
                }
                z = true;
            } else {
                gx2Var3 = gx2Var4;
                z = false;
            }
            gx2Var.getClass();
            gx2Var3.getClass();
            int iM7117c2 = rx2.m7117c(gx2Var, gx2Var3);
            if (iM7117c2 != 0) {
                i3 = iM7117c2;
            } else if (!z2 || z) {
                i3 = (z2 || !z) ? 0 : 1;
            }
            if (i3 < 0) {
                z2 = z;
                gx2Var = gx2Var3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0087  */
    /* JADX WARN: Code duplicated, block: B:35:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0016 A[SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public final Pair m600b(C0383ge c0383ge, C0645nj c0645nj) {
        boolean z;
        int iM7117c;
        gx2 gx2Var = rx2.f11719e;
        nk0 nk0Var = c0383ge.f4452a;
        ArrayList arrayListM601c = m601c(nk0Var);
        int size = arrayListM601c.size();
        int i = 1;
        boolean z2 = true;
        int i2 = 0;
        while (true) {
            int i3 = -1;
            if (i2 >= size) {
                if (c0645nj != null) {
                    boolean z3 = c0645nj.f8493a;
                    int i4 = 0;
                    while (true) {
                        List list = this.f917b;
                        if (i4 < list.size()) {
                            if (((yu1) list.get(i4)).f15131b.equals(nk0Var)) {
                                gx2 gx2Var2 = (gx2) c0645nj.f8494b.get(i4);
                                gx2Var.getClass();
                                gx2Var2.getClass();
                                int iM7117c2 = rx2.m7117c(gx2Var, gx2Var2);
                                if (iM7117c2 != 0) {
                                    i = iM7117c2;
                                } else if (!z2 || z3) {
                                    i = (z2 || !z3) ? 0 : -1;
                                }
                                if (i > 0) {
                                    gx2Var = gx2Var2;
                                    z2 = z3;
                                }
                            } else {
                                i4++;
                            }
                        }
                    }
                }
                return new Pair(gx2Var, Boolean.valueOf(z2));
            }
            Object obj = arrayListM601c.get(i2);
            i2++;
            lk0 lk0Var = (lk0) obj;
            gx2 gx2Var3 = rx2.f11719e;
            kk0 kk0Var = lk0Var.f7316a;
            gx2 gx2Var4 = lk0Var.f7317b;
            int iOrdinal = kk0Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1 || iOrdinal == 2) {
                    gx2Var3 = gx2Var4;
                } else if (iOrdinal == 3) {
                    gx2Var3 = rx2.f11726l;
                } else if (iOrdinal == 4 || iOrdinal == 5) {
                    gx2 gx2Var5 = rx2.f11732r;
                    gx2 gx2Var6 = rx2.f11729o;
                    gx2Var4.getClass();
                    int iM3559T = gx2Var4.m3559T();
                    switch (iM3559T == 0 ? -1 : qx2.f11270a[li2.m5079t(iM3559T)]) {
                        case 1:
                            gx2Var3 = rx2.f11725k;
                            break;
                        case 2:
                            gx2Var3 = rx2.f11728n;
                            break;
                        case 3:
                        case 4:
                            gx2Var3 = gx2Var6;
                            break;
                        case 5:
                            gx2Var3 = rx2.f11722h;
                            break;
                        case 6:
                            gx2Var3 = rx2.f11731q;
                            break;
                        case 7:
                            gx2Var3 = gx2Var5;
                            break;
                        case 8:
                            gx2Var3 = rx2.f11723i;
                            break;
                        case 9:
                            gx2Var3 = rx2.f11724j;
                            break;
                        case 10:
                            gx2Var3 = rx2.f11721g;
                            break;
                        case 11:
                            switch (rx2.m7123i(gx2Var4).ordinal()) {
                                case 0:
                                    gx2Var3 = rx2.f11734t;
                                    break;
                                case 1:
                                    gx2Var3 = rx2.f11733s;
                                    break;
                                case 2:
                                case 3:
                                    gx2Var3 = gx2Var6;
                                    break;
                                case 4:
                                    gx2Var3 = rx2.f11730p;
                                    break;
                                case 5:
                                    gx2Var3 = gx2Var5;
                                    break;
                                case 6:
                                    gx2Var3 = rx2.f11727m;
                                    break;
                                case 7:
                                    break;
                                case 8:
                                default:
                                    gx2Var3 = rx2.f11726l;
                                    break;
                                case 9:
                                    gx2Var3 = rx2.f11735u;
                                    break;
                            }
                            break;
                        default:
                            pt1.m6581o("Unknown value type: ".concat(hl0.m3747l(gx2Var4.m3559T())));
                            return null;
                    }
                } else if (iOrdinal == 8) {
                    gx2Var3 = gx2Var4;
                } else if (iOrdinal == 9) {
                    gx2Var3 = rx2.f11726l;
                }
                z = true;
                gx2Var.getClass();
                gx2Var3.getClass();
                iM7117c = rx2.m7117c(gx2Var, gx2Var3);
                if (iM7117c != 0) {
                    i3 = iM7117c;
                } else if (!z2 && !z) {
                    i3 = 1;
                } else if (z2 || !z) {
                    i3 = 0;
                }
                if (i3 > 0) {
                    z2 = z;
                    gx2Var = gx2Var3;
                }
            } else {
                gx2Var3 = gx2Var4;
            }
            z = false;
            gx2Var.getClass();
            gx2Var3.getClass();
            iM7117c = rx2.m7117c(gx2Var, gx2Var3);
            if (iM7117c != 0) {
                i3 = iM7117c;
            } else if (!z2) {
                if (z2) {
                    i3 = 0;
                } else {
                    i3 = 0;
                }
            } else if (z2) {
                i3 = 0;
            } else {
                i3 = 0;
            }
            if (i3 > 0) {
                z2 = z;
                gx2Var = gx2Var3;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList m601c(nk0 nk0Var) {
        ArrayList arrayList = new ArrayList();
        for (zl0 zl0Var : this.f918c) {
            if (zl0Var instanceof lk0) {
                lk0 lk0Var = (lk0) zl0Var;
                if (lk0Var.f7318c.equals(nk0Var)) {
                    arrayList.add(lk0Var);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m602d() {
        return jb0.m4437t(this.f919d) && this.f920e == null && this.f918c.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ap2.class == obj.getClass()) {
            ap2 ap2Var = (ap2) obj;
            String str = ap2Var.f920e;
            String str2 = this.f920e;
            if (str2 == null ? str != null : !str2.equals(str)) {
                return false;
            }
            if (this.f921f != ap2Var.f921f || !this.f917b.equals(ap2Var.f917b) || !this.f918c.equals(ap2Var.f918c) || !this.f919d.equals(ap2Var.f919d)) {
                return false;
            }
            C0645nj c0645nj = ap2Var.f922g;
            C0645nj c0645nj2 = this.f922g;
            if (c0645nj2 == null ? c0645nj != null : !c0645nj2.equals(c0645nj)) {
                return false;
            }
            C0645nj c0645nj3 = ap2Var.f923h;
            C0645nj c0645nj4 = this.f923h;
            if (c0645nj4 != null) {
                return c0645nj4.equals(c0645nj3);
            }
            if (c0645nj3 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f917b.hashCode() * 31;
        String str = this.f920e;
        int iHashCode2 = (this.f919d.hashCode() + ((this.f918c.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        long j = this.f921f;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        C0645nj c0645nj = this.f922g;
        int iHashCode3 = (i + (c0645nj != null ? c0645nj.hashCode() : 0)) * 31;
        C0645nj c0645nj2 = this.f923h;
        return iHashCode3 + (c0645nj2 != null ? c0645nj2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Query(");
        sb.append(this.f919d.mo5642q());
        String str = this.f920e;
        if (str != null) {
            sb.append(" collectionGroup=");
            sb.append(str);
        }
        List list = this.f918c;
        if (!list.isEmpty()) {
            sb.append(" where ");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) {
                    sb.append(" and ");
                }
                sb.append(list.get(i));
            }
        }
        List list2 = this.f917b;
        if (!list2.isEmpty()) {
            sb.append(" order by ");
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (i2 > 0) {
                    sb.append(", ");
                }
                sb.append(list2.get(i2));
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
