package com.afrunt.jach.domain.addenda;

import com.afrunt.jach.annotation.ACHField;
import com.afrunt.jach.annotation.ACHRecordType;
import com.afrunt.jach.annotation.InclusionRequirement;
import com.afrunt.jach.domain.AddendaRecord;

@ACHRecordType(name = "CCD Addenda Record - Type 05")
public class CCDAddenda05Record extends AddendaRecord {

    private String paymentRelatedInformation;
    private String addendaSequenceNumber;
    private String entryDetailSequenceNumber;

    @Override
    @ACHField(
            start = 0,
            length = 1,
            name = "Record Type Code",
            inclusion = InclusionRequirement.MANDATORY,
            values = {"7"},
            typeTag = true
    )
    public String getRecordTypeCode() {
        return "7";
    }

    @Override
    @ACHField(
            start = 1,
            length = 2,
            name = "Addenda Type Code",
            inclusion = InclusionRequirement.MANDATORY,
            values = {"05"},
            typeTag = true
    )
    public String getAddendaTypeCode() {
        return "05";
    }

    @ACHField(start = 3, length = 80, name = "Payment Related Information", inclusion = InclusionRequirement.MANDATORY)
    public String getPaymentRelatedInformation() { return paymentRelatedInformation; }

    public CCDAddenda05Record setPaymentRelatedInformation(String v) {
        this.paymentRelatedInformation = v;
        return this;
    }

    @ACHField(start = 83, length = 4, name = "Addenda Sequence Number", inclusion = InclusionRequirement.MANDATORY)
    public String getAddendaSequenceNumber() { return addendaSequenceNumber; }

    public CCDAddenda05Record setAddendaSequenceNumber(String v) {
        this.addendaSequenceNumber = v;
        return this;
    }

    @ACHField(start = 87, length = 7, name = "Entry Detail Sequence Number", inclusion = InclusionRequirement.MANDATORY)
    public String getEntryDetailSequenceNumber() { return entryDetailSequenceNumber; }

    public CCDAddenda05Record setEntryDetailSequenceNumber(String v) {
        this.entryDetailSequenceNumber = v;
        return this;
    }
}
