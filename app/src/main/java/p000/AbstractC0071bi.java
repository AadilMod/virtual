package p000;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.ImageView;
import java.util.HashMap;

/* JADX INFO: renamed from: bi */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0071bi {

    /* JADX INFO: renamed from: a */
    public final l41 f1296a;

    /* JADX INFO: renamed from: b */
    public final m41 f1297b;

    /* JADX INFO: renamed from: c */
    public final LayoutInflater f1298c;

    public AbstractC0071bi(m41 m41Var, LayoutInflater layoutInflater, l41 l41Var) {
        this.f1297b = m41Var;
        this.f1298c = layoutInflater;
        this.f1296a = l41Var;
    }

    /* JADX INFO: renamed from: f */
    public static void m1047f(View view, String str) {
        if (view == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            view.setBackgroundColor(Color.parseColor(str));
        } catch (IllegalArgumentException e) {
            yx0.m8973n("Error parsing background color: " + e.toString() + " color: " + str);
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m1048g(Button button, C0109ck c0109ck) {
        String str = c0109ck.f1725a.f12915b;
        String str2 = c0109ck.f1726b;
        try {
            Drawable background = button.getBackground();
            background.setTint(Color.parseColor(str2));
            button.setBackground(background);
        } catch (IllegalArgumentException e) {
            yx0.m8973n("Error parsing background color: " + e.toString());
        }
        button.setText(c0109ck.f1725a.f12914a);
        button.setTextColor(Color.parseColor(str));
    }

    /* JADX INFO: renamed from: a */
    public m41 mo1049a() {
        return this.f1297b;
    }

    /* JADX INFO: renamed from: b */
    public View.OnClickListener mo1050b() {
        return null;
    }

    /* JADX INFO: renamed from: c */
    public abstract ImageView mo1051c();

    /* JADX INFO: renamed from: d */
    public abstract ViewGroup mo1052d();

    /* JADX INFO: renamed from: e */
    public abstract ViewTreeObserver.OnGlobalLayoutListener mo1053e(HashMap map, ym0 ym0Var);
}
