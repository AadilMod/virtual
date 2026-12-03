package com.aadil.virtual.data.model;

import java.util.List;
import p000.hf0;
import p000.li2;
import p000.mb1;
import p000.q40;

/* JADX INFO: loaded from: classes.dex */
public final class BasicInfo {
    private List<String> chatSuggestions;
    private String chatbotUrl;
    private AppLinks links;
    private String linkshortner;
    private Payments payments;
    private int version;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ BasicInfo(int i, String str, AppLinks appLinks, Payments payments, String str2, List list, int i2, q40 q40Var) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? new AppLinks(null, 1, 0 == true ? 1 : 0) : appLinks, (i2 & 8) != 0 ? new Payments(null, null, null, null, null, 31, null) : payments, (i2 & 16) == 0 ? str2 : "", (i2 & 32) != 0 ? hf0.f4949a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BasicInfo copy$default(BasicInfo basicInfo, int i, String str, AppLinks appLinks, Payments payments, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = basicInfo.version;
        }
        if ((i2 & 2) != 0) {
            str = basicInfo.linkshortner;
        }
        if ((i2 & 4) != 0) {
            appLinks = basicInfo.links;
        }
        if ((i2 & 8) != 0) {
            payments = basicInfo.payments;
        }
        if ((i2 & 16) != 0) {
            str2 = basicInfo.chatbotUrl;
        }
        if ((i2 & 32) != 0) {
            list = basicInfo.chatSuggestions;
        }
        String str3 = str2;
        List list2 = list;
        return basicInfo.copy(i, str, appLinks, payments, str3, list2);
    }

    public final int component1() {
        return this.version;
    }

    public final String component2() {
        return this.linkshortner;
    }

    public final AppLinks component3() {
        return this.links;
    }

    public final Payments component4() {
        return this.payments;
    }

    public final String component5() {
        return this.chatbotUrl;
    }

    public final List<String> component6() {
        return this.chatSuggestions;
    }

    public final BasicInfo copy(int i, String str, AppLinks appLinks, Payments payments, String str2, List<String> list) {
        str.getClass();
        appLinks.getClass();
        payments.getClass();
        str2.getClass();
        list.getClass();
        return new BasicInfo(i, str, appLinks, payments, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicInfo)) {
            return false;
        }
        BasicInfo basicInfo = (BasicInfo) obj;
        return this.version == basicInfo.version && mb1.m5298b(this.linkshortner, basicInfo.linkshortner) && mb1.m5298b(this.links, basicInfo.links) && mb1.m5298b(this.payments, basicInfo.payments) && mb1.m5298b(this.chatbotUrl, basicInfo.chatbotUrl) && mb1.m5298b(this.chatSuggestions, basicInfo.chatSuggestions);
    }

    public final List<String> getChatSuggestions() {
        return this.chatSuggestions;
    }

    public final String getChatbotUrl() {
        return this.chatbotUrl;
    }

    public final AppLinks getLinks() {
        return this.links;
    }

    public final String getLinkshortner() {
        return this.linkshortner;
    }

    public final Payments getPayments() {
        return this.payments;
    }

    public final int getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.chatSuggestions.hashCode() + li2.m5063d((this.payments.hashCode() + ((this.links.hashCode() + li2.m5063d(Integer.hashCode(this.version) * 31, 31, this.linkshortner)) * 31)) * 31, 31, this.chatbotUrl);
    }

    public final void setChatSuggestions(List<String> list) {
        list.getClass();
        this.chatSuggestions = list;
    }

    public final void setChatbotUrl(String str) {
        str.getClass();
        this.chatbotUrl = str;
    }

    public final void setLinks(AppLinks appLinks) {
        appLinks.getClass();
        this.links = appLinks;
    }

    public final void setLinkshortner(String str) {
        str.getClass();
        this.linkshortner = str;
    }

    public final void setPayments(Payments payments) {
        payments.getClass();
        this.payments = payments;
    }

    public final void setVersion(int i) {
        this.version = i;
    }

    public String toString() {
        return "BasicInfo(version=" + this.version + ", linkshortner=" + this.linkshortner + ", links=" + this.links + ", payments=" + this.payments + ", chatbotUrl=" + this.chatbotUrl + ", chatSuggestions=" + this.chatSuggestions + ")";
    }

    public BasicInfo(int i, String str, AppLinks appLinks, Payments payments, String str2, List<String> list) {
        str.getClass();
        appLinks.getClass();
        payments.getClass();
        str2.getClass();
        list.getClass();
        this.version = i;
        this.linkshortner = str;
        this.links = appLinks;
        this.payments = payments;
        this.chatbotUrl = str2;
        this.chatSuggestions = list;
    }

    public BasicInfo() {
        this(0, null, null, null, null, null, 63, null);
    }
}
