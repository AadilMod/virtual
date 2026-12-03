package p000;

import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: renamed from: nf */
/* JADX INFO: loaded from: classes.dex */
public final class C0641nf implements ys0 {

    /* JADX INFO: renamed from: a */
    public final ArrayList f8413a;

    /* JADX INFO: renamed from: b */
    public int f8414b;

    /* JADX INFO: renamed from: c */
    public int f8415c;

    /* JADX INFO: renamed from: d */
    public int f8416d;

    /* JADX INFO: renamed from: e */
    public int f8417e;

    /* JADX INFO: renamed from: f */
    public int f8418f;

    /* JADX INFO: renamed from: g */
    public boolean f8419g;

    /* JADX INFO: renamed from: h */
    public boolean f8420h;

    /* JADX INFO: renamed from: i */
    public String f8421i;

    /* JADX INFO: renamed from: j */
    public int f8422j;

    /* JADX INFO: renamed from: k */
    public CharSequence f8423k;

    /* JADX INFO: renamed from: l */
    public int f8424l;

    /* JADX INFO: renamed from: m */
    public CharSequence f8425m;

    /* JADX INFO: renamed from: n */
    public ArrayList f8426n;

    /* JADX INFO: renamed from: o */
    public ArrayList f8427o;

    /* JADX INFO: renamed from: p */
    public boolean f8428p;

    /* JADX INFO: renamed from: q */
    public final at0 f8429q;

    /* JADX INFO: renamed from: r */
    public boolean f8430r;

    /* JADX INFO: renamed from: s */
    public int f8431s;

    public C0641nf(at0 at0Var) {
        at0Var.m675D();
        js0 js0Var = at0Var.f998t;
        if (js0Var != null) {
            js0Var.f6390n.getClassLoader();
        }
        this.f8413a = new ArrayList();
        this.f8420h = true;
        this.f8428p = false;
        this.f8431s = -1;
        this.f8429q = at0Var;
    }

    @Override // p000.ys0
    /* JADX INFO: renamed from: a */
    public final boolean mo5613a(ArrayList arrayList, ArrayList arrayList2) {
        if (at0.m668F(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f8419g) {
            return true;
        }
        at0 at0Var = this.f8429q;
        if (at0Var.f982d == null) {
            at0Var.f982d = new ArrayList();
        }
        at0Var.f982d.add(this);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m5614b(lt0 lt0Var) {
        this.f8413a.add(lt0Var);
        lt0Var.f7441d = this.f8414b;
        lt0Var.f7442e = this.f8415c;
        lt0Var.f7443f = this.f8416d;
        lt0Var.f7444g = this.f8417e;
    }

    /* JADX INFO: renamed from: c */
    public final void m5615c(int i) {
        if (this.f8419g) {
            if (at0.m668F(2)) {
                toString();
            }
            ArrayList arrayList = this.f8413a;
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                lt0 lt0Var = (lt0) arrayList.get(i2);
                hs0 hs0Var = lt0Var.f7439b;
                if (hs0Var != null) {
                    hs0Var.f5201x += i;
                    if (at0.m668F(2)) {
                        Objects.toString(lt0Var.f7439b);
                        int i3 = lt0Var.f7439b.f5201x;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final int m5616d(boolean z) {
        if (this.f8430r) {
            C0933v1.m7860g("commit already called");
            return 0;
        }
        if (at0.m668F(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new tf1());
            m5618f("  ", printWriter, true);
            printWriter.close();
        }
        this.f8430r = true;
        boolean z2 = this.f8419g;
        at0 at0Var = this.f8429q;
        if (z2) {
            this.f8431s = at0Var.f987i.getAndIncrement();
        } else {
            this.f8431s = -1;
        }
        at0Var.m718w(this, z);
        return this.f8431s;
    }

    /* JADX INFO: renamed from: e */
    public final void m5617e(int i, hs0 hs0Var, String str) {
        String str2 = hs0Var.f5175U;
        if (str2 != null) {
            jt0.m4585c(hs0Var, str2);
        }
        Class<?> cls = hs0Var.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = hs0Var.f5159E;
            if (str3 != null && !str.equals(str3)) {
                StringBuilder sb = new StringBuilder("Can't change tag of fragment ");
                sb.append(hs0Var);
                String str4 = hs0Var.f5159E;
                sb.append(": was ");
                sb.append(str4);
                sb.append(" now ");
                sb.append(str);
                throw new IllegalStateException(sb.toString());
            }
            hs0Var.f5159E = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + hs0Var + " with tag " + str + " to container view with no id");
            }
            int i2 = hs0Var.f5157C;
            if (i2 != 0 && i2 != i) {
                StringBuilder sb2 = new StringBuilder("Can't change container ID of fragment ");
                sb2.append(hs0Var);
                int i3 = hs0Var.f5157C;
                sb2.append(": was ");
                sb2.append(i3);
                sb2.append(" now ");
                sb2.append(i);
                throw new IllegalStateException(sb2.toString());
            }
            hs0Var.f5157C = i;
            hs0Var.f5158D = i;
        }
        m5614b(new lt0(1, hs0Var));
        hs0Var.f5202y = this.f8429q;
    }

    /* JADX INFO: renamed from: f */
    public final void m5618f(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f8421i);
            printWriter.print(" mIndex=");
            printWriter.print(this.f8431s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f8430r);
            if (this.f8418f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f8418f));
            }
            if (this.f8414b != 0 || this.f8415c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f8414b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f8415c));
            }
            if (this.f8416d != 0 || this.f8417e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f8416d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f8417e));
            }
            if (this.f8422j != 0 || this.f8423k != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f8422j));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f8423k);
            }
            if (this.f8424l != 0 || this.f8425m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f8424l));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f8425m);
            }
        }
        ArrayList arrayList = this.f8413a;
        if (arrayList.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            lt0 lt0Var = (lt0) arrayList.get(i);
            switch (lt0Var.f7438a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + lt0Var.f7438a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(lt0Var.f7439b);
            if (z) {
                if (lt0Var.f7441d != 0 || lt0Var.f7442e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(lt0Var.f7441d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(lt0Var.f7442e));
                }
                if (lt0Var.f7443f != 0 || lt0Var.f7444g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(lt0Var.f7443f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(lt0Var.f7444g));
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f8431s >= 0) {
            sb.append(" #");
            sb.append(this.f8431s);
        }
        if (this.f8421i != null) {
            sb.append(" ");
            sb.append(this.f8421i);
        }
        sb.append("}");
        return sb.toString();
    }
}
