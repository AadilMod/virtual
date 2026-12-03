package p000;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aadil.virtual.R;

/* JADX INFO: loaded from: classes.dex */
public final class mq1 extends FrameLayout implements iq1 {

    /* JADX INFO: renamed from: a */
    public final TextView f7983a;

    /* JADX INFO: renamed from: b */
    public boolean f7984b;

    /* JADX INFO: renamed from: c */
    public boolean f7985c;

    /* JADX INFO: renamed from: d */
    public hl1 f7986d;

    /* JADX INFO: renamed from: e */
    public ColorStateList f7987e;

    public mq1(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.m3_navigation_menu_subheader, (ViewGroup) this, true);
        this.f7983a = (TextView) findViewById(R.id.navigation_menu_subheader_label);
    }

    @Override // p000.tl1
    /* JADX INFO: renamed from: a */
    public final void mo304a(hl1 hl1Var) {
        this.f7986d = hl1Var;
        hl1Var.setCheckable(false);
        this.f7983a.setText(hl1Var.f5044e);
        m5415b();
    }

    /* JADX INFO: renamed from: b */
    public final void m5415b() {
        hl1 hl1Var = this.f7986d;
        if (hl1Var != null) {
            setVisibility((!hl1Var.isVisible() || (!this.f7984b && this.f7985c)) ? 8 : 0);
        }
    }

    @Override // p000.tl1
    public hl1 getItemData() {
        return this.f7986d;
    }

    @Override // p000.iq1
    public void setExpanded(boolean z) {
        this.f7984b = z;
        m5415b();
    }

    @Override // p000.iq1
    public void setOnlyShowWhenExpanded(boolean z) {
        this.f7985c = z;
        m5415b();
    }

    public void setTextAppearance(int i) {
        TextView textView = this.f7983a;
        textView.setTextAppearance(i);
        ColorStateList colorStateList = this.f7987e;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f7987e = colorStateList;
        if (colorStateList != null) {
            this.f7983a.setTextColor(colorStateList);
        }
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
    }

    public void setIcon(Drawable drawable) {
    }

    public void setTitle(CharSequence charSequence) {
    }
}
