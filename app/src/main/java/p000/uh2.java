package p000;

import android.graphics.Bitmap;
import android.os.Build;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class uh2 {

    /* JADX INFO: renamed from: d */
    public static final Bitmap.Config[] f12804d;

    /* JADX INFO: renamed from: e */
    public static final Bitmap.Config[] f12805e;

    /* JADX INFO: renamed from: f */
    public static final Bitmap.Config[] f12806f;

    /* JADX INFO: renamed from: g */
    public static final Bitmap.Config[] f12807g;

    /* JADX INFO: renamed from: h */
    public static final Bitmap.Config[] f12808h;

    /* JADX INFO: renamed from: a */
    public final mg1 f12809a = new mg1(1);

    /* JADX INFO: renamed from: b */
    public final te0 f12810b = new te0(12);

    /* JADX INFO: renamed from: c */
    public final HashMap f12811c = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f12804d = configArr;
        f12805e = configArr;
        f12806f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f12807g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f12808h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    /* JADX INFO: renamed from: c */
    public static String m7713c(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    /* JADX INFO: renamed from: a */
    public final void m7714a(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapM7716d = m7716d(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapM7716d.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapM7716d.remove(num);
                return;
            } else {
                navigableMapM7716d.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        StringBuilder sb = new StringBuilder("Tried to decrement empty size, size: ");
        sb.append(num);
        String strM7713c = m7713c(iw2.m4264n(bitmap), bitmap.getConfig());
        sb.append(", removed: ");
        sb.append(strM7713c);
        sb.append(", this: ");
        sb.append(this);
        throw new NullPointerException(sb.toString());
    }

    /* JADX INFO: renamed from: b */
    public final Bitmap m7715b(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iM4265o = iw2.m4265o(config) * i * i2;
        mg1 mg1Var = this.f12809a;
        ly1 ly1VarM5338j0 = (ly1) ((ArrayDeque) mg1Var.f8967a).poll();
        if (ly1VarM5338j0 == null) {
            ly1VarM5338j0 = mg1Var.m5338j0();
        }
        th2 th2Var = (th2) ly1VarM5338j0;
        th2Var.f12391b = iM4265o;
        th2Var.f12392c = config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i3 = sh2.f11974a[config.ordinal()];
            if (i3 == 1) {
                configArr = f12804d;
            } else if (i3 == 2) {
                configArr = f12806f;
            } else if (i3 != 3) {
                configArr = i3 != 4 ? new Bitmap.Config[]{config} : f12808h;
            } else {
                configArr = f12807g;
            }
        } else {
            configArr = f12805e;
        }
        for (Bitmap.Config config2 : configArr) {
            Integer num = (Integer) m7716d(config2).ceilingKey(Integer.valueOf(iM4265o));
            if (num != null && num.intValue() <= iM4265o * 8) {
                if (num.intValue() == iM4265o && (config2 != null ? config2.equals(config) : config == null)) {
                    break;
                    break;
                }
                mg1Var.m5865l(th2Var);
                int iIntValue = num.intValue();
                ly1 ly1VarM5338j1 = (ly1) ((ArrayDeque) mg1Var.f8967a).poll();
                if (ly1VarM5338j1 == null) {
                    ly1VarM5338j1 = mg1Var.m5338j0();
                }
                th2Var = (th2) ly1VarM5338j1;
                th2Var.f12391b = iIntValue;
                th2Var.f12392c = config2;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) this.f12810b.m7503C(th2Var);
        if (bitmap != null) {
            m7714a(Integer.valueOf(th2Var.f12391b), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    /* JADX INFO: renamed from: d */
    public final NavigableMap m7716d(Bitmap.Config config) {
        HashMap map = this.f12811c;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    /* JADX INFO: renamed from: e */
    public final void m7717e(Bitmap bitmap) {
        int iM4264n = iw2.m4264n(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        mg1 mg1Var = this.f12809a;
        ly1 ly1VarM5338j0 = (ly1) ((ArrayDeque) mg1Var.f8967a).poll();
        if (ly1VarM5338j0 == null) {
            ly1VarM5338j0 = mg1Var.m5338j0();
        }
        th2 th2Var = (th2) ly1VarM5338j0;
        th2Var.f12391b = iM4264n;
        th2Var.f12392c = config;
        this.f12810b.m7513N(th2Var, bitmap);
        NavigableMap navigableMapM7716d = m7716d(bitmap.getConfig());
        Integer num = (Integer) navigableMapM7716d.get(Integer.valueOf(th2Var.f12391b));
        navigableMapM7716d.put(Integer.valueOf(th2Var.f12391b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.f12810b);
        sb.append(", sortedSizes=(");
        HashMap map = this.f12811c;
        for (Map.Entry entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!map.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }
}
