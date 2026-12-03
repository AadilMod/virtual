package com.aadil.virtual.data.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC0617ms;
import p000.AbstractC0654ns;
import p000.AbstractC0699os;
import p000.C0488ja;
import p000.C0562la;
import p000.al2;
import p000.gl2;
import p000.hl0;
import p000.i51;
import p000.if0;
import p000.il2;
import p000.li2;
import p000.lw1;
import p000.mb1;
import p000.q40;
import p000.s20;
import p000.t20;
import p000.vt0;
import p000.zp1;

/* JADX INFO: loaded from: classes.dex */
public final class Payments {
    public static final Companion Companion = new Companion(null);
    private String currency;
    private String message;
    private Map<String, PaymentMethod> methods;
    private String note;
    private Map<String, PaymentPlan> plans;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ Payments(String str, String str2, String str3, Map map, Map map2, int i, q40 q40Var) {
        str = (i & 1) != 0 ? "$" : str;
        str2 = (i & 2) != 0 ? "I want to purchase {plan} using {method}" : str2;
        str3 = (i & 4) != 0 ? "" : str3;
        int i2 = i & 8;
        if0 if0Var = if0.f5496a;
        this(str, str2, str3, i2 != 0 ? if0Var : map, (i & 16) != 0 ? if0Var : map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Payments copy$default(Payments payments, String str, String str2, String str3, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = payments.currency;
        }
        if ((i & 2) != 0) {
            str2 = payments.message;
        }
        if ((i & 4) != 0) {
            str3 = payments.note;
        }
        if ((i & 8) != 0) {
            map = payments.plans;
        }
        if ((i & 16) != 0) {
            map2 = payments.methods;
        }
        Map map3 = map2;
        String str4 = str3;
        return payments.copy(str, str2, str4, map, map3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortedMethods$lambda$0(Map.Entry entry) {
        entry.getClass();
        return Integer.valueOf(((PaymentMethod) entry.getValue()).getOrder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortedMethods$lambda$1(Map.Entry entry) {
        entry.getClass();
        return (Comparable) entry.getKey();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortedPlans$lambda$0(Map.Entry entry) {
        entry.getClass();
        return Integer.valueOf(((PaymentPlan) entry.getValue()).getOrder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Comparable sortedPlans$lambda$1(Map.Entry entry) {
        entry.getClass();
        return (Comparable) entry.getKey();
    }

    public final String buildMessage(PaymentPlan paymentPlan, PaymentMethod paymentMethod) {
        paymentPlan.getClass();
        paymentMethod.getClass();
        String message = paymentMethod.getMessage();
        if (al2.m260O(message)) {
            message = this.message;
        }
        return il2.m4151E(il2.m4151E(il2.m4151E(message, false, "{plan}", paymentPlan.getName()), false, "{price}", price(paymentPlan)), false, "{method}", paymentMethod.getName());
    }

    public final String component1() {
        return this.currency;
    }

    public final String component2() {
        return this.message;
    }

    public final String component3() {
        return this.note;
    }

    public final Map<String, PaymentPlan> component4() {
        return this.plans;
    }

    public final Map<String, PaymentMethod> component5() {
        return this.methods;
    }

    public final Payments copy(String str, String str2, String str3, Map<String, PaymentPlan> map, Map<String, PaymentMethod> map2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        map.getClass();
        map2.getClass();
        return new Payments(str, str2, str3, map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Payments)) {
            return false;
        }
        Payments payments = (Payments) obj;
        return mb1.m5298b(this.currency, payments.currency) && mb1.m5298b(this.message, payments.message) && mb1.m5298b(this.note, payments.note) && mb1.m5298b(this.plans, payments.plans) && mb1.m5298b(this.methods, payments.methods);
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Map<String, PaymentMethod> getMethods() {
        return this.methods;
    }

    public final String getNote() {
        return this.note;
    }

    public final Map<String, PaymentPlan> getPlans() {
        return this.plans;
    }

    public int hashCode() {
        return this.methods.hashCode() + ((this.plans.hashCode() + li2.m5063d(li2.m5063d(this.currency.hashCode() * 31, 31, this.message), 31, this.note)) * 31);
    }

    public final String price(PaymentPlan paymentPlan) {
        paymentPlan.getClass();
        return this.currency + Companion.formatNumber(paymentPlan.getPrice());
    }

    public final boolean ready() {
        return (this.plans.isEmpty() || this.methods.isEmpty()) ? false : true;
    }

    public final void setCurrency(String str) {
        str.getClass();
        this.currency = str;
    }

    public final void setMessage(String str) {
        str.getClass();
        this.message = str;
    }

    public final void setMethods(Map<String, PaymentMethod> map) {
        map.getClass();
        this.methods = map;
    }

    public final void setNote(String str) {
        str.getClass();
        this.note = str;
    }

    public final void setPlans(Map<String, PaymentPlan> map) {
        map.getClass();
        this.plans = map;
    }

    public final List<PaymentMethod> sortedMethods() {
        List listM5437W = AbstractC0617ms.m5437W(this.methods.entrySet(), new C0562la(new vt0[]{new C0488ja(29), new lw1(0)}, 2));
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM5437W, 10));
        Iterator it = listM5437W.iterator();
        while (it.hasNext()) {
            arrayList.add((PaymentMethod) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public final List<PaymentPlan> sortedPlans() {
        List listM5437W = AbstractC0617ms.m5437W(this.plans.entrySet(), new C0562la(new vt0[]{new C0488ja(27), new C0488ja(28)}, 2));
        ArrayList arrayList = new ArrayList(AbstractC0699os.m6302H(listM5437W, 10));
        Iterator it = listM5437W.iterator();
        while (it.hasNext()) {
            arrayList.add((PaymentPlan) ((Map.Entry) it.next()).getValue());
        }
        return arrayList;
    }

    public String toString() {
        String str = this.currency;
        String str2 = this.message;
        String str3 = this.note;
        Map<String, PaymentPlan> map = this.plans;
        Map<String, PaymentMethod> map2 = this.methods;
        StringBuilder sbM5074o = li2.m5074o("Payments(currency=", str, ", message=", str2, ", note=");
        sbM5074o.append(str3);
        sbM5074o.append(", plans=");
        sbM5074o.append(map);
        sbM5074o.append(", methods=");
        sbM5074o.append(map2);
        sbM5074o.append(")");
        return sbM5074o.toString();
    }

    public static final class Companion {
        public /* synthetic */ Companion(q40 q40Var) {
            this();
        }

        private static final double fromJson$num(JSONArray jSONArray, int i) {
            Double dValueOf;
            String strFromJson$str = fromJson$str(jSONArray, i);
            strFromJson$str.getClass();
            try {
                dValueOf = gl2.m3420y(strFromJson$str) ? Double.valueOf(Double.parseDouble(strFromJson$str)) : null;
            } catch (NumberFormatException unused) {
            }
            if (dValueOf != null) {
                return dValueOf.doubleValue();
            }
            return 0.0d;
        }

        private static final String fromJson$str(JSONArray jSONArray, int i) {
            return (i >= jSONArray.length() || jSONArray.isNull(i)) ? "" : al2.m275d0(jSONArray.opt(i).toString()).toString();
        }

        private static final double fromSnapshot$num(t20 t20Var, int i) {
            Double dValueOf;
            String strFromSnapshot$str = fromSnapshot$str(t20Var, i);
            strFromSnapshot$str.getClass();
            try {
                dValueOf = gl2.m3420y(strFromSnapshot$str) ? Double.valueOf(Double.parseDouble(strFromSnapshot$str)) : null;
            } catch (NumberFormatException unused) {
            }
            if (dValueOf != null) {
                return dValueOf.doubleValue();
            }
            return 0.0d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private static final String fromSnapshot$str(t20 t20Var, int i) {
            Object objM5428N;
            Object objM7408b;
            String string;
            s20 s20Var = new s20(t20Var, t20Var.f12207a.iterator());
            String string2 = null;
            if (!(s20Var instanceof List)) {
                if (i >= 0) {
                    int i2 = 0;
                    while (true) {
                        Iterator it = s20Var.f11775a;
                        if (!it.hasNext()) {
                            objM5428N = null;
                            break;
                        }
                        zp1 zp1Var = (zp1) it.next();
                        t20 t20Var2 = new t20(s20Var.f11776b.f12208b.m8723b(zp1Var.f15691a.f15063a), i51.m3971d(zp1Var.f15692b));
                        int i3 = i2 + 1;
                        if (i == i2) {
                            objM5428N = t20Var2;
                            break;
                        }
                        i2 = i3;
                    }
                } else {
                    objM5428N = null;
                    break;
                }
            } else {
                objM5428N = AbstractC0617ms.m5428N(i, (List) s20Var);
            }
            t20 t20Var3 = (t20) objM5428N;
            if (t20Var3 != null && (objM7408b = t20Var3.m7408b()) != null && (string = objM7408b.toString()) != null) {
                string2 = al2.m275d0(string).toString();
            }
            return string2 == null ? "" : string2;
        }

        public final String formatNumber(double d) {
            return d == Math.floor(d) ? String.valueOf((long) d) : String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
        }

        public final Payments fromJson(String str) {
            str.getClass();
            JSONObject jSONObject = new JSONObject(str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("plans");
            int i = 2;
            int i2 = 1;
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i3 = 0; i3 < length; i3++) {
                    JSONArray jSONArrayOptJSONArray2 = jSONArrayOptJSONArray.optJSONArray(i3);
                    if (jSONArrayOptJSONArray2 != null) {
                        String strFromJson$str = fromJson$str(jSONArrayOptJSONArray2, 0);
                        if (strFromJson$str.length() > 0) {
                            linkedHashMap.put(hl0.m3740e(i3, "p"), new PaymentPlan(strFromJson$str, fromJson$num(jSONArrayOptJSONArray2, 1), (int) fromJson$num(jSONArrayOptJSONArray2, 2), i3));
                        }
                    }
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("methods");
            if (jSONArrayOptJSONArray3 != null) {
                int length2 = jSONArrayOptJSONArray3.length();
                int i4 = 0;
                while (i4 < length2) {
                    JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray3.optJSONArray(i4);
                    if (jSONArrayOptJSONArray4 != null) {
                        String strFromJson$str2 = fromJson$str(jSONArrayOptJSONArray4, i2);
                        if (strFromJson$str2.length() == 0) {
                            strFromJson$str2 = fromJson$str(jSONArrayOptJSONArray4, 0);
                        }
                        if (strFromJson$str2.length() > 0) {
                            String strFromJson$str3 = fromJson$str(jSONArrayOptJSONArray4, 0);
                            if (strFromJson$str3.length() == 0) {
                                strFromJson$str3 = hl0.m3740e(i4, "m");
                            }
                            String strFromJson$str4 = fromJson$str(jSONArrayOptJSONArray4, i);
                            if (strFromJson$str4.length() == 0) {
                                strFromJson$str4 = "payments";
                            }
                            String strFromJson$str5 = fromJson$str(jSONArrayOptJSONArray4, 3);
                            if (strFromJson$str5.length() == 0) {
                                strFromJson$str5 = "#1558D6";
                            }
                            linkedHashMap2.put(strFromJson$str3, new PaymentMethod(strFromJson$str2, strFromJson$str4, strFromJson$str5, fromJson$str(jSONArrayOptJSONArray4, 4), null, (int) fromJson$num(jSONArrayOptJSONArray4, 5), i4, 16, null));
                        }
                    }
                    i4++;
                    i = 2;
                    i2 = 1;
                }
            }
            String strOptString = jSONObject.optString("currency");
            if (al2.m260O(strOptString)) {
                strOptString = "$";
            }
            String str2 = strOptString;
            String strOptString2 = jSONObject.optString("message");
            if (al2.m260O(strOptString2)) {
                strOptString2 = "I want to purchase {plan} using {method}";
            }
            String strOptString3 = jSONObject.optString("note");
            strOptString3.getClass();
            return new Payments(str2, strOptString2, strOptString3, linkedHashMap, linkedHashMap2);
        }

        /* JADX WARN: Code duplicated, block: B:48:0x0140  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r20v1, types: [java.lang.Throwable] */
        public final Payments fromSnapshot(t20 t20Var) {
            String string;
            t20Var.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            t20 t20VarM7407a = t20Var.m7407a("plans");
            Iterator it = t20VarM7407a.f12207a.iterator();
            int i = 0;
            while (true) {
                int i2 = 2;
                String str = null;
                int i3 = 1;
                if (!it.hasNext()) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    t20 t20VarM7407a2 = t20Var.m7407a("methods");
                    int i4 = 0;
                    for (zp1 zp1Var : t20VarM7407a2.f12207a) {
                        t20 t20Var2 = new t20(t20VarM7407a2.f12208b.m8723b(zp1Var.f15691a.f15063a), i51.m3971d(zp1Var.f15692b));
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            ?? r20 = str;
                            AbstractC0654ns.m5684G();
                            throw r20;
                        }
                        String strFromSnapshot$str = fromSnapshot$str(t20Var2, i3);
                        if (strFromSnapshot$str.length() == 0) {
                            strFromSnapshot$str = fromSnapshot$str(t20Var2, 0);
                        }
                        if (strFromSnapshot$str.length() > 0) {
                            String strFromSnapshot$str2 = fromSnapshot$str(t20Var2, 0);
                            if (strFromSnapshot$str2.length() == 0) {
                                strFromSnapshot$str2 = hl0.m3740e(i4, "m");
                            }
                            String strFromSnapshot$str3 = fromSnapshot$str(t20Var2, i2);
                            if (strFromSnapshot$str3.length() == 0) {
                                strFromSnapshot$str3 = "payments";
                            }
                            String strFromSnapshot$str4 = fromSnapshot$str(t20Var2, 3);
                            if (strFromSnapshot$str4.length() == 0) {
                                strFromSnapshot$str4 = "#1558D6";
                            }
                            linkedHashMap2.put(strFromSnapshot$str2, new PaymentMethod(strFromSnapshot$str, strFromSnapshot$str3, strFromSnapshot$str4, fromSnapshot$str(t20Var2, 4), null, (int) fromSnapshot$num(t20Var2, 5), i4, 16, null));
                        }
                        i4 = i5;
                        str = str;
                        i2 = 2;
                        i3 = 1;
                    }
                    String str2 = str;
                    String str3 = (String) t20Var.m7407a("currency").m7409c(String.class);
                    if (str3 == null) {
                        str3 = "$";
                    }
                    Object objM7408b = t20Var.m7407a("message").m7408b();
                    if (objM7408b == null || (string = objM7408b.toString()) == null) {
                        string = "I want to purchase {plan} using {method}";
                    } else {
                        if (al2.m260O(string)) {
                            string = str2;
                        }
                        if (string == null) {
                            string = "I want to purchase {plan} using {method}";
                        }
                    }
                    Object objM7408b2 = t20Var.m7407a("note").m7408b();
                    String string2 = objM7408b2 != null ? objM7408b2.toString() : str2;
                    if (string2 == null) {
                        string2 = "";
                    }
                    return new Payments(str3, string, il2.m4151E(il2.m4151E(string2, false, "\\\"", "\""), false, "\\'", "'"), linkedHashMap, linkedHashMap2);
                }
                zp1 zp1Var2 = (zp1) it.next();
                t20 t20Var3 = new t20(t20VarM7407a.f12208b.m8723b(zp1Var2.f15691a.f15063a), i51.m3971d(zp1Var2.f15692b));
                int i6 = i + 1;
                if (i < 0) {
                    AbstractC0654ns.m5684G();
                    throw null;
                }
                String strFromSnapshot$str5 = fromSnapshot$str(t20Var3, 0);
                if (strFromSnapshot$str5.length() > 0) {
                    linkedHashMap.put(hl0.m3740e(i, "p"), new PaymentPlan(strFromSnapshot$str5, fromSnapshot$num(t20Var3, 1), (int) fromSnapshot$num(t20Var3, 2), i));
                }
                i = i6;
            }
        }

        private Companion() {
        }
    }

    public Payments(String str, String str2, String str3, Map<String, PaymentPlan> map, Map<String, PaymentMethod> map2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        map.getClass();
        map2.getClass();
        this.currency = str;
        this.message = str2;
        this.note = str3;
        this.plans = map;
        this.methods = map2;
    }

    public Payments() {
        this(null, null, null, null, null, 31, null);
    }
}
