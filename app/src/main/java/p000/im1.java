package p000;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class im1 {

    /* JADX INFO: renamed from: a */
    public static final char[] f5665a;

    static {
        char[] cArr = new char[80];
        f5665a = cArr;
        Arrays.fill(cArr, ' ');
    }

    /* JADX INFO: renamed from: a */
    public static void m4176a(int i, StringBuilder sb) {
        while (i > 0) {
            int i2 = 80;
            if (i <= 80) {
                i2 = i;
            }
            sb.append(f5665a, 0, i2);
            i -= i2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4177b(StringBuilder sb, int i, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                m4177b(sb, i, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                m4177b(sb, i, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb.append('\n');
        m4176a(i, sb);
        if (!str.isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Character.toLowerCase(str.charAt(0)));
            for (int i2 = 1; i2 < str.length(); i2++) {
                char cCharAt = str.charAt(i2);
                if (Character.isUpperCase(cCharAt)) {
                    sb2.append("_");
                }
                sb2.append(Character.toLowerCase(cCharAt));
            }
            str = sb2.toString();
        }
        sb.append(str);
        if (obj instanceof String) {
            sb.append(": \"");
            C0022al c0022al = C0022al.f316c;
            sb.append(wx0.m8401y(new C0022al(((String) obj).getBytes(a71.f92a))));
            sb.append('\"');
            return;
        }
        if (obj instanceof C0022al) {
            sb.append(": \"");
            sb.append(wx0.m8401y((C0022al) obj));
            sb.append('\"');
            return;
        }
        if (obj instanceof lw0) {
            sb.append(" {");
            m4178c((lw0) obj, sb, i + 2);
            sb.append("\n");
            m4176a(i, sb);
            sb.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb.append(": ");
            sb.append(obj);
            return;
        }
        sb.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i3 = i + 2;
        m4177b(sb, i3, "key", entry.getKey());
        m4177b(sb, i3, "value", entry.getValue());
        sb.append("\n");
        m4176a(i, sb);
        sb.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0194  */
    /* JADX WARN: Code duplicated, block: B:76:0x0196  */
    /* JADX INFO: renamed from: c */
    public static void m4178c(lw0 lw0Var, StringBuilder sb, int i) {
        int i2;
        int i3;
        boolean zBooleanValue;
        boolean zEquals;
        Method method;
        Method method2;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        TreeMap treeMap = new TreeMap();
        Method[] declaredMethods = lw0Var.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i4 = 0;
        while (true) {
            i2 = 3;
            if (i4 >= length) {
                break;
            }
            Method method3 = declaredMethods[i4];
            if (!Modifier.isStatic(method3.getModifiers()) && method3.getName().length() >= 3) {
                if (method3.getName().startsWith("set")) {
                    hashSet.add(method3.getName());
                } else if (Modifier.isPublic(method3.getModifiers()) && method3.getParameterTypes().length == 0) {
                    if (method3.getName().startsWith("has")) {
                        map.put(method3.getName(), method3);
                    } else if (method3.getName().startsWith("get")) {
                        treeMap.put(method3.getName(), method3);
                    }
                }
            }
            i4++;
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            String strSubstring = ((String) entry.getKey()).substring(i2);
            if (!strSubstring.endsWith("List") || strSubstring.endsWith("OrBuilderList") || strSubstring.equals("List") || (method2 = (Method) entry.getValue()) == null) {
                i3 = i2;
            } else {
                i3 = i2;
                if (method2.getReturnType().equals(List.class)) {
                    m4177b(sb, i, strSubstring.substring(0, strSubstring.length() - 4), lw0.m5190e(method2, lw0Var, new Object[0]));
                }
                i2 = i3;
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map") && (method = (Method) entry.getValue()) != null && method.getReturnType().equals(Map.class) && !method.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method.getModifiers())) {
                m4177b(sb, i, strSubstring.substring(0, strSubstring.length() - 3), lw0.m5190e(method, lw0Var, new Object[0]));
            } else if (hashSet.contains("set".concat(strSubstring)) && (!strSubstring.endsWith("Bytes") || !treeMap.containsKey("get".concat(strSubstring.substring(0, strSubstring.length() - 5))))) {
                Method method4 = (Method) entry.getValue();
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objM5190e = lw0.m5190e(method4, lw0Var, new Object[0]);
                    if (method5 == null) {
                        zBooleanValue = true;
                        if (objM5190e instanceof Boolean) {
                            zEquals = !((Boolean) objM5190e).booleanValue();
                        } else if (objM5190e instanceof Integer) {
                            if (((Integer) objM5190e).intValue() == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM5190e instanceof Float) {
                            if (Float.floatToRawIntBits(((Float) objM5190e).floatValue()) == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM5190e instanceof Double) {
                            if (Double.doubleToRawLongBits(((Double) objM5190e).doubleValue()) == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objM5190e instanceof String) {
                            zEquals = objM5190e.equals("");
                        } else if (objM5190e instanceof C0022al) {
                            zEquals = objM5190e.equals(C0022al.f316c);
                        } else if (!(objM5190e instanceof AbstractC0820s0) ? !((objM5190e instanceof Enum) && ((Enum) objM5190e).ordinal() == 0) : objM5190e != ((lw0) ((lw0) ((AbstractC0820s0) objM5190e)).mo2870c(6))) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        }
                    } else {
                        zBooleanValue = ((Boolean) lw0.m5190e(method5, lw0Var, new Object[0])).booleanValue();
                    }
                    if (zBooleanValue) {
                        m4177b(sb, i, strSubstring, objM5190e);
                    }
                }
            }
            i2 = i3;
        }
        lu2 lu2Var = lw0Var.unknownFields;
        if (lu2Var != null) {
            for (int i5 = 0; i5 < lu2Var.f7462a; i5++) {
                m4177b(sb, i, String.valueOf(lu2Var.f7463b[i5] >>> 3), lu2Var.f7464c[i5]);
            }
        }
    }
}
