package com.example.property.dealfinal;

public class bean {
    private int rid;
    private String seekerscontact;
    private String seekersname;
    private String traderscontact;
    private String tradersname;
    private String dateofregister;
    private String dateofdeal;
    private String totalamount;
    private String advancedpayment;
    private String balancedpayment;
    private String commissionengrossed;
    private String corporationno;

    public bean(int rid, String seekerscontact, String seekersname, String traderscontact,
                String tradersname, String dateofregister, String dateofdeal,
                String totalamount, String advancedpayment, String balancedpayment,
                String commissionengrossed, String corporationno) {
        this.rid = rid;
        this.seekerscontact = seekerscontact;
        this.seekersname = seekersname;
        this.traderscontact = traderscontact;
        this.tradersname = tradersname;
        this.dateofregister = dateofregister;
        this.dateofdeal = dateofdeal;
        this.totalamount = totalamount;
        this.advancedpayment = advancedpayment;
        this.balancedpayment = balancedpayment;
        this.commissionengrossed = commissionengrossed;
        this.corporationno = corporationno;
    }

    public int getRid() { return rid; }
    public String getSeekerscontact() { return seekerscontact; }
    public String getSeekersname() { return seekersname; }
    public String getTraderscontact() { return traderscontact; }
    public String getTradersname() { return tradersname; }
    public String getDateofregister() { return dateofregister; }
    public String getDateofdeal() { return dateofdeal; }
    public String getTotalamount() { return totalamount; }
    public String getAdvancedpayment() { return advancedpayment; }
    public String getBalancedpayment() { return balancedpayment; }
    public String getCommissionengrossed() { return commissionengrossed; }
    public String getCorporationno() { return corporationno; }
}
