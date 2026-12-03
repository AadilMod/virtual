package com.aadil.virtual.data.model;

import p000.AbstractC0380gb;
import p000.al2;
import p000.hl0;
import p000.il2;
import p000.li2;
import p000.mb1;
import p000.nh0;
import p000.q40;

/* JADX INFO: loaded from: classes.dex */
public final class AppLinks {
    private String url;

    public /* synthetic */ AppLinks(String str, int i, q40 q40Var) {
        this((i & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ AppLinks copy$default(AppLinks appLinks, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appLinks.url;
        }
        return appLinks.copy(str);
    }

    public final String component1() {
        return this.url;
    }

    public final AppLinks copy(String str) {
        str.getClass();
        return new AppLinks(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AppLinks) && mb1.m5298b(this.url, ((AppLinks) obj).url);
    }

    @nh0
    public final String getAbout() {
        return "about";
    }

    @nh0
    public final String getApp() {
        return this.url;
    }

    @nh0
    public final String getContact() {
        return "contact";
    }

    @nh0
    public final String getDevDocs() {
        return "developer";
    }

    @nh0
    public final String getDocumentation() {
        return "documentation";
    }

    @nh0
    public final String getDonate() {
        return "donate";
    }

    @nh0
    public final String getHelp() {
        return "help";
    }

    @nh0
    public final String getPrivacy() {
        return "privacy";
    }

    @nh0
    public final String getTerms() {
        return "terms";
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    public final String resolve(String str) {
        CharSequence charSequenceSubSequence;
        str.getClass();
        String string = al2.m275d0(str).toString();
        CharSequence charSequenceSubSequence2 = "";
        if (string.length() != 0) {
            if (il2.m4153G(string, "http://", false) || il2.m4153G(string, "https://", false)) {
                return string;
            }
            if (!al2.m260O(this.url)) {
                String str2 = this.url;
                char[] cArr = {'/'};
                str2.getClass();
                int length = str2.length() - 1;
                if (length < 0) {
                    charSequenceSubSequence = "";
                    break;
                }
                while (true) {
                    int i = length - 1;
                    if (!AbstractC0380gb.m3306P(cArr, str2.charAt(length))) {
                        charSequenceSubSequence = str2.subSequence(0, length + 1);
                        break;
                    }
                    if (i < 0) {
                        charSequenceSubSequence = "";
                        break;
                    }
                    length = i;
                }
                String string2 = charSequenceSubSequence.toString();
                char[] cArr2 = {'/'};
                int length2 = string.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    if (!AbstractC0380gb.m3306P(cArr2, string.charAt(i2))) {
                        charSequenceSubSequence2 = string.subSequence(i2, string.length());
                        break;
                    }
                }
                return li2.m5068i(string2, "/", charSequenceSubSequence2.toString());
            }
        }
        return "";
    }

    public final void setUrl(String str) {
        str.getClass();
        this.url = str;
    }

    public String toString() {
        return hl0.m3742g("AppLinks(url=", this.url, ")");
    }

    public AppLinks(String str) {
        str.getClass();
        this.url = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AppLinks() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
