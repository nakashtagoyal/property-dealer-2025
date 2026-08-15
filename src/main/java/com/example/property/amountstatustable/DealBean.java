package com.example.property.amountstatustable;

public class DealBean
{
        private int rid;
        private String seekersContact, seekersname, tradersContact, tradersname,
                dateOfRegister, dateOfDeal, totalAmount, advancedPayment,
                balancedPayment, commissionEngrossed, corporationNo;

        // Constructor
        public DealBean(int rid, String seekersContact, String seekersname, String tradersContact, String tradersname,
                        String dateOfRegister, String dateOfDeal, String totalAmount, String advancedPayment,
                        String balancedPayment, String commissionEngrossed, String corporationNo) {
            this.rid = rid;
            this.seekersContact = seekersContact;
            this.seekersname = seekersname;
            this.tradersContact = tradersContact;
            this.tradersname = tradersname;
            this.dateOfRegister = dateOfRegister;
            this.dateOfDeal = dateOfDeal;
            this.totalAmount = totalAmount;
            this.advancedPayment = advancedPayment;
            this.balancedPayment = balancedPayment;
            this.commissionEngrossed = commissionEngrossed;
            this.corporationNo = corporationNo;
        }

        public int getRid() { return rid; }
        public String getSeekersContact() { return seekersContact; }
        public String getseekersname() { return seekersname; }
        public String getTradersContact() { return tradersContact; }
        public String gettradersname() { return tradersname; }
        public String getDateOfRegister() { return dateOfRegister; }
        public String getDateOfDeal() { return dateOfDeal; }
        public String getTotalAmount() { return totalAmount; }
        public String getAdvancedPayment() { return advancedPayment; }
        public String getBalancedPayment() { return balancedPayment; }
        public String getCommissionEngrossed() { return commissionEngrossed; }
        public String getCorporationNo() { return corporationNo; }
}
