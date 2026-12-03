package p000;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class yl1 implements zl1 {

    /* JADX INFO: renamed from: a */
    public ArrayList f15021a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public int f15022b;

    public yl1(iw1 iw1Var) {
        this.f15022b = 0;
        iw1Var.getClass();
        gw1 gw1Var = new gw1(iw1Var);
        while (gw1Var.hasNext()) {
            this.f15021a.add(((C1067yo) gw1Var.next()).f15063a);
        }
        this.f15022b = Math.max(1, this.f15021a.size());
        for (int i = 0; i < this.f15021a.size(); i++) {
            this.f15022b = m8888f((CharSequence) this.f15021a.get(i)) + this.f15022b;
        }
        m8889c();
    }

    /* JADX INFO: renamed from: f */
    public static int m8888f(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt <= 127) {
                i2++;
            } else if (cCharAt <= 2047) {
                i2 += 2;
            } else if (Character.isHighSurrogate(cCharAt)) {
                i2 += 4;
                i++;
            } else {
                i2 += 3;
            }
            i++;
        }
        return i2;
    }

    @Override // p000.zl1
    /* JADX INFO: renamed from: a */
    public boolean mo287a(byte[] bArr) {
        this.f15021a.add(bArr);
        this.f15022b += bArr.length;
        return true;
    }

    @Override // p000.zl1
    /* JADX INFO: renamed from: b */
    public mg3 mo288b() {
        ArrayList arrayList = this.f15021a;
        byte[] bArr = new byte[this.f15022b];
        int length = 0;
        for (int i = 0; i < arrayList.size(); i++) {
            byte[] bArr2 = (byte[]) arrayList.get(i);
            System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
            length += bArr2.length;
        }
        return new mg3(9);
    }

    /* JADX INFO: renamed from: c */
    public void m8889c() {
        String string;
        ArrayList arrayList = this.f15021a;
        if (this.f15022b > 768) {
            throw new v30(li2.m5070k(new StringBuilder("Data has a key path longer than 768 bytes ("), this.f15022b, ")."));
        }
        if (arrayList.size() > 32) {
            StringBuilder sb = new StringBuilder("Path specified exceeds the maximum depth that can be written (32) or object contains a cycle ");
            if (arrayList.size() != 0) {
                StringBuilder sb2 = new StringBuilder("in path '");
                StringBuilder sb3 = new StringBuilder();
                for (int i = 0; i < arrayList.size(); i++) {
                    if (i > 0) {
                        sb3.append("/");
                    }
                    sb3.append((String) arrayList.get(i));
                }
                sb2.append(sb3.toString());
                sb2.append("'");
                string = sb2.toString();
            } else {
                string = "";
            }
            sb.append(string);
            throw new v30(sb.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    public void m8890d() {
        ArrayList arrayList = this.f15021a;
        this.f15022b -= m8888f((String) arrayList.remove(arrayList.size() - 1));
        if (arrayList.size() > 0) {
            this.f15022b--;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m8891e(String str) {
        ArrayList arrayList = this.f15021a;
        if (arrayList.size() > 0) {
            this.f15022b++;
        }
        arrayList.add(str);
        this.f15022b = m8888f(str) + this.f15022b;
        m8889c();
    }

    /* JADX INFO: renamed from: g */
    public void m8892g(Object obj) {
        if (obj instanceof Map) {
            Map map = (Map) obj;
            for (String str : map.keySet()) {
                if (!str.startsWith(".")) {
                    m8891e(str);
                    m8892g(map.get(str));
                    m8890d();
                }
            }
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            for (int i = 0; i < list.size(); i++) {
                m8891e(Integer.toString(i));
                m8892g(list.get(i));
                m8890d();
            }
        }
    }
}
